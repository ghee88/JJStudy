package com.jjstudy.app.ui.math

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowDropDown
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jjstudy.app.domain.math.CoinCalculator
import com.jjstudy.app.domain.math.MathProblemGenerator
import com.jjstudy.app.domain.model.MathTopic
import com.jjstudy.app.domain.model.QuizResult
import com.jjstudy.app.domain.model.QuizSettings
import com.jjstudy.app.domain.model.WrongAnswerMode
import com.jjstudy.app.ui.components.CommonTopBar
import com.jjstudy.app.ui.components.NumericKeypad
import com.jjstudy.app.ui.components.SumikkoBackground
import com.jjstudy.app.ui.theme.SumikkoBorder
import com.jjstudy.app.ui.theme.SumikkoBrown
import com.jjstudy.app.ui.theme.SumikkoBrownLight
import com.jjstudy.app.ui.theme.SumikkoCoinGold
import com.jjstudy.app.ui.theme.SumikkoComboOrange
import com.jjstudy.app.ui.theme.SumikkoCreamWarm
import com.jjstudy.app.ui.theme.SumikkoError
import com.jjstudy.app.ui.theme.SumikkoMint
import com.jjstudy.app.ui.theme.SumikkoMintDark
import com.jjstudy.app.ui.theme.SumikkoPink
import com.jjstudy.app.ui.theme.SumikkoPinkAccent
import com.jjstudy.app.ui.theme.SumikkoSky
import com.jjstudy.app.ui.theme.SumikkoSkyAccent
import com.jjstudy.app.ui.theme.SumikkoSuccess
import com.jjstudy.app.ui.theme.SumikkoYellow
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

enum class CharacterMood {
    DANCING, HAPPY, COMBO, SURPRISED
}

