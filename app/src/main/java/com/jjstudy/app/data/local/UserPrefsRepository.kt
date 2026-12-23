package com.jjstudy.app.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.jjstudy.app.domain.model.AddSubOperation
import com.jjstudy.app.domain.model.CarryOption
import com.jjstudy.app.domain.model.QuestionOrder
import com.jjstudy.app.domain.model.QuizSettings
import com.jjstudy.app.domain.model.WrongAnswerMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.userDataStore: DataStore<Preferences> by preferencesDataStore(name = "jjstudy_prefs")

data class UserProfileState(
    val coins: Int = 0,
    val totalSolvedQuestions: Int = 0,
    val unlockedCharacterIds: Set<String> = emptySet(),
    val selectedCharacterId: String? = null,
    val ownedItemIds: Set<String> = emptySet(),
    /** characterId -> (categoryId -> itemId) */
    val equippedByCharacter: Map<String, Map<String, String>> = emptyMap(),
    val quizSettings: QuizSettings = QuizSettings(),
    val developerMode: Boolean = false
)

class UserPrefsRepository(private val context: Context) {

    private object Keys {
        val COINS = intPreferencesKey("coins")
        val TOTAL_SOLVED = intPreferencesKey("total_solved_questions")
        val UNLOCKED_CHARS = stringSetPreferencesKey("unlocked_characters")
        val SELECTED_CHAR = stringPreferencesKey("selected_character")
        val OWNED_ITEMS = stringSetPreferencesKey("owned_items")
        val EQUIPPED_SERIALIZED = stringPreferencesKey("equipped_items_v1")

        // QuizSettings keys
        val TOTAL_QUESTIONS = intPreferencesKey("qs_total_questions")
        val WRONG_MODE = stringPreferencesKey("qs_wrong_mode")
        val TIME_LIMIT_SEC = intPreferencesKey("qs_time_limit_sec")
        val SOUND_ENABLED = booleanPreferencesKey("qs_sound_enabled")
        val SELECTED_TABLES = stringSetPreferencesKey("qs_selected_tables")
        val MULT_ORDER = stringPreferencesKey("qs_mult_order")
        val ADD_SUB_OP = stringPreferencesKey("qs_add_sub_op")
        val ADD_LEFT_DIGITS = intPreferencesKey("qs_add_left_digits")
        val ADD_RIGHT_DIGITS = intPreferencesKey("qs_add_right_digits")
        val ADD_CARRY = stringPreferencesKey("qs_add_carry")
        val DEVELOPER_MODE = booleanPreferencesKey("developer_mode")
    }

    val userStateFlow: Flow<UserProfileState> = context.userDataStore.data.map { prefs ->
        val tables = prefs[Keys.SELECTED_TABLES]
            ?.mapNotNull { it.toIntOrNull() }
            ?.filter { it in 2..9 }
            ?.toSet()
            ?.ifEmpty { (2..9).toSet() }
            ?: (2..9).toSet()

        val settings = QuizSettings(
            totalQuestions = prefs[Keys.TOTAL_QUESTIONS] ?: 10,
            wrongAnswerMode = prefs[Keys.WRONG_MODE]?.let { runCatching { WrongAnswerMode.valueOf(it) }.getOrNull() }
                ?: WrongAnswerMode.SHAKE_AND_RETRY,
            questionTimeLimitSeconds = prefs[Keys.TIME_LIMIT_SEC] ?: 0,
            soundEnabled = prefs[Keys.SOUND_ENABLED] ?: true,
            selectedTables = tables,
            multiplicationOrder = prefs[Keys.MULT_ORDER]?.let { runCatching { QuestionOrder.valueOf(it) }.getOrNull() }
                ?: QuestionOrder.RANDOM,
            addSubOperation = prefs[Keys.ADD_SUB_OP]?.let { runCatching { AddSubOperation.valueOf(it) }.getOrNull() }
                ?: AddSubOperation.ADD_ONLY,
            additionLeftDigits = prefs[Keys.ADD_LEFT_DIGITS] ?: 2,
            additionRightDigits = prefs[Keys.ADD_RIGHT_DIGITS] ?: 1,
            additionCarryOption = prefs[Keys.ADD_CARRY]?.let { runCatching { CarryOption.valueOf(it) }.getOrNull() }
                ?: CarryOption.ALL
        ).normalized()

        UserProfileState(
            coins = prefs[Keys.COINS] ?: 0,
            totalSolvedQuestions = prefs[Keys.TOTAL_SOLVED] ?: 0,
            unlockedCharacterIds = prefs[Keys.UNLOCKED_CHARS] ?: emptySet(),
            selectedCharacterId = prefs[Keys.SELECTED_CHAR],
            ownedItemIds = prefs[Keys.OWNED_ITEMS] ?: emptySet(),
            equippedByCharacter = decodeEquipped(prefs[Keys.EQUIPPED_SERIALIZED].orEmpty()),
            quizSettings = settings,
            developerMode = prefs[Keys.DEVELOPER_MODE] ?: false
        )
    }

