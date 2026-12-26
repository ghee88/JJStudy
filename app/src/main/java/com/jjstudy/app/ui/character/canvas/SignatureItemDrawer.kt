package com.jjstudy.app.ui.character.canvas

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import com.jjstudy.app.data.catalog.ShopCatalog
import com.jjstudy.app.domain.model.ItemCategory
import com.jjstudy.app.domain.model.SumikkoCharacterId
import com.jjstudy.app.ui.theme.SumikkoBrown

/**
 * 5개 캐릭터 테마 × 7개 카테고리 × 5종 = 175종 캐릭터 전용 특색 아이템 드로어.
 * 각 캐릭터(시로쿠마/펭귄?/돈카츠/네코/토카게)의 고유 모티프가 확연히 드러나도록 그립니다.
 */
object SignatureItemDrawer {

    private fun stroke(unit: Float, w: Float = 0.028f) =
        Stroke(width = unit * w, cap = StrokeCap.Round, join = StrokeJoin.Round)

    fun isSignature(itemId: String?): Boolean = itemId?.startsWith("sig_") == true

    private fun variantOf(itemId: String): Int = itemId.substringAfterLast("_").toIntOrNull() ?: 1

    /**
     * 이마에 딱 밀착되는 머리띠(하치마키) 공통 드로어 (제초 5급 합격 머리띠, 라멘 부타 머리띠 등).
     * 캐릭터 정수리(cy - 0.40u)와 눈(cy - 0.14u) 사이 이마 라인(cy - 0.27u)에 곡선으로 자연스럽게 감깁니다.
     */
    private fun drawForeheadBand(
        scope: DrawScope,
        cx: Float,
        cy: Float,
        unit: Float,
        bandColor: Color,
        emblemColor: Color,
        outline: Stroke
    ) {
        val bandTop = cy - unit * 0.31f
        val bandBot = cy - unit * 0.23f
        val bandPath = Path().apply {
            moveTo(cx - unit * 0.33f, bandTop + unit * 0.03f)
            quadraticTo(cx, bandTop - unit * 0.02f, cx + unit * 0.33f, bandTop + unit * 0.03f)
            lineTo(cx + unit * 0.35f, bandBot + unit * 0.02f)
            quadraticTo(cx, bandBot - unit * 0.03f, cx - unit * 0.35f, bandBot + unit * 0.02f)
            close()
        }
        scope.drawPath(bandPath, bandColor)
        scope.drawPath(bandPath, SumikkoBrown, style = Stroke(unit * 0.022f, cap = StrokeCap.Round, join = StrokeJoin.Round))
        // 오른쪽 뒤로 살짝 나부끼는 매듭 꼬리
        val tail1 = Path().apply {
            moveTo(cx + unit * 0.33f, bandTop + unit * 0.04f)
            lineTo(cx + unit * 0.45f, bandTop - unit * 0.01f)
            lineTo(cx + unit * 0.43f, bandBot)
            close()
        }
        val tail2 = Path().apply {
            moveTo(cx + unit * 0.33f, bandBot)
            lineTo(cx + unit * 0.44f, bandBot + unit * 0.07f)
            lineTo(cx + unit * 0.38f, bandBot + unit * 0.09f)
            close()
        }
        scope.drawPath(tail1, bandColor)
        scope.drawPath(tail1, SumikkoBrown, style = Stroke(unit * 0.018f))
        scope.drawPath(tail2, bandColor)
        scope.drawPath(tail2, SumikkoBrown, style = Stroke(unit * 0.018f))
        // 중앙 엠블럼 / 합격 메달 포인트
        scope.drawCircle(emblemColor, unit * 0.042f, Offset(cx, (bandTop + bandBot) * 0.5f - unit * 0.01f))
        scope.drawCircle(SumikkoBrown, unit * 0.042f, Offset(cx, (bandTop + bandBot) * 0.5f - unit * 0.01f), style = Stroke(unit * 0.016f))
    }

    /**
     * 머리 윗부분을 포근하게 감싸는 파자마 후드 공통 드로어 (치이카와/하치와레/우사기 파자마 파티즈 후드).
     * 정수리(cy - 0.40u) 위에 붕 뜨지 않고 이마 라인(cy - 0.24u)까지 쏙 눌러쓴 형태로 밀착됩니다.
     */
    private fun drawPajamaHood(
        scope: DrawScope,
        cx: Float,
        cy: Float,
        unit: Float,
        hoodColor: Color,
        trimColor: Color,
        outline: Stroke
    ) {
        val hoodPath = Path().apply {
            moveTo(cx - unit * 0.35f, cy - unit * 0.22f)
            cubicTo(
                cx - unit * 0.37f, cy - unit * 0.43f,
                cx - unit * 0.18f, cy - unit * 0.47f,
                cx, cy - unit * 0.47f
            )
            cubicTo(
                cx + unit * 0.18f, cy - unit * 0.47f,
                cx + unit * 0.37f, cy - unit * 0.43f,
                cx + unit * 0.35f, cy - unit * 0.22f
            )
            quadraticTo(cx, cy - unit * 0.29f, cx - unit * 0.35f, cy - unit * 0.22f)
            close()
        }
        scope.drawPath(hoodPath, hoodColor)
        scope.drawPath(hoodPath, SumikkoBrown, style = outline)
        // 이마 앞쪽 부드러운 후드 테두리 리브 라인
        val trim = Path().apply {
            moveTo(cx - unit * 0.34f, cy - unit * 0.23f)
            quadraticTo(cx, cy - unit * 0.30f, cx + unit * 0.34f, cy - unit * 0.23f)
        }
        scope.drawPath(trim, trimColor, style = Stroke(unit * 0.032f, cap = StrokeCap.Round))
        // 꼭대기 몽실몽실 폼폼
        scope.drawCircle(trimColor, unit * 0.068f, Offset(cx, cy - unit * 0.49f))
        scope.drawCircle(SumikkoBrown, unit * 0.068f, Offset(cx, cy - unit * 0.49f), style = Stroke(unit * 0.022f))
    }

    /**
     * 머리 곡선을 따라 감기는 아치형 헤어밴드(머리띠) 베이스.
     */
    private fun drawHeadbandArch(scope: DrawScope, cx: Float, cy: Float, unit: Float, color: Color) {
        scope.drawArc(
            color = color,
            startAngle = 195f,
            sweepAngle = 150f,
            useCenter = false,
            topLeft = Offset(cx - unit * 0.34f, cy - unit * 0.41f),
            size = Size(unit * 0.68f, unit * 0.34f),
            style = Stroke(width = unit * 0.042f, cap = StrokeCap.Round)
        )
    }

