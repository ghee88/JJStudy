package com.jjstudy.app.ui.math

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jjstudy.app.domain.math.CoinCalculator
import com.jjstudy.app.domain.model.MathTopic
import com.jjstudy.app.domain.model.QuizResult
import com.jjstudy.app.ui.components.CommonTopBar
import com.jjstudy.app.ui.components.SumikkoBackground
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
import com.jjstudy.app.ui.theme.SumikkoYellow
import kotlin.math.roundToInt

@Composable
fun QuizResultScreen(
    result: QuizResult,
    coins: Int,
    totalSolvedQuestions: Int,
    unlockedCharacterCount: Int,
    onRetryClick: () -> Unit,
    onHistoryClick: () -> Unit,
    onCharacterClick: () -> Unit,
    onHomeClick: () -> Unit,
    onBackClick: () -> Unit
) {
    SumikkoBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding()
        ) {
            CommonTopBar(
                coins = coins,
                title = "풀이 결과",
                onBackClick = onBackClick
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Celebration header
                val headline = when {
                    result.topic == MathTopic.HANJA_MOCK_EXAM && result.accuracyPercent >= 70f ->
                        "🎓 모의고사 합격! (${result.accuracyPercent.roundToInt()}점)"
                    result.topic == MathTopic.HANJA_MOCK_EXAM ->
                        "📝 모의고사 완주! (${result.accuracyPercent.roundToInt()}점 · 합격 70점)"
                    result.correctCount == result.totalQuestions -> "🎉 와! 만점이에요! 최고예요!"
                    result.accuracyPercent >= 80f -> "🌟 정말 잘했어요!"
                    else -> "👏 끝까지 열심히 풀었어요!"
                }
                Text(
                    text = headline,
                    style = MaterialTheme.typography.headlineMedium,
                    fontSize = 22.sp
                )
                Text(
                    text = "${result.topic.emoji} ${result.topic.title}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = SumikkoBrownLight
                )

                // Main Stats Card
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    color = Color.White.copy(alpha = 0.95f),
                    border = BorderStroke(2.dp, SumikkoBorder),
                    shadowElevation = 3.dp
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Integrated Score Highlight
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(18.dp),
                            color = SumikkoYellow,
                            border = BorderStroke(1.5.dp, SumikkoCoinGold)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "🏆 통합 점수",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = SumikkoBrown
                                )
                                Text(
                                    text = "${result.integratedScore}점",
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = SumikkoBrown
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            ResultStatBox(
                                label = "맞춘 문제",
                                value = "${result.correctCount} / ${result.totalQuestions}",
                                sub = "${result.accuracyPercent.roundToInt()}%"
                            )
                            ResultStatBox(
                                label = "소요 시간",
                                value = formatElapsedTime(result.elapsedTimeMs),
                                sub = "기록 저장됨"
                            )
                            ResultStatBox(
                                label = "최대 콤보",
                                value = "${result.maxCombo}",
                                sub = "연속 정답"
                            )
                        }

                        HorizontalDivider(color = SumikkoBorder)

                        // Coin Breakdown
                        Text(
                            text = "🪙 획득한 코인 (+${result.totalEarnedCoins} 코인)",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 16.sp,
                            color = SumikkoBrown
                        )
                        CoinBreakdownRow("정답 코인", "+${result.answerCoins}")
                        if (result.comboBonusCoins > 0) {
                            CoinBreakdownRow("🔥 콤보 보너스", "+${result.comboBonusCoins}")
                        }
                        if (result.completionBonusCoins > 0) {
                            CoinBreakdownRow("🎉 10문제 완료 보너스", "+${result.completionBonusCoins}")
                        }
                        if (result.perfectBonusCoins > 0) {
                            CoinBreakdownRow("👑 만점 보너스", "+${result.perfectBonusCoins}")
                        }
                    }
                }

                // First character unlock celebration banner
                if (unlockedCharacterCount == 0 && CoinCalculator.canUnlockFirstCharacter(totalSolvedQuestions)) {
                    Surface(
                        onClick = onCharacterClick,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        color = SumikkoPink,
                        border = BorderStroke(2.dp, SumikkoPinkAccent)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "🎊 10문제 달성! 첫 캐릭터를 열 수 있어요!",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 15.sp,
                                color = SumikkoBrown
                            )
                            Text(
                                text = "캐릭터 메뉴에서 10코인으로 원하는 스미코 친구를 해금해 보세요 →",
                                fontSize = 13.sp,
                                color = SumikkoBrownLight
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                // Action buttons
                Button(
                    onClick = onRetryClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = LocalAppPalette.current.primaryButton,
                        contentColor = Color.White
                    )
                ) {
                    Text(text = "다시 풀기", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold)
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onHistoryClick,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.5.dp, SumikkoCoinGold),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = SumikkoYellow,
                            contentColor = SumikkoBrown
                        )
                    ) {
                        Text(text = "기록 보기", fontWeight = FontWeight.Bold)
                    }

                    OutlinedButton(
                        onClick = onCharacterClick,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.5.dp, SumikkoPinkAccent),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = SumikkoPink,
                            contentColor = SumikkoBrown
                        )
                    ) {
                        Text(text = "캐릭터 꾸미기", fontWeight = FontWeight.Bold)
                    }
                }

                OutlinedButton(
                    onClick = onHomeClick,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(46.dp),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.5.dp, SumikkoBorder),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = Color.White,
                        contentColor = SumikkoBrown
                    )
                ) {
                    Text(text = "홈으로 돌아가기", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun ResultStatBox(label: String, value: String, sub: String) {
    val palette = LocalAppPalette.current
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = palette.cardSoftBg,
        border = BorderStroke(1.2.dp, palette.border)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = label, fontSize = 12.sp, color = palette.textSecondary)
            Spacer(modifier = Modifier.height(2.dp))
            Text(text = value, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = palette.textPrimary)
            Text(text = sub, fontSize = 11.sp, color = palette.primaryAccent, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun CoinBreakdownRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, fontSize = 14.sp, color = SumikkoBrownLight)
        Text(text = value, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = SumikkoBrown)
    }
}
