package com.jjstudy.app.ui.character

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jjstudy.app.data.catalog.ShopCatalog
import com.jjstudy.app.domain.model.ItemCategory
import com.jjstudy.app.domain.model.ShopItem
import com.jjstudy.app.domain.model.SumikkoCharacterId
import com.jjstudy.app.ui.character.canvas.ItemOverlayDrawer
import com.jjstudy.app.ui.character.canvas.SumikkoCharacterCanvas
import com.jjstudy.app.ui.components.CommonTopBar
import com.jjstudy.app.ui.components.SumikkoBackground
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
 * 캐릭터 세부 꾸미기 창:
 * - 상단: 선택된 캐릭터 실시간 미리보기 (춤 애니메이션 + 장착 아이템 반영 + 대표 지정)
 * - 하단: 상단 6개 카테고리 탭(모자/표정/상의/하의/신발/악세서리) + 3열 아이템 구매/장착 그리드
 */
@Composable
fun CharacterDetailScreen(
    characterId: SumikkoCharacterId,
    coins: Int,
    isRepresentative: Boolean,
    ownedItemIds: Set<String>,
    equippedItems: Map<String, String>,
    onSelectAsRepresentative: () -> Unit,
    onBuyAndEquipItem: (ShopItem) -> Unit,
    onToggleEquipItem: (ShopItem) -> Unit,
    onBackClick: () -> Unit,
    onPlayButtonSound: () -> Unit = {}
) {
    val character = ShopCatalog.characterById(characterId)
    var selectedCategory by remember { mutableStateOf(ItemCategory.HAT) }
    var isDancing by remember { mutableStateOf(true) }
    var pendingPurchase by remember { mutableStateOf<ShopItem?>(null) }
    var insufficientCoinMessage by remember { mutableStateOf<String?>(null) }

    val categoryItems = remember(selectedCategory, characterId) {
        ShopCatalog.itemsForCharacterShop(selectedCategory, characterId)
    }

    SumikkoBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding()
        ) {
            CommonTopBar(
                coins = coins,
                title = "${character.name} 꾸미기",
                onBackClick = {
                    onPlayButtonSound()
                    onBackClick()
                }
            )

            // Main Vertical Layout: Top Character Preview | Bottom Category Tabs + Item Grid
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // TOP PANEL: Character Preview
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(0.40f),
                    shape = RoundedCornerShape(24.dp),
                    color = character.cardBgColor.copy(alpha = 0.96f),
                    border = BorderStroke(2.dp, SumikkoBorder),
                    shadowElevation = 3.dp
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 16.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Character Canvas (Left/Center generous size)
                        Box(
                            modifier = Modifier
                                .weight(1.15f)
                                .fillMaxHeight(),
                            contentAlignment = Alignment.Center
                        ) {
                            SumikkoCharacterCanvas(
                                characterId = characterId,
                                equippedItems = equippedItems,
                                isDancing = isDancing,
                                modifier = Modifier.fillMaxSize()
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        // Character info + controls on the right side of the top card
                        Column(
                            modifier = Modifier.weight(0.95f),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            horizontalAlignment = Alignment.Start
                        ) {
                            Text(
                                text = character.name,
                                style = MaterialTheme.typography.titleLarge,
                                fontSize = 20.sp
                            )
                            Text(
                                text = character.subtitle,
                                fontSize = 12.sp,
                                color = SumikkoBrownLight
                            )

                            Surface(
                                onClick = {
                                    onPlayButtonSound()
                                    isDancing = !isDancing
                                },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(14.dp),
                                color = Color.White,
                                border = BorderStroke(1.5.dp, SumikkoBorder)
                            ) {
                                Box(
                                    modifier = Modifier.padding(vertical = 8.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = if (isDancing) "🎵 춤추기 ON" else "⏸ 춤추기 OFF",
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = SumikkoBrown
                                    )
                                }
                            }

                            Button(
                                onClick = {
                                    onPlayButtonSound()
                                    onSelectAsRepresentative()
                                },
                                enabled = !isRepresentative,
                                modifier = Modifier.fillMaxWidth(),
                                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 9.dp),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = SumikkoPinkAccent,
                                    contentColor = Color.White,
                                    disabledContainerColor = SumikkoYellow,
                                    disabledContentColor = SumikkoBrown
                                )
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Star,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = if (isRepresentative) " 대표 캐릭터" else " 대표로 설정",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }

                // BOTTOM PANEL: Category Tabs + 3-Column Item Grid
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(0.60f),
                    shape = RoundedCornerShape(24.dp),
                    color = Color.White.copy(alpha = 0.95f),
                    border = BorderStroke(2.dp, SumikkoBorder),
                    shadowElevation = 2.dp
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(10.dp)
                    ) {
                        // Top Category Tabs: 모자, 표정, 상의, 하의, 신발, 악세서리
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            ItemCategory.entries.forEach { category ->
                                val selected = category == selectedCategory
                                Surface(
                                    onClick = {
                                        onPlayButtonSound()
                                        selectedCategory = category
                                    },
                                    shape = RoundedCornerShape(14.dp),
                                    color = if (selected) SumikkoMint else SumikkoCreamWarm,
                                    border = BorderStroke(
                                        1.5.dp,
                                        if (selected) SumikkoMintDark else SumikkoBorder
                                    )
                                ) {
                                    Text(
                                        text = "${category.emoji} ${category.label}",
                                        fontSize = 13.sp,
                                        fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.Medium,
                                        color = SumikkoBrown,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // 3-Column Items Grid
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(3),
                            modifier = Modifier.weight(1f),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            contentPadding = PaddingValues(bottom = 8.dp)
                        ) {
                            items(categoryItems, key = { it.id }) { item ->
                                val isOwned = item.id in ownedItemIds
                                val isEquipped = equippedItems[item.category.id] == item.id

                                ShopItemCard(
                                    item = item,
                                    isSignatureMatch = item.signatureCharacterId == ShopCatalog.signatureThemeOf(characterId),
                                    isOwned = isOwned,
                                    isEquipped = isEquipped,
                                    onClick = {
                                        onPlayButtonSound()
                                        if (isOwned) {
                                            onToggleEquipItem(item)
                                        } else if (coins >= item.price) {
                                            pendingPurchase = item
                                        } else {
                                            insufficientCoinMessage =
                                                "${item.name}은(는) 🪙 ${item.price}코인이 필요해요! (현재 ${coins}코인)"
                                        }
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    pendingPurchase?.let { item ->
        AlertDialog(
            onDismissRequest = { pendingPurchase = null },
            title = { Text("[${item.grade.code}] ${item.name} 구매할까요?", fontWeight = FontWeight.Bold) },
            text = { Text("🪙 ${item.price}코인으로 ${character.name} 전용 아이템을 구매하고 바로 착용할게요! (캐릭터별 귀속)") },
            confirmButton = {
                TextButton(onClick = {
                    onBuyAndEquipItem(item)
                    pendingPurchase = null
                }) {
                    Text("구매하기", color = SumikkoMintDark, fontWeight = FontWeight.ExtraBold)
                }
            },
            dismissButton = {
                TextButton(onClick = { pendingPurchase = null }) {
                    Text("취소", color = SumikkoBrownLight)
                }
            },
            containerColor = Color.White
        )
    }

    insufficientCoinMessage?.let { msg ->
        AlertDialog(
            onDismissRequest = { insufficientCoinMessage = null },
            title = { Text("코인이 부족해요!", fontWeight = FontWeight.Bold) },
            text = { Text(msg) },
            confirmButton = {
                TextButton(onClick = { insufficientCoinMessage = null }) {
                    Text("확인", color = SumikkoBrown, fontWeight = FontWeight.Bold)
                }
            },
            containerColor = Color.White
        )
    }
}

@Composable
private fun ShopItemCard(
    item: ShopItem,
    isSignatureMatch: Boolean,
    isOwned: Boolean,
    isEquipped: Boolean,
    onClick: () -> Unit
) {
    val bgColor = when {
        isEquipped -> SumikkoPink
        isOwned -> SumikkoSky.copy(alpha = 0.55f)
        else -> item.grade.cardTint
    }
    val borderColor = when {
        isEquipped -> SumikkoPinkAccent
        isSignatureMatch -> SumikkoCoinGold
        isOwned -> SumikkoSkyAccent
        else -> item.grade.badgeColor.copy(alpha = 0.55f)
    }

    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        color = bgColor,
        border = BorderStroke(if (isEquipped || isSignatureMatch) 2.dp else 1.2.dp, borderColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(7.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.size(50.dp)) {
                    ItemOverlayDrawer.drawShopThumbnail(this, item.id)
                }

                // Top-left Grade Badge (N / R / U / E / L)
                Surface(
                    modifier = Modifier.align(Alignment.TopStart),
                    shape = RoundedCornerShape(6.dp),
                    color = item.grade.badgeColor
                ) {
                    Text(
                        text = item.grade.code,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                    )
                }

                if (isEquipped) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = "장착 중",
                        tint = SumikkoPinkAccent,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .size(18.dp)
                    )
                } else if (isSignatureMatch) {
                    Surface(
                        modifier = Modifier.align(Alignment.TopEnd),
                        shape = RoundedCornerShape(6.dp),
                        color = SumikkoCoinGold
                    ) {
                        Text(
                            text = "전용",
                            fontSize = 8.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = SumikkoBrown,
                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                        )
                    }
                }
            }

            Text(
                text = item.name,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = SumikkoBrown,
                maxLines = 2,
                lineHeight = 14.sp,
                textAlign = TextAlign.Center,
                overflow = TextOverflow.Ellipsis
            )

            Surface(
                shape = RoundedCornerShape(10.dp),
                color = when {
                    isEquipped -> SumikkoPinkAccent
                    isOwned -> SumikkoMint
                    else -> SumikkoYellow
                },
                border = if (!isOwned) BorderStroke(1.dp, SumikkoCoinGold) else null
            ) {
                Text(
                    text = when {
                        isEquipped -> "착용 중"
                        isOwned -> "착용하기"
                        else -> "🪙 ${item.price}"
                    },
                    fontSize = 11.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = if (isEquipped) Color.White else SumikkoBrown,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                )
            }
        }
    }
}