    suspend fun addCoins(delta: Int) {
        if (delta == 0) return
        context.userDataStore.edit { prefs ->
            val current = prefs[Keys.COINS] ?: 0
            prefs[Keys.COINS] = (current + delta).coerceAtLeast(0)
        }
    }

    suspend fun addSolvedQuestions(count: Int) {
        if (count <= 0) return
        context.userDataStore.edit { prefs ->
            val current = prefs[Keys.TOTAL_SOLVED] ?: 0
            prefs[Keys.TOTAL_SOLVED] = current + count
        }
    }

    suspend fun saveQuizSettings(settings: QuizSettings) {
        val norm = settings.normalized()
        context.userDataStore.edit { prefs ->
            prefs[Keys.TOTAL_QUESTIONS] = norm.totalQuestions
            prefs[Keys.WRONG_MODE] = norm.wrongAnswerMode.name
            prefs[Keys.TIME_LIMIT_SEC] = norm.questionTimeLimitSeconds
            prefs[Keys.SOUND_ENABLED] = norm.soundEnabled
            prefs[Keys.SELECTED_TABLES] = norm.selectedTables.map { it.toString() }.toSet()
            prefs[Keys.MULT_ORDER] = norm.multiplicationOrder.name
            prefs[Keys.ADD_SUB_OP] = norm.addSubOperation.name
            prefs[Keys.ADD_LEFT_DIGITS] = norm.additionLeftDigits
            prefs[Keys.ADD_RIGHT_DIGITS] = norm.additionRightDigits
            prefs[Keys.ADD_CARRY] = norm.additionCarryOption.name
        }
    }

    suspend fun unlockCharacter(characterId: String, price: Int): Boolean {
        var success = false
        context.userDataStore.edit { prefs ->
            val currentCoins = prefs[Keys.COINS] ?: 0
            val unlocked = prefs[Keys.UNLOCKED_CHARS] ?: emptySet()
            if (characterId !in unlocked && currentCoins >= price) {
                prefs[Keys.COINS] = currentCoins - price
                prefs[Keys.UNLOCKED_CHARS] = unlocked + characterId
                if (prefs[Keys.SELECTED_CHAR] == null) {
                    prefs[Keys.SELECTED_CHAR] = characterId
                }
                success = true
            }
        }
        return success
    }

    suspend fun setDeveloperMode(enabled: Boolean) {
        context.userDataStore.edit { prefs ->
            prefs[Keys.DEVELOPER_MODE] = enabled
        }
    }

    suspend fun selectCharacter(characterId: String) {
        context.userDataStore.edit { prefs ->
            val unlocked = prefs[Keys.UNLOCKED_CHARS] ?: emptySet()
            val devMode = prefs[Keys.DEVELOPER_MODE] ?: false
            if (devMode || characterId in unlocked) {
                prefs[Keys.SELECTED_CHAR] = characterId
            }
        }
    }

