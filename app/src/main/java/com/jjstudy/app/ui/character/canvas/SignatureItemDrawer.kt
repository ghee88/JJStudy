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

    fun drawHat(scope: DrawScope, itemId: String, cx: Float, cy: Float, unit: Float) {
        val item = ShopCatalog.itemById(itemId) ?: return
        val hatY = cy - unit * 0.44f
        val outline = stroke(unit)
        val v = variantOf(item.id)
        val owner = item.signatureCharacterId

        when {
            // Variant 1: 캐릭터 고유 미니 헤드 소품 (온천타월 / 오이핀 / 양배추잎 / 생선핀 / 물방울핀)
            v == 1 -> when (owner) {
                SumikkoCharacterId.SHIROKUMA -> {
                    scope.drawRoundRect(item.primaryColor, Offset(cx - unit * 0.28f, hatY - unit * 0.08f), Size(unit * 0.56f, unit * 0.16f), CornerRadius(unit * 0.06f, unit * 0.06f))
                    scope.drawRoundRect(SumikkoBrown, Offset(cx - unit * 0.28f, hatY - unit * 0.08f), Size(unit * 0.56f, unit * 0.16f), CornerRadius(unit * 0.06f, unit * 0.06f), style = outline)
                    listOf(-0.16f, 0f, 0.16f).forEach { dx -> scope.drawCircle(item.secondaryColor, unit * 0.028f, Offset(cx + unit * dx, hatY)) }
                }
                SumikkoCharacterId.PENGUIN -> {
                    // 오이 슬라이스 핀
                    scope.drawCircle(item.primaryColor, unit * 0.14f, Offset(cx + unit * 0.20f, hatY + unit * 0.02f))
                    scope.drawCircle(item.secondaryColor, unit * 0.095f, Offset(cx + unit * 0.20f, hatY + unit * 0.02f))
                    scope.drawCircle(SumikkoBrown, unit * 0.14f, Offset(cx + unit * 0.20f, hatY + unit * 0.02f), style = Stroke(unit * 0.022f))
                }
                SumikkoCharacterId.TONKATSU -> {
                    // 양배추 잎 모자
                    for (i in -2..2) {
                        scope.drawCircle(item.primaryColor, unit * 0.11f, Offset(cx + i * unit * 0.10f, hatY - unit * 0.02f))
                        scope.drawCircle(SumikkoBrown, unit * 0.11f, Offset(cx + i * unit * 0.10f, hatY - unit * 0.02f), style = Stroke(unit * 0.018f))
                    }
                }
                SumikkoCharacterId.NEKO -> {
                    // 파랑 생선 머리핀
                    val fx = cx + unit * 0.20f; val fy = hatY + unit * 0.04f
                    scope.drawOval(item.primaryColor, Offset(fx - unit * 0.12f, fy - unit * 0.06f), Size(unit * 0.22f, unit * 0.12f))
                    scope.drawOval(SumikkoBrown, Offset(fx - unit * 0.12f, fy - unit * 0.06f), Size(unit * 0.22f, unit * 0.12f), style = Stroke(unit * 0.02f))
                    scope.drawCircle(SumikkoBrown, unit * 0.016f, Offset(fx - unit * 0.06f, fy))
                }
                SumikkoCharacterId.CHIIKAWA, SumikkoCharacterId.HACHIWARE, SumikkoCharacterId.USAGI -> {
                    // 치이카와 파자마 파티즈 후드 / 합격 머리띠
                    scope.drawArc(item.primaryColor, 180f, 180f, true, Offset(cx - unit * 0.32f, hatY - unit * 0.14f), Size(unit * 0.64f, unit * 0.38f))
                    scope.drawArc(SumikkoBrown, 180f, 180f, false, Offset(cx - unit * 0.32f, hatY - unit * 0.14f), Size(unit * 0.64f, unit * 0.38f), style = outline)
                    scope.drawCircle(item.secondaryColor, unit * 0.06f, Offset(cx, hatY - unit * 0.12f))
                }
                SumikkoCharacterId.MOMONGA -> {
                    // 귀여워해 줘 하트 머리핀
                    scope.drawCircle(item.primaryColor, unit * 0.09f, Offset(cx + unit * 0.16f, hatY + unit * 0.02f))
                    scope.drawCircle(item.primaryColor, unit * 0.09f, Offset(cx + unit * 0.26f, hatY + unit * 0.02f))
                }
                SumikkoCharacterId.RAKKO -> {
                    // 라멘 부타 머리띠 (빨간 포인트)
                    scope.drawRoundRect(item.primaryColor, Offset(cx - unit * 0.34f, hatY - unit * 0.02f), Size(unit * 0.68f, unit * 0.10f), CornerRadius(unit * 0.04f, unit * 0.04f))
                    scope.drawCircle(item.secondaryColor, unit * 0.045f, Offset(cx, hatY + unit * 0.03f))
                }
                else -> {
                    // 물방울 핀
                    val drop = Path().apply {
                        moveTo(cx + unit * 0.20f, hatY - unit * 0.16f)
                        cubicTo(cx + unit * 0.34f, hatY + unit * 0.02f, cx + unit * 0.30f, hatY + unit * 0.12f, cx + unit * 0.20f, hatY + unit * 0.12f)
                        cubicTo(cx + unit * 0.10f, hatY + unit * 0.12f, cx + unit * 0.06f, hatY + unit * 0.02f, cx + unit * 0.20f, hatY - unit * 0.16f)
                        close()
                    }
                    scope.drawPath(drop, item.primaryColor)
                    scope.drawPath(drop, SumikkoBrown, style = Stroke(unit * 0.022f))
                    scope.drawCircle(Color.White, unit * 0.025f, Offset(cx + unit * 0.17f, hatY + unit * 0.02f))
                }
            }

            // Variant 2: U등급 특색 모자 (찻잔 / 물음표 머리띠 / 새우꼬리 핀 / 털실뭉치 / 공룡 볏)
            v == 2 -> when (owner) {
                SumikkoCharacterId.SHIROKUMA -> {
                    // 찻잔 모자
                    scope.drawRoundRect(item.primaryColor, Offset(cx - unit * 0.20f, hatY - unit * 0.16f), Size(unit * 0.40f, unit * 0.24f), CornerRadius(unit * 0.08f, unit * 0.08f))
                    scope.drawArc(SumikkoBrown, -90f, 180f, false, Offset(cx + unit * 0.16f, hatY - unit * 0.12f), Size(unit * 0.14f, unit * 0.14f), style = outline)
                    scope.drawRoundRect(SumikkoBrown, Offset(cx - unit * 0.20f, hatY - unit * 0.16f), Size(unit * 0.40f, unit * 0.24f), CornerRadius(unit * 0.08f, unit * 0.08f), style = outline)
                }
                SumikkoCharacterId.PENGUIN -> {
                    // 물음표(?) 머리띠
                    scope.drawArc(item.secondaryColor, 190f, 160f, false, Offset(cx - unit * 0.30f, hatY - unit * 0.06f), Size(unit * 0.60f, unit * 0.32f), style = Stroke(unit * 0.04f))
                    scope.drawCircle(item.primaryColor, unit * 0.11f, Offset(cx, hatY - unit * 0.20f))
                    scope.drawCircle(SumikkoBrown, unit * 0.11f, Offset(cx, hatY - unit * 0.20f), style = Stroke(unit * 0.022f))
                    scope.drawCircle(Color.White, unit * 0.035f, Offset(cx, hatY - unit * 0.20f))
                }
                SumikkoCharacterId.TONKATSU -> {
                    // 새우튀김 꼬리 핀
                    val fin = Path().apply {
                        moveTo(cx + unit * 0.14f, hatY + unit * 0.06f)
                        lineTo(cx + unit * 0.06f, hatY - unit * 0.16f)
                        lineTo(cx + unit * 0.22f, hatY - unit * 0.06f)
                        lineTo(cx + unit * 0.32f, hatY - unit * 0.16f)
                        lineTo(cx + unit * 0.26f, hatY + unit * 0.06f)
                        close()
                    }
                    scope.drawPath(fin, item.secondaryColor)
                    scope.drawPath(fin, SumikkoBrown, style = Stroke(unit * 0.022f))
                }
                SumikkoCharacterId.NEKO -> {
                    // 털실 뭉치 모자
                    scope.drawCircle(item.primaryColor, unit * 0.18f, Offset(cx, hatY - unit * 0.06f))
                    scope.drawCircle(SumikkoBrown, unit * 0.18f, Offset(cx, hatY - unit * 0.06f), style = outline)
                    scope.drawLine(item.secondaryColor, Offset(cx - unit * 0.12f, hatY - unit * 0.14f), Offset(cx + unit * 0.12f, hatY + unit * 0.02f), unit * 0.024f)
                }
                else -> {
                    // 아기 공룡 볏 모자
                    listOf(-0.18f, 0f, 0.18f).forEach { dx ->
                        val spike = Path().apply {
                            moveTo(cx + unit * dx - unit * 0.08f, hatY + unit * 0.05f)
                            lineTo(cx + unit * dx, hatY - unit * 0.18f)
                            lineTo(cx + unit * dx + unit * 0.08f, hatY + unit * 0.05f)
                            close()
                        }
                        scope.drawPath(spike, item.primaryColor)
                        scope.drawPath(spike, SumikkoBrown, style = Stroke(unit * 0.022f))
                    }
                }
            }

            // Variant 3 & 4: E등급 고급 베레모/리본/우산모자/털모자
            v == 3 || v == 4 -> {
                scope.drawOval(item.primaryColor, Offset(cx - unit * 0.34f, hatY - unit * 0.12f), Size(unit * 0.68f, unit * 0.24f))
                scope.drawOval(SumikkoBrown, Offset(cx - unit * 0.34f, hatY - unit * 0.12f), Size(unit * 0.68f, unit * 0.24f), style = outline)
                // Top pom-pom or jewel accent
                scope.drawCircle(item.secondaryColor, unit * 0.095f, Offset(cx, hatY - unit * 0.15f))
                scope.drawCircle(SumikkoBrown, unit * 0.095f, Offset(cx, hatY - unit * 0.15f), style = Stroke(unit * 0.022f))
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

    fun drawFrontAccessory(scope: DrawScope, itemId: String, cx: Float, cy: Float, unit: Float) {
        val item = ShopCatalog.itemById(itemId) ?: return
        val outline = stroke(unit, 0.024f)
        val v = variantOf(item.id)
        val owner = item.signatureCharacterId
        val ax = cx + unit * 0.46f
        val ay = cy + unit * 0.15f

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
            ItemCategory.HAT -> drawHat(scope, itemId, cx, cy + u * 0.44f, u * 0.95f)
            ItemCategory.FACE -> {
                scope.drawCircle(Color(0xFFFFFDF7), u * 0.42f, Offset(cx, cy))
                drawFace(scope, itemId, cx, cy + u * 0.14f, u * 0.95f)
            }
            ItemCategory.OUTFIT -> drawOutfitFront(scope, itemId, cx, cy - u * 0.22f, u * 0.90f)
            ItemCategory.TOP -> drawTop(scope, itemId, cx, cy - u * 0.10f, u * 0.96f)
            ItemCategory.BOTTOM -> drawBottom(scope, itemId, cx, cy - u * 0.28f, u * 0.94f)
            ItemCategory.SHOES -> drawShoes(scope, itemId, cx, cy - u * 0.44f, u * 1.15f)
            ItemCategory.ACCESSORY -> drawFrontAccessory(scope, itemId, cx - u * 0.46f, cy - u * 0.15f, u * 1.15f)
        }
    }
}
