package com.jjstudy.app.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.jjstudy.app.domain.model.AddSubOperation
import com.jjstudy.app.domain.model.CarryOption
import com.jjstudy.app.domain.model.HanjaGrade
import com.jjstudy.app.domain.model.HanjaRangeMode
import com.jjstudy.app.domain.model.QuestionOrder
import com.jjstudy.app.domain.model.QuizSettings
import com.jjstudy.app.domain.model.WrongAnswerMode
import com.jjstudy.app.ui.theme.AppTheme
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.userDataStore: DataStore<Preferences> by preferencesDataStore(name = "jjstudy_prefs")

data class UserProfileState(
    /** 내부 소수점 셋째자리 코인 (1코인 = 1000 milliCoins) */
    val coinMilli: Long = 0L,
    val totalSolvedQuestions: Int = 0,
    val unlockedCharacterIds: Set<String> = emptySet(),
    val selectedCharacterId: String? = null,
    /** 캐릭터별 귀속 아이템: characterId -> Set<itemId> */
    val ownedItemsByCharacter: Map<String, Set<String>> = emptyMap(),
    /** characterId -> (categoryId -> itemId) */
    val equippedByCharacter: Map<String, Map<String, String>> = emptyMap(),
    val quizSettings: QuizSettings = QuizSettings(),
    val developerMode: Boolean = false,
    val appTheme: AppTheme = AppTheme.SUMIKKO
) {
    /** 화면 표시 및 구매에 사용되는 1코인 단위 (소수점 첫째자리 내림) */
    val coins: Int get() = (coinMilli / 1000L).toInt().coerceAtLeast(0)

    fun ownedItemsFor(characterId: String): Set<String> =
        ownedItemsByCharacter[characterId].orEmpty()
}

class UserPrefsRepository(private val context: Context) {

    private object Keys {
        val LEGACY_COINS = intPreferencesKey("coins")
        val COIN_MILLI = longPreferencesKey("coin_milli_v2")
        val TOTAL_SOLVED = intPreferencesKey("total_solved_questions")
        val UNLOCKED_CHARS = stringSetPreferencesKey("unlocked_characters")
        val SELECTED_CHAR = stringPreferencesKey("selected_character")
        val LEGACY_OWNED_ITEMS = stringSetPreferencesKey("owned_items")
        val OWNED_BY_CHAR_V2 = stringPreferencesKey("owned_items_by_char_v2")
        val EQUIPPED_SERIALIZED = stringPreferencesKey("equipped_items_v1")
        val BACKUP_EQUIPPED_BEFORE_DEV = stringPreferencesKey("backup_equipped_before_dev_v1")
        val BACKUP_SELECTED_CHAR_BEFORE_DEV = stringPreferencesKey("backup_selected_char_before_dev_v1")