    suspend fun buyAndEquipItem(
        characterId: String,
        categoryId: String,
        itemId: String,
        price: Int
    ): Boolean {
        var success = false
        context.userDataStore.edit { prefs ->
            val currentCoins = prefs[Keys.COINS] ?: 0
            val owned = prefs[Keys.OWNED_ITEMS] ?: emptySet()
            if (itemId !in owned && currentCoins >= price) {
                prefs[Keys.COINS] = currentCoins - price
                prefs[Keys.OWNED_ITEMS] = owned + itemId
                val map = decodeEquipped(prefs[Keys.EQUIPPED_SERIALIZED].orEmpty()).toMutableMap()
                val charMap = map[characterId]?.toMutableMap() ?: mutableMapOf()
                applyEquipWithConflictResolution(charMap, categoryId, itemId)
                map[characterId] = charMap
                prefs[Keys.EQUIPPED_SERIALIZED] = encodeEquipped(map)
                success = true
            }
        }
        return success
    }

    suspend fun toggleEquipItem(characterId: String, categoryId: String, itemId: String) {
        context.userDataStore.edit { prefs ->
            val owned = prefs[Keys.OWNED_ITEMS] ?: emptySet()
            val devMode = prefs[Keys.DEVELOPER_MODE] ?: false
            if (!devMode && itemId !in owned) return@edit
            val map = decodeEquipped(prefs[Keys.EQUIPPED_SERIALIZED].orEmpty()).toMutableMap()
            val charMap = map[characterId]?.toMutableMap() ?: mutableMapOf()
            if (charMap[categoryId] == itemId) {
                charMap.remove(categoryId)
            } else {
                applyEquipWithConflictResolution(charMap, categoryId, itemId)
            }
            map[characterId] = charMap
            prefs[Keys.EQUIPPED_SERIALIZED] = encodeEquipped(map)
        }
    }

    /**
     * 원피스(상+하의) 착용 시 기존 상/하의를 해제하고,
     * 상의 또는 하의 착용 시 기존 원피스를 해제하여 겹침을 방지합니다.
     */
    private fun applyEquipWithConflictResolution(
        charMap: MutableMap<String, String>,
        categoryId: String,
        itemId: String
    ) {
        when (categoryId) {
            "outfit" -> {
                charMap.remove("top")
                charMap.remove("bottom")
            }
            "top", "bottom" -> {
                charMap.remove("outfit")
            }
        }
        charMap[categoryId] = itemId
    }

    /**
     * 설정창의 '전체 데이터 초기화' 호출 시에만 코인·해금·아이템·설정을 초기화합니다.
     * 일반 앱 버전 업데이트 시에는 이 함수가 호출되지 않으므로 기존 데이터가 그대로 유지됩니다.
     */
    suspend fun resetAllData() {
        context.userDataStore.edit { prefs ->
            prefs.clear()
        }
    }

    private fun encodeEquipped(map: Map<String, Map<String, String>>): String {
        return map.entries.joinToString(";") { (charId, slots) ->
            val slotsStr = slots.entries.joinToString(",") { (cat, item) -> "$cat=$item" }
            "$charId:$slotsStr"
        }
    }

    private fun decodeEquipped(raw: String): Map<String, Map<String, String>> {
        if (raw.isBlank()) return emptyMap()
        val result = mutableMapOf<String, Map<String, String>>()
        raw.split(";").forEach { entry ->
            val parts = entry.split(":", limit = 2)
            if (parts.size == 2 && parts[0].isNotBlank()) {
                val slots = mutableMapOf<String, String>()
                if (parts[1].isNotBlank()) {
                    parts[1].split(",").forEach { kv ->
                        val pair = kv.split("=", limit = 2)
                        if (pair.size == 2 && pair[0].isNotBlank() && pair[1].isNotBlank()) {
                            slots[pair[0]] = pair[1]
                        }
                    }
                }
                result[parts[0]] = slots
            }
        }
        return result
    }
}
