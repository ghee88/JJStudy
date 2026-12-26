package com.jjstudy.app.ui.hanja

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jjstudy.app.data.hanja.HanjaRepository
import com.jjstudy.app.domain.hanja.HanjaMockExamGenerator
import com.jjstudy.app.domain.math.CoinCalculator
import com.jjstudy.app.domain.model.MathTopic
import com.jjstudy.app.domain.model.QuizResult
import com.jjstudy.app.domain.model.QuizSettings
import com.jjstudy.app.ui.components.CommonTopBar
import com.jjstudy.app.ui.components.SumikkoBackground
import com.jjstudy.app.ui.math.CharacterMood
import com.jjstudy.app.ui.theme.LocalAppPalette
import com.jjstudy.app.ui.theme.SumikkoCoinGold
import com.jjstudy.app.ui.theme.SumikkoComboOrange
import com.jjstudy.app.ui.theme.SumikkoError
import com.jjstudy.app.ui.theme.SumikkoMint
import com.jjstudy.app.ui.theme.SumikkoMintDark
import com.jjstudy.app.ui.theme.SumikkoPink
import com.jjstudy.app.ui.theme.SumikkoPinkAccent
import com.jjstudy.app.ui.theme.SumikkoSuccess
import com.jjstudy.app.ui.theme.SumikkoYellow
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

/**
 * 대한검정회 한자급수자격검정시험(8급~3급) 실전 모의고사 진행 화면.
 * - 8·7급: 25문항 / 6급~3급: 50문항 (객관식 4지선다, 40분 제한 타이머, 합격 기준 70점)
 * - 훈음, 한자 찾기, 한자어 독음, 총 획수, 같은 부수, 반의자, 유의자 등 공식 유형을 순서대로 출제.
 */
