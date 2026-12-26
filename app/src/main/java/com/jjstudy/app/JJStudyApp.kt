package com.jjstudy.app

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.jjstudy.app.audio.SoundManager
import com.jjstudy.app.data.catalog.ShopCatalog
import com.jjstudy.app.data.local.AppDatabase
import com.jjstudy.app.data.local.QuizRecordEntity
import com.jjstudy.app.data.local.UserPrefsRepository
import com.jjstudy.app.data.local.UserProfileState
import com.jjstudy.app.domain.model.MathTopic
import com.jjstudy.app.domain.model.QuizResult
import com.jjstudy.app.domain.model.Subject
import com.jjstudy.app.domain.model.SumikkoCharacterId
import com.jjstudy.app.ui.character.CharacterDetailScreen
import com.jjstudy.app.ui.character.CharacterListScreen
import com.jjstudy.app.ui.character.canvas.SumikkoCharacterCanvas
import com.jjstudy.app.ui.hanja.HanjaMockExamScreen
import com.jjstudy.app.ui.hanja.HanjaQuizScreen
import com.jjstudy.app.ui.hanja.HanjaSetupScreen
import com.jjstudy.app.ui.history.HistoryScreen
import com.jjstudy.app.ui.home.HomeScreen
import com.jjstudy.app.ui.math.MathQuizScreen
import com.jjstudy.app.ui.math.MathSetupScreen
import com.jjstudy.app.ui.math.QuizResultScreen
import com.jjstudy.app.ui.theme.AppTheme
import com.jjstudy.app.ui.theme.JJStudyTheme
import com.jjstudy.app.ui.theme.SumikkoBorder
import com.jjstudy.app.ui.theme.SumikkoBrown
import kotlinx.coroutines.launch

object Routes {
    const val HOME = "home"
    const val MATH_SETUP = "math_setup"
    const val MATH_QUIZ = "math_quiz"
    const val HANJA_SETUP = "hanja_setup"
    const val HANJA_QUIZ = "hanja_quiz"
    const val HANJA_MOCK_EXAM = "hanja_mock_exam"
    const val QUIZ_RESULT = "quiz_result"
    const val HISTORY = "history"
    const val CHARACTER_LIST = "character_list"
    const val CHARACTER_DETAIL = "character_detail/{characterId}"
    fun characterDetail(characterId: String) = "character_detail/$characterId"
}