    fun drawHat(scope: DrawScope, itemId: String, cx: Float, cy: Float, unit: Float) {
        val item = ShopCatalog.itemById(itemId) ?: return
        val hatY = cy - unit * 0.39f
        val outline = stroke(unit)
        val v = variantOf(item.id)
        val owner = item.signatureCharacterId

        when {
            // Variant 1: 캐릭터 고유 미니 헤드 소품 / 이마 머리띠 / 파자마 후드
            v == 1 -> when (owner) {
                SumikkoCharacterId.SHIROKUMA -> {
                    scope.drawRoundRect(item.primaryColor, Offset(cx - unit * 0.26f, hatY - unit * 0.08f), Size(unit * 0.52f, unit * 0.14f), CornerRadius(unit * 0.06f, unit * 0.06f))
                    scope.drawRoundRect(SumikkoBrown, Offset(cx - unit * 0.26f, hatY - unit * 0.08f), Size(unit * 0.52f, unit * 0.14f), CornerRadius(unit * 0.06f, unit * 0.06f), style = outline)
                    listOf(-0.15f, 0f, 0.15f).forEach { dx -> scope.drawCircle(item.secondaryColor, unit * 0.026f, Offset(cx + unit * dx, hatY - unit * 0.01f)) }
                }
                SumikkoCharacterId.PENGUIN -> {
                    // 오이 슬라이스 핀
                    scope.drawCircle(item.primaryColor, unit * 0.13f, Offset(cx + unit * 0.22f, cy - unit * 0.33f))
                    scope.drawCircle(item.secondaryColor, unit * 0.088f, Offset(cx + unit * 0.22f, cy - unit * 0.33f))
                    scope.drawCircle(SumikkoBrown, unit * 0.13f, Offset(cx + unit * 0.22f, cy - unit * 0.33f), style = Stroke(unit * 0.022f))
                }
                SumikkoCharacterId.TONKATSU -> {
                    // 양배추 잎 모자
                    for (i in -2..2) {
                        scope.drawCircle(item.primaryColor, unit * 0.105f, Offset(cx + i * unit * 0.095f, hatY - unit * 0.02f))
                        scope.drawCircle(SumikkoBrown, unit * 0.105f, Offset(cx + i * unit * 0.095f, hatY - unit * 0.02f), style = Stroke(unit * 0.018f))
                    }
                }
                SumikkoCharacterId.NEKO -> {
                    // 파랑 생선 머리핀 (오른쪽 관자놀이 밀착)
                    val fx = cx + unit * 0.22f; val fy = cy - unit * 0.32f
                    scope.drawOval(item.primaryColor, Offset(fx - unit * 0.11f, fy - unit * 0.055f), Size(unit * 0.22f, unit * 0.11f))
                    scope.drawOval(SumikkoBrown, Offset(fx - unit * 0.11f, fy - unit * 0.055f), Size(unit * 0.22f, unit * 0.11f), style = Stroke(unit * 0.02f))
                    scope.drawCircle(SumikkoBrown, unit * 0.016f, Offset(fx - unit * 0.05f, fy))
                }
                SumikkoCharacterId.CHIIKAWA -> {
                    // 제초 5급 합격 머리띠 (이마에 밀착되는 하치마키!)
                    drawForeheadBand(scope, cx, cy, unit, item.primaryColor, item.secondaryColor, outline)
                }
                SumikkoCharacterId.HACHIWARE, SumikkoCharacterId.USAGI -> {
                    // 하늘 파자마 후드 / 파자마 파티즈 옐로우후드 (머리에 쏙 눌러쓴 후드!)
                    drawPajamaHood(scope, cx, cy, unit, item.primaryColor, item.secondaryColor, outline)
                }
                SumikkoCharacterId.MOMONGA -> {
                    // 귀여워해 줘 하트 머리핀 (오른쪽 머리에 밀착)
                    val hx = cx + unit * 0.22f; val hy = cy - unit * 0.32f
                    val heart = Path().apply {
                        val r = unit * 0.095f
                        moveTo(hx, hy + r * 0.75f)
                        cubicTo(hx - r * 1.15f, hy + r * 0.1f, hx - r * 0.9f, hy - r * 0.95f, hx, hy - r * 0.3f)
                        cubicTo(hx + r * 0.9f, hy - r * 0.95f, hx + r * 1.15f, hy + r * 0.1f, hx, hy + r * 0.75f)
                        close()
                    }
                    scope.drawPath(heart, item.primaryColor)
                    scope.drawPath(heart, SumikkoBrown, style = Stroke(unit * 0.02f))
                }
                SumikkoCharacterId.RAKKO -> {
                    // 라멘 부타 머리띠 (이마에 밀착되는 하치마키 + 빨간 포인트!)
                    drawForeheadBand(scope, cx, cy, unit, item.primaryColor, item.secondaryColor, outline)
                }
                else -> {
                    // 물방울 핀 (오른쪽 머리에 밀착)
                    val px = cx + unit * 0.22f; val py = cy - unit * 0.33f
                    val drop = Path().apply {
                        moveTo(px, py - unit * 0.14f)
                        cubicTo(px + unit * 0.12f, py + unit * 0.01f, px + unit * 0.09f, py + unit * 0.10f, px, py + unit * 0.10f)
                        cubicTo(px - unit * 0.09f, py + unit * 0.10f, px - unit * 0.12f, py + unit * 0.01f, px, py - unit * 0.14f)
                        close()
                    }
                    scope.drawPath(drop, item.primaryColor)
                    scope.drawPath(drop, SumikkoBrown, style = Stroke(unit * 0.022f))
                    scope.drawCircle(Color.White, unit * 0.024f, Offset(px - unit * 0.025f, py + unit * 0.01f))
                }
            }

            // Variant 2: U등급 특색 모자 / 머리띠 / 후드
            v == 2 -> when (owner) {
                SumikkoCharacterId.SHIROKUMA -> {
                    // 찻잔 모자
                    scope.drawRoundRect(item.primaryColor, Offset(cx - unit * 0.19f, hatY - unit * 0.16f), Size(unit * 0.38f, unit * 0.22f), CornerRadius(unit * 0.08f, unit * 0.08f))
                    scope.drawArc(SumikkoBrown, -90f, 180f, false, Offset(cx + unit * 0.15f, hatY - unit * 0.12f), Size(unit * 0.13f, unit * 0.13f), style = outline)
                    scope.drawRoundRect(SumikkoBrown, Offset(cx - unit * 0.19f, hatY - unit * 0.16f), Size(unit * 0.38f, unit * 0.22f), CornerRadius(unit * 0.08f, unit * 0.08f), style = outline)
                }
                SumikkoCharacterId.PENGUIN -> {
                    // 물음표(?) 머리띠
                    drawHeadbandArch(scope, cx, cy, unit, item.secondaryColor)
                    scope.drawCircle(item.primaryColor, unit * 0.10f, Offset(cx, cy - unit * 0.49f))
                    scope.drawCircle(SumikkoBrown, unit * 0.10f, Offset(cx, cy - unit * 0.49f), style = Stroke(unit * 0.022f))
                    scope.drawCircle(Color.White, unit * 0.032f, Offset(cx, cy - unit * 0.49f))
                }
                SumikkoCharacterId.TONKATSU -> {
                    // 새우튀김 꼬리 핀 (오른쪽 머리에 밀착)
                    val tx = cx + unit * 0.20f; val ty = cy - unit * 0.33f
                    val fin = Path().apply {
                        moveTo(tx - unit * 0.06f, ty + unit * 0.04f)
                        lineTo(tx - unit * 0.12f, ty - unit * 0.14f)
                        lineTo(tx + unit * 0.02f, ty - unit * 0.05f)
                        lineTo(tx + unit * 0.12f, ty - unit * 0.14f)
                        lineTo(tx + unit * 0.06f, ty + unit * 0.04f)
                        close()
                    }
                    scope.drawPath(fin, item.secondaryColor)
                    scope.drawPath(fin, SumikkoBrown, style = Stroke(unit * 0.022f))
                }
                SumikkoCharacterId.NEKO -> {
                    // 털실 뭉치 모자
                    scope.drawCircle(item.primaryColor, unit * 0.17f, Offset(cx, hatY - unit * 0.06f))
                    scope.drawCircle(SumikkoBrown, unit * 0.17f, Offset(cx, hatY - unit * 0.06f), style = outline)
                    scope.drawLine(item.secondaryColor, Offset(cx - unit * 0.11f, hatY - unit * 0.13f), Offset(cx + unit * 0.11f, hatY + unit * 0.01f), unit * 0.024f)
                }
                SumikkoCharacterId.CHIIKAWA -> {
                    // 파자마 파티즈 핑크후드 (머리에 쏙 눌러쓴 후드!)
                    drawPajamaHood(scope, cx, cy, unit, item.primaryColor, item.secondaryColor, outline)
                }
                SumikkoCharacterId.HACHIWARE -> {
                    // 리본 기타리스트 베레모
                    scope.drawOval(item.primaryColor, Offset(cx - unit * 0.33f, hatY - unit * 0.11f), Size(unit * 0.66f, unit * 0.21f))
                    scope.drawOval(SumikkoBrown, Offset(cx - unit * 0.33f, hatY - unit * 0.11f), Size(unit * 0.66f, unit * 0.21f), style = outline)
                    scope.drawCircle(item.secondaryColor, unit * 0.055f, Offset(cx + unit * 0.16f, hatY - unit * 0.02f))
                    scope.drawCircle(SumikkoBrown, unit * 0.055f, Offset(cx + unit * 0.16f, hatY - unit * 0.02f), style = Stroke(unit * 0.018f))
                }
                SumikkoCharacterId.USAGI -> {
                    // 야하~ 번개 머리띠 (아치 머리띠 + 좌우 노란 번개 포인트!)
                    drawHeadbandArch(scope, cx, cy, unit, item.secondaryColor)
                    listOf(-unit * 0.18f, unit * 0.18f).forEach { dx ->
                        val bolt = Path().apply {
                            moveTo(cx + dx, cy - unit * 0.39f)
                            lineTo(cx + dx - unit * 0.05f, cy - unit * 0.49f)
                            lineTo(cx + dx + unit * 0.02f, cy - unit * 0.49f)
                            lineTo(cx + dx - unit * 0.02f, cy - unit * 0.57f)
                            lineTo(cx + dx + unit * 0.07f, cy - unit * 0.46f)
                            lineTo(cx + dx, cy - unit * 0.46f)
                            close()
                        }
                        scope.drawPath(bolt, item.primaryColor)
                        scope.drawPath(bolt, SumikkoBrown, style = Stroke(unit * 0.018f))
                    }
                }
                SumikkoCharacterId.MOMONGA -> {
                    // 꼬마 악마 뿔 머리띠 (아치 머리띠 + 보라색 작은 악마 뿔!)
                    drawHeadbandArch(scope, cx, cy, unit, item.primaryColor)
                    listOf(-1f, 1f).forEach { dir ->
                        val horn = Path().apply {
                            moveTo(cx + dir * unit * 0.12f, cy - unit * 0.39f)
                            quadraticTo(cx + dir * unit * 0.24f, cy - unit * 0.49f, cx + dir * unit * 0.17f, cy - unit * 0.56f)
                            quadraticTo(cx + dir * unit * 0.11f, cy - unit * 0.47f, cx + dir * unit * 0.21f, cy - unit * 0.37f)
                            close()
                        }
                        scope.drawPath(horn, item.primaryColor)
                        scope.drawPath(horn, SumikkoBrown, style = Stroke(unit * 0.02f))
                    }
                }
                SumikkoCharacterId.RAKKO -> {
                    // 딸기 파르페 모자 (크림 컵 + 빨간 딸기!)
                    scope.drawRoundRect(item.secondaryColor, Offset(cx - unit * 0.19f, hatY - unit * 0.12f), Size(unit * 0.38f, unit * 0.18f), CornerRadius(unit * 0.07f, unit * 0.07f))
                    scope.drawRoundRect(SumikkoBrown, Offset(cx - unit * 0.19f, hatY - unit * 0.12f), Size(unit * 0.38f, unit * 0.18f), CornerRadius(unit * 0.07f, unit * 0.07f), style = outline)
                    scope.drawCircle(Color.White, unit * 0.12f, Offset(cx, hatY - unit * 0.14f))
                    scope.drawCircle(Color(0xFFFF5252), unit * 0.075f, Offset(cx, hatY - unit * 0.22f))
                    scope.drawCircle(SumikkoBrown, unit * 0.075f, Offset(cx, hatY - unit * 0.22f), style = Stroke(unit * 0.018f))
                }
                else -> {
                    // 아기 공룡 볏 모자
                    listOf(-0.18f, 0f, 0.18f).forEach { dx ->
                        val spike = Path().apply {
                            moveTo(cx + unit * dx - unit * 0.08f, hatY + unit * 0.03f)
                            lineTo(cx + unit * dx, hatY - unit * 0.17f)
                            lineTo(cx + unit * dx + unit * 0.08f, hatY + unit * 0.03f)
                            close()
                        }
                        scope.drawPath(spike, item.primaryColor)
                        scope.drawPath(spike, SumikkoBrown, style = Stroke(unit * 0.022f))
                    }
                }
            }

            // Variant 3: 캐릭터별 고유 E등급 모자/리본/연잎/게머리띠
            v == 3 && owner == SumikkoCharacterId.CHIIKAWA -> {
                // 게 껍데기 핑크 머리띠 (아치 머리띠 + 귀여운 빨간 꽃게 집게!)
                drawHeadbandArch(scope, cx, cy, unit, item.primaryColor)
                listOf(-1f, 1f).forEach { dir ->
                    scope.drawCircle(item.primaryColor, unit * 0.085f, Offset(cx + dir * unit * 0.18f, cy - unit * 0.47f))
                    scope.drawCircle(SumikkoBrown, unit * 0.085f, Offset(cx + dir * unit * 0.18f, cy - unit * 0.47f), style = Stroke(unit * 0.02f))
                }
            }

            v == 3 && owner == SumikkoCharacterId.SHIROKUMA -> {
                // 후로시키 도트 리본 (오른쪽 머리에 밀착되는 큼직한 핑크 도트 리본!)
                val rx = cx + unit * 0.18f; val ry = cy - unit * 0.35f; val r = unit * 0.15f
                val leftLoop = Path().apply {
                    moveTo(rx, ry)
                    cubicTo(rx - r * 1.2f, ry - r * 0.9f, rx - r * 1.2f, ry + r * 0.9f, rx, ry)
                    close()
                }
                val rightLoop = Path().apply {
                    moveTo(rx, ry)
                    cubicTo(rx + r * 1.2f, ry - r * 0.9f, rx + r * 1.2f, ry + r * 0.9f, rx, ry)
                    close()
                }
                scope.drawPath(leftLoop, item.primaryColor); scope.drawPath(rightLoop, item.primaryColor)
                scope.drawPath(leftLoop, SumikkoBrown, style = Stroke(unit * 0.022f))
                scope.drawPath(rightLoop, SumikkoBrown, style = Stroke(unit * 0.022f))
                scope.drawCircle(item.secondaryColor, unit * 0.025f, Offset(rx - r * 0.55f, ry))
                scope.drawCircle(item.secondaryColor, unit * 0.025f, Offset(rx + r * 0.55f, ry))
                scope.drawCircle(item.primaryColor, unit * 0.042f, Offset(rx, ry))
                scope.drawCircle(SumikkoBrown, unit * 0.042f, Offset(rx, ry), style = Stroke(unit * 0.02f))
            }

            v == 3 && owner == SumikkoCharacterId.PENGUIN -> {
                // 연잎 우산 모자 (넓은 연잎 + 잎맥 + 물방울!)
                scope.drawOval(item.primaryColor, Offset(cx - unit * 0.39f, hatY - unit * 0.08f), Size(unit * 0.78f, unit * 0.18f))
                scope.drawOval(SumikkoBrown, Offset(cx - unit * 0.39f, hatY - unit * 0.08f), Size(unit * 0.78f, unit * 0.18f), style = outline)
                scope.drawLine(item.secondaryColor, Offset(cx - unit * 0.24f, hatY + unit * 0.01f), Offset(cx + unit * 0.24f, hatY + unit * 0.01f), unit * 0.018f)
                scope.drawLine(item.secondaryColor, Offset(cx, hatY - unit * 0.06f), Offset(cx, hatY + unit * 0.08f), unit * 0.018f)
                scope.drawCircle(Color(0xFF81D4FA), unit * 0.036f, Offset(cx + unit * 0.18f, hatY - unit * 0.03f))
            }

            v == 4 && owner == SumikkoCharacterId.SHIROKUMA -> {
                // 북극 솜방울 털모자 (머리에 쏙 눌러쓴 겨울 니트 비니!)
                drawPajamaHood(scope, cx, cy, unit, item.primaryColor, item.secondaryColor, outline)
            }

            v == 4 && owner == SumikkoCharacterId.TONKATSU -> {
                // 황금 셰프 토크 (봉긋한 요리사 모자!)
                scope.drawRoundRect(item.primaryColor, Offset(cx - unit * 0.22f, hatY - unit * 0.06f), Size(unit * 0.44f, unit * 0.14f), CornerRadius(unit * 0.04f, unit * 0.04f))
                scope.drawCircle(item.primaryColor, unit * 0.125f, Offset(cx - unit * 0.12f, hatY - unit * 0.12f))
                scope.drawCircle(item.primaryColor, unit * 0.145f, Offset(cx, hatY - unit * 0.16f))
                scope.drawCircle(item.primaryColor, unit * 0.125f, Offset(cx + unit * 0.12f, hatY - unit * 0.12f))
                scope.drawRoundRect(SumikkoBrown, Offset(cx - unit * 0.22f, hatY - unit * 0.06f), Size(unit * 0.44f, unit * 0.14f), CornerRadius(unit * 0.04f, unit * 0.04f), style = outline)
                scope.drawRect(item.secondaryColor, Offset(cx - unit * 0.21f, hatY + unit * 0.01f), Size(unit * 0.42f, unit * 0.04f))
            }

            v == 4 && owner == SumikkoCharacterId.TOKAGE -> {
                // 바다 불가사리 핀 (오른쪽 머리에 밀착되는 별 불가사리!)
                val sx = cx + unit * 0.22f; val sy = cy - unit * 0.33f
                val star = Path()
                for (i in 0 until 10) {
                    val ang = -Math.PI / 2.0 + i * Math.PI / 5.0
                    val rad = if (i % 2 == 0) unit * 0.125f else unit * 0.055f
                    val px = sx + (kotlin.math.cos(ang) * rad).toFloat()
                    val py = sy + (kotlin.math.sin(ang) * rad).toFloat()
                    if (i == 0) star.moveTo(px, py) else star.lineTo(px, py)
                }
                star.close()
                scope.drawPath(star, item.primaryColor)
                scope.drawPath(star, SumikkoBrown, style = Stroke(unit * 0.02f))
                scope.drawCircle(item.secondaryColor, unit * 0.028f, Offset(sx, sy))
            }

            // Variant 3 & 4: E등급 고급 베레모/모자
            v == 3 || v == 4 -> {
                scope.drawOval(item.primaryColor, Offset(cx - unit * 0.34f, hatY - unit * 0.11f), Size(unit * 0.68f, unit * 0.22f))
                scope.drawOval(SumikkoBrown, Offset(cx - unit * 0.34f, hatY - unit * 0.11f), Size(unit * 0.68f, unit * 0.22f), style = outline)
                // Top pom-pom or jewel accent
                scope.drawCircle(item.secondaryColor, unit * 0.09f, Offset(cx, hatY - unit * 0.14f))
                scope.drawCircle(SumikkoBrown, unit * 0.09f, Offset(cx, hatY - unit * 0.14f), style = Stroke(unit * 0.022f))
                if (v == 4) {
                    scope.drawCircle(Color.White, unit * 0.032f, Offset(cx - unit * 0.16f, hatY))
                    scope.drawCircle(Color.White, unit * 0.032f, Offset(cx + unit * 0.16f, hatY))
                }
            }

            // Variant 5: L등급 최고급 시그니처 왕관!
            else -> {
                val crown = Path().apply {
                    moveTo(cx - unit * 0.28f, hatY + unit * 0.07f)
                    lineTo(cx - unit * 0.24f, hatY - unit * 0.17f)
                    lineTo(cx - unit * 0.10f, hatY - unit * 0.04f)
                    lineTo(cx, hatY - unit * 0.26f)
                    lineTo(cx + unit * 0.10f, hatY - unit * 0.04f)
                    lineTo(cx + unit * 0.24f, hatY - unit * 0.17f)
                    lineTo(cx + unit * 0.28f, hatY + unit * 0.07f)
                    close()
                }
                val crownBrush = Brush.verticalGradient(listOf(item.primaryColor, item.secondaryColor), hatY - unit * 0.26f, hatY + unit * 0.08f)
                scope.drawPath(crown, brush = crownBrush)
                scope.drawPath(crown, SumikkoBrown, style = outline)
                scope.drawCircle(Color.White, unit * 0.045f, Offset(cx, hatY - unit * 0.05f))
                scope.drawCircle(Color(0xFFFFE082), unit * 0.035f, Offset(cx, hatY - unit * 0.26f))
                scope.drawCircle(Color.White, unit * 0.028f, Offset(cx - unit * 0.16f, hatY))
                scope.drawCircle(Color.White, unit * 0.028f, Offset(cx + unit * 0.16f, hatY))
            }
        }
    }

