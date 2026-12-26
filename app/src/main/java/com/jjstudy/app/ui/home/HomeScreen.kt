package com.jjstudy.app.ui.home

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import com.jjstudy.app.data.catalog.ShopCatalog
import com.jjstudy.app.domain.model.MathTopic
import com.jjstudy.app.domain.model.QuizSettings
import com.jjstudy.app.domain.model.Subject
import com.jjstudy.app.ui.components.CommonTopBar
import com.jjstudy.app.ui.components.SumikkoBackground
import com.jjstudy.app.ui.math.QuizSettingsSheet
import com.jjstudy.app.ui.theme.AppTheme
import com.jjstudy.app.ui.theme.LocalAppTheme
import com.jjstudy.app.ui.theme.SumikkoBorder
import com.jjstudy.app.ui.theme.SumikkoBrown
import com.jjstudy.app.ui.theme.SumikkoBrownLight
import com.jjstudy.app.ui.theme.SumikkoCreamWarm
import com.jjstudy.app.ui.theme.SumikkoPink
import com.jjstudy.app.ui.theme.SumikkoPinkAccent
import com.jjstudy.app.ui.theme.SumikkoSky
import com.jjstudy.app.ui.theme.SumikkoSkyAccent

@Composable
fun HomeScreen(
    coins: Int,
    totalSolvedQuestions: Int,
    unlockedCharacterCount: Int,
    quizSettings: QuizSettings = QuizSettings(),
    developerMode: Boolean = false,
    appTheme: AppTheme = LocalAppTheme.current,
    onChangeAppTheme: (AppTheme) -> Unit = {},
    onSettingsChange: (QuizSettings) -> Unit = {},
    onToggleDeveloperMode: (Boolean) -> Unit = {},
    onResetAllData: () -> Unit = {},
    onPlayButtonSound: () -> Unit = {},
    onSubjectClick: (Subject) -> Unit,
    onCharacterMenuClick: () -> Unit,
    onExitApp: () -> Unit
) {
    var showExitDialog by remember { mutableStateOf(false) }
    var showSettingsSheet by remember { mutableStateOf(false) }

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
                    showExitDialog = true
                },
                centerContent = {
                    Text(
                        text = appTheme.appTitle,
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 4.dp)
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

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 18.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Welcome Card
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    color = Color.White.copy(alpha = 0.92f),
                    border = BorderStroke(2.dp, SumikkoBorder),
                    shadowElevation = 2.dp
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = appTheme.welcomeMessage,
                            style = MaterialTheme.typography.headlineMedium,
                            fontSize = 21.sp
                        )
                        Text(
                            text = "문제를 풀고 코인을 모아 스미코 · 치이카와 친구들을 꾸며보세요!",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            MiniStatPill(label = "푼 문제", value = "${totalSolvedQuestions}문제")
                            MiniStatPill(label = "내 캐릭터", value = "${unlockedCharacterCount} / ${ShopCatalog.characters.size}")
                        }
                    }
                }

                // Section Title: Subjects
                Text(
                    text = "과목 선택",
                    style = MaterialTheme.typography.titleMedium,
                    color = SumikkoBrown,
                    modifier = Modifier.padding(start = 4.dp, top = 4.dp)
                )

                // Subject List (currently Math; extensible for future subjects)
                Subject.entries.forEach { subject ->
                    SubjectCard(
                        subject = subject,
                        onClick = { onSubjectClick(subject) }
                    )
                }

                // Coming soon hint card
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    color = SumikkoCreamWarm.copy(alpha = 0.75f),
                    border = BorderStroke(1.5.dp, SumikkoBorder.copy(alpha = 0.7f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 18.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "🌱", fontSize = 22.sp)
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = "더 많은 과목이 곧 추가될 예정이에요!",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }

                Spacer(modifier = Modifier.weight(1f))

                // Bottom-most Menu: Character
                Text(
                    text = "나의 캐릭터 친구",
                    style = MaterialTheme.typography.titleMedium,
                    color = SumikkoBrown,
                    modifier = Modifier.padding(start = 4.dp)
                )

                Surface(
                    onClick = onCharacterMenuClick,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    color = SumikkoPink,
                    border = BorderStroke(2.dp, SumikkoPinkAccent),
                    shadowElevation = 3.dp
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 18.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = Color.White,
                            modifier = Modifier.size(54.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(text = appTheme.emoji, fontSize = 30.sp)
                            }
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "캐릭터",
                                style = MaterialTheme.typography.titleLarge,
                                fontSize = 21.sp
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            val subtitle = if (unlockedCharacterCount == 0) {
                                if (totalSolvedQuestions >= 10) {
                                    "🎉 10문제 달성! 10코인으로 첫 캐릭터를 열어보세요!"
                                } else {
                                    "최초 10문제 풀면 해금 가능 (${totalSolvedQuestions}/10)"
                                }
                            } else {
                                "캐릭터 선택 · 옷 & 악세서리 꾸미기"
                            }
                            Text(
                                text = subtitle,
                                style = MaterialTheme.typography.bodyMedium,
                                color = SumikkoBrown.copy(alpha = 0.8f)
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                            contentDescription = null,
                            tint = SumikkoBrown,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }
            }
        }
    }

    if (showExitDialog) {
        AlertDialog(
            onDismissRequest = { showExitDialog = false },
            title = { Text("공부방을 나갈까요?", fontWeight = FontWeight.Bold) },
            text = { Text("오늘 공부한 기록과 코인은 모두 저장되어 있어요!") },
            confirmButton = {
                TextButton(onClick = {
                    showExitDialog = false
                    onExitApp()
                }) {
                    Text("나가기", color = SumikkoBrown, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showExitDialog = false }) {
                    Text("계속 공부하기", color = SumikkoBrownLight)
                }
            },
            containerColor = Color.White
        )
    }

    if (showSettingsSheet) {
        QuizSettingsSheet(
            topic = MathTopic.ADDITION_2_PLUS_1,
            initialSettings = quizSettings,
            applyButtonText = "설정 저장하기",
            onDismiss = { showSettingsSheet = false },
            onApply = { updated ->
                onPlayButtonSound()
                onSettingsChange(updated)
                showSettingsSheet = false
            },
            developerMode = developerMode,
            onToggleDeveloperMode = onToggleDeveloperMode,
            appTheme = appTheme,
            onChangeAppTheme = onChangeAppTheme,
            onResetAllData = onResetAllData
        )
    }
}

@Composable
private fun SubjectCard(
    subject: Subject,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = subject.containerColor,
        border = BorderStroke(2.dp, subject.accentColor),
        shadowElevation = 3.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = CircleShape,
                color = Color.White,
                modifier = Modifier.size(56.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(text = subject.emoji, fontSize = 30.sp)
                }
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = subject.title,
                    style = MaterialTheme.typography.titleLarge,
                    fontSize = 22.sp
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subject.subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = SumikkoBrown.copy(alpha = 0.8f)
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                contentDescription = null,
                tint = SumikkoBrown,
                modifier = Modifier.size(28.dp)
            )
        }
    }
}

@Composable
private fun MiniStatPill(label: String, value: String) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = SumikkoCreamWarm,
        border = BorderStroke(1.dp, SumikkoBorder)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Text(text = label, fontSize = 12.sp, color = SumikkoBrownLight)
            Text(text = value, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = SumikkoBrown)
        }
    }
}