        // QuizSettings keys
        val TOTAL_QUESTIONS = intPreferencesKey("qs_total_questions")
        val WRONG_MODE = stringPreferencesKey("qs_wrong_mode")
        val TIME_LIMIT_SEC = intPreferencesKey("qs_time_limit_sec")
        val SOUND_ENABLED = booleanPreferencesKey("qs_sound_enabled")
        val SELECTED_TABLES = stringSetPreferencesKey("qs_selected_tables")
        val MULT_ORDER = stringPreferencesKey("qs_mult_order")
        val MULT_REPEAT = intPreferencesKey("qs_mult_repeat")
        val ADD_SUB_OP = stringPreferencesKey("qs_add_sub_op")
        val ADD_LEFT_DIGITS = intPreferencesKey("qs_add_left_digits")
        val ADD_RIGHT_DIGITS = intPreferencesKey("qs_add_right_digits")
        val ADD_CARRY = stringPreferencesKey("qs_add_carry")
        val HANJA_GRADE = stringPreferencesKey("qs_hanja_grade")
        val HANJA_RANGE = stringPreferencesKey("qs_hanja_range")
        val DEVELOPER_MODE = booleanPreferencesKey("developer_mode")
        val APP_THEME = stringPreferencesKey("app_theme")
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
            questionTimeLimitSeconds = prefs[Keys.TIME_LIMIT_SEC] ?: 10,
            soundEnabled = prefs[Keys.SOUND_ENABLED] ?: true,
            selectedTables = tables,
            multiplicationOrder = prefs[Keys.MULT_ORDER]?.let { runCatching { QuestionOrder.valueOf(it) }.getOrNull() }
                ?: QuestionOrder.RANDOM,
            multiplicationRepeatCount = prefs[Keys.MULT_REPEAT] ?: 1,
            addSubOperation = prefs[Keys.ADD_SUB_OP]?.let { runCatching { AddSubOperation.valueOf(it) }.getOrNull() }
                ?: AddSubOperation.ADD_ONLY,
            additionLeftDigits = prefs[Keys.ADD_LEFT_DIGITS] ?: 2,
            additionRightDigits = prefs[Keys.ADD_RIGHT_DIGITS] ?: 1,
            additionCarryOption = prefs[Keys.ADD_CARRY]?.let { runCatching { CarryOption.valueOf(it) }.getOrNull() }
                ?: CarryOption.ALL,
            hanjaGrade = HanjaGrade.fromCode(prefs[Keys.HANJA_GRADE]),
            hanjaRangeMode = prefs[Keys.HANJA_RANGE]?.let { runCatching { HanjaRangeMode.valueOf(it) }.getOrNull() }
                ?: HanjaRangeMode.CUMULATIVE
        ).normalized()

        val unlockedChars = prefs[Keys.UNLOCKED_CHARS] ?: emptySet()
        val rawOwnedV2 = prefs[Keys.OWNED_BY_CHAR_V2]
        val ownedByChar: Map<String, Set<String>> = if (rawOwnedV2 != null) {
            decodeOwnedByChar(rawOwnedV2)
        } else {
            // 하위 호환: 기존 공유 아이템이 있으면 현재 해금된 캐릭터들에 보존 이관
            val legacy = prefs[Keys.LEGACY_OWNED_ITEMS] ?: emptySet()
            if (legacy.isNotEmpty() && unlockedChars.isNotEmpty()) {
                unlockedChars.associateWith { legacy }
            } else {
                emptyMap()
            }
        }

        val resolvedCoinMilli = prefs[Keys.COIN_MILLI] ?: ((prefs[Keys.LEGACY_COINS] ?: 0).toLong() * 1000L)