    fun drawFace(scope: DrawScope, itemId: String, cx: Float, cy: Float, unit: Float): Boolean {
        val item = ShopCatalog.itemById(itemId) ?: return false
        val eyeY = cy - unit * 0.14f
        val eyeDx = unit * 0.14f
        val v = variantOf(item.id)

        when (v) {
            1 -> {
                scope.drawCircle(SumikkoBrown, unit * 0.042f, Offset(cx - eyeDx, eyeY))
                scope.drawCircle(SumikkoBrown, unit * 0.042f, Offset(cx + eyeDx, eyeY))
                scope.drawOval(item.primaryColor.copy(alpha = 0.8f), Offset(cx - unit * 0.29f, eyeY + unit * 0.04f), Size(unit * 0.13f, unit * 0.075f))
                scope.drawOval(item.primaryColor.copy(alpha = 0.8f), Offset(cx + unit * 0.16f, eyeY + unit * 0.04f), Size(unit * 0.13f, unit * 0.075f))
            }
            2 -> {
                // Cute cheek puff / bubble / wink
                scope.drawCircle(SumikkoBrown, unit * 0.042f, Offset(cx - eyeDx, eyeY))
                val wink = Path().apply {
                    moveTo(cx + eyeDx - unit * 0.05f, eyeY)
                    quadraticTo(cx + eyeDx, eyeY - unit * 0.055f, cx + eyeDx + unit * 0.05f, eyeY)
                }
                scope.drawPath(wink, SumikkoBrown, style = stroke(unit))
                scope.drawCircle(item.primaryColor.copy(alpha = 0.8f), unit * 0.055f, Offset(cx + unit * 0.14f, eyeY + unit * 0.08f))
            }
            3 -> {
                // Happy ^ ^ eyes + themed blush
                listOf(-eyeDx, eyeDx).forEach { dx ->
                    val arc = Path().apply {
                        moveTo(cx + dx - unit * 0.05f, eyeY + unit * 0.02f)
                        quadraticTo(cx + dx, eyeY - unit * 0.06f, cx + dx + unit * 0.05f, eyeY + unit * 0.02f)
                    }
                    scope.drawPath(arc, SumikkoBrown, style = stroke(unit))
                }
                scope.drawOval(item.primaryColor.copy(alpha = 0.7f), Offset(cx - unit * 0.28f, eyeY + unit * 0.04f), Size(unit * 0.12f, unit * 0.07f))
                scope.drawOval(item.primaryColor.copy(alpha = 0.7f), Offset(cx + unit * 0.16f, eyeY + unit * 0.04f), Size(unit * 0.12f, unit * 0.07f))
            }
            else -> {
                // E / L luxury sparkling jewel eyes
                listOf(-eyeDx, eyeDx).forEach { dx ->
                    scope.drawCircle(SumikkoBrown, unit * 0.062f, Offset(cx + dx, eyeY))
                    scope.drawCircle(item.primaryColor, unit * 0.032f, Offset(cx + dx, eyeY + unit * 0.01f))
                    scope.drawCircle(Color.White, unit * 0.022f, Offset(cx + dx - unit * 0.02f, eyeY - unit * 0.02f))
                    if (v == 5) {
                        scope.drawCircle(item.secondaryColor, unit * 0.018f, Offset(cx + dx + unit * 0.02f, eyeY + unit * 0.02f))
                    }
                }
            }
        }
        return true
    }

