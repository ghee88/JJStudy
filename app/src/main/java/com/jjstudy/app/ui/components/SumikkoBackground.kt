package com.jjstudy.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import com.jjstudy.app.ui.theme.SumikkoCream
import com.jjstudy.app.ui.theme.SumikkoMint
import com.jjstudy.app.ui.theme.SumikkoPink
import com.jjstudy.app.ui.theme.SumikkoSky
import com.jjstudy.app.ui.theme.SumikkoYellow

/**
 * 스미코구라시 감성의 파스텔 도트 & 구석(코너) 장식 배경.
 */
@Composable
fun SumikkoBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(SumikkoCream)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            // Soft corner pastel blobs ("구석" 느낌)
            drawCircle(
                color = SumikkoMint.copy(alpha = 0.55f),
                radius = size.width * 0.42f,
                center = Offset(0f, 0f)
            )
            drawCircle(
                color = SumikkoPink.copy(alpha = 0.45f),
                radius = size.width * 0.36f,
                center = Offset(size.width, size.height * 0.14f)
            )
            drawCircle(
                color = SumikkoSky.copy(alpha = 0.50f),
                radius = size.width * 0.44f,
                center = Offset(size.width * 0.08f, size.height)
            )
            drawCircle(
                color = SumikkoYellow.copy(alpha = 0.45f),
                radius = size.width * 0.38f,
                center = Offset(size.width, size.height * 0.94f)
            )

            // Subtle pastel polka dots
            val step = 72f
            var y = 36f
            var row = 0
            while (y < size.height) {
                var x = if (row % 2 == 0) 36f else 72f
                while (x < size.width) {
                    drawCircle(
                        color = Color(0xFFEBDCCB).copy(alpha = 0.28f),
                        radius = 4.5f,
                        center = Offset(x, y)
                    )
                    x += step
                }
                y += step
                row++
            }
        }
        content()
    }
}