@Composable
fun MathQuizScreen(
    coins: Int,
    initialTopic: MathTopic,
    settings: QuizSettings,
    onSettingsChange: (QuizSettings) -> Unit,
    onCoinsEarnedRealtime: (Long) -> Unit,
    onQuizCompleted: (QuizResult) -> Unit,
    onOpenHistory: (MathTopic) -> Unit,
    onBackClick: () -> Unit,
    developerMode: Boolean = false,
    onToggleDeveloperMode: (Boolean) -> Unit = {},
    onResetAllData: () -> Unit = {},
    onPlayButtonSound: () -> Unit = {},
    onPlayCorrectSound: () -> Unit = {},
    onPlayComboSound: () -> Unit = {},
    onPlayWrongSound: () -> Unit = {},
    onPlayCompleteSound: () -> Unit = {},
    characterSlot: @Composable (CharacterMood) -> Unit = { mood -> DefaultCharacterMiniSlot(mood) }
) {
    var currentTopic by remember { mutableStateOf(initialTopic) }
    var sessionSeed by remember { mutableIntStateOf(0) }
    var showTopicMenu by remember { mutableStateOf(false) }
    var showSettingsSheet by remember { mutableStateOf(false) }

    val problems = remember(currentTopic, settings, sessionSeed) {
        MathProblemGenerator.generate(currentTopic, settings)
    }

    var currentIndex by remember(currentTopic, settings, sessionSeed) { mutableIntStateOf(0) }
    var inputText by remember(currentTopic, settings, sessionSeed) { mutableStateOf("") }
    var correctCount by remember(currentTopic, settings, sessionSeed) { mutableIntStateOf(0) }
    var currentCombo by remember(currentTopic, settings, sessionSeed) { mutableIntStateOf(0) }
    var maxCombo by remember(currentTopic, settings, sessionSeed) { mutableIntStateOf(0) }
    var answerMilliCoins by remember(currentTopic, settings, sessionSeed) { mutableLongStateOf(0L) }
    var comboBonusMilliCoins by remember(currentTopic, settings, sessionSeed) { mutableLongStateOf(0L) }
    var hadWrongAttemptOnCurrent by remember(currentTopic, settings, sessionSeed) { mutableStateOf(false) }
    var isFinished by remember(currentTopic, settings, sessionSeed) { mutableStateOf(false) }

    // Timers (paused while settings sheet is open or finished)
    var totalElapsedMs by remember(currentTopic, settings, sessionSeed) { mutableLongStateOf(0L) }
    var questionElapsedMs by remember(currentTopic, settings, sessionSeed) { mutableLongStateOf(0L) }

    // Visual feedback states
    var feedbackBanner by remember { mutableStateOf<String?>(null) }
    var feedbackIsPositive by remember { mutableStateOf(true) }
    var characterMood by remember { mutableStateOf(CharacterMood.DANCING) }
    val shakeOffset = remember { Animatable(0f) }
    val comboScale = remember { Animatable(1f) }
    val multiplierScale = remember { Animatable(1f) }
    val scope = rememberCoroutineScope()

    val currentProblem = problems.getOrNull(currentIndex)
    val currentDifficulty = remember(currentTopic, currentProblem) {
        currentProblem?.let { CoinCalculator.difficultyFor(currentTopic, it) }
    }

    // Dynamic bounce when problem/multiplier changes
    LaunchedEffect(currentIndex, currentTopic, sessionSeed) {
        multiplierScale.snapTo(0.86f)
        multiplierScale.animateTo(1.08f, animationSpec = tween(140))
        multiplierScale.animateTo(1.0f, animationSpec = tween(120))
    }

    // Dynamic pulse when combo increases
    LaunchedEffect(currentCombo) {
        if (currentCombo >= 2) {
            comboScale.snapTo(0.8f)
            comboScale.animateTo(1.32f, animationSpec = tween(130))
            comboScale.animateTo(1.0f, animationSpec = tween(150))
        }
    }

    val timeLimitSec = settings.questionTimeLimitSeconds
    val withinTimeLimit = timeLimitSec == 0 || questionElapsedMs <= timeLimitSec * 1000L
    val remainingSec = if (timeLimitSec > 0) {
        ((timeLimitSec * 1000L - questionElapsedMs + 999L) / 1000L).toInt().coerceAtLeast(0)
    } else 0

    // Reset combo immediately when per-question time limit expires
    LaunchedEffect(withinTimeLimit, currentIndex) {
        if (!withinTimeLimit && currentCombo > 0) {
            currentCombo = 0
        }
    }

    // 100ms precision timer loop
    LaunchedEffect(currentTopic, settings, sessionSeed, showSettingsSheet, isFinished) {
        while (!showSettingsSheet && !isFinished) {
            delay(100L)
            totalElapsedMs += 100L
            questionElapsedMs += 100L
        }
    }

    // Auto-clear transient feedback banner
    LaunchedEffect(feedbackBanner) {
        if (feedbackBanner != null) {
            delay(1300L)
            feedbackBanner = null
            characterMood = CharacterMood.DANCING
        }
    }

    fun triggerShake() {
        scope.launch {
            shakeOffset.snapTo(0f)
            val offsets = listOf(-18f, 18f, -14f, 14f, -8f, 8f, 0f)
            for (target in offsets) {
                shakeOffset.animateTo(target, animationSpec = tween(durationMillis = 42))
            }
        }
    }

    fun advanceOrFinish(
        nextCorrectCount: Int,
        nextMaxCombo: Int,
        nextAnswerMilli: Long,
        nextComboBonusMilli: Long
    ) {
        if (currentIndex + 1 >= problems.size) {
            isFinished = true
            onPlayCompleteSound()
            val completionBonus = CoinCalculator.completionBonus(problems.size)
            val perfectBonus = CoinCalculator.perfectBonus(problems.size, nextCorrectCount)
            val endBonusTotalMilli = (completionBonus + perfectBonus) * 1000L
            if (endBonusTotalMilli > 0L) {
                onCoinsEarnedRealtime(endBonusTotalMilli)
            }
            onQuizCompleted(
                QuizResult(
                    topic = currentTopic,
                    totalQuestions = problems.size,
                    correctCount = nextCorrectCount,
                    elapsedTimeMs = totalElapsedMs,
                    maxCombo = nextMaxCombo,
                    answerCoins = (nextAnswerMilli / 1000L).toInt(),
                    comboBonusCoins = (nextComboBonusMilli / 1000L).toInt(),
                    completionBonusCoins = completionBonus,
                    perfectBonusCoins = perfectBonus,
                    settingsSummary = settings.summaryFor(currentTopic)
                )
            )
        } else {
            currentIndex += 1
            inputText = ""
            hadWrongAttemptOnCurrent = false
            questionElapsedMs = 0L
        }
    }

    fun handleSubmit() {
        if (isFinished || inputText.isEmpty()) return
        val problem = problems.getOrNull(currentIndex) ?: return
        val userAnswer = inputText.toIntOrNull() ?: return
        val isCorrect = userAnswer == problem.answer
        val diff = CoinCalculator.difficultyFor(currentTopic, problem)

        val eval = CoinCalculator.evaluateAnswer(
            isCorrect = isCorrect,
            hadWrongAttemptOnCurrent = hadWrongAttemptOnCurrent,
            withinTimeLimit = withinTimeLimit,
            currentCombo = currentCombo,
            questionRewardMilliCoins = diff.rewardMilliCoins
        )

        if (eval.isCorrect) {
            val nextCorrect = if (eval.countsAsFirstTryCorrect) correctCount + 1 else correctCount
            val nextCombo = eval.newCombo
            val nextMaxCombo = maxOf(maxCombo, nextCombo)
            val nextAnswerMilli = answerMilliCoins + eval.answerMilliCoins
            val nextComboBonusMilli = comboBonusMilliCoins + eval.comboBonusMilliCoins
            val earnedNowMilli = eval.answerMilliCoins + eval.comboBonusMilliCoins

            correctCount = nextCorrect
            currentCombo = nextCombo
            maxCombo = nextMaxCombo
            answerMilliCoins = nextAnswerMilli
            comboBonusMilliCoins = nextComboBonusMilli

            if (earnedNowMilli > 0L) {
                onCoinsEarnedRealtime(earnedNowMilli)
            }

            if (eval.hitComboMilestone) {
                onPlayComboSound()
                characterMood = CharacterMood.COMBO
                feedbackIsPositive = true
                feedbackBanner = "✨ ${nextCombo} COMBO! +${"%.2f".format(eval.answerMilliCoins / 1000.0)} + 보너스 ${eval.comboBonusCoins}코인!"
            } else if (eval.timedOutNoCoin) {
                onPlayCorrectSound()
                characterMood = CharacterMood.HAPPY
                feedbackIsPositive = true
                feedbackBanner = "정답! (시간 초과로 코인·콤보 없음)"
            } else {
                onPlayCorrectSound()
                characterMood = CharacterMood.HAPPY
                feedbackIsPositive = true
                val multTag = if (diff.totalMultiplier > 1.001) " (×${"%.2f".format(diff.totalMultiplier)})" else ""
                feedbackBanner = if (earnedNowMilli > 0L) "정답! +${"%.2f".format(eval.answerMilliCoins / 1000.0)}코인$multTag 🪙" else "정답!"
            }

            advanceOrFinish(nextCorrect, nextMaxCombo, nextAnswerMilli, nextComboBonusMilli)
        } else {
            // Wrong answer
            onPlayWrongSound()
            currentCombo = 0
            hadWrongAttemptOnCurrent = true
            characterMood = CharacterMood.SURPRISED
            feedbackIsPositive = false

            when (settings.wrongAnswerMode) {
                WrongAnswerMode.SHAKE_AND_RETRY -> {
                    feedbackBanner = "아쉬워요! 다시 한 번 입력해 볼까요?"
                    inputText = ""
                    triggerShake()
                }

                WrongAnswerMode.SKIP_TO_NEXT -> {
                    feedbackBanner = "정답은 ${problem.answer}이었어요!"
                    triggerShake()
                    advanceOrFinish(correctCount, maxCombo, answerMilliCoins, comboBonusMilliCoins)
                }
            }
        }
    }

    SumikkoBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding()
        ) {
            // Top bar: Back (fixed) | [종목▼] | Title | [⚙] | [Coins]
            CommonTopBar(
                coins = coins,
                onBackClick = {
                    onPlayButtonSound()
                    onBackClick()
                },
                centerContent = {
                    Box {
                        Surface(
                            onClick = {
                                onPlayButtonSound()
                                showTopicMenu = true
                            },
                            shape = RoundedCornerShape(14.dp),
                            color = SumikkoMint,
                            border = BorderStroke(1.5.dp, SumikkoMintDark)
                        ) {
                            Row(
                                modifier = Modifier.padding(start = 10.dp, end = 4.dp, top = 6.dp, bottom = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "종목",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = SumikkoBrown
                                )
                                Icon(
                                    imageVector = Icons.Rounded.ArrowDropDown,
                                    contentDescription = "종목 변경",
                                    tint = SumikkoBrown,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }

                        DropdownMenu(
                            expanded = showTopicMenu,
                            onDismissRequest = { showTopicMenu = false },
                            containerColor = Color.White
                        ) {
                            MathTopic.mathTopics.forEach { topicOption ->
                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            text = "${topicOption.emoji} ${topicOption.title}",
                                            fontWeight = if (topicOption == currentTopic) FontWeight.ExtraBold else FontWeight.Medium,
                                            color = SumikkoBrown
                                        )
                                    },
                                    onClick = {
                                        onPlayButtonSound()
                                        showTopicMenu = false
                                        if (topicOption != currentTopic) {
                                            currentTopic = topicOption
                                            sessionSeed++
                                        }
                                    }
                                )
                            }
                        }
                    }

                    Text(
                        text = currentTopic.shortTitle,
                        style = MaterialTheme.typography.titleMedium,
                        fontSize = 16.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )

                    // Settings button (right of title)
                    Surface(
                        onClick = {
                            onPlayButtonSound()
                            showSettingsSheet = true
                        },
                        shape = CircleShape,
                        color = SumikkoSky,
                        border = BorderStroke(1.5.dp, SumikkoSkyAccent),
                        modifier = Modifier.size(38.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.Settings,
                                contentDescription = "설정",
                                tint = SumikkoBrown,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            )

            // Progress & History shortcut row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color.White.copy(alpha = 0.9f),
                    border = BorderStroke(1.dp, SumikkoBorder)
                ) {
                    Text(
                        text = "${(currentIndex + 1).coerceAtMost(problems.size)} / ${problems.size} 문항",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = SumikkoBrown,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }

                LinearProgressIndicator(
                    progress = {
                        if (problems.isEmpty()) 0f
                        else (currentIndex.toFloat() / problems.size.toFloat()).coerceIn(0f, 1f)
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(10.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    color = SumikkoMintDark,
                    trackColor = Color.White
                )

                Surface(
                    onClick = {
                        onPlayButtonSound()
                        onOpenHistory(currentTopic)
                    },
                    shape = RoundedCornerShape(12.dp),
                    color = SumikkoYellow,
                    border = BorderStroke(1.dp, SumikkoCoinGold)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.History,
                            contentDescription = "기록 보기",
                            tint = SumikkoBrown,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(3.dp))
                        Text(
                            text = "기록",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = SumikkoBrown
                        )
                    }
                }
            }

            // Main Problem Area (Middle)
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp)
            ) {
                // Top-left of problem area: Dancing character
                Box(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .size(104.dp)
                ) {
                    characterSlot(characterMood)
                }

                // Top-right of problem area: Elapsed timer + Per-question time limit + Combo badge
                Column(
                    modifier = Modifier.align(Alignment.TopEnd),
                    horizontalAlignment = Alignment.End,
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = Color.White.copy(alpha = 0.94f),
                        border = BorderStroke(1.5.dp, SumikkoBorder)
                    ) {
                        Text(
                            text = "⏱ ${formatElapsedTime(totalElapsedMs)}",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = SumikkoBrown,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }

                    if (timeLimitSec > 0) {
                        val urgent = remainingSec in 1..3
                        val pillColor = when {
                            !withinTimeLimit -> SumikkoCreamWarm
                            urgent -> SumikkoPink
                            else -> SumikkoSky
                        }
                        val pillBorder = when {
                            !withinTimeLimit -> SumikkoBorder
                            urgent -> SumikkoError
                            else -> SumikkoSkyAccent
                        }
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = pillColor,
                            border = BorderStroke(1.5.dp, pillBorder)
                        ) {
                            Text(
                                text = if (withinTimeLimit) "⏳ ${remainingSec}초 (코인!)" else "⏰ 시간초과 (코인X)",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (urgent) SumikkoError else SumikkoBrown,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }

                    AnimatedVisibility(
                        visible = currentCombo >= 2,
                        enter = scaleIn() + fadeIn(),
                        exit = scaleOut() + fadeOut()
                    ) {
                        Surface(
                            modifier = Modifier.scale(comboScale.value),
                            shape = RoundedCornerShape(14.dp),
                            color = SumikkoComboOrange,
                            shadowElevation = 3.dp
                        ) {
                            Text(
                                text = "🔥 $currentCombo COMBO!",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                }

                // Center Problem Card with Dynamic Coin Multiplier Strip & Shake Animation
                Column(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .fillMaxWidth()
                        .padding(top = 56.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Live Difficulty Multiplier Strip
                    if (currentDifficulty != null) {
                        Row(
                            modifier = Modifier.scale(multiplierScale.value),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (withinTimeLimit) SumikkoYellow else SumikkoCreamWarm,
                                border = BorderStroke(
                                    1.2.dp,
                                    if (withinTimeLimit) SumikkoCoinGold else SumikkoBorder
                                )
                            ) {
                                Text(
                                    text = if (withinTimeLimit) {
                                        "🪙 +${"%.2f".format(currentDifficulty.rewardDisplayCoins)} (×${"%.2f".format(currentDifficulty.totalMultiplier)})"
                                    } else {
                                        "🪙 +0 (시간초과)"
                                    },
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = SumikkoBrown,
                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                                )
                            }
                            currentDifficulty.badges().take(3).forEach { badge ->
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = SumikkoPink.copy(alpha = 0.85f),
                                    border = BorderStroke(1.dp, SumikkoPinkAccent)
                                ) {
                                    Text(
                                        text = badge,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = SumikkoBrown,
                                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                                    )
                                }
                            }
                        }
                    }

                    // Feedback / Combo bonus toast
                    Box(modifier = Modifier.height(30.dp), contentAlignment = Alignment.Center) {
                        androidx.compose.animation.AnimatedVisibility(
                            visible = feedbackBanner != null,
                            enter = fadeIn() + scaleIn(),
                            exit = fadeOut()
                        ) {
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = if (feedbackIsPositive) SumikkoSuccess else SumikkoError
                            ) {
                                Text(
                                    text = feedbackBanner.orEmpty(),
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 5.dp)
                                )
                            }
                        }
                    }

                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .offset { IntOffset(shakeOffset.value.roundToInt(), 0) },
                        shape = RoundedCornerShape(28.dp),
                        color = Color.White.copy(alpha = 0.96f),
                        border = BorderStroke(2.5.dp, SumikkoBorder),
                        shadowElevation = 4.dp
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 26.dp, horizontal = 16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            if (currentProblem != null) {
                                val exprLen = currentProblem.expression.length
                                val fontSize = when {
                                    exprLen >= 11 -> 26.sp
                                    exprLen >= 9 -> 32.sp
                                    else -> 40.sp
                                }
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.Center
                                ) {
                                    Text(
                                        text = currentProblem.expression,
                                        style = MaterialTheme.typography.displayLarge,
                                        fontSize = fontSize,
                                        color = SumikkoBrown
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(16.dp))
                                            .background(SumikkoCreamWarm)
                                            .padding(horizontal = 14.dp, vertical = 8.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = inputText.ifEmpty { "?" },
                                            style = MaterialTheme.typography.displayLarge,
                                            fontSize = fontSize,
                                            color = if (inputText.isEmpty()) SumikkoBrownLight.copy(alpha = 0.45f) else SumikkoMintDark,
                                            textAlign = TextAlign.Center
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Bottom 5x2 Numeric Keypad
            NumericKeypad(
                canSubmit = inputText.isNotEmpty() && !isFinished,
                canBackspace = inputText.isNotEmpty() && !isFinished,
                onDigitClick = { digit ->
                    if (!isFinished && inputText.length < 5) {
                        onPlayButtonSound()
                        inputText = if (inputText == "0") digit.toString() else inputText + digit.toString()
                    }
                },
                onBackspaceClick = {
                    if (!isFinished && inputText.isNotEmpty()) {
                        onPlayButtonSound()
                        inputText = inputText.dropLast(1)
                    }
                },
                onSubmitClick = { handleSubmit() }
            )
        }
    }

    if (showSettingsSheet) {
        QuizSettingsSheet(
            topic = currentTopic,
            initialSettings = settings,
            onDismiss = { showSettingsSheet = false },
            onApply = { updated ->
                onPlayButtonSound()
                onSettingsChange(updated)
                showSettingsSheet = false
                sessionSeed++
            },
            developerMode = developerMode,
            onToggleDeveloperMode = onToggleDeveloperMode,
            onResetAllData = onResetAllData
        )
    }
}

@Composable
private fun DefaultCharacterMiniSlot(mood: CharacterMood) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        shape = RoundedCornerShape(20.dp),
        color = SumikkoPink.copy(alpha = 0.75f),
        border = BorderStroke(1.5.dp, SumikkoPinkAccent)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            val emoji = when (mood) {
                CharacterMood.DANCING -> "🐻♪"
                CharacterMood.HAPPY -> "🐻✨"
                CharacterMood.COMBO -> "🐻🔥"
                CharacterMood.SURPRISED -> "🐻💦"
            }
            Text(text = emoji, fontSize = 28.sp)
            Text(
                text = "응원 중!",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = SumikkoBrown
            )
        }
    }
}

fun formatElapsedTime(elapsedMs: Long): String {
    val totalSeconds = (elapsedMs / 1000L).coerceAtLeast(0L)
    val minutes = totalSeconds / 60
    val seconds = totalSeconds % 60
    return "%02d:%02d".format(minutes, seconds)
}