    fun drawOutfitFront(scope: DrawScope, itemId: String, cx: Float, cy: Float, unit: Float) {
        val item = ShopCatalog.itemById(itemId) ?: return
        val outline = stroke(unit, 0.032f)
        val v = variantOf(item.id)
        val dress = Path().apply {
            moveTo(cx - unit * 0.36f, cy - unit * 0.01f)
            quadraticTo(cx, cy + unit * 0.05f, cx + unit * 0.36f, cy - unit * 0.01f)
            cubicTo(cx + unit * 0.46f, cy + unit * 0.14f, cx + unit * 0.50f, cy + unit * 0.34f, cx + unit * 0.48f, cy + unit * 0.45f)
            quadraticTo(cx, cy + unit * 0.52f, cx - unit * 0.48f, cy + unit * 0.45f)
            cubicTo(cx - unit * 0.50f, cy + unit * 0.34f, cx - unit * 0.46f, cy + unit * 0.14f, cx - unit * 0.36f, cy - unit * 0.01f)
            close()
        }
        val grad = Brush.linearGradient(listOf(item.primaryColor, item.secondaryColor, item.primaryColor), Offset(cx - unit * 0.45f, cy), Offset(cx + unit * 0.45f, cy + unit * 0.48f))
        scope.drawPath(dress, brush = grad)
        scope.clipPath(dress) {
            if (v >= 3) {
                scope.drawRect(Color(0xFFFFE082).copy(alpha = 0.72f), Offset(cx - unit * 0.5f, cy + unit * 0.18f), Size(unit, unit * 0.045f))
            }
            if (v >= 4) {
                for (i in -4..4) {
                    scope.drawCircle(Color.White.copy(alpha = 0.9f), unit * 0.058f, Offset(cx + i * unit * 0.105f, cy + unit * 0.45f))
                }
            }
            if (v == 5) {
                listOf(-0.22f to 0.30f, 0f to 0.34f, 0.22f to 0.30f).forEach { (dx, dy) ->
                    scope.drawCircle(Color.White, unit * 0.03f, Offset(cx + unit * dx, cy + unit * dy))
                }
            }
        }
        scope.drawPath(dress, SumikkoBrown, style = outline)
        scope.drawCircle(item.secondaryColor, unit * 0.052f, Offset(cx, cy + unit * 0.07f))
        scope.drawCircle(SumikkoBrown, unit * 0.052f, Offset(cx, cy + unit * 0.07f), style = Stroke(unit * 0.02f))
    }

