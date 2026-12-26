package com.jjstudy.app.ui.math

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jjstudy.app.domain.model.AddSubOperation
import com.jjstudy.app.domain.model.CarryOption
import com.jjstudy.app.domain.model.MathTopic
import com.jjstudy.app.domain.model.QuestionOrder
import com.jjstudy.app.domain.model.QuizSettings
import com.jjstudy.app.ui.components.CommonTopBar
import com.jjstudy.app.ui.components.SumikkoBackground
import com.jjstudy.app.ui.theme.AppTheme
import com.jjstudy.app.ui.theme.LocalAppPalette
import com.jjstudy.app.ui.theme.SumikkoBorder
import com.jjstudy.app.ui.theme.SumikkoBrown
import com.jjstudy.app.ui.theme.SumikkoBrownLight
import com.jjstudy.app.ui.theme.SumikkoCoinGold
import com.jjstudy.app.ui.theme.SumikkoCreamWarm
import com.jjstudy.app.ui.theme.SumikkoMint
import com.jjstudy.app.ui.theme.SumikkoMintDark
import com.jjstudy.app.ui.theme.SumikkoPink
import com.jjstudy.app.ui.theme.SumikkoPinkAccent
import com.jjstudy.app.ui.theme.SumikkoSky
import com.jjstudy.app.ui.theme.SumikkoSkyAccent
import com.jjstudy.app.ui.theme.SumikkoYellow

