package com.jjstudy.app.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jjstudy.app.ui.theme.LocalAppPalette
import com.jjstudy.app.ui.theme.SumikkoCoinGold

/**
 * 모든 화면 최상단에 공통 표시되는 상단 바.
 * - 선택된 앱 테마(스미코구라시 ↔ 치이카와)에 맞춰 배경·테두리·텍스트 컬러가 즉시 전환됨.
 */
@Composable
fun CommonTopBar(
    coins: Int,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    title: String? = null,
    centerContent: (@Composable RowScope.() -> Unit)? = null
) {
    val palette = LocalAppPalette.current
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = palette.topBarBg,
        shadowElevation = 3.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .heightIn(min = 56.dp)
                .padding(horizontal = 10.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Fixed top-left Back button on EVERY screen
            Surface(
                onClick = onBackClick,
                shape = CircleShape,
                color = Color.White,
                border = BorderStroke(1.8.dp, palette.topBarBorder),
                shadowElevation = 1.dp,
                modifier = Modifier.size(40.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "뒤로 가기",
                        tint = palette.textPrimary,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            // Center content (either custom slot or title)
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                if (centerContent != null) {
                    centerContent()
                } else if (title != null) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge,
                        color = palette.textPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                }
            }

            // Top-right Coin badge on EVERY screen
            CoinBadge(coins = coins)
        }
    }
}

@Composable
fun CoinBadge(
    coins: Int,
    modifier: Modifier = Modifier
) {
    val palette = LocalAppPalette.current
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        color = palette.coinBg,
        border = BorderStroke(1.8.dp, palette.coinBorder),
        shadowElevation = 1.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(20.dp)
                    .clip(CircleShape)
                    .background(SumikkoCoinGold),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "C",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = palette.textPrimary
                )
            }
            Spacer(modifier = Modifier.width(5.dp))
            Text(
                text = coins.toString(),
                fontSize = 15.sp,
                fontWeight = FontWeight.ExtraBold,
                color = palette.textPrimary
            )
        }
    }
}