    fun drawTop(scope: DrawScope, itemId: String, cx: Float, cy: Float, unit: Float) {
        val item = ShopCatalog.itemById(itemId) ?: return
        val outline = stroke(unit, 0.030f)
        val v = variantOf(item.id)
        val neckY = cy - unit * 0.01f
        val hemY = cy + unit * 0.26f
        val wrap = Path().apply {
            moveTo(cx - unit * 0.37f, neckY + unit * 0.01f)
            quadraticTo(cx, neckY + unit * 0.07f, cx + unit * 0.37f, neckY + unit * 0.01f)
            cubicTo(cx + unit * 0.45f, neckY + unit * 0.09f, cx + unit * 0.47f, hemY - unit * 0.04f, cx + unit * 0.45f, hemY)
            quadraticTo(cx, hemY + unit * 0.06f, cx - unit * 0.45f, hemY)
            cubicTo(cx - unit * 0.47f, hemY - unit * 0.04f, cx - unit * 0.45f, neckY + unit * 0.09f, cx - unit * 0.37f, neckY + unit * 0.01f)
            close()
        }
        scope.drawPath(wrap, item.primaryColor)
        scope.clipPath(wrap) {
            listOf(-0.24f, 0f, 0.24f).forEach { dx ->
                scope.drawCircle(item.secondaryColor, unit * (0.032f + v * 0.004f), Offset(cx + unit * dx, neckY + unit * 0.15f))
            }
            if (v >= 3) {
                scope.drawRect(Color.White.copy(alpha = 0.75f), Offset(cx - unit * 0.46f, hemY - unit * 0.04f), Size(unit * 0.92f, unit * 0.04f))
            }
        }
        scope.drawPath(wrap, SumikkoBrown, style = outline)
        if (v >= 4) {
            scope.drawCircle(Color(0xFFFFE082), unit * 0.048f, Offset(cx, neckY + unit * 0.07f))
        }
    }

