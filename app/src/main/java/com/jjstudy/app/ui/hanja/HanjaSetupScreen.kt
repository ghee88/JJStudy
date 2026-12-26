package com.jjstudy.app.ui.hanja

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
import com.jjstudy.app.domain.hanja.HanjaMockExamGenerator
import com.jjstudy.app.domain.model.HanjaGrade
import com.jjstudy.app.domain.model.HanjaRangeMode
import com.jjstudy.app.domain.model.MathTopic
import com.jjstudy.app.domain.model.QuizSettings
import com.jjstudy.app.ui.components.CommonTopBar
import com.jjstudy.app.ui.components.SumikkoBackground
import com.jjstudy.app.ui.math.QuizSettingsSheet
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
 * 한문(대한검정회 8급 ~ 3급) 종목 선택(한자 외우기 / 급수 모의고사) + 급수 선택 + 게임 시작 화면.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HanjaSetupScreen(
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
    val isMockExam = selectedTopic == MathTopic.HANJA_MOCK_EXAM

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
                        text = "📜 한문",
                        style = MaterialTheme.typography.titleLarge,
                        color = palette.textPrimary,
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
                        color = palette.secondaryContainer,
                        border = BorderStroke(1.5.dp, palette.secondaryAccent),
                        modifier = Modifier.size(38.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.Settings,
                                contentDescription = "설정",
                                tint = palette.textPrimary,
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
                    color = palette.textPrimary
                )

                // Topic Selector Buttons: 한자 외우기 | 모의고사
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    MathTopic.hanjaTopics.forEach { topic ->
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
                                if (topic == MathTopic.HANJA_QUIZ) SumikkoMint else SumikkoPink
                            } else {
                                palette.cardBg
                            },
                            border = BorderStroke(
                                width = if (isSelected) 2.5.dp else 1.5.dp,
                                color = if (isSelected) {
                                    if (topic == MathTopic.HANJA_QUIZ) SumikkoMintDark else SumikkoPinkAccent
                                } else {
                                    palette.border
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
                                    color = palette.textPrimary
                                )
                            }
                        }
                    }
                }

                // Grade Selector Card (8급 ~ 3급)
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    color = palette.cardBg,
                    border = BorderStroke(2.dp, palette.border)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "대한검정회 급수 선택 (8급 ~ 3급)",
                            style = MaterialTheme.typography.titleMedium,
                            color = palette.textPrimary,
                            fontSize = 16.sp
                        )
                        Text(
                            text = if (isMockExam) {
                                "실제 대한검정회 시험과 동일한 문항 수 · 출제 유형으로 모의고사를 풀어요!"
                            } else {
                                "급수가 높을수록 코인 배율이 올라가요! (×1.0 ~ ×1.7)"
                            },
                            fontSize = 12.sp,
                            color = palette.textSecondary
                        )

                        // 3x3 Grid of 9 Grades (8급 -> 3급)
                        val rows = HanjaGrade.entries.chunked(3)
                        rows.forEach { rowGrades ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                rowGrades.forEach { grade ->
                                    val selected = settings.hanjaGrade == grade
                                    Surface(
                                        onClick = {
                                            onPlayButtonSound()
                                            onSettingsChange(settings.copy(hanjaGrade = grade))
                                        },
                                        modifier = Modifier.weight(1f),
                                        shape = RoundedCornerShape(16.dp),
                                        color = if (selected) SumikkoYellow else palette.cardSoftBg,
                                        border = BorderStroke(
                                            width = if (selected) 2.2.dp else 1.2.dp,
                                            color = if (selected) SumikkoCoinGold else palette.border
                                        ),
                                        shadowElevation = if (selected) 3.dp else 0.dp
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            Text(
                                                text = grade.label,
                                                fontSize = 16.sp,
                                                fontWeight = FontWeight.ExtraBold,
                                                color = palette.textPrimary
                                            )
                                            Text(
                                                text = if (isMockExam) "${grade.mockQuestionCount}문항" else "${grade.cumulativeCount}자",
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = palette.textSecondary
                                            )
                                            Text(
                                                text = "×${"%.2f".format(grade.coinMultiplier).trimEnd('0').trimEnd('.')}",
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.ExtraBold,
                                                color = palette.primaryAccent
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        if (!isMockExam) {
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "출제 범위",
                                style = MaterialTheme.typography.labelLarge
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                HanjaRangeMode.entries.forEach { mode ->
                                    val selected = settings.hanjaRangeMode == mode
                                    Surface(
                                        onClick = {
                                            onPlayButtonSound()
                                            onSettingsChange(settings.copy(hanjaRangeMode = mode))
                                        },
                                        modifier = Modifier.weight(1f),
                                        shape = RoundedCornerShape(14.dp),
                                        color = if (selected) SumikkoPink else palette.cardSoftBg,
                                        border = BorderStroke(
                                            1.5.dp,
                                            if (selected) SumikkoPinkAccent else palette.border
                                        )
                                    ) {
                                        Box(
                                            modifier = Modifier.padding(vertical = 10.dp),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = mode.label,
                                                fontSize = 13.sp,
                                                fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.Medium,
                                                color = palette.textPrimary
                                            )
                                        }
                                    }
                                }
                            }
                        } else {
                            // 대한검정회 공식 모의고사 시험 구성 안내
                            val g = settings.hanjaGrade
                            val sections = remember(g) { HanjaMockExamGenerator.sectionPlanFor(g) }
                            Spacer(modifier = Modifier.height(4.dp))
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                color = palette.cardSoftBg,
                                border = BorderStroke(1.5.dp, palette.border)
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = "📋 대한검정회 ${g.label} 공식 출제 패턴",
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = palette.textPrimary
                                    )
                                    Text(
                                        text = "총 ${g.mockQuestionCount}문항 · ${g.mockFormatNote} · 제한 ${g.mockTimeLimitMinutes}분 · 합격 70점(${g.mockPassCount}문항↑)",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = palette.textSecondary
                                    )
                                    FlowRow(
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        verticalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        sections.forEach { sec ->
                                            Surface(
                                                shape = RoundedCornerShape(10.dp),
                                                color = Color.White,
                                                border = BorderStroke(1.dp, palette.border)
                                            ) {
                                                Text(
                                                    text = "${sec.type.badge} ${sec.count}",
                                                    fontSize = 11.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = palette.textPrimary,
                                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Global Settings Summary (for 한자 외우기 mode)
                if (!isMockExam) {
                    Surface(
                        onClick = {
                            onPlayButtonSound()
                            showSettingsSheet = true
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        color = palette.cardSoftBg.copy(alpha = 0.9f),
                        border = BorderStroke(1.5.dp, palette.border)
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
                                    color = palette.textSecondary,
                                    fontWeight = FontWeight.Bold
                                )
                                val limitText = if (settings.questionTimeLimitSeconds > 0) {
                                    "제한 ${settings.questionTimeLimitSeconds}초"
                                } else {
                                    "제한시간 없음"
                                }
                                Text(
                                    text = "${settings.totalQuestions}문항 · $limitText · ${settings.wrongAnswerMode.label}",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = palette.textPrimary
                                )
                            }
                            Text(
                                text = "변경 ⚙",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = palette.primaryAccent
                            )
                        }
                    }
                }
            }

            // Bottom Start Button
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
                            text = if (isMockExam) {
                                "${settings.hanjaGrade.label} 모의고사 시작! (${settings.hanjaGrade.mockQuestionCount}문항)"
                            } else {
                                "${settings.hanjaGrade.label} 한자 외우기 시작!"
                            },
                            fontSize = 18.sp,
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
