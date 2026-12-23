package com.jjstudy.app.ui.history

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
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
import com.jjstudy.app.data.local.QuizRecordDao
import com.jjstudy.app.data.local.QuizRecordEntity
import com.jjstudy.app.domain.model.MathTopic
import com.jjstudy.app.ui.components.CommonTopBar
import com.jjstudy.app.ui.components.SumikkoBackground
import com.jjstudy.app.ui.math.formatElapsedTime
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
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.roundToInt

enum class HistoryMode(val label: String) {
    RECENT_10("최근 10회"),
    TOP_10("소요시간 Top 10")
}

@Composable
fun HistoryScreen(
    coins: Int,
    dao: QuizRecordDao,
    initialTopicFilter: MathTopic? = null,
    onBackClick: () -> Unit,
    onPlayButtonSound: () -> Unit = {}
) {
    var mode by remember { mutableStateOf(HistoryMode.RECENT_10) }
    var selectedTopic by remember { mutableStateOf<MathTopic?>(initialTopicFilter) }

    val recordsFlow = remember(mode, selectedTopic) {
        when (mode) {
            HistoryMode.RECENT_10 -> dao.observeRecent10(selectedTopic?.id)
            HistoryMode.TOP_10 -> dao.observeTop10(selectedTopic?.id)
        }
    }
    val records by recordsFlow.collectAsState(initial = emptyList())

    SumikkoBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding()
        ) {
            CommonTopBar(
                coins = coins,
                title = "학습 기록",
                onBackClick = {
                    onPlayButtonSound()
                    onBackClick()
                }
            )

            // Mode Toggle: Recent 10 vs Top 10
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                HistoryMode.entries.forEach { option ->
                    val selected = mode == option
                    Surface(
                        onClick = {
                            onPlayButtonSound()
                            mode = option
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(16.dp),
                        color = if (selected) SumikkoMint else Color.White,
                        border = BorderStroke(
                            1.5.dp,
                            if (selected) SumikkoMintDark else SumikkoBorder
                        )
                    ) {
                        Box(
                            modifier = Modifier.padding(vertical = 10.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = option.label,
                                fontSize = 14.sp,
                                fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.Medium,
                                color = SumikkoBrown
                            )
                        }
                    }
                }
            }

            // Topic Filter Chips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChipPill(
                    text = "전체",
                    selected = selectedTopic == null,
                    onClick = {
                        onPlayButtonSound()
                        selectedTopic = null
                    }
                )
                MathTopic.entries.forEach { topic ->
                    FilterChipPill(
                        text = "${topic.emoji} ${topic.shortTitle}",
                        selected = selectedTopic == topic,
                        onClick = {
                            onPlayButtonSound()
                            selectedTopic = topic
                        }
                    )
                }
            }

            if (mode == HistoryMode.TOP_10) {
                Text(
                    text = "정렬 기준: 정답률 높은 순 > 문제당 평균시간 빠른 순 > 먼저 푼 기록 순",
                    fontSize = 12.sp,
                    color = SumikkoBrownLight,
                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 6.dp)
                )
            } else {
                Spacer(modifier = Modifier.height(6.dp))
            }

            if (records.isEmpty()) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = Color.White.copy(alpha = 0.9f),
                        border = BorderStroke(1.5.dp, SumikkoBorder)
                    ) {
                        Column(
                            modifier = Modifier.padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(text = "📝", fontSize = 36.sp)
                            Text(
                                text = "아직 저장된 기록이 없어요!",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = "문제를 모두 풀면 기록이 자동으로 저장됩니다.",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    itemsIndexed(records, key = { _, item -> item.id }) { index, record ->
                        HistoryRecordCard(
                            rank = index + 1,
                            isTopMode = mode == HistoryMode.TOP_10,
                            record = record
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FilterChipPill(
    text: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(14.dp),
        color = if (selected) SumikkoSky else Color.White,
        border = BorderStroke(1.5.dp, if (selected) SumikkoSkyAccent else SumikkoBorder)
    ) {
        Text(
            text = text,
            fontSize = 13.sp,
            fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.Medium,
            color = SumikkoBrown,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
        )
    }
}

@Composable
private fun HistoryRecordCard(
    rank: Int,
    isTopMode: Boolean,
    record: QuizRecordEntity
) {
    val dateFormatter = remember { SimpleDateFormat("yyyy.MM.dd HH:mm", Locale.KOREA) }
    val dateText = dateFormatter.format(Date(record.completedAtEpochMs))

    val badgeColor = when {
        !isTopMode -> SumikkoCreamWarm
        rank == 1 -> SumikkoCoinGold
        rank == 2 -> Color(0xFFD9DEE4)
        rank == 3 -> Color(0xFFE7B98A)
        else -> SumikkoCreamWarm
    }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = Color.White.copy(alpha = 0.95f),
        border = BorderStroke(1.5.dp, SumikkoBorder),
        shadowElevation = 2.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = CircleShape,
                color = badgeColor,
                border = BorderStroke(1.dp, SumikkoBorder),
                modifier = Modifier.size(38.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    val label = if (isTopMode && rank <= 3) {
                        when (rank) {
                            1 -> "🥇"
                            2 -> "🥈"
                            else -> "🥉"
                        }
                    } else {
                        "$rank"
                    }
                    Text(
                        text = label,
                        fontSize = if (isTopMode && rank <= 3) 18.sp else 14.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = SumikkoBrown
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "${record.topic.emoji} ${record.topic.shortTitle}",
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 15.sp,
                        color = SumikkoBrown
                    )
                    Text(
                        text = dateText,
                        fontSize = 11.sp,
                        color = SumikkoBrownLight
                    )
                }
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = record.settingsSummary,
                    fontSize = 12.sp,
                    color = SumikkoBrownLight
                )
            }

            Column(horizontalAlignment = Alignment.End) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = if (record.correctCount == record.totalQuestions) SumikkoPink else SumikkoMint,
                    border = BorderStroke(
                        1.dp,
                        if (record.correctCount == record.totalQuestions) SumikkoPinkAccent else SumikkoMintDark
                    )
                ) {
                    Text(
                        text = "${record.correctCount}/${record.totalQuestions} (${record.accuracyPercent.roundToInt()}%)",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = SumikkoBrown,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                val avgSec = record.avgTimePerQuestionMs / 1000.0
                Text(
                    text = "평균 ${"%.1f".format(avgSec)}초/문제",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = SumikkoBrown
                )
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "총 ${formatElapsedTime(record.elapsedTimeMs)}",
                        fontSize = 11.sp,
                        color = SumikkoBrownLight
                    )
                    if (record.maxCombo >= 2) {
                        Text(
                            text = "🔥${record.maxCombo}",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = SumikkoBrownLight
                        )
                    }
                }
            }
        }
    }
}