    fun drawBottom(scope: DrawScope, itemId: String, cx: Float, cy: Float, unit: Float) {
        val item = ShopCatalog.itemById(itemId) ?: return
        val outline = stroke(unit, 0.030f)
        val v = variantOf(item.id)
        val waistY = cy + unit * 0.16f
        val hemY = cy + unit * 0.43f
        val skirt = Path().apply {
            moveTo(cx - unit * 0.40f, waistY)
            quadraticTo(cx, waistY + unit * 0.055f, cx + unit * 0.40f, waistY)
            cubicTo(cx + unit * 0.46f, waistY + unit * 0.12f, cx + unit * 0.47f, hemY - unit * 0.03f, cx + unit * 0.45f, hemY)
            quadraticTo(cx, hemY + unit * 0.065f, cx - unit * 0.45f, hemY)
            cubicTo(cx - unit * 0.47f, hemY - unit * 0.03f, cx - unit * 0.46f, waistY + unit * 0.12f, cx - unit * 0.40f, waistY)
            close()
        }
        val grad = Brush.horizontalGradient(listOf(item.primaryColor, item.secondaryColor, item.primaryColor))
        scope.drawPath(skirt, brush = grad)
        scope.clipPath(skirt) {
            if (v >= 3) {
                for (i in -3..3) {
                    scope.drawCircle(Color.White.copy(alpha = 0.85f), unit * 0.05f, Offset(cx + i * unit * 0.12f, hemY - unit * 0.01f))
                }
            }
        }
        scope.drawPath(skirt, SumikkoBrown, style = outline)
    }

    fun drawShoes(scope: DrawScope, itemId: String, cx: Float, cy: Float, unit: Float) {
        val item = ShopCatalog.itemById(itemId) ?: return
        val outline = stroke(unit, 0.024f)
        val shoeY = cy + unit * 0.39f
        val shoeW = unit * 0.24f
        val shoeH = unit * 0.135f
        listOf(-unit * 0.19f, unit * 0.19f).forEach { dx ->
            val left = cx + dx - shoeW / 2f
            scope.drawRoundRect(item.primaryColor, Offset(left, shoeY), Size(shoeW, shoeH), CornerRadius(unit * 0.07f, unit * 0.07f))
            scope.drawRoundRect(SumikkoBrown, Offset(left, shoeY), Size(shoeW, shoeH), CornerRadius(unit * 0.07f, unit * 0.07f), style = outline)
            scope.drawCircle(item.secondaryColor, unit * 0.042f, Offset(cx + dx, shoeY + shoeH * 0.45f))
            scope.drawCircle(Color.White, unit * 0.018f, Offset(cx + dx - unit * 0.02f, shoeY + shoeH * 0.35f))
        }
    }

    private fun isWingAccessory(owner: SumikkoCharacterId?, v: Int): Boolean =
        v == 5 && owner in setOf(
            SumikkoCharacterId.PENGUIN,
            SumikkoCharacterId.NEKO,
            SumikkoCharacterId.TOKAGE,
            SumikkoCharacterId.USAGI,
            SumikkoCharacterId.MOMONGA
        )