        UserProfileState(
            coinMilli = resolvedCoinMilli,
            totalSolvedQuestions = prefs[Keys.TOTAL_SOLVED] ?: 0,
            unlockedCharacterIds = unlockedChars,
            selectedCharacterId = prefs[Keys.SELECTED_CHAR],
            ownedItemsByCharacter = ownedByChar,
            equippedByCharacter = decodeEquipped(prefs[Keys.EQUIPPED_SERIALIZED].orEmpty()),
            quizSettings = settings,
            developerMode = prefs[Keys.DEVELOPER_MODE] ?: false,
            appTheme = AppTheme.fromId(prefs[Keys.APP_THEME])
        )
    }

    suspend fun addMilliCoins(deltaMilli: Long) {
        if (deltaMilli == 0L) return
        context.userDataStore.edit { prefs ->
            val current = prefs[Keys.COIN_MILLI] ?: ((prefs[Keys.LEGACY_COINS] ?: 0).toLong() * 1000L)
            val next = (current + deltaMilli).coerceAtLeast(0L)
            prefs[Keys.COIN_MILLI] = next
            prefs[Keys.LEGACY_COINS] = (next / 1000L).toInt()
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
            prefs[Keys.MULT_REPEAT] = norm.multiplicationRepeatCount
            prefs[Keys.ADD_SUB_OP] = norm.addSubOperation.name
            prefs[Keys.ADD_LEFT_DIGITS] = norm.additionLeftDigits
            prefs[Keys.ADD_RIGHT_DIGITS] = norm.additionRightDigits
            prefs[Keys.ADD_CARRY] = norm.additionCarryOption.name
            prefs[Keys.HANJA_GRADE] = norm.hanjaGrade.code
            prefs[Keys.HANJA_RANGE] = norm.hanjaRangeMode.name
        }
    }

    suspend fun unlockCharacter(characterId: String, price: Int): Boolean {
        var success = false
        context.userDataStore.edit { prefs ->
            val currentMilli = prefs[Keys.COIN_MILLI] ?: ((prefs[Keys.LEGACY_COINS] ?: 0).toLong() * 1000L)
            val priceMilli = price.toLong() * 1000L
            val unlocked = prefs[Keys.UNLOCKED_CHARS] ?: emptySet()
            if (characterId !in unlocked && currentMilli >= priceMilli) {
                val nextMilli = currentMilli - priceMilli
                prefs[Keys.COIN_MILLI] = nextMilli
                prefs[Keys.LEGACY_COINS] = (nextMilli / 1000L).toInt()
                prefs[Keys.UNLOCKED_CHARS] = unlocked + characterId
                if (prefs[Keys.SELECTED_CHAR] == null) {
                    prefs[Keys.SELECTED_CHAR] = characterId
                }
                success = true
            }
        }
        return success
    }

    suspend fun setAppTheme(theme: AppTheme) {
        context.userDataStore.edit { prefs ->
            prefs[Keys.APP_THEME] = theme.id
        }
    }

    suspend fun setDeveloperMode(enabled: Boolean) {
        context.userDataStore.edit { prefs ->
            val wasEnabled = prefs[Keys.DEVELOPER_MODE] ?: false
            if (enabled && !wasEnabled) {
                // 개발자 모드 진입 직전의 실제 착용 상태 & 대표 캐릭터를 백업
                prefs[Keys.BACKUP_EQUIPPED_BEFORE_DEV] = prefs[Keys.EQUIPPED_SERIALIZED].orEmpty()
                val curSelected = prefs[Keys.SELECTED_CHAR]
                if (curSelected != null) {
                    prefs[Keys.BACKUP_SELECTED_CHAR_BEFORE_DEV] = curSelected
                } else {
                    prefs.remove(Keys.BACKUP_SELECTED_CHAR_BEFORE_DEV)
                }
                prefs[Keys.DEVELOPER_MODE] = true
            } else if (!enabled && wasEnabled) {
                // 개발자 모드 종료 시 백업된 착용 상태로 복원 + 미보유 아이템/미해금 캐릭터 2차 필터링
                val unlocked = prefs[Keys.UNLOCKED_CHARS] ?: emptySet()
                val ownedMap = loadMutableOwnedMap(prefs, unlocked)

                val backupEquippedRaw = prefs[Keys.BACKUP_EQUIPPED_BEFORE_DEV]
                    ?: prefs[Keys.EQUIPPED_SERIALIZED].orEmpty()
                val restoredEquipped = decodeEquipped(backupEquippedRaw).mapValues { (charId, slots) ->
                    val charOwned = ownedMap[charId].orEmpty()
                    slots.filterValues { itemId -> itemId in charOwned }
                }.filterValues { it.isNotEmpty() }

                prefs[Keys.EQUIPPED_SERIALIZED] = encodeEquipped(restoredEquipped)

                val backupSelected = prefs[Keys.BACKUP_SELECTED_CHAR_BEFORE_DEV]
                if (backupSelected != null && backupSelected in unlocked) {
                    prefs[Keys.SELECTED_CHAR] = backupSelected
                } else {
                    val fallback = unlocked.firstOrNull()
                    if (fallback != null) {
                        prefs[Keys.SELECTED_CHAR] = fallback
                    } else {
                        prefs.remove(Keys.SELECTED_CHAR)
                    }
                }

                prefs.remove(Keys.BACKUP_EQUIPPED_BEFORE_DEV)
                prefs.remove(Keys.BACKUP_SELECTED_CHAR_BEFORE_DEV)
                prefs[Keys.DEVELOPER_MODE] = false
            } else {
                prefs[Keys.DEVELOPER_MODE] = enabled
            }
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
            val currentMilli = prefs[Keys.COIN_MILLI] ?: ((prefs[Keys.LEGACY_COINS] ?: 0).toLong() * 1000L)
            val priceMilli = price.toLong() * 1000L
            val unlocked = prefs[Keys.UNLOCKED_CHARS] ?: emptySet()
            val ownedMap = loadMutableOwnedMap(prefs, unlocked)
            val charOwned = ownedMap[characterId]?.toMutableSet() ?: mutableSetOf()

            if (itemId !in charOwned && currentMilli >= priceMilli) {
                val nextMilli = currentMilli - priceMilli
                prefs[Keys.COIN_MILLI] = nextMilli
                prefs[Keys.LEGACY_COINS] = (nextMilli / 1000L).toInt()
                charOwned.add(itemId)
                ownedMap[characterId] = charOwned
                prefs[Keys.OWNED_BY_CHAR_V2] = encodeOwnedByChar(ownedMap)

                val eqMap = decodeEquipped(prefs[Keys.EQUIPPED_SERIALIZED].orEmpty()).toMutableMap()
                val charEq = eqMap[characterId]?.toMutableMap() ?: mutableMapOf()
                applyEquipWithConflictResolution(charEq, categoryId, itemId)
                eqMap[characterId] = charEq
                prefs[Keys.EQUIPPED_SERIALIZED] = encodeEquipped(eqMap)
                success = true
            }
        }
        return success
    }

    suspend fun toggleEquipItem(characterId: String, categoryId: String, itemId: String) {
        context.userDataStore.edit { prefs ->
            val devMode = prefs[Keys.DEVELOPER_MODE] ?: false
            val unlocked = prefs[Keys.UNLOCKED_CHARS] ?: emptySet()
            val ownedMap = loadMutableOwnedMap(prefs, unlocked)
            val charOwned = ownedMap[characterId].orEmpty()

            if (!devMode && itemId !in charOwned) return@edit
            val eqMap = decodeEquipped(prefs[Keys.EQUIPPED_SERIALIZED].orEmpty()).toMutableMap()
            val charEq = eqMap[characterId]?.toMutableMap() ?: mutableMapOf()
            if (charEq[categoryId] == itemId) {
                charEq.remove(categoryId)
            } else {
                applyEquipWithConflictResolution(charEq, categoryId, itemId)
            }
            eqMap[characterId] = charEq
            prefs[Keys.EQUIPPED_SERIALIZED] = encodeEquipped(eqMap)
        }
    }

    private fun loadMutableOwnedMap(
        prefs: Preferences,
        unlocked: Set<String>
    ): MutableMap<String, MutableSet<String>> {
        val rawV2 = prefs[Keys.OWNED_BY_CHAR_V2]
        if (rawV2 != null) {
            return decodeOwnedByChar(rawV2).mapValues { it.value.toMutableSet() }.toMutableMap()
        }
        val legacy = prefs[Keys.LEGACY_OWNED_ITEMS] ?: emptySet()
        return if (legacy.isNotEmpty() && unlocked.isNotEmpty()) {
            unlocked.associateWith { legacy.toMutableSet() }.toMutableMap()
        } else {
            mutableMapOf()
        }
    }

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

    suspend fun resetAllData() {
        context.userDataStore.edit { prefs ->
            prefs.clear()
        }
    }

    private fun encodeOwnedByChar(map: Map<String, Set<String>>): String {
        return map.entries.joinToString(";") { (charId, items) ->
            "$charId:${items.joinToString(",")}"
        }
    }

    private fun decodeOwnedByChar(raw: String): Map<String, Set<String>> {
        if (raw.isBlank()) return emptyMap()
        val result = mutableMapOf<String, Set<String>>()
        raw.split(";").forEach { entry ->
            val parts = entry.split(":", limit = 2)
            if (parts.size == 2 && parts[0].isNotBlank()) {
                val set = if (parts[1].isBlank()) emptySet()
                else parts[1].split(",").filter { it.isNotBlank() }.toSet()
                result[parts[0]] = set
            }
        }
        return result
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