/**
 * 수학 진입 시 표시되는 종목 선택 + 세부 설정 + '게임 시작' 대기 화면.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MathSetupScreen(
    coins: Int,
    selectedTopic: MathTopic,
    settings: QuizSettings,
    onSelectTopic: (MathTopic) -> Unit,
    onSettingsChange: (QuizSettings) -> Unit,
    onStartGame: () -> Unit,
    onOpenHistory: (MathTopic) -> Unit,
    onBackClick: () -> Unit,
    developerMode: Boolean = false,
    onToggleDeveloperMode: (Boolean) -> Unit = {},
    onChangeAppTheme: ((AppTheme) -> Unit)? = null,
    onResetAllData: () -> Unit = {},
    onPlayButtonSound: () -> Unit = {}
) {
    var showSettingsSheet by remember { mutableStateOf(false) }
    val palette = LocalAppPalette.current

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
                        text = "🧮 수학",
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.weight(1f)
                    )
                    Surface(
                        onClick = {
                            onPlayButtonSound()
                            onOpenHistory(selectedTopic)
                        },
                        shape = RoundedCornerShape(14.dp),
                        color = SumikkoYellow,
                        border = BorderStroke(1.5.dp, SumikkoCoinGold)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp),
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
                                fontWeight = FontWeight.ExtraBold,
                                color = SumikkoBrown
                            )
                        }
                    }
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

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 18.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    text = "종목을 선택하세요",
                    style = MaterialTheme.typography.titleMedium,
                    color = SumikkoBrown
                )

                // Topic Selector Buttons: 덧셈/뺄셈 | 구구단
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    MathTopic.mathTopics.forEach { topic ->
                        val isSelected = topic == selectedTopic
                        Surface(
                            onClick = {
                                onPlayButtonSound()
                                onSelectTopic(topic)
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(86.dp),
                            shape = RoundedCornerShape(22.dp),
                            color = if (isSelected) {
                                if (topic == MathTopic.ADDITION_2_PLUS_1) SumikkoMint else SumikkoPink
                            } else {
                                Color.White.copy(alpha = 0.92f)
                            },
                            border = BorderStroke(
                                width = if (isSelected) 2.5.dp else 1.5.dp,
                                color = if (isSelected) {
                                    if (topic == MathTopic.ADDITION_2_PLUS_1) SumikkoMintDark else SumikkoPinkAccent
                                } else {
                                    SumikkoBorder
                                }
                            ),
                            shadowElevation = if (isSelected) 4.dp else 1.dp
                        ) {
                            Column(
                                modifier = Modifier.fillMaxSize(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(text = topic.emoji, fontSize = 26.sp)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = topic.shortTitle,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = SumikkoBrown
                                )
                            }
                        }
                    }
                }

                // Topic-Specific Detail Settings Card
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    color = Color.White.copy(alpha = 0.95f),
                    border = BorderStroke(2.dp, SumikkoBorder),
                    shadowElevation = 2.dp
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "${selectedTopic.emoji} ${selectedTopic.shortTitle} 세부 선택",
                            style = MaterialTheme.typography.titleMedium,
                            fontSize = 17.sp
                        )

                        when (selectedTopic) {
                            MathTopic.ADDITION_2_PLUS_1 -> {
                                Text(
                                    text = "연산 선택",
                                    style = MaterialTheme.typography.labelLarge
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    AddSubOperation.entries.forEach { op ->
                                        SetupOptionPill(
                                            text = op.label,
                                            selected = settings.addSubOperation == op,
                                            selectedColor = SumikkoPink,
                                            selectedBorder = SumikkoPinkAccent,
                                            modifier = Modifier.weight(1f),
                                            onClick = {
                                                onPlayButtonSound()
                                                onSettingsChange(settings.copy(addSubOperation = op))
                                            }
                                        )
                                    }
                                }

                                Text(
                                    text = "앞 수 자릿수 (${QuizSettings.digitKorean(settings.additionLeftDigits)})",
                                    style = MaterialTheme.typography.labelLarge
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    (1..4).forEach { d ->
                                        SetupOptionPill(
                                            text = QuizSettings.digitKorean(d),
                                            selected = settings.additionLeftDigits == d,
                                            selectedColor = SumikkoSky,
                                            selectedBorder = SumikkoSkyAccent,
                                            modifier = Modifier.weight(1f),
                                            onClick = {
                                                onPlayButtonSound()
                                                onSettingsChange(settings.copy(additionLeftDigits = d))
                                            }
                                        )
                                    }
                                }

                                Text(
                                    text = "뒤 수 자릿수 (${QuizSettings.digitKorean(settings.additionRightDigits)})",
                                    style = MaterialTheme.typography.labelLarge
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    (1..4).forEach { d ->
                                        SetupOptionPill(
                                            text = QuizSettings.digitKorean(d),
                                            selected = settings.additionRightDigits == d,
                                            selectedColor = SumikkoSky,
                                            selectedBorder = SumikkoSkyAccent,
                                            modifier = Modifier.weight(1f),
                                            onClick = {
                                                onPlayButtonSound()
                                                onSettingsChange(settings.copy(additionRightDigits = d))
                                            }
                                        )
                                    }
                                }

                                Text(
                                    text = "받아올림 / 받아내림",
                                    style = MaterialTheme.typography.labelLarge
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    CarryOption.entries.forEach { opt ->
                                        SetupOptionPill(
                                            text = opt.label,
                                            selected = settings.additionCarryOption == opt,
                                            selectedColor = SumikkoMint,
                                            selectedBorder = SumikkoMintDark,
                                            modifier = Modifier.weight(1f),
                                            onClick = {
                                                onPlayButtonSound()
                                                onSettingsChange(settings.copy(additionCarryOption = opt))
                                            }
                                        )
                                    }
                                }
                            }

                            MathTopic.MULTIPLICATION_TABLE -> {
                                Text(
                                    text = "연습할 단 선택 (2~9단)",
                                    style = MaterialTheme.typography.labelLarge
                                )
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    (2..9).forEach { dan ->
                                        val selected = dan in settings.selectedTables
                                        SetupOptionPill(
                                            text = "${dan}단",
                                            selected = selected,
                                            selectedColor = SumikkoSky,
                                            selectedBorder = SumikkoSkyAccent,
                                            onClick = {
                                                onPlayButtonSound()
                                                val next = if (selected) {
                                                    if (settings.selectedTables.size > 1) {
                                                        settings.selectedTables - dan
                                                    } else {
                                                        settings.selectedTables
                                                    }
                                                } else {
                                                    settings.selectedTables + dan
                                                }
                                                onSettingsChange(settings.copy(selectedTables = next))
                                            }
                                        )
                                    }
                                }

                                Text(
                                    text = "출제 순서",
                                    style = MaterialTheme.typography.labelLarge
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    QuestionOrder.entries.forEach { order ->
                                        SetupOptionPill(
                                            text = order.label,
                                            selected = settings.multiplicationOrder == order,
                                            selectedColor = SumikkoMint,
                                            selectedBorder = SumikkoMintDark,
                                            modifier = Modifier.weight(1f),
                                            onClick = {
                                                onPlayButtonSound()
                                                onSettingsChange(settings.copy(multiplicationOrder = order))
                                            }
                                        )
                                    }
                                }

                                if (settings.multiplicationOrder != QuestionOrder.RANDOM) {
                                    val cycleSize = settings.selectedTables.size * 9
                                    Text(
                                        text = "반복 횟수 (1회 = ${cycleSize}문항)",
                                        style = MaterialTheme.typography.labelLarge
                                    )
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        (1..5).forEach { repeat ->
                                            SetupOptionPill(
                                                text = "${repeat}회",
                                                selected = settings.multiplicationRepeatCount == repeat,
                                                selectedColor = SumikkoPink,
                                                selectedBorder = SumikkoPinkAccent,
                                                modifier = Modifier.weight(1f),
                                                onClick = {
                                                    onPlayButtonSound()
                                                    onSettingsChange(settings.copy(multiplicationRepeatCount = repeat))
                                                }
                                            )
                                        }
                                    }
                                }
                            }

                            MathTopic.HANJA_QUIZ, MathTopic.HANJA_MOCK_EXAM -> Unit
                        }
                    }
                }

                // Global Settings Quick Summary (tap to open Settings sheet)
                Surface(
                    onClick = {
                        onPlayButtonSound()
                        showSettingsSheet = true
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = SumikkoCreamWarm.copy(alpha = 0.9f),
                    border = BorderStroke(1.5.dp, SumikkoBorder)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "공통 설정 요약",
                                fontSize = 12.sp,
                                color = SumikkoBrownLight,
                                fontWeight = FontWeight.Bold
                            )
                            val limitText = if (settings.questionTimeLimitSeconds > 0) {
                                "제한 ${settings.questionTimeLimitSeconds}초"
                            } else {
                                "제한시간 없음"
                            }
                            val countSummary = if (selectedTopic == MathTopic.MULTIPLICATION_TABLE && settings.multiplicationOrder != QuestionOrder.RANDOM) {
                                "${settings.multiplicationRepeatCount}회(${settings.effectiveQuestionCount(selectedTopic)}문항)"
                            } else {
                                "${settings.totalQuestions}문항"
                            }
                            Text(
                                text = "$countSummary · $limitText · ${settings.wrongAnswerMode.label}",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = SumikkoBrown
                            )
                        }
                        Text(
                            text = "변경 ⚙",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = SumikkoMintDark
                        )
                    }
                }
            }

            // Bottom Prominent Start Button
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = palette.cardBg,
                shadowElevation = 6.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 18.dp, vertical = 14.dp)
                ) {
                    Button(
                        onClick = {
                            onPlayButtonSound()
                            onStartGame()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(58.dp),
                        shape = RoundedCornerShape(20.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = palette.primaryButton,
                            contentColor = Color.White
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.PlayArrow,
                            contentDescription = null,
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "게임 시작!",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            }
        }
    }

    if (showSettingsSheet) {
        QuizSettingsSheet(
            topic = selectedTopic,
            initialSettings = settings,
            applyButtonText = "설정 저장하기",
            onDismiss = { showSettingsSheet = false },
            onApply = { updated ->
                onPlayButtonSound()
                onSettingsChange(updated)
                showSettingsSheet = false
            },
            developerMode = developerMode,
            onToggleDeveloperMode = onToggleDeveloperMode,
            onChangeAppTheme = onChangeAppTheme,
            onResetAllData = onResetAllData
        )
    }
}

@Composable
private fun SetupOptionPill(
    text: String,
    selected: Boolean,
    selectedColor: Color,
    selectedBorder: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalAppPalette.current
    Surface(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = if (selected) selectedColor else palette.cardSoftBg,
        border = BorderStroke(1.5.dp, if (selected) selectedBorder else palette.border)
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                fontSize = 12.sp,
                fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.Medium,
                color = palette.textPrimary,
                maxLines = 1
            )
        }
    }
}