    /**
     * L등급 시그니처 날개 악세서리(에메랄드 요정날개 / 캣 엔젤날개 / 심해 지느러미날개 / 매지컬 황금날개 / 박쥐날개)를
     * 캐릭터 등 뒤 레이어에 자연스럽게 그립니다.
     */
    fun drawBackAccessory(scope: DrawScope, itemId: String, cx: Float, cy: Float, unit: Float) {
        val item = ShopCatalog.itemById(itemId) ?: return
        val v = variantOf(item.id)
        val owner = item.signatureCharacterId
        if (!isWingAccessory(owner, v)) return
        val outline = stroke(unit, 0.024f)
        listOf(-1f, 1f).forEach { dir ->
            val upper = Path().apply {
                moveTo(cx + dir * unit * 0.20f, cy + unit * 0.02f)
                cubicTo(
                    cx + dir * unit * 0.66f, cy - unit * 0.40f,
                    cx + dir * unit * 0.84f, cy - unit * 0.02f,
                    cx + dir * unit * 0.32f, cy + unit * 0.12f
                )
                close()
            }
            val lower = Path().apply {
                moveTo(cx + dir * unit * 0.24f, cy + unit * 0.08f)
                cubicTo(
                    cx + dir * unit * 0.64f, cy + unit * 0.10f,
                    cx + dir * unit * 0.60f, cy + unit * 0.38f,
                    cx + dir * unit * 0.26f, cy + unit * 0.24f
                )
                close()
            }
            scope.drawPath(upper, item.primaryColor.copy(alpha = 0.92f))
            scope.drawPath(upper, SumikkoBrown, style = outline)
            scope.drawPath(lower, item.secondaryColor.copy(alpha = 0.88f))
            scope.drawPath(lower, SumikkoBrown, style = outline)
            scope.drawCircle(Color.White.copy(alpha = 0.78f), unit * 0.045f, Offset(cx + dir * unit * 0.52f, cy - unit * 0.08f))
        }
    }

    fun drawFrontAccessory(scope: DrawScope, itemId: String, cx: Float, cy: Float, unit: Float) {
        val item = ShopCatalog.itemById(itemId) ?: return
        val outline = stroke(unit, 0.024f)
        val v = variantOf(item.id)
        val owner = item.signatureCharacterId
        if (isWingAccessory(owner, v)) return
        val ax = cx + unit * 0.46f
        val ay = cy + unit * 0.15f

        // 스미코구라시 특색 악세서리 전용 일러스트 (목도리 / 방울 목걸이 / 오이 스틱 / 돈가스 소스병 / 연잎 우산)
        if (owner == SumikkoCharacterId.SHIROKUMA && v == 4) {
            // 북극 목도리 머플러 (목 둘레에 포근하게 감김!)
            scope.drawRoundRect(item.primaryColor, Offset(cx - unit * 0.36f, cy - unit * 0.02f), Size(unit * 0.72f, unit * 0.11f), CornerRadius(unit * 0.055f, unit * 0.055f))
            scope.drawRoundRect(SumikkoBrown, Offset(cx - unit * 0.36f, cy - unit * 0.02f), Size(unit * 0.72f, unit * 0.11f), CornerRadius(unit * 0.055f, unit * 0.055f), style = outline)
            scope.drawRoundRect(item.primaryColor, Offset(cx + unit * 0.12f, cy + unit * 0.06f), Size(unit * 0.13f, unit * 0.22f), CornerRadius(unit * 0.04f, unit * 0.04f))
            scope.drawRoundRect(SumikkoBrown, Offset(cx + unit * 0.12f, cy + unit * 0.06f), Size(unit * 0.13f, unit * 0.22f), CornerRadius(unit * 0.04f, unit * 0.04f), style = outline)
            scope.drawLine(item.secondaryColor, Offset(cx - unit * 0.26f, cy + unit * 0.035f), Offset(cx + unit * 0.26f, cy + unit * 0.035f), unit * 0.024f)
            return
        }
        if (owner == SumikkoCharacterId.NEKO && v == 1) {
            // 황금 방울 목걸이 (목 둘레 핑크 리본 + 반짝이는 황금 방울!)
            scope.drawArc(
                color = item.primaryColor,
                startAngle = 12f,
                sweepAngle = 156f,
                useCenter = false,
                topLeft = Offset(cx - unit * 0.34f, cy - unit * 0.08f),
                size = Size(unit * 0.68f, unit * 0.18f),
                style = Stroke(width = unit * 0.042f, cap = StrokeCap.Round)
            )
            scope.drawCircle(item.secondaryColor, unit * 0.068f, Offset(cx, cy + unit * 0.10f))
            scope.drawCircle(SumikkoBrown, unit * 0.068f, Offset(cx, cy + unit * 0.10f), style = Stroke(unit * 0.02f))
            scope.drawLine(SumikkoBrown, Offset(cx - unit * 0.035f, cy + unit * 0.11f), Offset(cx + unit * 0.035f, cy + unit * 0.11f), unit * 0.018f)
            return
        }
        if (owner == SumikkoCharacterId.PENGUIN && v == 1) {
            // 싱싱한 오이 스틱
            scope.drawLine(item.primaryColor, Offset(ax - unit * 0.05f, ay + unit * 0.20f), Offset(ax + unit * 0.06f, ay - unit * 0.20f), unit * 0.11f, cap = StrokeCap.Round)
            scope.drawLine(item.secondaryColor, Offset(ax - unit * 0.03f, ay + unit * 0.14f), Offset(ax + unit * 0.04f, ay - unit * 0.14f), unit * 0.045f, cap = StrokeCap.Round)
            return
        }
        if (owner == SumikkoCharacterId.PENGUIN && v == 3) {
            // 연잎 우산
            scope.drawLine(SumikkoBrown, Offset(ax, ay - unit * 0.26f), Offset(ax - unit * 0.02f, ay + unit * 0.20f), unit * 0.03f, cap = StrokeCap.Round)
            scope.drawArc(item.primaryColor, 180f, 180f, true, Offset(ax - unit * 0.22f, ay - unit * 0.42f), Size(unit * 0.44f, unit * 0.26f))
            scope.drawArc(SumikkoBrown, 180f, 180f, false, Offset(ax - unit * 0.22f, ay - unit * 0.42f), Size(unit * 0.44f, unit * 0.26f), style = outline)
            return
        }
        if (owner == SumikkoCharacterId.TONKATSU && v == 1) {
            // 특제 돈가스 소스병
            scope.drawRoundRect(item.primaryColor, Offset(ax - unit * 0.09f, ay - unit * 0.06f), Size(unit * 0.18f, unit * 0.26f), CornerRadius(unit * 0.05f, unit * 0.05f))
            scope.drawRoundRect(SumikkoBrown, Offset(ax - unit * 0.09f, ay - unit * 0.06f), Size(unit * 0.18f, unit * 0.26f), CornerRadius(unit * 0.05f, unit * 0.05f), style = outline)
            scope.drawRoundRect(item.secondaryColor, Offset(ax - unit * 0.045f, ay - unit * 0.16f), Size(unit * 0.09f, unit * 0.10f), CornerRadius(unit * 0.03f, unit * 0.03f))
            scope.drawRect(Color(0xFFFFF8E1), Offset(ax - unit * 0.07f, ay + unit * 0.02f), Size(unit * 0.14f, unit * 0.10f))
            return
        }

        // 치이카와 상징 무기: U자형 사스마타(토벌창) & 우사기 양날 토벌봉 & 랏코 황금 대검!
        if ((owner == SumikkoCharacterId.CHIIKAWA && v == 2) || (owner == SumikkoCharacterId.HACHIWARE && v == 1)) {
            // Iconic U-shaped Sasumata fork spear!
            scope.drawLine(item.primaryColor, Offset(ax, ay - unit * 0.22f), Offset(ax - unit * 0.04f, ay + unit * 0.24f), unit * 0.042f, cap = StrokeCap.Round)
            scope.drawArc(
                color = item.primaryColor,
                startAngle = 0f,
                sweepAngle = 180f,
                useCenter = false,
                topLeft = Offset(ax - unit * 0.11f, ay - unit * 0.40f),
                size = Size(unit * 0.22f, unit * 0.20f),
                style = Stroke(width = unit * 0.042f, cap = StrokeCap.Round)
            )
            return
        }
        if (owner == SumikkoCharacterId.USAGI && v == 1) {
            // Usagi's iconic golden double-ended battle staff!
            scope.drawLine(item.primaryColor, Offset(ax - unit * 0.06f, ay + unit * 0.24f), Offset(ax + unit * 0.08f, ay - unit * 0.34f), unit * 0.048f, cap = StrokeCap.Round)
            scope.drawCircle(item.secondaryColor, unit * 0.065f, Offset(ax + unit * 0.08f, ay - unit * 0.34f))
            scope.drawCircle(item.secondaryColor, unit * 0.065f, Offset(ax - unit * 0.06f, ay + unit * 0.24f))
            return
        }
        if (owner == SumikkoCharacterId.RAKKO && v == 5) {
            // Rakko's Rank #1 Golden Sword!
            scope.drawLine(item.primaryColor, Offset(ax, ay - unit * 0.36f), Offset(ax - unit * 0.04f, ay + unit * 0.16f), unit * 0.056f, cap = StrokeCap.Round)
            scope.drawLine(item.secondaryColor, Offset(ax - unit * 0.12f, ay + unit * 0.04f), Offset(ax + unit * 0.06f, ay + unit * 0.06f), unit * 0.048f, cap = StrokeCap.Round)
            return
        }

        when (v) {
            1, 2 -> {
                // Handheld cute prop (cup / cucumber / sauce bottle / fish / bag)
                scope.drawRoundRect(item.primaryColor, Offset(ax - unit * 0.10f, ay - unit * 0.08f), Size(unit * 0.20f, unit * 0.24f), CornerRadius(unit * 0.06f, unit * 0.06f))
                scope.drawRoundRect(SumikkoBrown, Offset(ax - unit * 0.10f, ay - unit * 0.08f), Size(unit * 0.20f, unit * 0.24f), CornerRadius(unit * 0.06f, unit * 0.06f), style = outline)
                scope.drawCircle(item.secondaryColor, unit * 0.055f, Offset(ax, ay + unit * 0.04f))
            }
            3, 4 -> {
                // Plush / charm buddy floating beside
                scope.drawCircle(item.primaryColor, unit * 0.145f, Offset(ax, ay + unit * 0.05f))
                scope.drawCircle(SumikkoBrown, unit * 0.145f, Offset(ax, ay + unit * 0.05f), style = outline)
                scope.drawCircle(item.secondaryColor, unit * 0.055f, Offset(ax, ay + unit * 0.06f))
                scope.drawCircle(SumikkoBrown, unit * 0.018f, Offset(ax - unit * 0.045f, ay + unit * 0.01f))
                scope.drawCircle(SumikkoBrown, unit * 0.018f, Offset(ax + unit * 0.045f, ay + unit * 0.01f))
            }
            else -> {
                // L-grade Signature Wand / Halo Wings
                scope.drawLine(item.secondaryColor, Offset(ax, ay - unit * 0.28f), Offset(ax - unit * 0.06f, ay + unit * 0.18f), unit * 0.044f, cap = StrokeCap.Round)
                scope.drawCircle(item.primaryColor, unit * 0.14f, Offset(ax, ay - unit * 0.28f))
                scope.drawCircle(SumikkoBrown, unit * 0.14f, Offset(ax, ay - unit * 0.28f), style = outline)
                scope.drawCircle(Color.White, unit * 0.055f, Offset(ax, ay - unit * 0.28f))
            }
        }
    }

