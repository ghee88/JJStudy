package com.jjstudy.app.ui.character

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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jjstudy.app.data.catalog.ShopCatalog
import com.jjstudy.app.domain.math.CoinCalculator
import com.jjstudy.app.domain.model.CharacterSeries
import com.jjstudy.app.domain.model.SumikkoCharacter
import com.jjstudy.app.ui.character.canvas.SumikkoCharacterCanvas
import com.jjstudy.app.ui.components.CommonTopBar
import com.jjstudy.app.ui.components.SumikkoBackground
import com.jjstudy.app.ui.theme.AppTheme
import com.jjstudy.app.ui.theme.ChiikawaPink
import com.jjstudy.app.ui.theme.ChiikawaPinkAccent
import com.jjstudy.app.ui.theme.LocalAppPalette
import com.jjstudy.app.ui.theme.LocalAppTheme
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

@Composable
fun CharacterListScreen(
    coins: Int,
    totalSolvedQuestions: Int,
    unlockedCharacterIds: Set<String>,
    selectedCharacterId: String?,
    equippedByCharacter: Map<String, Map<String, String>>,
    onUnlockCharacter: (characterId: String, price: Int) -> Unit,
    onOpenCharacterDetail: (characterId: String) -> Unit,
    onBackClick: () -> Unit,
    onPlayButtonSound: () -> Unit = {}
) {
    var pendingUnlockTarget by remember { mutableStateOf<SumikkoCharacter?>(null) }
    var infoMessage by remember { mutableStateOf<String?>(null) }

    val appTheme = LocalAppTheme.current
    val palette = LocalAppPalette.current
    var selectedSeries by remember {
        mutableStateOf(
            if (appTheme == AppTheme.CHIIKAWA) CharacterSeries.CHIIKAWA else CharacterSeries.SUMIKKO
        )
    }
    val seriesCharacters = remember(selectedSeries) {
        ShopCatalog.characters.filter { it.series == selectedSeries }
    }

    val unlockPrice = CoinCalculator.characterUnlockPrice(unlockedCharacterIds.size)
    val canUnlockFirst = CoinCalculator.canUnlockFirstCharacter(totalSolvedQuestions)

    SumikkoBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding()
        ) {
            CommonTopBar(
                coins = coins,
                title = "캐릭터 도감",
                onBackClick = {
                    onPlayButtonSound()
                    onBackClick()
                }
            )

            // Series Tabs: 스미코구라시 | 치이카와 (테마와 무관하게 자유롭게 선택·사용!)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                CharacterSeries.entries.forEach { series ->
                    val isSelected = selectedSeries == series
                    val count = ShopCatalog.characters.count { it.series == series }
                    Surface(
                        onClick = {
                            onPlayButtonSound()
                            selectedSeries = series
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(16.dp),
                        color = if (isSelected) {
                            if (series == CharacterSeries.CHIIKAWA) ChiikawaPink else SumikkoMint
                        } else {
                            Color.White.copy(alpha = 0.9f)
                        },
                        border = BorderStroke(
                            width = if (isSelected) 2.dp else 1.2.dp,
                            color = if (isSelected) {
                                if (series == CharacterSeries.CHIIKAWA) ChiikawaPinkAccent else SumikkoMintDark
                            } else {
                                SumikkoBorder
                            }
                        ),
                        shadowElevation = if (isSelected) 3.dp else 0.dp
                    ) {
                        Box(
                            modifier = Modifier.padding(vertical = 10.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${series.emoji} ${series.label} ($count)",
                                fontSize = 14.sp,
                                fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Medium,
                                color = SumikkoBrown
                            )
                        }
                    }
                }
            }

            // Unlock progress / guide banner
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                shape = RoundedCornerShape(20.dp),
                color = palette.cardBg,
                border = BorderStroke(1.8.dp, palette.border)
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    if (unlockedCharacterIds.isEmpty() && !canUnlockFirst) {
                        Text(
                            text = "🔒 최초 10문제를 풀면 첫 캐릭터를 10코인으로 열 수 있어요!",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 14.sp,
                            color = SumikkoBrown
                        )
                        LinearProgressIndicator(
                            progress = { (totalSolvedQuestions / 10f).coerceIn(0f, 1f) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                                .clip(RoundedCornerShape(6.dp)),
                            color = SumikkoPinkAccent,
                            trackColor = SumikkoCreamWarm
                        )
                        Text(
                            text = "현재 진행도: $totalSolvedQuestions / 10문제",
                            fontSize = 12.sp,
                            color = SumikkoBrownLight
                        )
                    } else if (unlockedCharacterIds.isEmpty()) {
                        Text(
                            text = "🎉 10문제 달성! 원하는 첫 캐릭터를 10코인으로 해금해 보세요!",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 14.sp,
                            color = SumikkoBrown
                        )
                    } else {
                        Text(
                            text = "✨ 해금된 캐릭터를 누르면 옷과 악세서리를 꾸밀 수 있어요!",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = SumikkoBrown
                        )
                        Text(
                            text = "다음 캐릭터 해금 가격: 🪙 $unlockPrice 코인 (+50코인씩 증가)",
                            fontSize = 12.sp,
                            color = SumikkoBrownLight
                        )
                    }
                }
            }

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(seriesCharacters, key = { it.id.id }) { character ->
                    val isUnlocked = character.id.id in unlockedCharacterIds
                    val isSelected = character.id.id == selectedCharacterId
                    val equipped = equippedByCharacter[character.id.id].orEmpty()

                    Surface(
                        onClick = {
                            onPlayButtonSound()
                            if (isUnlocked) {
                                onOpenCharacterDetail(character.id.id)
                            } else if (unlockedCharacterIds.isEmpty() && !canUnlockFirst) {
                                infoMessage = "최초 10문제를 풀어야 첫 캐릭터를 해금할 수 있어요! (현재 ${totalSolvedQuestions}/10문제)"
                            } else if (coins < unlockPrice) {
                                infoMessage = "코인이 부족해요! ${unlockPrice}코인이 필요해요. (현재 ${coins}코인)"
                            } else {
                                pendingUnlockTarget = character
                            }
                        },
                        shape = RoundedCornerShape(24.dp),
                        color = if (isUnlocked) character.cardBgColor else Color(0xFFE6E2DC),
                        border = BorderStroke(
                            width = if (isSelected) 3.dp else 1.5.dp,
                            color = if (isSelected) SumikkoPinkAccent else SumikkoBorder
                        ),
                        shadowElevation = if (isUnlocked) 3.dp else 1.dp
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(126.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                SumikkoCharacterCanvas(
                                    characterId = character.id,
                                    equippedItems = equipped,
                                    isDancing = isUnlocked,
                                    isLocked = !isUnlocked,
                                    modifier = Modifier.size(116.dp)
                                )

                                if (isSelected) {
                                    Surface(
                                        modifier = Modifier.align(Alignment.TopEnd),
                                        shape = RoundedCornerShape(10.dp),
                                        color = SumikkoYellow,
                                        border = BorderStroke(1.dp, SumikkoCoinGold)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Icon(
                                                imageVector = Icons.Rounded.Star,
                                                contentDescription = null,
                                                tint = SumikkoCoinGold,
                                                modifier = Modifier.size(14.dp)
                                            )
                                            Text(
                                                text = "대표",
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.ExtraBold,
                                                color = SumikkoBrown
                                            )
                                        }
                                    }
                                }

                                if (!isUnlocked) {
                                    Surface(
                                        modifier = Modifier.align(Alignment.Center),
                                        shape = RoundedCornerShape(14.dp),
                                        color = Color.Black.copy(alpha = 0.55f)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Rounded.Lock,
                                                contentDescription = "잠김",
                                                tint = Color.White,
                                                modifier = Modifier.size(15.dp)
                                            )
                                            Text(
                                                text = "🪙 $unlockPrice",
                                                fontSize = 13.sp,
                                                fontWeight = FontWeight.ExtraBold,
                                                color = Color.White
                                            )
                                        }
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = character.name,
                                style = MaterialTheme.typography.titleMedium,
                                color = if (isUnlocked) SumikkoBrown else SumikkoBrownLight
                            )
                            Text(
                                text = if (isUnlocked) "터치해서 꾸미기 ✨" else character.subtitle,
                                fontSize = 11.sp,
                                color = SumikkoBrownLight,
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }
    }

    pendingUnlockTarget?.let { target ->
        AlertDialog(
            onDismissRequest = { pendingUnlockTarget = null },
            title = { Text("${target.name} 친구를 열까요?", fontWeight = FontWeight.Bold) },
            text = { Text("🪙 ${unlockPrice}코인을 사용해 ${target.name} 캐릭터를 해금합니다!") },
            confirmButton = {
                TextButton(onClick = {
                    onUnlockCharacter(target.id.id, unlockPrice)
                    pendingUnlockTarget = null
                }) {
                    Text("해금하기", color = SumikkoMintDark, fontWeight = FontWeight.ExtraBold)
                }
            },
            dismissButton = {
                TextButton(onClick = { pendingUnlockTarget = null }) {
                    Text("취소", color = SumikkoBrownLight)
                }
            },
            containerColor = Color.White
        )
    }

    infoMessage?.let { msg ->
        AlertDialog(
            onDismissRequest = { infoMessage = null },
            title = { Text("알림", fontWeight = FontWeight.Bold) },
            text = { Text(msg) },
            confirmButton = {
                TextButton(onClick = { infoMessage = null }) {
                    Text("확인", color = SumikkoBrown, fontWeight = FontWeight.Bold)
                }
            },
            containerColor = Color.White
        )
    }
}