@Composable
fun HanjaMockExamScreen(
    coins: Int,
    settings: QuizSettings,
    onCoinsEarnedRealtime: (Long) -> Unit,
    onQuizCompleted: (QuizResult) -> Unit,
    onBackClick: () -> Unit,
    onPlayButtonSound: () -> Unit = {},
    onPlayCorrectSound: () -> Unit = {},
    onPlayComboSound: () -> Unit = {},
    onPlayWrongSound: () -> Unit = {},
    onPlayCompleteSound: () -> Unit = {},
    characterSlot: @Composable (CharacterMood) -> Unit
) {
    val context = LocalContext.current
    val palette = LocalAppPalette.current
    val grade = settings.hanjaGrade
    val allEntries = remember(context) { HanjaRepository.loadAll(context) }

    val questions = remember(allEntries, grade) {
        HanjaMockExamGenerator.generate(allEntries = allEntries, grade = grade)
    }

    var currentIndex by remember { mutableIntStateOf(0) }
    var correctCount by remember { mutableIntStateOf(0) }
    var currentCombo by remember { mutableIntStateOf(0) }
    var maxCombo by remember { mutableIntStateOf(0) }
    var answerMilliCoins by remember { mutableLongStateOf(0L) }
    var comboBonusMilliCoins by remember { mutableLongStateOf(0L) }
    var isFinished by remember { mutableStateOf(false) }
    var isTransitioning by remember { mutableStateOf(false) }

    // 40분 공식 시험 타이머
    val totalExamLimitMs = grade.mockTimeLimitMinutes * 60_000L
    var elapsedMs by remember { mutableLongStateOf(0L) }

    // 채점 피드백
    var selectedChoiceIdx by remember { mutableStateOf<Int?>(null) }
    var feedbackText by remember { mutableStateOf<String?>(null) }
    var feedbackPositive by remember { mutableStateOf(true) }
    var characterMood by remember { mutableStateOf(CharacterMood.DANCING) }
    val scope = rememberCoroutineScope()

    val currentQuestion = questions.getOrNull(currentIndex)
    val rewardMilli = (CoinCalculator.BASE_QUESTION_COINS * 1000.0 * grade.coinMultiplier).roundToInt().toLong()

    fun finishExam() {
        if (isFinished) return
        isFinished = true
        onPlayCompleteSound()
        val isPerfect = correctCount == questions.size && questions.isNotEmpty()
        val completionBonus = CoinCalculator.COMPLETION_BONUS_COINS
        val perfectBonus = if (isPerfect) CoinCalculator.PERFECT_BONUS_COINS else 0
        val bonusMilli = (completionBonus + perfectBonus) * 1000L
        if (bonusMilli > 0L) onCoinsEarnedRealtime(bonusMilli)

        onQuizCompleted(
            QuizResult(
                topic = MathTopic.HANJA_MOCK_EXAM,
                totalQuestions = questions.size,
                correctCount = correctCount,
                elapsedTimeMs = elapsedMs,
                maxCombo = maxCombo,
                answerCoins = (answerMilliCoins / 1000L).toInt(),
                comboBonusCoins = (comboBonusMilliCoins / 1000L).toInt(),
                completionBonusCoins = completionBonus,
                perfectBonusCoins = perfectBonus,
                settingsSummary = settings.summaryFor(MathTopic.HANJA_MOCK_EXAM)
            )
        )
    }

    LaunchedEffect(isFinished) {
        while (!isFinished) {
            delay(100L)
            elapsedMs += 100L
            if (elapsedMs >= totalExamLimitMs) {
                finishExam()
                break
            }
        }
    }

    val remainingSec = ((totalExamLimitMs - elapsedMs).coerceAtLeast(0L) / 1000L).toInt()
    val remMin = remainingSec / 60
    val remSec = remainingSec % 60
    val timerLabel = "%02d:%02d".format(remMin, remSec)

    fun handleAnswer(choiceIndex: Int) {
        val q = currentQuestion ?: return
        if (isFinished || isTransitioning) return
        isTransitioning = true
        selectedChoiceIdx = choiceIndex

        val isCorrect = choiceIndex == q.correctChoiceIndex
        if (isCorrect) {
            correctCount++
            currentCombo++
            if (currentCombo > maxCombo) maxCombo = currentCombo
            val milestone = if (currentCombo > 0 && currentCombo % 5 == 0) currentCombo / 5 else 0
            answerMilliCoins += rewardMilli
            val deltaMilli = rewardMilli + milestone * 1000L
            if (milestone > 0) {
                comboBonusMilliCoins += milestone * 1000L
                characterMood = CharacterMood.COMBO
                feedbackText = "⭕ 정답! 🔥 ${currentCombo}콤보 (+${milestone}코인) · ${q.explanation}"
                onPlayComboSound()
            } else {
                characterMood = CharacterMood.HAPPY
                feedbackText = "⭕ 정답! ${q.explanation}"
                onPlayCorrectSound()
            }
            feedbackPositive = true
            onCoinsEarnedRealtime(deltaMilli)
        } else {
            currentCombo = 0
            characterMood = CharacterMood.SURPRISED
            feedbackPositive = false
            feedbackText = "❌ 오답 · 정답: ${q.choices[q.correctChoiceIndex]} (${q.explanation})"
            onPlayWrongSound()
        }

        scope.launch {
            delay(if (isCorrect) 650L else 1150L)
            selectedChoiceIdx = null
            feedbackText = null
            characterMood = CharacterMood.DANCING
            if (currentIndex + 1 >= questions.size) {
                finishExam()
            } else {
                currentIndex++
                isTransitioning = false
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
                    Text(
                        text = "📝 ${grade.label} 모의고사",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = palette.textPrimary,
                        modifier = Modifier.weight(1f)
                    )
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (remainingSec <= 300) SumikkoPink else SumikkoYellow,
                        border = BorderStroke(1.5.dp, if (remainingSec <= 300) SumikkoError else SumikkoCoinGold)
                    ) {
                        Text(
                            text = "⏱ $timerLabel",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = palette.textPrimary,
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                        )
                    }
                }
            )

            // Progress Bar
            val progress = if (questions.isNotEmpty()) (currentIndex + 1).toFloat() / questions.size else 0f
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp),
                color = palette.primaryButton,
                trackColor = palette.cardSoftBg
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Top HUD: Character + Question Counter + Section Type Badge + Combo
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(modifier = Modifier.size(68.dp)) {
                        characterSlot(characterMood)
                    }

                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = palette.primaryContainer,
                                border = BorderStroke(1.2.dp, palette.primaryAccent)
                            ) {
                                Text(
                                    text = "${currentIndex + 1} / ${questions.size}번",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = palette.textPrimary,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                            if (currentQuestion != null) {
                                val partPrefix = if (questions.size >= 100) {
                                    if (currentIndex < 50) "[1부] " else "[2부] "
                                } else ""
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = palette.secondaryContainer,
                                    border = BorderStroke(1.2.dp, palette.secondaryAccent)
                                ) {
                                    Text(
                                        text = "$partPrefix${currentQuestion.type.badge}",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = palette.textPrimary,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "정답 ${correctCount}개 · 합격 기준 ${grade.mockPassCount}개",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = palette.textSecondary
                            )
                            if (currentCombo >= 2) {
                                Text(
                                    text = "🔥 ${currentCombo}콤보",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = SumikkoComboOrange
                                )
                            }
                        }
                    }
                }

                // Exam Question Card
                if (currentQuestion != null) {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        shape = RoundedCornerShape(26.dp),
                        color = palette.cardBg,
                        border = BorderStroke(2.2.dp, palette.border),
                        shadowElevation = 3.dp
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(horizontal = 20.dp, vertical = 16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.SpaceEvenly
                        ) {
                            Text(
                                text = currentQuestion.effectiveInstruction,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = palette.textPrimary,
                                textAlign = TextAlign.Center
                            )

                            if (currentQuestion.hasSentence) {
                                // 문장형 밑줄 문제 (39~50번): 실제 밑줄 + 강조 표시!
                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(20.dp),
                                    color = palette.cardSoftBg,
                                    border = BorderStroke(1.5.dp, palette.border)
                                ) {
                                    val annotated = buildAnnotatedString {
                                        append(currentQuestion.sentenceBefore.orEmpty())
                                        withStyle(
                                            SpanStyle(
                                                fontWeight = FontWeight.ExtraBold,
                                                fontSize = 23.sp,
                                                color = palette.primaryButton,
                                                textDecoration = TextDecoration.Underline
                                            )
                                        ) {
                                            append(currentQuestion.sentenceHighlight.orEmpty())
                                        }
                                        append(currentQuestion.sentenceAfter.orEmpty())
                                    }
                                    Text(
                                        text = annotated,
                                        fontSize = 19.sp,
                                        lineHeight = 30.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = palette.textPrimary,
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.padding(horizontal = 18.dp, vertical = 22.dp)
                                    )
                                }
                            } else {
                                val mainFontSize = when {
                                    currentQuestion.promptMain.length == 1 -> 84.sp
                                    currentQuestion.promptMain.length == 2 -> 60.sp
                                    else -> 30.sp
                                }
                                Surface(
                                    shape = RoundedCornerShape(22.dp),
                                    color = palette.cardSoftBg,
                                    border = BorderStroke(1.5.dp, palette.border)
                                ) {
                                    Column(
                                        modifier = Modifier.padding(horizontal = 28.dp, vertical = 16.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Text(
                                            text = currentQuestion.promptMain,
                                            fontSize = mainFontSize,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = palette.textPrimary,
                                            textAlign = TextAlign.Center
                                        )
                                        if (currentQuestion.promptSub != null) {
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Text(
                                                text = currentQuestion.promptSub,
                                                fontSize = 14.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = palette.textSecondary,
                                                textAlign = TextAlign.Center
                                            )
                                        }
                                    }
                                }
                            }

                            // Feedback Banner
                            AnimatedVisibility(
                                visible = feedbackText != null,
                                enter = fadeIn(),
                                exit = fadeOut()
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = if (feedbackPositive) SumikkoMint else SumikkoPink,
                                    border = BorderStroke(
                                        1.5.dp,
                                        if (feedbackPositive) SumikkoSuccess else SumikkoError
                                    )
                                ) {
                                    Text(
                                        text = feedbackText.orEmpty(),
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = palette.textPrimary,
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                                    )
                                }
                            }
                        }
                    }

                    // 2x2 Official 4-Choice Buttons (① ② ③ ④)
                    val circledNumbers = listOf("①", "②", "③", "④")
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        for (row in 0..1) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                for (col in 0..1) {
                                    val idx = row * 2 + col
                                    val choiceLabel = currentQuestion.choices.getOrNull(idx).orEmpty()
                                    val isChosen = selectedChoiceIdx == idx
                                    val isRight = idx == currentQuestion.correctChoiceIndex
                                    val showResult = selectedChoiceIdx != null

                                    val bgColor = when {
                                        showResult && isRight -> SumikkoMint
                                        showResult && isChosen && !isRight -> SumikkoPink
                                        else -> palette.cardBg
                                    }
                                    val borderColor = when {
                                        showResult && isRight -> SumikkoMintDark
                                        showResult && isChosen && !isRight -> SumikkoPinkAccent
                                        else -> palette.border
                                    }

                                    Surface(
                                        onClick = { handleAnswer(idx) },
                                        enabled = !isTransitioning,
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(74.dp),
                                        shape = RoundedCornerShape(20.dp),
                                        color = bgColor,
                                        border = BorderStroke(if (showResult && (isRight || isChosen)) 2.5.dp else 1.8.dp, borderColor),
                                        shadowElevation = 2.dp
                                    ) {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxSize()
                                                .padding(horizontal = 12.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.Center
                                        ) {
                                            Text(
                                                text = circledNumbers[idx],
                                                fontSize = 16.sp,
                                                fontWeight = FontWeight.ExtraBold,
                                                color = palette.textSecondary
                                            )
                                            Spacer(modifier = Modifier.width(8.dp))
                                            val choiceFontSize = when {
                                                currentQuestion.isHanjaChoice && choiceLabel.length == 1 -> 30.sp
                                                currentQuestion.isHanjaChoice -> 24.sp
                                                choiceLabel.length >= 10 -> 12.sp
                                                choiceLabel.length >= 6 -> 14.sp
                                                else -> 17.sp
                                            }
                                            Text(
                                                text = choiceLabel,
                                                fontSize = choiceFontSize,
                                                lineHeight = if (choiceFontSize <= 14.sp) 17.sp else 24.sp,
                                                fontWeight = FontWeight.ExtraBold,
                                                color = palette.textPrimary,
                                                maxLines = 3,
                                                textAlign = TextAlign.Center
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
    }
}