    fun drawThumbnail(scope: DrawScope, itemId: String, category: ItemCategory) {
        val w = scope.size.width
        val h = scope.size.height
        val cx = w / 2f
        val cy = h / 2f
        val u = scope.size.minDimension
        when (category) {
            ItemCategory.HAT -> {
                val item = ShopCatalog.itemById(itemId)
                val v = variantOf(itemId)
                val isForeheadBand = v == 1 && (item?.signatureCharacterId == SumikkoCharacterId.CHIIKAWA || item?.signatureCharacterId == SumikkoCharacterId.RAKKO)
                val yOffset = if (isForeheadBand) u * 0.28f else u * 0.39f
                drawHat(scope, itemId, cx, cy + yOffset, u * 0.95f)
            }
            ItemCategory.FACE -> {
                scope.drawCircle(Color(0xFFFFFDF7), u * 0.42f, Offset(cx, cy))
                drawFace(scope, itemId, cx, cy + u * 0.14f, u * 0.95f)
            }
            ItemCategory.OUTFIT -> drawOutfitFront(scope, itemId, cx, cy - u * 0.22f, u * 0.90f)
            ItemCategory.TOP -> drawTop(scope, itemId, cx, cy - u * 0.10f, u * 0.96f)
            ItemCategory.BOTTOM -> drawBottom(scope, itemId, cx, cy - u * 0.28f, u * 0.94f)
            ItemCategory.SHOES -> drawShoes(scope, itemId, cx, cy - u * 0.44f, u * 1.15f)
            ItemCategory.ACCESSORY -> {
                val item = ShopCatalog.itemById(itemId)
                val v = variantOf(itemId)
                if (isWingAccessory(item?.signatureCharacterId, v)) {
                    drawBackAccessory(scope, itemId, cx, cy, u * 0.65f)
                } else if (
                    (item?.signatureCharacterId == SumikkoCharacterId.SHIROKUMA && v == 4) ||
                    (item?.signatureCharacterId == SumikkoCharacterId.NEKO && v == 1)
                ) {
                    drawFrontAccessory(scope, itemId, cx, cy - u * 0.04f, u * 1.15f)
                } else {
                    drawFrontAccessory(scope, itemId, cx - u * 0.46f, cy - u * 0.15f, u * 1.15f)
                }
            }
        }
    }
}
