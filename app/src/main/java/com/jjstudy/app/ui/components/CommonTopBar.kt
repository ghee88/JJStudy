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
import com.jjstudy.app.ui.theme.SumikkoBorder
import com.jjstudy.app.ui.theme.SumikkoBrown
import com.jjstudy.app.ui.theme.SumikkoCoinGold
import com.jjstudy.app.ui.theme.SumikkoCoinGoldDark
import com.jjstudy.app.ui.theme.SumikkoCream
import com.jjstudy.app.ui.theme.SumikkoYellow

/**
 * 모든 화면 최상단에 공통 표시되는 상단 바.
 * - 좌상단: 뒤로 가기 버튼 고정
 * - 중앙: 타이틀 또는 커스텀 슬롯 (종목 버튼/타이틀/설정 버튼 등)
 * - 우상단: 보유 코인 수 상시 표시
 */
@Composable
fun CommonTopBar(
    coins: Int,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    title: String? = null,
    centerContent: (@Composable RowScope.() -> Unit)? = null
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = SumikkoCream.copy(alpha = 0.92f),
        shadowElevation = 2.dp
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
                border = BorderStroke(1.5.dp, SumikkoBorder),
                shadowElevation = 1.dp,
                modifier = Modifier.size(40.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "뒤로 가기",
                        tint = SumikkoBrown,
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
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        color = SumikkoYellow,
        border = BorderStroke(1.5.dp, SumikkoCoinGoldDark.copy(alpha = 0.55f)),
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
                    color = SumikkoBrown
                )
            }
            Spacer(modifier = Modifier.width(5.dp))
            Text(
                text = coins.toString(),
                fontSize = 15.sp,
                fontWeight = FontWeight.ExtraBold,
                color = SumikkoBrown
            )
        }
    }
}
