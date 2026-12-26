package com.jjstudy.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import com.jjstudy.app.ui.theme.AppTheme
import com.jjstudy.app.ui.theme.LocalAppTheme
import com.jjstudy.app.ui.theme.SumikkoCream
import com.jjstudy.app.ui.theme.SumikkoMint
import com.jjstudy.app.ui.theme.SumikkoPink
import com.jjstudy.app.ui.theme.SumikkoSky
import com.jjstudy.app.ui.theme.SumikkoYellow

/**
 * 선택된 앱 테마(스미코구라시 ↔ 치이카와)에 맞춰 분위기가 확 달라지는 공통 배경.
 * - 스미코구라시: 포근한 크림 + 구석 코너 파스텔 블롭 + 베이지 도트
 * - 치이카와: 하치와레 맑은 하늘 → 딸기우유 핑크 → 우사기 레몬 그라데이션 + 뭉게구름 + 초원 언덕 + 반짝이 별/하트
 */
@Composable
fun SumikkoBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val appTheme = LocalAppTheme.current
    val bgBrush = if (appTheme == AppTheme.CHIIKAWA) {
        Brush.verticalGradient(
            colors = listOf(
                Color(0xFFCDEEFF), // 상단: 하치와레 맑은 파스텔 하늘
                Color(0xFFFFE6F2), // 중앙: 치이카와 딸기우유 핑크
                Color(0xFFFFF5CC)  // 하단: 우사기 포근한 레몬 크림
            )
        )
    } else {
        Brush.verticalGradient(
            colors = listOf(SumikkoCream, SumikkoCream)
        )
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(bgBrush)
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
                // 치이카와: 둥실둥실 뭉게구름 (상단/중단)
                fun drawCloud(cx: Float, cy: Float, scale: Float, alpha: Float) {
                    val c = Color.White.copy(alpha = alpha)
                    drawCircle(c, radius = 34f * scale, center = Offset(cx - 34f * scale, cy + 8f * scale))
                    drawCircle(c, radius = 44f * scale, center = Offset(cx, cy - 6f * scale))
                    drawCircle(c, radius = 36f * scale, center = Offset(cx + 38f * scale, cy + 6f * scale))
                    drawCircle(c, radius = 26f * scale, center = Offset(cx + 62f * scale, cy + 16f * scale))
                }
                drawCloud(size.width * 0.18f, size.height * 0.11f, 1.25f, 0.78f)
                drawCloud(size.width * 0.82f, size.height * 0.19f, 1.05f, 0.72f)
                drawCloud(size.width * 0.14f, size.height * 0.48f, 0.85f, 0.55f)
                drawCloud(size.width * 0.86f, size.height * 0.62f, 0.95f, 0.55f)

                // 하단 파스텔 초원 언덕 (치이카와 오프닝 들판 감성!)
                val hillBack = Path().apply {
                    moveTo(0f, size.height * 0.88f)
                    quadraticTo(
                        size.width * 0.28f, size.height * 0.79f,
                        size.width * 0.62f, size.height * 0.87f
                    )
                    quadraticTo(
                        size.width * 0.85f, size.height * 0.92f,
                        size.width, size.height * 0.84f
                    )
                    lineTo(size.width, size.height)
                    lineTo(0f, size.height)
                    close()
                }
                drawPath(hillBack, color = Color(0xFFC8F2D6).copy(alpha = 0.65f))

                val hillFront = Path().apply {
                    moveTo(0f, size.height * 0.93f)
                    quadraticTo(
                        size.width * 0.35f, size.height * 0.87f,
                        size.width * 0.72f, size.height * 0.92f
                    )
                    quadraticTo(
                        size.width * 0.88f, size.height * 0.95f,
                        size.width, size.height * 0.90f
                    )
                    lineTo(size.width, size.height)
                    lineTo(0f, size.height)
                    close()
                }
                drawPath(hillFront, color = Color(0xFFB3EBC6).copy(alpha = 0.70f))

                // 반짝이 별 & 귀여운 미니 하트 패턴
                val step = 104f
                var y = 64f
                var row = 0
                while (y < size.height * 0.85f) {
                    var x = if (row % 2 == 0) 44f else 96f
                    var col = 0
                    while (x < size.width) {
                        if ((row + col) % 3 == 0) {
                            // 미니 핑크 하트
                            val s = 6.5f
                            val heart = Path().apply {
                                moveTo(x, y + s * 0.85f)
                                cubicTo(x - s * 1.3f, y + s * 0.1f, x - s * 1.1f, y - s * 1.0f, x, y - s * 0.35f)
                                cubicTo(x + s * 1.1f, y - s * 1.0f, x + s * 1.3f, y + s * 0.1f, x, y + s * 0.85f)
                                close()
                            }
                            drawPath(heart, color = Color(0xFFFF7EB6).copy(alpha = 0.32f))
                        } else {
                            // 4각 반짝이 별
                            val r = 8.5f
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
                                color = if ((row + col) % 2 == 0) {
                                    Color(0xFFFFC107).copy(alpha = 0.42f)
                                } else {
                                    Color(0xFF56B0F5).copy(alpha = 0.30f)
                                }
                            )
                        }
                        x += step
                        col++
                    }
                    y += step
                    row++
                }
            }
        }
        content()
    }
}
