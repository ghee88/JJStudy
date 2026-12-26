package com.jjstudy.app.ui.hanja

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jjstudy.app.ui.theme.SumikkoBorder
import com.jjstudy.app.ui.theme.SumikkoBrown
import com.jjstudy.app.ui.theme.SumikkoCreamWarm
import com.jjstudy.app.ui.theme.SumikkoPinkAccent
import kotlin.math.hypot

/**
 * 한자 획순(Stroke Order)을 1획부터 마지막 획까지 부드럽게 반복 재생하는 Canvas 애니메이션 컴포넌트.
 */
@Composable
fun HanjaStrokeCanvas(
    characterKey: String,
    strokes: List<List<Pair<Int, Int>>>,
    modifier: Modifier = Modifier
) {
    val strokeCount = strokes.size.coerceAtLeast(1)
    // Pause briefly (1.2 stroke-units) after completing all strokes before looping again
    val totalUnits = strokeCount + 1.2f
    val durationMs = (totalUnits * 650).toInt().coerceIn(1400, 12000)

    key(characterKey) {
        val transition = rememberInfiniteTransition(label = "hanja_stroke_anim")
        val animProgress by transition.animateFloat(
            initialValue = 0f,
            targetValue = totalUnits,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = durationMs, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "stroke_progress"
        )

        val currentStrokeNumber = (animProgress.toInt() + 1).coerceIn(1, strokeCount)

        Surface(
            modifier = modifier,
            shape = RoundedCornerShape(18.dp),
            color = SumikkoCreamWarm,
            border = BorderStroke(1.5.dp, SumikkoBorder)
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(10.dp)
                ) {
                    val w = size.width
                    val h = size.height
                    val side = minOf(w, h)
                    val offsetX = (w - side) / 2f
                    val offsetY = (h - side) / 2f
                    val scale = side / 255f

                    // Calligraphy crosshair dashed guide lines
                    val dash = PathEffect.dashPathEffect(floatArrayOf(8f, 8f), 0f)
                    drawLine(
                        color = SumikkoBorder,
                        start = Offset(w / 2f, 0f),
                        end = Offset(w / 2f, h),
                        strokeWidth = 2f,
                        pathEffect = dash
                    )
                    drawLine(
                        color = SumikkoBorder,
                        start = Offset(0f, h / 2f),
                        end = Offset(w, h / 2f),
                        strokeWidth = 2f,
                        pathEffect = dash
                    )

                    fun toOffset(pt: Pair<Int, Int>): Offset =
                        Offset(offsetX + pt.first * scale, offsetY + pt.second * scale)

                    val strokeWidth = (side * 0.068f).coerceIn(6f, 16f)

                    // 1. Faint ghost guide of all strokes
                    strokes.forEach { pts ->
                        if (pts.size >= 2) {
                            val p = Path().apply {
                                val start = toOffset(pts.first())
                                moveTo(start.x, start.y)
                                for (i in 1 until pts.size) {
                                    val o = toOffset(pts[i])
                                    lineTo(o.x, o.y)
                                }
                            }
                            drawPath(
                                path = p,
                                color = SumikkoBrown.copy(alpha = 0.14f),
                                style = Stroke(width = strokeWidth, cap = StrokeCap.Round, join = StrokeJoin.Round)
                            )
                        }
                    }

                    // 2. Animated completed + active stroke
                    strokes.forEachIndexed { idx, pts ->
                        if (pts.size < 2) return@forEachIndexed
                        val localProgress = (animProgress - idx).coerceIn(0f, 1f)
                        if (localProgress <= 0f) return@forEachIndexed

                        val isCompleted = localProgress >= 0.999f
                        val activeColor = if (isCompleted) SumikkoBrown else SumikkoPinkAccent

                        val offsets = pts.map { toOffset(it) }
                        var totalLen = 0f
                        for (i in 1 until offsets.size) {
                            totalLen += hypot(
                                (offsets[i].x - offsets[i - 1].x).toDouble(),
                                (offsets[i].y - offsets[i - 1].y).toDouble()
                            ).toFloat()
                        }
                        val targetLen = totalLen * localProgress
                        var acc = 0f
                        var tip = offsets.first()

                        val partialPath = Path().apply {
                            moveTo(offsets.first().x, offsets.first().y)
                            for (i in 1 until offsets.size) {
                                val segLen = hypot(
                                    (offsets[i].x - offsets[i - 1].x).toDouble(),
                                    (offsets[i].y - offsets[i - 1].y).toDouble()
                                ).toFloat()
                                if (acc + segLen <= targetLen || isCompleted) {
                                    lineTo(offsets[i].x, offsets[i].y)
                                    tip = offsets[i]
                                    acc += segLen
                                } else {
                                    val remain = (targetLen - acc).coerceAtLeast(0f)
                                    val ratio = if (segLen > 0f) remain / segLen else 0f
                                    val nx = offsets[i - 1].x + (offsets[i].x - offsets[i - 1].x) * ratio
                                    val ny = offsets[i - 1].y + (offsets[i].y - offsets[i - 1].y) * ratio
                                    lineTo(nx, ny)
                                    tip = Offset(nx, ny)
                                    break
                                }
                            }
                        }

                        drawPath(
                            path = partialPath,
                            color = activeColor,
                            style = Stroke(width = strokeWidth, cap = StrokeCap.Round, join = StrokeJoin.Round)
                        )

                        // Moving brush tip highlight on currently-drawing stroke
                        if (!isCompleted) {
                            drawCircle(
                                color = Color.White,
                                radius = strokeWidth * 0.62f,
                                center = tip
                            )
                            drawCircle(
                                color = SumikkoPinkAccent,
                                radius = strokeWidth * 0.42f,
                                center = tip
                            )
                        }
                    }
                }

                // Stroke progress pill at bottom-right
                Surface(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(6.dp),
                    shape = RoundedCornerShape(8.dp),
                    color = Color.White.copy(alpha = 0.9f),
                    border = BorderStroke(1.dp, SumikkoBorder)
                ) {
                    Text(
                        text = "$currentStrokeNumber/${strokeCount}획",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = SumikkoBrown,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }
        }
    }
}
