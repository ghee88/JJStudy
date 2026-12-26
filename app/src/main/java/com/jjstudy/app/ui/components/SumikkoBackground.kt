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
import androidx.compose.ui.graphics.Path
import com.jjstudy.app.ui.theme.AppTheme
import com.jjstudy.app.ui.theme.ChiikawaCream
import com.jjstudy.app.ui.theme.ChiikawaPink
import com.jjstudy.app.ui.theme.ChiikawaPinkAccent
import com.jjstudy.app.ui.theme.ChiikawaSky
import com.jjstudy.app.ui.theme.ChiikawaYellow
import com.jjstudy.app.ui.theme.LocalAppTheme
import com.jjstudy.app.ui.theme.SumikkoCream
import com.jjstudy.app.ui.theme.SumikkoMint
import com.jjstudy.app.ui.theme.SumikkoPink
import com.jjstudy.app.ui.theme.SumikkoSky
import com.jjstudy.app.ui.theme.SumikkoYellow

/**
 * 선택된 앱 테마(스미코구라시 ↔ 치이카와)에 맞춰 분위기가 바뀌는 공통 배경.
 */
@Composable
fun SumikkoBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val appTheme = LocalAppTheme.current
    val bgColor = if (appTheme == AppTheme.CHIIKAWA) ChiikawaCream else SumikkoCream

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(bgColor)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            if (appTheme == AppTheme.SUMIKKO) {
                // 스미코구라시: 포근한 구석 코너 블롭 + 파스텔 도트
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
            } else {
                // 치이카와: 솜사탕 핑크 + 하치와레 하늘 + 우사기 레몬 구름 & 반짝이 별/하트 패턴!
                drawCircle(
                    color = ChiikawaPink.copy(alpha = 0.62f),
                    radius = size.width * 0.46f,
                    center = Offset(size.width * 0.12f, size.height * 0.04f)
                )
                drawCircle(
                    color = ChiikawaSky.copy(alpha = 0.58f),
                    radius = size.width * 0.44f,
                    center = Offset(size.width * 0.92f, size.height * 0.16f)
                )
                drawCircle(
                    color = ChiikawaYellow.copy(alpha = 0.55f),
                    radius = size.width * 0.48f,
                    center = Offset(size.width * 0.15f, size.height * 0.92f)
                )
                drawCircle(
                    color = ChiikawaPink.copy(alpha = 0.48f),
                    radius = size.width * 0.40f,
                    center = Offset(size.width * 0.95f, size.height * 0.86f)
                )

                // Cute floating 4-point sparkles across background
                val step = 110f
                var y = 55f
                var row = 0
                while (y < size.height) {
                    var x = if (row % 2 == 0) 45f else 100f
                    while (x < size.width) {
                        val r = 7.5f
                        val star = Path().apply {
                            moveTo(x, y - r)
                            quadraticTo(x, y, x + r, y)
                            quadraticTo(x, y, x, y + r)
                            quadraticTo(x, y, x - r, y)
                            quadraticTo(x, y, x, y - r)
                            close()
                        }
                        drawPath(
                            path = star,
                            color = if ((row + x.toInt()) % 2 == 0) {
                                ChiikawaPinkAccent.copy(alpha = 0.22f)
                            } else {
                                Color(0xFFFFD54F).copy(alpha = 0.28f)
                            }
                        )
                        x += step
                    }
                    y += step
                    row++
                }
            }
        }
        content()
    }
}
