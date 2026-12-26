package com.jjstudy.app.ui.hanja

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jjstudy.app.data.hanja.HanjaRepository
import com.jjstudy.app.domain.hanja.HanjaQuizGenerator
import com.jjstudy.app.domain.math.CoinCalculator
import com.jjstudy.app.domain.model.HanjaGrade
import com.jjstudy.app.domain.model.MathTopic
import com.jjstudy.app.domain.model.QuizResult
import com.jjstudy.app.domain.model.QuizSettings
import com.jjstudy.app.domain.model.WrongAnswerMode
import com.jjstudy.app.ui.components.CommonTopBar
import com.jjstudy.app.ui.components.SumikkoBackground
import com.jjstudy.app.ui.math.CharacterMood
import com.jjstudy.app.ui.math.QuizSettingsSheet
import com.jjstudy.app.ui.math.formatElapsedTime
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

/**
 * 한문 4지선다 퀴즈 화면:
 * - 왼쪽 크게 한자 표시 + 오른쪽 실시간 획순 반복 애니메이션
 * - 하단 2x2 유사 뜻·음 4지선다 객관식 버튼
 */
@Composable
fun HanjaQuizScreen(
    coins: Int,
    settings: QuizSettings,
    onSettingsChange: (QuizSettings) -> Unit,
    onCoinsEarnedRealtime: (Long) -> Unit,
    onQuizCompleted: (QuizResult) -> Unit,
    onOpenHistory: () -> Unit,
    onBackClick: () -> Unit,
    developerMode: Boolean = false,
    onToggleDeveloperMode: (Boolean) -> Unit = {},
    onResetAllData: () -> Unit = {},
    onPlayButtonSound: () -> Unit = {},
    onPlayCorrectSound: () -> Unit = {},
    onPlayComboSound: () -> Unit = {},
    onPlayWrongSound: () -> Unit = {},
    onPlayCompleteSound: () -> Unit = {},
    characterSlot: @Composable (CharacterMood) -> Unit
) {
    val context = LocalContext.current
    val allEntries = remember(context) { HanjaRepository.loadAll(context) }

    var sessionSeed by remember { mutableIntStateOf(0) }
    var showGradeMenu by remember { mutableStateOf(false) }
    var showSettingsSheet by remember { mutableStateOf(false) }

    val questions = remember(allEntries, settings.hanjaGrade, settings.hanjaRangeMode, settings.totalQuestions, sessionSeed) {
        HanjaQuizGenerator.generate(
            allEntries = allEntries,
            grade = settings.hanjaGrade,
            rangeMode = settings.hanjaRangeMode,
            count = settings.totalQuestions
        )
    }

    var currentIndex by remember(settings.hanjaGrade, settings.hanjaRangeMode, settings.totalQuestions, sessionSeed) { mutableIntStateOf(0) }
    var correctCount by remember(settings.hanjaGrade, settings.hanjaRangeMode, settings.totalQuestions, sessionSeed) { mutableIntStateOf(0) }
    var currentCombo by remember(settings.hanjaGrade, settings.hanjaRangeMode, settings.totalQuestions, sessionSeed) { mutableIntStateOf(0) }
    var maxCombo by remember(settings.hanjaGrade, settings.hanjaRangeMode, settings.totalQuestions, sessionSeed) { mutableIntStateOf(0) }
    var answerMilliCoins by remember(settings.hanjaGrade, settings.hanjaRangeMode, settings.totalQuestions, sessionSeed) { mutableLongStateOf(0L) }
    var comboBonusMilliCoins by remember(settings.hanjaGrade, settings.hanjaRangeMode, settings.totalQuestions, sessionSeed) { mutableLongStateOf(0L) }
    var hadWrongAttemptOnCurrent by remember(settings.hanjaGrade, settings.hanjaRangeMode, settings.totalQuestions, sessionSeed) { mutableStateOf(false) }
    var wrongDisabledIndices by remember(currentIndex, sessionSeed) { mutableStateOf(emptySet<Int>()) }
    var isFinished by remember(settings.hanjaGrade, settings.hanjaRangeMode, settings.totalQuestions, sessionSeed) { mutableStateOf(false) }

    var totalElapsedMs by remember(settings.hanjaGrade, settings.hanjaRangeMode, settings.totalQuestions, sessionSeed) { mutableLongStateOf(0L) }
    var questionElapsedMs by remember(settings.hanjaGrade, settings.hanjaRangeMode, settings.totalQuestions, sessionSeed) { mutableLongStateOf(0L) }

    var feedbackBanner by remember { mutableStateOf<String?>(null) }
    var feedbackIsPositive by remember { mutableStateOf(true) }
    var characterMood by remember { mutableStateOf(CharacterMood.DANCING) }
    val shakeOffset = remember { Animatable(0f) }
    val comboScale = remember { Animatable(1f) }
    val scope = rememberCoroutineScope()

    val currentQuestion = questions.getOrNull(currentIndex)
    val rewardMilli = (CoinCalculator.BASE_QUESTION_COINS * 1000.0 * settings.hanjaGrade.coinMultiplier).roundToInt().toLong()

    val timeLimitSec = settings.questionTimeLimitSeconds
    val withinTimeLimit = timeLimitSec == 0 || questionElapsedMs <= timeLimitSec * 1000L
    val remainingSec = if (timeLimitSec > 0) {
        ((timeLimitSec * 1000L - questionElapsedMs + 999L) / 1000L).toInt().coerceAtLeast(0)
    } else 0

    LaunchedEffect(withinTimeLimit, currentIndex) {
        if (!withinTimeLimit && currentCombo > 0) {
            currentCombo = 0
        }
    }

    LaunchedEffect(settings.hanjaGrade, settings.hanjaRangeMode, settings.totalQuestions, sessionSeed, showSettingsSheet, isFinished) {
        while (!showSettingsSheet && !isFinished) {
            delay(100L)
            totalElapsedMs += 100L
            questionElapsedMs += 100L
        }
    }

    LaunchedEffect(currentCombo) {
        if (currentCombo >= 2) {
            comboScale.snapTo(0.8f)
            comboScale.animateTo(1.32f, animationSpec = tween(130))
            comboScale.animateTo(1.0f, animationSpec = tween(150))
        }
    }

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
            listOf(-18f, 18f, -14f, 14f, -8f, 8f, 0f).forEach { target ->
                shakeOffset.animateTo(target, animationSpec = tween(42))
            }
        }
    }

    fun advanceOrFinish(
        nextCorrectCount: Int,
        nextMaxCombo: Int,
        nextAnswerMilli: Long,
        nextComboBonusMilli: Long
    ) {
        if (currentIndex + 1 >= questions.size) {
            isFinished = true
            onPlayCompleteSound()
            val completionBonus = CoinCalculator.completionBonus(questions.size)
            val perfectBonus = CoinCalculator.perfectBonus(questions.size, nextCorrectCount)
            val endBonusMilli = (completionBonus + perfectBonus) * 1000L
            if (endBonusMilli > 0L) {
                onCoinsEarnedRealtime(endBonusMilli)
            }
            onQuizCompleted(
                QuizResult(
                    topic = MathTopic.HANJA_QUIZ,
                    totalQuestions = questions.size,
                    correctCount = nextCorrectCount,
                    elapsedTimeMs = totalElapsedMs,
                    maxCombo = nextMaxCombo,
                    answerCoins = (nextAnswerMilli / 1000L).toInt(),
                    comboBonusCoins = (nextComboBonusMilli / 1000L).toInt(),
                    completionBonusCoins = completionBonus,
                    perfectBonusCoins = perfectBonus,
                    settingsSummary = settings.summaryFor(MathTopic.HANJA_QUIZ)
                )
            )
        } else {
            currentIndex += 1
            hadWrongAttemptOnCurrent = false
            wrongDisabledIndices = emptySet()
            questionElapsedMs = 0L
        }
    }

    fun onChoiceSelected(choiceIndex: Int) {
        if (isFinished) return
        val q = currentQuestion ?: return
        val isCorrect = choiceIndex == q.correctChoiceIndex

        val eval = CoinCalculator.evaluateAnswer(
            isCorrect = isCorrect,
            hadWrongAttemptOnCurrent = hadWrongAttemptOnCurrent,
            withinTimeLimit = withinTimeLimit,
            currentCombo = currentCombo,
            questionRewardMilliCoins = rewardMilli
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
                feedbackBanner = "정답! (${q.target.meaningSound} · 시간초과 코인X)"
            } else {
                onPlayCorrectSound()
                characterMood = CharacterMood.HAPPY
                feedbackIsPositive = true
                feedbackBanner = "정답! ${q.target.meaningSound} (+${"%.2f".format(eval.answerMilliCoins / 1000.0)}코인)"
            }

            advanceOrFinish(nextCorrect, nextMaxCombo, nextAnswerMilli, nextComboBonusMilli)
        } else {
            onPlayWrongSound()
            currentCombo = 0
            hadWrongAttemptOnCurrent = true
            characterMood = CharacterMood.SURPRISED
            feedbackIsPositive = false

            when (settings.wrongAnswerMode) {
                WrongAnswerMode.SHAKE_AND_RETRY -> {
                    wrongDisabledIndices = wrongDisabledIndices + choiceIndex
                    feedbackBanner = "아쉬워요! 다른 보기를 골라볼까요?"
                    triggerShake()
                }

                WrongAnswerMode.SKIP_TO_NEXT -> {
                    feedbackBanner = "정답은 '${q.target.meaningSound}'이었어요!"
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
                                showGradeMenu = true
                            },
                            shape = RoundedCornerShape(14.dp),
                            color = SumikkoYellow,
                            border = BorderStroke(1.5.dp, SumikkoCoinGold)
                        ) {
                            Row(
                                modifier = Modifier.padding(start = 10.dp, end = 4.dp, top = 6.dp, bottom = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = settings.hanjaGrade.label,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = SumikkoBrown
                                )
                                Icon(
                                    imageVector = Icons.Rounded.ArrowDropDown,
                                    contentDescription = "급수 변경",
                                    tint = SumikkoBrown,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }

                        DropdownMenu(
                            expanded = showGradeMenu,
                            onDismissRequest = { showGradeMenu = false },
                            containerColor = Color.White
                        ) {
                            HanjaGrade.entries.forEach { grade ->
                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            text = "${grade.label} (${grade.cumulativeCount}자 · ×${"%.2f".format(grade.coinMultiplier).trimEnd('0').trimEnd('.')})",
                                            fontWeight = if (grade == settings.hanjaGrade) FontWeight.ExtraBold else FontWeight.Medium,
                                            color = SumikkoBrown
                                        )
                                    },
                                    onClick = {
                                        onPlayButtonSound()
                                        showGradeMenu = false
                                        if (grade != settings.hanjaGrade) {
                                            onSettingsChange(settings.copy(hanjaGrade = grade))
                                            sessionSeed++
                                        }
                                    }
                                )
                            }
                        }
                    }

                    Text(
                        text = "한문 퀴즈",
                        style = MaterialTheme.typography.titleMedium,
                        fontSize = 16.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )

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
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color.White.copy(alpha = 0.9f),
                    border = BorderStroke(1.dp, SumikkoBorder)
                ) {
                    Text(
                        text = "${(currentIndex + 1).coerceAtMost(questions.size)} / ${questions.size} 문항",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = SumikkoBrown,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }

                LinearProgressIndicator(
                    progress = {
                        if (questions.isEmpty()) 0f
                        else (currentIndex.toFloat() / questions.size.toFloat()).coerceIn(0f, 1f)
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
                        onOpenHistory()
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

            // Middle Stage: Character + Timers + Hanja & Stroke Order Card
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Top HUD row: Character (left) + Timer/Limit/Combo (right)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Box(modifier = Modifier.size(88.dp)) {
                        characterSlot(characterMood)
                    }

                    Column(
                        horizontalAlignment = Alignment.End,
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = Color.White.copy(alpha = 0.94f),
                            border = BorderStroke(1.5.dp, SumikkoBorder)
                        ) {
                            Text(
                                text = "⏱ ${formatElapsedTime(totalElapsedMs)}",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = SumikkoBrown,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }

                        if (timeLimitSec > 0) {
                            val urgent = remainingSec in 1..3
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = when {
                                    !withinTimeLimit -> SumikkoCreamWarm
                                    urgent -> SumikkoPink
                                    else -> SumikkoSky
                                },
                                border = BorderStroke(
                                    1.5.dp,
                                    when {
                                        !withinTimeLimit -> SumikkoBorder
                                        urgent -> SumikkoError
                                        else -> SumikkoSkyAccent
                                    }
                                )
                            ) {
                                Text(
                                    text = if (withinTimeLimit) "⏳ ${remainingSec}초 (🪙+${"%.2f".format(rewardMilli / 1000.0)})" else "⏰ 시간초과 (코인X)",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (urgent) SumikkoError else SumikkoBrown,
                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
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
                                color = SumikkoComboOrange
                            ) {
                                Text(
                                    text = "🔥 $currentCombo COMBO!",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                                )
                            }
                        }
                    }
                }

                // Feedback toast
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(28.dp),
                    contentAlignment = Alignment.Center
                ) {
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
                                fontSize = 12.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                            )
                        }
                    }
                }

                // Hanja Display Card: Left = Big Hanja Character | Right = Animated Stroke Order!
                if (currentQuestion != null) {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .offset { IntOffset(shakeOffset.value.roundToInt(), 0) },
                        shape = RoundedCornerShape(26.dp),
                        color = Color.White.copy(alpha = 0.96f),
                        border = BorderStroke(2.5.dp, SumikkoBorder),
                        shadowElevation = 4.dp
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            // LEFT: Big Hanja Character + Grade/Radical info
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = currentQuestion.target.character,
                                    fontSize = 86.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = SumikkoBrown,
                                    lineHeight = 94.sp
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = SumikkoYellow,
                                    border = BorderStroke(1.dp, SumikkoCoinGold)
                                ) {
                                    Text(
                                        text = "${currentQuestion.target.grade.label} · 부수 ${currentQuestion.target.radical}",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = SumikkoBrown,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }

                            // RIGHT: Repeating Stroke Order Animation!
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = "✍ 획순 보기",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = SumikkoBrownLight
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                HanjaStrokeCanvas(
                                    characterKey = "${currentIndex}_${currentQuestion.target.character}",
                                    strokes = currentQuestion.target.strokes,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .aspectRatio(1f)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Bottom 2x2 Multiple Choice Panel (4 choices)
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
                color = Color.White.copy(alpha = 0.96f),
                border = BorderStroke(1.5.dp, SumikkoBorder),
                shadowElevation = 6.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "알맞은 뜻과 음을 고르세요",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = SumikkoBrownLight,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )

                    val choices = currentQuestion?.choices.orEmpty()
                    val numBadges = listOf("①", "②", "③", "④")
                    for (rowIdx in 0..1) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            for (colIdx in 0..1) {
                                val idx = rowIdx * 2 + colIdx
                                val label = choices.getOrNull(idx).orEmpty()
                                val isDisabledWrong = idx in wrongDisabledIndices
                                Surface(
                                    onClick = { onChoiceSelected(idx) },
                                    enabled = !isFinished && !isDisabledWrong && label.isNotEmpty(),
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(64.dp),
                                    shape = RoundedCornerShape(18.dp),
                                    color = if (isDisabledWrong) Color(0xFFEEEAE4) else SumikkoCreamWarm,
                                    border = BorderStroke(
                                        1.8.dp,
                                        if (isDisabledWrong) SumikkoBorder else SumikkoMintDark
                                    ),
                                    shadowElevation = if (isDisabledWrong) 0.dp else 2.dp
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(horizontal = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.Center
                                    ) {
                                        Text(
                                            text = "${numBadges[idx]} $label",
                                            fontSize = 16.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = if (isDisabledWrong) SumikkoBrownLight.copy(alpha = 0.45f) else SumikkoBrown,
                                            textAlign = TextAlign.Center,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showSettingsSheet) {
        QuizSettingsSheet(
            topic = MathTopic.HANJA_QUIZ,
            initialSettings = settings,
            applyButtonText = "설정 적용하고 새로 시작하기",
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