@Composable
fun JJStudyApp(
    onExitApp: () -> Unit
) {
    val context = LocalContext.current
    val navController = rememberNavController()
    val scope = rememberCoroutineScope()

    val database = remember(context) { AppDatabase.getInstance(context) }
    val prefsRepo = remember(context) { UserPrefsRepository(context) }
    val soundManager = remember(context) { SoundManager(context) }
    val userState by prefsRepo.userStateFlow.collectAsState(initial = UserProfileState())

    LaunchedEffect(userState.quizSettings.soundEnabled) {
        soundManager.enabled = userState.quizSettings.soundEnabled
    }
    DisposableEffect(soundManager) {
        onDispose { soundManager.release() }
    }

    var lastTopic by remember { mutableStateOf(MathTopic.ADDITION_2_PLUS_1) }
    var lastResult by remember { mutableStateOf<QuizResult?>(null) }

    // 개발자 모드 ON 시: 기존 유저 데이터를 훼손하지 않고 모든 캐릭터(16종) & 아이템(36종) 열람/착용 허용
    val effectiveUnlockedCharacters = remember(userState.developerMode, userState.unlockedCharacterIds) {
        if (userState.developerMode) {
            ShopCatalog.characters.map { it.id.id }.toSet()
        } else {
            userState.unlockedCharacterIds
        }
    }
    val allItemIds = remember { ShopCatalog.items.map { it.id }.toSet() }

    JJStudyTheme(appTheme = userState.appTheme) {
    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {
        composable(Routes.HOME) {
            HomeScreen(
                coins = userState.coins,
                totalSolvedQuestions = userState.totalSolvedQuestions,
                unlockedCharacterCount = effectiveUnlockedCharacters.size,
                quizSettings = userState.quizSettings,
                developerMode = userState.developerMode,
                appTheme = userState.appTheme,
                onChangeAppTheme = { theme ->
                    scope.launch { prefsRepo.setAppTheme(theme) }
                },
                onSettingsChange = { updated ->
                    scope.launch { prefsRepo.saveQuizSettings(updated) }
                },
                onToggleDeveloperMode = { enabled ->
                    scope.launch { prefsRepo.setDeveloperMode(enabled) }
                },
                onResetAllData = {
                    scope.launch {
                        prefsRepo.resetAllData()
                        database.quizRecordDao().deleteAll()
                    }
                },
                onPlayButtonSound = { soundManager.playButton() },
                onSubjectClick = { subject ->
                    soundManager.playButton()
                    when (subject) {
                        Subject.MATH -> {
                            if (lastTopic == MathTopic.HANJA_QUIZ) lastTopic = MathTopic.ADDITION_2_PLUS_1
                            navController.navigate(Routes.MATH_SETUP)
                        }
                        Subject.HANJA -> navController.navigate(Routes.HANJA_SETUP)
                    }
                },
                onCharacterMenuClick = {
                    soundManager.playButton()
                    navController.navigate(Routes.CHARACTER_LIST)
                },
                onExitApp = onExitApp
            )
        }

        composable(Routes.MATH_SETUP) {
            MathSetupScreen(
                coins = userState.coins,
                selectedTopic = lastTopic,
                settings = userState.quizSettings,
                onSelectTopic = { topic -> lastTopic = topic },
                onSettingsChange = { updated ->
                    scope.launch { prefsRepo.saveQuizSettings(updated) }
                },
                onStartGame = {
                    navController.navigate(Routes.MATH_QUIZ)
                },
                onOpenHistory = { topic ->
                    lastTopic = topic
                    navController.navigate(Routes.HISTORY)
                },
                onBackClick = { navController.popBackStack() },
                developerMode = userState.developerMode,
                onToggleDeveloperMode = { enabled ->
                    scope.launch { prefsRepo.setDeveloperMode(enabled) }
                },
                onChangeAppTheme = { theme ->
                    scope.launch { prefsRepo.setAppTheme(theme) }
                },
                onResetAllData = {
                    scope.launch {
                        prefsRepo.resetAllData()
                        database.quizRecordDao().deleteAll()
                    }
                },
                onPlayButtonSound = { soundManager.playButton() }
            )
        }

        composable(Routes.MATH_QUIZ) {
            val activeCharId = userState.selectedCharacterId
            val activeCharEnum = activeCharId?.let { SumikkoCharacterId.fromId(it) }
            val activeEquipped = activeCharId?.let { userState.equippedByCharacter[it] }.orEmpty()

            MathQuizScreen(
                coins = userState.coins,
                initialTopic = lastTopic,
                settings = userState.quizSettings,
                onSettingsChange = { updated ->
                    scope.launch { prefsRepo.saveQuizSettings(updated) }
                },
                onCoinsEarnedRealtime = { deltaMilli ->
                    scope.launch { prefsRepo.addMilliCoins(deltaMilli) }
                },
                onQuizCompleted = { result ->
                    lastTopic = result.topic
                    lastResult = result
                    scope.launch {
                        prefsRepo.addSolvedQuestions(result.totalQuestions)
                        database.quizRecordDao().insert(QuizRecordEntity.fromResult(result))
                    }
                    navController.navigate(Routes.QUIZ_RESULT) {
                        popUpTo(Routes.MATH_QUIZ) { inclusive = true }
                    }
                },
                onOpenHistory = { topic ->
                    lastTopic = topic
                    navController.navigate(Routes.HISTORY)
                },
                onBackClick = { navController.popBackStack() },
                developerMode = userState.developerMode,
                onToggleDeveloperMode = { enabled ->
                    scope.launch { prefsRepo.setDeveloperMode(enabled) }
                },
                onResetAllData = {
                    scope.launch {
                        prefsRepo.resetAllData()
                        database.quizRecordDao().deleteAll()
                    }
                    navController.popBackStack(Routes.HOME, inclusive = false)
                },
                onPlayButtonSound = { soundManager.playButton() },
                onPlayCorrectSound = { soundManager.playCorrect() },
                onPlayComboSound = { soundManager.playCombo() },
                onPlayWrongSound = { soundManager.playWrong() },
                onPlayCompleteSound = { soundManager.playComplete() },
                characterSlot = { mood ->
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        shape = RoundedCornerShape(20.dp),
                        color = Color.White.copy(alpha = 0.85f),
                        border = BorderStroke(1.5.dp, SumikkoBorder)
                    ) {
                        if (activeCharEnum != null) {
                            SumikkoCharacterCanvas(
                                characterId = activeCharEnum,
                                equippedItems = activeEquipped,
                                isDancing = true,
                                isLocked = false,
                                mood = mood,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(4.dp)
                            )
                        } else {
                            // Before unlocking first character: cute silhouette cheering
                            Column(
                                modifier = Modifier.fillMaxSize(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                SumikkoCharacterCanvas(
                                    characterId = SumikkoCharacterId.SHIROKUMA,
                                    isDancing = true,
                                    isLocked = true,
                                    modifier = Modifier.size(66.dp)
                                )
                                Text(
                                    text = "10문제 도전!",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = SumikkoBrown
                                )
                            }
                        }
                    }
                }
            )
        }

        composable(Routes.HANJA_SETUP) {
            val hanjaTopic = if (lastTopic in MathTopic.hanjaTopics) lastTopic else MathTopic.HANJA_QUIZ
            HanjaSetupScreen(
                coins = userState.coins,
                selectedTopic = hanjaTopic,
                settings = userState.quizSettings,
                onSelectTopic = { topic -> lastTopic = topic },
                onSettingsChange = { updated ->
                    scope.launch { prefsRepo.saveQuizSettings(updated) }
                },
                onStartGame = {
                    if (hanjaTopic == MathTopic.HANJA_MOCK_EXAM) {
                        navController.navigate(Routes.HANJA_MOCK_EXAM)
                    } else {
                        navController.navigate(Routes.HANJA_QUIZ)
                    }
                },
                onOpenHistory = { topic ->
                    lastTopic = topic
                    navController.navigate(Routes.HISTORY)
                },
                onBackClick = { navController.popBackStack() },
                developerMode = userState.developerMode,
                onToggleDeveloperMode = { enabled ->
                    scope.launch { prefsRepo.setDeveloperMode(enabled) }
                },
                onChangeAppTheme = { theme ->
                    scope.launch { prefsRepo.setAppTheme(theme) }
                },
                onResetAllData = {
                    scope.launch {
                        prefsRepo.resetAllData()
                        database.quizRecordDao().deleteAll()
                    }
                },
                onPlayButtonSound = { soundManager.playButton() }
            )
        }

        composable(Routes.HANJA_MOCK_EXAM) {
            val activeCharId = userState.selectedCharacterId
            val activeCharEnum = activeCharId?.let { SumikkoCharacterId.fromId(it) }
            val activeEquipped = activeCharId?.let { userState.equippedByCharacter[it] }.orEmpty()

            HanjaMockExamScreen(
                coins = userState.coins,
                settings = userState.quizSettings,
                onCoinsEarnedRealtime = { deltaMilli ->
                    scope.launch { prefsRepo.addMilliCoins(deltaMilli) }
                },
                onQuizCompleted = { result ->
                    lastTopic = result.topic
                    lastResult = result
                    scope.launch {
                        prefsRepo.addSolvedQuestions(result.totalQuestions)
                        database.quizRecordDao().insert(QuizRecordEntity.fromResult(result))
                    }
                    navController.navigate(Routes.QUIZ_RESULT) {
                        popUpTo(Routes.HANJA_MOCK_EXAM) { inclusive = true }
                    }
                },
                onBackClick = { navController.popBackStack() },
                onPlayButtonSound = { soundManager.playButton() },
                onPlayCorrectSound = { soundManager.playCorrect() },
                onPlayComboSound = { soundManager.playCombo() },
                onPlayWrongSound = { soundManager.playWrong() },
                onPlayCompleteSound = { soundManager.playComplete() },
                characterSlot = { mood ->
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        shape = RoundedCornerShape(18.dp),
                        color = Color.White.copy(alpha = 0.88f),
                        border = BorderStroke(1.5.dp, SumikkoBorder)
                    ) {
                        if (activeCharEnum != null) {
                            SumikkoCharacterCanvas(
                                characterId = activeCharEnum,
                                equippedItems = activeEquipped,
                                isDancing = true,
                                isLocked = false,
                                mood = mood,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(4.dp)
                            )
                        } else {
                            SumikkoCharacterCanvas(
                                characterId = SumikkoCharacterId.SHIROKUMA,
                                isDancing = true,
                                isLocked = true,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(4.dp)
                            )
                        }
                    }
                }
            )
        }

        composable(Routes.HANJA_QUIZ) {
            val activeCharId = userState.selectedCharacterId
            val activeCharEnum = activeCharId?.let { SumikkoCharacterId.fromId(it) }
            val activeEquipped = activeCharId?.let { userState.equippedByCharacter[it] }.orEmpty()

            HanjaQuizScreen(
                coins = userState.coins,
                settings = userState.quizSettings,
                onSettingsChange = { updated ->
                    scope.launch { prefsRepo.saveQuizSettings(updated) }
                },
                onCoinsEarnedRealtime = { deltaMilli ->
                    scope.launch { prefsRepo.addMilliCoins(deltaMilli) }
                },
                onQuizCompleted = { result ->
                    lastTopic = result.topic
                    lastResult = result
                    scope.launch {
                        prefsRepo.addSolvedQuestions(result.totalQuestions)
                        database.quizRecordDao().insert(QuizRecordEntity.fromResult(result))
                    }
                    navController.navigate(Routes.QUIZ_RESULT) {
                        popUpTo(Routes.HANJA_QUIZ) { inclusive = true }
                    }
                },
                onOpenHistory = {
                    lastTopic = MathTopic.HANJA_QUIZ
                    navController.navigate(Routes.HISTORY)
                },
                onBackClick = { navController.popBackStack() },
                developerMode = userState.developerMode,
                onToggleDeveloperMode = { enabled ->
                    scope.launch { prefsRepo.setDeveloperMode(enabled) }
                },
                onResetAllData = {
                    scope.launch {
                        prefsRepo.resetAllData()
                        database.quizRecordDao().deleteAll()
                    }
                    navController.popBackStack(Routes.HOME, inclusive = false)
                },
                onPlayButtonSound = { soundManager.playButton() },
                onPlayCorrectSound = { soundManager.playCorrect() },
                onPlayComboSound = { soundManager.playCombo() },
                onPlayWrongSound = { soundManager.playWrong() },
                onPlayCompleteSound = { soundManager.playComplete() },
                characterSlot = { mood ->
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        shape = RoundedCornerShape(20.dp),
                        color = Color.White.copy(alpha = 0.85f),
                        border = BorderStroke(1.5.dp, SumikkoBorder)
                    ) {
                        if (activeCharEnum != null) {
                            SumikkoCharacterCanvas(
                                characterId = activeCharEnum,
                                equippedItems = activeEquipped,
                                isDancing = true,
                                isLocked = false,
                                mood = mood,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(4.dp)
                            )
                        } else {
                            Column(
                                modifier = Modifier.fillMaxSize(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                SumikkoCharacterCanvas(
                                    characterId = SumikkoCharacterId.SHIROKUMA,
                                    isDancing = true,
                                    isLocked = true,
                                    modifier = Modifier.size(56.dp)
                                )
                                Text(
                                    text = "10문제 도전!",
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = SumikkoBrown
                                )
                            }
                        }
                    }
                }
            )
        }

        composable(Routes.QUIZ_RESULT) {
            val result = lastResult
            if (result != null) {
                QuizResultScreen(
                    result = result,
                    coins = userState.coins,
                    totalSolvedQuestions = userState.totalSolvedQuestions,
                    unlockedCharacterCount = userState.unlockedCharacterIds.size,
                    onRetryClick = {
                        val targetRoute = when (result.topic) {
                            MathTopic.HANJA_QUIZ -> Routes.HANJA_QUIZ
                            MathTopic.HANJA_MOCK_EXAM -> Routes.HANJA_MOCK_EXAM
                            else -> Routes.MATH_QUIZ
                        }
                        navController.navigate(targetRoute) {
                            popUpTo(Routes.QUIZ_RESULT) { inclusive = true }
                        }
                    },
                    onHistoryClick = { navController.navigate(Routes.HISTORY) },
                    onCharacterClick = { navController.navigate(Routes.CHARACTER_LIST) },
                    onHomeClick = {
                        navController.popBackStack(Routes.HOME, inclusive = false)
                    },
                    onBackClick = { navController.popBackStack() }
                )
            }
        }

        composable(Routes.HISTORY) {
            HistoryScreen(
                coins = userState.coins,
                dao = database.quizRecordDao(),
                initialTopicFilter = lastTopic,
                onBackClick = { navController.popBackStack() },
                onPlayButtonSound = { soundManager.playButton() }
            )
        }

        composable(Routes.CHARACTER_LIST) {
            CharacterListScreen(
                coins = userState.coins,
                totalSolvedQuestions = userState.totalSolvedQuestions,
                unlockedCharacterIds = effectiveUnlockedCharacters,
                selectedCharacterId = userState.selectedCharacterId,
                equippedByCharacter = userState.equippedByCharacter,
                onUnlockCharacter = { characterId, price ->
                    scope.launch {
                        if (prefsRepo.unlockCharacter(characterId, price)) {
                            soundManager.playComplete()
                        }
                    }
                },
                onOpenCharacterDetail = { characterId ->
                    navController.navigate(Routes.characterDetail(characterId))
                },
                onBackClick = { navController.popBackStack() },
                onPlayButtonSound = { soundManager.playButton() }
            )
        }

        composable(
            route = Routes.CHARACTER_DETAIL,
            arguments = listOf(navArgument("characterId") { type = NavType.StringType })
        ) { backStackEntry ->
            val charIdStr = backStackEntry.arguments?.getString("characterId")
            val charId = SumikkoCharacterId.fromId(charIdStr)
            CharacterDetailScreen(
                characterId = charId,
                coins = userState.coins,
                isRepresentative = userState.selectedCharacterId == charId.id,
                ownedItemIds = if (userState.developerMode) allItemIds else userState.ownedItemsFor(charId.id),
                equippedItems = userState.equippedByCharacter[charId.id].orEmpty(),
                onSelectAsRepresentative = {
                    scope.launch { prefsRepo.selectCharacter(charId.id) }
                },
                onBuyAndEquipItem = { item ->
                    scope.launch {
                        if (prefsRepo.buyAndEquipItem(
                                characterId = charId.id,
                                categoryId = item.category.id,
                                itemId = item.id,
                                price = item.price
                            )
                        ) {
                            soundManager.playCoin()
                        }
                    }
                },
                onBuyAndEquipItems = { items ->
                    scope.launch {
                        var boughtAny = false
                        for (item in items) {
                            if (prefsRepo.buyAndEquipItem(
                                    characterId = charId.id,
                                    categoryId = item.category.id,
                                    itemId = item.id,
                                    price = item.price
                                )
                            ) {
                                boughtAny = true
                            }
                        }
                        if (boughtAny) soundManager.playCoin()
                    }
                },
                onToggleEquipItem = { item ->
                    scope.launch {
                        prefsRepo.toggleEquipItem(
                            characterId = charId.id,
                            categoryId = item.category.id,
                            itemId = item.id
                        )
                    }
                },
                onBackClick = { navController.popBackStack() },
                onPlayButtonSound = { soundManager.playButton() }
            )
        }
    }
    }
}
