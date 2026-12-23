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
import com.jjstudy.app.ui.theme.SumikkoBrown
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * 스미코구라시 둥근 모찌 체형에 자연스럽게 밀착·드레이핑되는
 * 6개 카테고리(모자/표정/상의/하의/신발/악세서리) 36종 고퀄리티 벡터 일러스트 드로어.
 */
object ItemOverlayDrawer {

    /**
     * 캐릭터 몸체(모찌 실루엣) 경로를 공유하여 상·하의가 몸 곡선에 딱 맞게 밀착되도록 합니다.
     */
    fun createBodyPath(cx: Float, cy: Float, unit: Float): Path = Path().apply {
        moveTo(cx, cy - unit * 0.40f)
        cubicTo(
            cx + unit * 0.36f, cy - unit * 0.40f,
            cx + unit * 0.44f, cy - unit * 0.05f,
            cx + unit * 0.42f, cy + unit * 0.24f
        )
        cubicTo(
            cx + unit * 0.40f, cy + unit * 0.44f,
            cx + unit * 0.22f, cy + unit * 0.46f,
            cx, cy + unit * 0.46f
        )
        cubicTo(
            cx - unit * 0.22f, cy + unit * 0.46f,
            cx - unit * 0.40f, cy + unit * 0.44f,
            cx - unit * 0.42f, cy + unit * 0.24f
        )
        cubicTo(
            cx - unit * 0.44f, cy - unit * 0.05f,
            cx - unit * 0.36f, cy - unit * 0.40f,
            cx, cy - unit * 0.40f
        )
        close()
    }

    // =========================================================================
    // 1. BACK ACCESSORIES (날개, 백팩)
    // =========================================================================
    fun drawBackAccessory(
        scope: DrawScope,
        itemId: String?,
        cx: Float,
        cy: Float,
        unit: Float
    ) {
        val item = ShopCatalog.itemById(itemId) ?: return
        val outline = Stroke(width = unit * 0.026f, cap = StrokeCap.Round, join = StrokeJoin.Round)

        when (item.id) {
            "acc_aurora_wings" -> {
                val wingBrushL = Brush.linearGradient(
                    colors = listOf(Color(0xFFE1BEE7), Color(0xFFB3E5FC), Color(0xFFFFCDD2)),
                    start = Offset(cx - unit * 0.85f, cy - unit * 0.35f),
                    end = Offset(cx - unit * 0.15f, cy + unit * 0.35f)
                )
                val wingBrushR = Brush.linearGradient(
                    colors = listOf(Color(0xFFE1BEE7), Color(0xFFB3E5FC), Color(0xFFFFCDD2)),
                    start = Offset(cx + unit * 0.85f, cy - unit * 0.35f),
                    end = Offset(cx + unit * 0.15f, cy + unit * 0.35f)
                )

                // Upper & lower butterfly wings (Left)
                val upperL = Path().apply {
                    moveTo(cx - unit * 0.22f, cy + unit * 0.02f)
                    cubicTo(cx - unit * 0.72f, cy - unit * 0.46f, cx - unit * 0.90f, cy - unit * 0.04f, cx - unit * 0.34f, cy + unit * 0.12f)
                    close()
                }
                val lowerL = Path().apply {
                    moveTo(cx - unit * 0.26f, cy + unit * 0.08f)
                    cubicTo(cx - unit * 0.72f, cy + unit * 0.10f, cx - unit * 0.68f, cy + unit * 0.44f, cx - unit * 0.28f, cy + unit * 0.26f)
                    close()
                }
                // Upper & lower butterfly wings (Right)
                val upperR = Path().apply {
                    moveTo(cx + unit * 0.22f, cy + unit * 0.02f)
                    cubicTo(cx + unit * 0.72f, cy - unit * 0.46f, cx + unit * 0.90f, cy - unit * 0.04f, cx + unit * 0.34f, cy + unit * 0.12f)
                    close()
                }
                val lowerR = Path().apply {
                    moveTo(cx + unit * 0.26f, cy + unit * 0.08f)
                    cubicTo(cx + unit * 0.72f, cy + unit * 0.10f, cx + unit * 0.68f, cy + unit * 0.44f, cx + unit * 0.28f, cy + unit * 0.26f)
                    close()
                }

                listOf(upperL to wingBrushL, lowerL to wingBrushL, upperR to wingBrushR, lowerR to wingBrushR).forEach { (p, b) ->
                    scope.drawPath(p, brush = b, alpha = 0.92f)
                    scope.drawPath(p, SumikkoBrown.copy(alpha = 0.75f), style = outline)
                }
                // Wing shimmer pearls & sparkles
                listOf(-0.58f to -0.10f, 0.58f to -0.10f).forEach { (dx, dy) ->
                    scope.drawCircle(Color.White.copy(alpha = 0.75f), unit * 0.065f, Offset(cx + unit * dx, cy + unit * dy))
                    drawSparkle4(scope, cx + unit * dx, cy + unit * dy, unit * 0.05f, Color(0xFFFFE082))
                }
                listOf(-0.48f to 0.22f, 0.48f to 0.22f).forEach { (dx, dy) ->
                    scope.drawCircle(Color.White.copy(alpha = 0.65f), unit * 0.042f, Offset(cx + unit * dx, cy + unit * dy))
                }
            }

            "acc_keyring_backpack" -> {
                // Rounded cute backpack peeking behind right shoulder + mini bear plush keyring
                val bx = cx + unit * 0.26f
                val by = cy - unit * 0.04f
                val bw = unit * 0.32f
                val bh = unit * 0.38f

                // Top handle loop
                scope.drawArc(
                    color = SumikkoBrown,
                    startAngle = 180f,
                    sweepAngle = 180f,
                    useCenter = false,
                    topLeft = Offset(bx + bw * 0.26f, by - unit * 0.07f),
                    size = Size(bw * 0.48f, unit * 0.12f),
                    style = outline
                )
                // Main bag body
                scope.drawRoundRect(
                    color = item.primaryColor,
                    topLeft = Offset(bx, by),
                    size = Size(bw, bh),
                    cornerRadius = CornerRadius(unit * 0.12f, unit * 0.12f)
                )
                scope.drawRoundRect(
                    color = SumikkoBrown,
                    topLeft = Offset(bx, by),
                    size = Size(bw, bh),
                    cornerRadius = CornerRadius(unit * 0.12f, unit * 0.12f),
                    style = outline
                )
                // Front zipper pocket
                scope.drawRoundRect(
                    color = Color.White.copy(alpha = 0.75f),
                    topLeft = Offset(bx + bw * 0.16f, by + bh * 0.45f),
                    size = Size(bw * 0.68f, bh * 0.40f),
                    cornerRadius = CornerRadius(unit * 0.06f, unit * 0.06f)
                )
                scope.drawLine(
                    color = SumikkoBrown.copy(alpha = 0.65f),
                    start = Offset(bx + bw * 0.20f, by + bh * 0.56f),
                    end = Offset(bx + bw * 0.80f, by + bh * 0.56f),
                    strokeWidth = unit * 0.016f
                )
                // Dangling tiny plush bear keyring!
                val kx = bx + bw * 0.90f
                val ky = by + bh * 0.78f
                scope.drawLine(Color(0xFFFFD54F), Offset(bx + bw * 0.82f, by + bh * 0.54f), Offset(kx, ky - unit * 0.06f), unit * 0.018f)
                scope.drawCircle(item.secondaryColor, unit * 0.032f, Offset(kx - unit * 0.055f, ky - unit * 0.065f))
                scope.drawCircle(item.secondaryColor, unit * 0.032f, Offset(kx + unit * 0.055f, ky - unit * 0.065f))
                scope.drawCircle(item.secondaryColor, unit * 0.075f, Offset(kx, ky))
                scope.drawCircle(SumikkoBrown, unit * 0.075f, Offset(kx, ky), style = Stroke(unit * 0.018f))
                scope.drawCircle(SumikkoBrown, unit * 0.013f, Offset(kx - unit * 0.025f, ky - unit * 0.01f))
                scope.drawCircle(SumikkoBrown, unit * 0.013f, Offset(kx + unit * 0.025f, ky - unit * 0.01f))
            }

            "acc_rainbow_aura" -> {
                // Pastel rainbow arch behind character + fluffy clouds on both ends!
                val rainbowColors = listOf(
                    Color(0xFFFFADAD),
                    Color(0xFFFFD6A5),
                    Color(0xFFFDFFB6),
                    Color(0xFFCAFFBF),
                    Color(0xFF9BF6FF),
                    Color(0xFFBDB2FF)
                )
                rainbowColors.forEachIndexed { idx, color ->
                    val inset = idx * unit * 0.045f
                    val r = unit * 0.72f - inset
                    scope.drawArc(
                        color = color.copy(alpha = 0.88f),
                        startAngle = 180f,
                        sweepAngle = 180f,
                        useCenter = false,
                        topLeft = Offset(cx - r, cy + unit * 0.16f - r),
                        size = Size(r * 2f, r * 2f),
                        style = Stroke(width = unit * 0.048f, cap = StrokeCap.Round)
                    )
                }
                // Fluffy white clouds at both ends
                listOf(-unit * 0.62f, unit * 0.62f).forEach { dx ->
                    val cloudY = cy + unit * 0.18f
                    scope.drawCircle(Color.White, unit * 0.11f, Offset(cx + dx, cloudY))
                    scope.drawCircle(Color.White, unit * 0.09f, Offset(cx + dx - unit * 0.08f, cloudY + unit * 0.03f))
                    scope.drawCircle(Color.White, unit * 0.09f, Offset(cx + dx + unit * 0.08f, cloudY + unit * 0.03f))
                }
            }

            "acc_royal_cape" -> {
                // Flowing royal pink princess cape behind body
                val capePath = Path().apply {
                    moveTo(cx - unit * 0.28f, cy - unit * 0.02f)
                    lineTo(cx + unit * 0.28f, cy - unit * 0.02f)
                    cubicTo(cx + unit * 0.56f, cy + unit * 0.12f, cx + unit * 0.62f, cy + unit * 0.42f, cx + unit * 0.54f, cy + unit * 0.50f)
                    quadraticTo(cx, cy + unit * 0.58f, cx - unit * 0.54f, cy + unit * 0.50f)
                    cubicTo(cx - unit * 0.62f, cy + unit * 0.42f, cx - unit * 0.56f, cy + unit * 0.12f, cx - unit * 0.28f, cy - unit * 0.02f)
                    close()
                }
                val capeBrush = Brush.verticalGradient(
                    colors = listOf(Color(0xFFFF70A6), Color(0xFFE91E63)),
                    startY = cy - unit * 0.02f,
                    endY = cy + unit * 0.56f
                )
                scope.drawPath(capePath, brush = capeBrush)
                scope.drawPath(capePath, SumikkoBrown, style = outline)
                // Gold trim along cape bottom
                scope.drawArc(
                    color = Color(0xFFFFE082),
                    startAngle = 20f,
                    sweepAngle = 140f,
                    useCenter = false,
                    topLeft = Offset(cx - unit * 0.52f, cy + unit * 0.26f),
                    size = Size(unit * 1.04f, unit * 0.24f),
                    style = Stroke(width = unit * 0.025f, cap = StrokeCap.Round)
                )
            }
        }
    }

    // =========================================================================
    // 2. BOTTOMS (하의 — 곡선 스커트, 플리츠, 튜튜, 오로라 샤, 멜빵, 리본 반바지)
    // =========================================================================
    fun drawBottom(
        scope: DrawScope,
        itemId: String?,
        cx: Float,
        cy: Float,
        unit: Float
    ) {
        val item = ShopCatalog.itemById(itemId) ?: return
        val outline = Stroke(width = unit * 0.026f, cap = StrokeCap.Round, join = StrokeJoin.Round)
        val waistY = cy + unit * 0.16f
        val hemY = cy + unit * 0.43f

        // Smooth flared A-line skirt silhouette hugging waist & flaring gently
        val flaredSkirt = Path().apply {
            moveTo(cx - unit * 0.37f, waistY)
            quadraticTo(cx, waistY + unit * 0.05f, cx + unit * 0.37f, waistY)
            cubicTo(cx + unit * 0.44f, waistY + unit * 0.12f, cx + unit * 0.49f, hemY - unit * 0.04f, cx + unit * 0.48f, hemY)
            quadraticTo(cx, hemY + unit * 0.06f, cx - unit * 0.48f, hemY)
            cubicTo(cx - unit * 0.49f, hemY - unit * 0.04f, cx - unit * 0.44f, waistY + unit * 0.12f, cx - unit * 0.37f, waistY)
            close()
        }

        when (item.id) {
            "bottom_ribbon_shorts" -> {
                // Cute scalloped pastel culotte shorts with split hem
                val shorts = Path().apply {
                    moveTo(cx - unit * 0.38f, waistY)
                    quadraticTo(cx, waistY + unit * 0.04f, cx + unit * 0.38f, waistY)
                    lineTo(cx + unit * 0.43f, hemY - unit * 0.02f)
                    quadraticTo(cx + unit * 0.22f, hemY + unit * 0.04f, cx + unit * 0.02f, hemY - unit * 0.04f)
                    lineTo(cx, hemY - unit * 0.09f)
                    lineTo(cx - unit * 0.02f, hemY - unit * 0.04f)
                    quadraticTo(cx - unit * 0.22f, hemY + unit * 0.04f, cx - unit * 0.43f, hemY - unit * 0.02f)
                    close()
                }
                scope.drawPath(shorts, item.primaryColor)
                scope.drawPath(shorts, SumikkoBrown, style = outline)
                // Waistband + cute pink center ribbon bow
                scope.drawLine(Color.White.copy(alpha = 0.7f), Offset(cx - unit * 0.36f, waistY + unit * 0.045f), Offset(cx + unit * 0.36f, waistY + unit * 0.045f), unit * 0.02f)
                drawRibbonBow(scope, cx, waistY + unit * 0.055f, unit * 0.085f, item.secondaryColor)
            }

            "bottom_star_leggings" -> {
                // Leggings peeking underneath + star-printed flared skirt
                listOf(-unit * 0.20f, unit * 0.20f).forEach { dx ->
                    scope.drawRoundRect(
                        color = item.primaryColor.copy(alpha = 0.85f),
                        topLeft = Offset(cx + dx - unit * 0.09f, hemY - unit * 0.06f),
                        size = Size(unit * 0.18f, unit * 0.14f),
                        cornerRadius = CornerRadius(unit * 0.06f, unit * 0.06f)
                    )
                }
                scope.drawPath(flaredSkirt, item.primaryColor)
                scope.clipPath(flaredSkirt) {
                    listOf(-0.26f to 0.29f, 0f to 0.33f, 0.26f to 0.29f, -0.13f to 0.38f, 0.14f to 0.38f).forEach { (dx, dy) ->
                        drawStar5(scope, cx + unit * dx, cy + unit * dy, unit * 0.042f, item.secondaryColor)
                    }
                }
                scope.drawPath(flaredSkirt, SumikkoBrown, style = outline)
            }

            "bottom_denim_overall" -> {
                val denimBrush = Brush.verticalGradient(
                    colors = listOf(Color(0xFF8CB6EA), Color(0xFF6B98D4)),
                    startY = waistY - unit * 0.18f,
                    endY = hemY
                )
                scope.drawPath(flaredSkirt, brush = denimBrush)
                scope.drawPath(flaredSkirt, SumikkoBrown, style = outline)
                // Chest bib + straps
                scope.drawRoundRect(
                    brush = denimBrush,
                    topLeft = Offset(cx - unit * 0.21f, waistY - unit * 0.17f),
                    size = Size(unit * 0.42f, unit * 0.20f),
                    cornerRadius = CornerRadius(unit * 0.05f, unit * 0.05f)
                )
                scope.drawRoundRect(
                    color = SumikkoBrown,
                    topLeft = Offset(cx - unit * 0.21f, waistY - unit * 0.17f),
                    size = Size(unit * 0.42f, unit * 0.20f),
                    cornerRadius = CornerRadius(unit * 0.05f, unit * 0.05f),
                    style = outline
                )
                // Straps going up to shoulders
                scope.drawLine(Color(0xFF7AA7E0), Offset(cx - unit * 0.17f, waistY - unit * 0.24f), Offset(cx - unit * 0.17f, waistY - unit * 0.14f), unit * 0.055f)
                scope.drawLine(Color(0xFF7AA7E0), Offset(cx + unit * 0.17f, waistY - unit * 0.24f), Offset(cx + unit * 0.17f, waistY - unit * 0.14f), unit * 0.055f)
                // Gold buttons + center pocket
                scope.drawCircle(item.secondaryColor, unit * 0.030f, Offset(cx - unit * 0.15f, waistY - unit * 0.13f))
                scope.drawCircle(item.secondaryColor, unit * 0.030f, Offset(cx + unit * 0.15f, waistY - unit * 0.13f))
                scope.drawRoundRect(
                    color = Color.White.copy(alpha = 0.25f),
                    topLeft = Offset(cx - unit * 0.09f, waistY - unit * 0.10f),
                    size = Size(unit * 0.18f, unit * 0.09f),
                    cornerRadius = CornerRadius(unit * 0.03f, unit * 0.03f),
                    style = Stroke(unit * 0.015f)
                )
            }

            "bottom_check_pleats" -> {
                scope.drawPath(flaredSkirt, item.primaryColor)
                scope.clipPath(flaredSkirt) {
                    // Horizontal tartan stripes
                    scope.drawRect(Color(0xFFFFCDD2).copy(alpha = 0.7f), Offset(cx - unit * 0.5f, waistY + unit * 0.07f), Size(unit, unit * 0.045f))
                    scope.drawRect(Color.White.copy(alpha = 0.75f), Offset(cx - unit * 0.5f, waistY + unit * 0.18f), Size(unit, unit * 0.025f))
                    scope.drawRect(Color(0xFFAD1457).copy(alpha = 0.22f), Offset(cx - unit * 0.5f, waistY + unit * 0.22f), Size(unit, unit * 0.02f))
                    // Vertical pleat shadows & stripes
                    for (i in -3..3) {
                        val topX = cx + i * unit * 0.11f
                        val botX = cx + i * unit * 0.145f
                        scope.drawLine(Color.White.copy(alpha = 0.65f), Offset(topX, waistY), Offset(botX, hemY + unit * 0.06f), unit * 0.022f)
                        scope.drawLine(SumikkoBrown.copy(alpha = 0.38f), Offset(topX + unit * 0.022f, waistY), Offset(botX + unit * 0.022f, hemY + unit * 0.06f), unit * 0.016f)
                    }
                    // Waistband
                    scope.drawRect(Color(0xFFE56B8B), Offset(cx - unit * 0.45f, waistY), Size(unit * 0.9f, unit * 0.055f))
                }
                scope.drawPath(flaredSkirt, SumikkoBrown, style = outline)
            }

            "bottom_tutu" -> {
                // 2-tier fluffy ballerina tulle ruffles
                val backTier = Brush.horizontalGradient(listOf(Color(0xFFFFCDD2), Color(0xFFF8BBD0), Color(0xFFE1BEE7)))
                scope.drawPath(flaredSkirt, brush = backTier)
                for (i in -4..4) {
                    val px = cx + i * unit * 0.105f
                    scope.drawCircle(
                        color = if (i % 2 == 0) Color(0xFFFFE4EC) else Color(0xFFF3E5F5),
                        radius = unit * 0.075f,
                        center = Offset(px, hemY - unit * 0.01f)
                    )
                    scope.drawCircle(
                        color = SumikkoBrown.copy(alpha = 0.45f),
                        radius = unit * 0.075f,
                        center = Offset(px, hemY - unit * 0.01f),
                        style = Stroke(unit * 0.016f)
                    )
                }
                // Upper shorter ruffle layer
                for (i in -3..3) {
                    val px = cx + i * unit * 0.115f
                    scope.drawCircle(
                        color = Color(0xFFFFB7C5).copy(alpha = 0.9f),
                        radius = unit * 0.065f,
                        center = Offset(px, waistY + unit * 0.14f)
                    )
                }
                // Satin waist ribbon bow
                drawRibbonBow(scope, cx, waistY + unit * 0.03f, unit * 0.095f, Color(0xFFFF80AB))
            }

            "bottom_aurora_tulle" -> {
                val auroraBrush = Brush.horizontalGradient(
                    colors = listOf(Color(0xFFB2EBF2), Color(0xFFD1C4E9), Color(0xFFF8BBD0), Color(0xFFFFF59D)),
                    startX = cx - unit * 0.50f,
                    endX = cx + unit * 0.50f
                )
                scope.drawPath(flaredSkirt, brush = auroraBrush)
                scope.clipPath(flaredSkirt) {
                    // Sheer vertical tulle drape lines
                    for (i in -3..3) {
                        scope.drawLine(
                            color = Color.White.copy(alpha = 0.55f),
                            start = Offset(cx + i * unit * 0.10f, waistY),
                            end = Offset(cx + i * unit * 0.14f, hemY + unit * 0.06f),
                            strokeWidth = unit * 0.022f
                        )
                    }
                    // Sparkling glitters
                    listOf(-0.25f to 0.30f, 0.04f to 0.36f, 0.28f to 0.28f, -0.10f to 0.24f).forEach { (dx, dy) ->
                        drawSparkle4(scope, cx + unit * dx, cy + unit * dy, unit * 0.042f, Color.White)
                    }
                }
                // Scalloped aurora hem
                for (i in -4..4) {
                    scope.drawCircle(
                        color = Color.White.copy(alpha = 0.65f),
                        radius = unit * 0.05f,
                        center = Offset(cx + i * unit * 0.105f, hemY + unit * 0.01f)
                    )
                }
                scope.drawPath(flaredSkirt, SumikkoBrown.copy(alpha = 0.78f), style = outline)
                // Pearl waist trim
                for (i in -4..4) {
                    scope.drawCircle(Color.White, unit * 0.022f, Offset(cx + i * unit * 0.08f, waistY + unit * 0.025f))
                }
            }

            "bottom_polka_skirt" -> {
                scope.drawPath(flaredSkirt, item.primaryColor)
                scope.clipPath(flaredSkirt) {
                    listOf(-0.28f to 0.25f, -0.08f to 0.34f, 0.12f to 0.26f, 0.30f to 0.35f, -0.22f to 0.38f, 0.02f to 0.22f).forEach { (dx, dy) ->
                        scope.drawCircle(item.secondaryColor, unit * 0.042f, Offset(cx + unit * dx, cy + unit * dy))
                    }
                }
                scope.drawPath(flaredSkirt, SumikkoBrown, style = outline)
            }

            "bottom_banana_shorts" -> {
                val shorts = Path().apply {
                    moveTo(cx - unit * 0.38f, waistY)
                    quadraticTo(cx, waistY + unit * 0.04f, cx + unit * 0.38f, waistY)
                    lineTo(cx + unit * 0.42f, hemY - unit * 0.02f)
                    lineTo(cx + unit * 0.03f, hemY - unit * 0.03f)
                    lineTo(cx, hemY - unit * 0.09f)
                    lineTo(cx - unit * 0.03f, hemY - unit * 0.03f)
                    lineTo(cx - unit * 0.42f, hemY - unit * 0.02f)
                    close()
                }
                scope.drawPath(shorts, Color(0xFFFFFDE7))
                scope.clipPath(shorts) {
                    // Cute yellow banana crescents!
                    listOf(-0.22f to 0.28f, 0.02f to 0.25f, 0.22f to 0.31f).forEach { (dx, dy) ->
                        scope.drawArc(
                            color = Color(0xFFFFD54F),
                            startAngle = 20f,
                            sweepAngle = 160f,
                            useCenter = false,
                            topLeft = Offset(cx + unit * dx - unit * 0.06f, cy + unit * dy - unit * 0.05f),
                            size = Size(unit * 0.12f, unit * 0.10f),
                            style = Stroke(width = unit * 0.04f, cap = StrokeCap.Round)
                        )
                    }
                }
                scope.drawPath(shorts, SumikkoBrown, style = outline)
            }

            "bottom_carrot_pants" -> {
                scope.drawPath(flaredSkirt, item.primaryColor)
                scope.drawPath(flaredSkirt, SumikkoBrown, style = outline)
                // Straps + cute mini carrot patch on bib
                scope.drawLine(item.primaryColor, Offset(cx - unit * 0.17f, waistY - unit * 0.22f), Offset(cx - unit * 0.17f, waistY), unit * 0.052f)
                scope.drawLine(item.primaryColor, Offset(cx + unit * 0.17f, waistY - unit * 0.22f), Offset(cx + unit * 0.17f, waistY), unit * 0.052f)
                val carrot = Path().apply {
                    moveTo(cx - unit * 0.05f, waistY + unit * 0.06f)
                    lineTo(cx + unit * 0.05f, waistY + unit * 0.06f)
                    lineTo(cx, waistY + unit * 0.20f)
                    close()
                }
                scope.drawPath(carrot, Color(0xFFFF7043))
                scope.drawCircle(item.secondaryColor, unit * 0.032f, Offset(cx, waistY + unit * 0.04f))
            }

            "bottom_hanbok_chima" -> {
                val chimaBrush = Brush.verticalGradient(
                    colors = listOf(Color(0xFFB3E5FC), Color(0xFFE1F5FE), Color(0xFFFFE4EC)),
                    startY = waistY,
                    endY = hemY
                )
                scope.drawPath(flaredSkirt, brush = chimaBrush)
                scope.clipPath(flaredSkirt) {
                    // Gold Korean embroidery trim near hem
                    scope.drawRect(Color(0xFFFFE082), Offset(cx - unit * 0.5f, hemY - unit * 0.055f), Size(unit, unit * 0.025f))
                    listOf(-0.26f, -0.09f, 0.09f, 0.26f).forEach { dx ->
                        drawSparkle4(scope, cx + unit * dx, hemY - unit * 0.09f, unit * 0.028f, Color(0xFFFFD54F))
                    }
                }
                scope.drawPath(flaredSkirt, SumikkoBrown, style = outline)
            }

            "bottom_mermaid_tail" -> {
                val mermaidBrush = Brush.linearGradient(
                    colors = listOf(Color(0xFF80DEEA), Color(0xFFB3E5FC), Color(0xFFCE93D8)),
                    start = Offset(cx - unit * 0.4f, waistY),
                    end = Offset(cx + unit * 0.4f, hemY)
                )
                scope.drawPath(flaredSkirt, brush = mermaidBrush)
                scope.clipPath(flaredSkirt) {
                    // Scalloped mermaid scale arcs
                    for (row in 0..2) {
                        for (col in -3..3) {
                            val sx = cx + col * unit * 0.12f + (if (row % 2 == 1) unit * 0.06f else 0f)
                            val sy = waistY + unit * 0.05f + row * unit * 0.08f
                            scope.drawArc(
                                color = Color.White.copy(alpha = 0.65f),
                                startAngle = 0f,
                                sweepAngle = 180f,
                                useCenter = false,
                                topLeft = Offset(sx - unit * 0.055f, sy),
                                size = Size(unit * 0.11f, unit * 0.08f),
                                style = Stroke(unit * 0.018f)
                            )
                        }
                    }
                }
                scope.drawPath(flaredSkirt, SumikkoBrown, style = outline)
            }

            "bottom_galaxy_skirt" -> {
                val galaxyBrush = Brush.linearGradient(
                    colors = listOf(Color(0xFF283593), Color(0xFF5E35B1), Color(0xFFAB47BC)),
                    start = Offset(cx - unit * 0.45f, waistY),
                    end = Offset(cx + unit * 0.45f, hemY)
                )
                scope.drawPath(flaredSkirt, brush = galaxyBrush)
                scope.clipPath(flaredSkirt) {
                    drawStar5(scope, cx - unit * 0.22f, cy + unit * 0.29f, unit * 0.042f, Color(0xFFFFF176))
                    drawStar5(scope, cx + unit * 0.20f, cy + unit * 0.35f, unit * 0.036f, Color(0xFFFFF176))
                    drawSparkle4(scope, cx + unit * 0.02f, cy + unit * 0.26f, unit * 0.045f, Color.White)
                    drawSparkle4(scope, cx - unit * 0.06f, cy + unit * 0.38f, unit * 0.03f, Color(0xFF81D4FA))
                }
                scope.drawPath(flaredSkirt, SumikkoBrown, style = outline)
            }
        }
    }

    // =========================================================================
    // 3. TOPS (상의 — 몸 곡선 클리핑 + 퍼프 소매/후드/세일러 카라/프릴)
    // =========================================================================
    fun drawTop(
        scope: DrawScope,
        itemId: String?,
        cx: Float,
        cy: Float,
        unit: Float
    ) {
        val item = ShopCatalog.itemById(itemId) ?: return
        val outline = Stroke(width = unit * 0.025f, cap = StrokeCap.Round, join = StrokeJoin.Round)
        val bodyPath = createBodyPath(cx, cy, unit)
        val neckY = cy - unit * 0.01f
        val hemY = cy + unit * 0.23f

        // Puff sleeves on left & right shoulders (outside body clip so it looks like real clothing!)
        val sleeveColor = when (item.id) {
            "top_aurora_blouse" -> Color(0xFFE1BEE7)
            "top_check_vest" -> Color.White
            else -> item.primaryColor
        }
        listOf(-unit * 0.42f, unit * 0.42f).forEach { dx ->
            scope.drawOval(
                color = sleeveColor,
                topLeft = Offset(cx + dx - unit * 0.11f, neckY + unit * 0.01f),
                size = Size(unit * 0.22f, unit * 0.17f)
            )
            scope.drawOval(
                color = SumikkoBrown,
                topLeft = Offset(cx + dx - unit * 0.11f, neckY + unit * 0.01f),
                size = Size(unit * 0.22f, unit * 0.17f),
                style = outline
            )
        }

        // Main shirt clipped smoothly to the mochi body contour!
        scope.clipPath(bodyPath) {
            val shirtRectTop = neckY - unit * 0.03f
            val shirtHeight = hemY - shirtRectTop

            when (item.id) {
                "top_aurora_blouse" -> {
                    val auroraBrush = Brush.linearGradient(
                        colors = listOf(Color(0xFFF3E5F5), Color(0xFFE1BEE7), Color(0xFFB3E5FC), Color(0xFFFFE4EC)),
                        start = Offset(cx - unit * 0.4f, shirtRectTop),
                        end = Offset(cx + unit * 0.4f, hemY)
                    )
                    scope.drawRect(brush = auroraBrush, topLeft = Offset(cx - unit * 0.5f, shirtRectTop), size = Size(unit, shirtHeight))
                    // Layered lace collar frills
                    for (i in -3..3) {
                        scope.drawCircle(Color.White.copy(alpha = 0.9f), unit * 0.055f, Offset(cx + i * unit * 0.095f, neckY + unit * 0.04f))
                    }
                    drawRibbonBow(scope, cx, neckY + unit * 0.09f, unit * 0.08f, Color(0xFFFF80AB))
                    drawSparkle4(scope, cx - unit * 0.20f, neckY + unit * 0.15f, unit * 0.032f, Color.White)
                    drawSparkle4(scope, cx + unit * 0.22f, neckY + unit * 0.14f, unit * 0.032f, Color.White)
                }

                "top_check_vest" -> {
                    // White collared shirt underneath
                    scope.drawRect(Color.White, Offset(cx - unit * 0.5f, shirtRectTop), Size(unit, shirtHeight))
                    // Preppy pink plaid knit vest
                    scope.drawRect(item.primaryColor, Offset(cx - unit * 0.34f, shirtRectTop + unit * 0.02f), Size(unit * 0.68f, shirtHeight))
                    // V-neck cutout showing white shirt
                    val vNeck = Path().apply {
                        moveTo(cx - unit * 0.15f, shirtRectTop)
                        lineTo(cx, neckY + unit * 0.12f)
                        lineTo(cx + unit * 0.15f, shirtRectTop)
                        close()
                    }
                    scope.drawPath(vNeck, Color.White)
                    scope.drawPath(vNeck, item.secondaryColor, style = Stroke(unit * 0.022f))
                    // Plaid check lines
                    for (i in -2..2) {
                        scope.drawLine(item.secondaryColor.copy(alpha = 0.45f), Offset(cx + i * unit * 0.11f, neckY + unit * 0.06f), Offset(cx + i * unit * 0.11f, hemY), unit * 0.016f)
                    }
                    scope.drawLine(Color.White.copy(alpha = 0.65f), Offset(cx - unit * 0.35f, neckY + unit * 0.14f), Offset(cx + unit * 0.35f, neckY + unit * 0.14f), unit * 0.018f)
                }

                "top_sailor" -> {
                    scope.drawRect(Color.White, Offset(cx - unit * 0.5f, shirtRectTop), Size(unit, shirtHeight))
                    // Sky-blue sailor collar flap
                    val collar = Path().apply {
                        moveTo(cx - unit * 0.34f, shirtRectTop)
                        lineTo(cx - unit * 0.24f, neckY + unit * 0.13f)
                        lineTo(cx, neckY + unit * 0.16f)
                        lineTo(cx + unit * 0.24f, neckY + unit * 0.13f)
                        lineTo(cx + unit * 0.34f, shirtRectTop)
                        close()
                    }
                    scope.drawPath(collar, item.secondaryColor)
                    scope.drawPath(collar, SumikkoBrown, style = Stroke(unit * 0.02f))
                    // White sailor stripe
                    scope.drawLine(Color.White, Offset(cx - unit * 0.24f, neckY + unit * 0.10f), Offset(cx, neckY + unit * 0.13f), unit * 0.018f)
                    scope.drawLine(Color.White, Offset(cx + unit * 0.24f, neckY + unit * 0.10f), Offset(cx, neckY + unit * 0.13f), unit * 0.018f)
                    // Center red/pink sailor bow
                    drawRibbonBow(scope, cx, neckY + unit * 0.13f, unit * 0.085f, Color(0xFFFF6B8B))
                }

                "top_glitter_cardi" -> {
                    // White tee + open pink cardigan panels
                    scope.drawRect(Color.White, Offset(cx - unit * 0.5f, shirtRectTop), Size(unit, shirtHeight))
                    scope.drawRect(item.primaryColor, Offset(cx - unit * 0.5f, shirtRectTop), Size(unit * 0.40f, shirtHeight))
                    scope.drawRect(item.primaryColor, Offset(cx + unit * 0.10f, shirtRectTop), Size(unit * 0.40f, shirtHeight))
                    // Cardigan trim + gold buttons + sparkles
                    scope.drawLine(Color(0xFFFF6B9D), Offset(cx - unit * 0.10f, shirtRectTop), Offset(cx - unit * 0.10f, hemY), unit * 0.022f)
                    scope.drawLine(Color(0xFFFF6B9D), Offset(cx + unit * 0.10f, shirtRectTop), Offset(cx + unit * 0.10f, hemY), unit * 0.022f)
                    scope.drawCircle(item.secondaryColor, unit * 0.025f, Offset(cx - unit * 0.15f, neckY + unit * 0.08f))
                    scope.drawCircle(item.secondaryColor, unit * 0.025f, Offset(cx - unit * 0.15f, neckY + unit * 0.16f))
                    drawSparkle4(scope, cx + unit * 0.22f, neckY + unit * 0.11f, unit * 0.036f, item.secondaryColor)
                }

                "top_crop_hoodie" -> {
                    scope.drawRect(item.primaryColor, Offset(cx - unit * 0.5f, shirtRectTop), Size(unit, shirtHeight))
                    // Cozy curved hood collar around neck
                    scope.drawArc(
                        color = Color(0xFFA5D6A7),
                        startAngle = 0f,
                        sweepAngle = 180f,
                        useCenter = false,
                        topLeft = Offset(cx - unit * 0.24f, neckY - unit * 0.06f),
                        size = Size(unit * 0.48f, unit * 0.16f),
                        style = Stroke(width = unit * 0.055f, cap = StrokeCap.Round)
                    )
                    // White drawstrings with cute pom-poms
                    scope.drawLine(Color.White, Offset(cx - unit * 0.07f, neckY + unit * 0.04f), Offset(cx - unit * 0.07f, neckY + unit * 0.15f), unit * 0.022f)
                    scope.drawLine(Color.White, Offset(cx + unit * 0.07f, neckY + unit * 0.04f), Offset(cx + unit * 0.07f, neckY + unit * 0.15f), unit * 0.022f)
                    scope.drawCircle(Color(0xFFFFB7C5), unit * 0.026f, Offset(cx - unit * 0.07f, neckY + unit * 0.15f))
                    scope.drawCircle(Color(0xFFFFB7C5), unit * 0.026f, Offset(cx + unit * 0.07f, neckY + unit * 0.15f))
                }

                "top_bear_mtm" -> {
                    scope.drawRect(item.primaryColor, Offset(cx - unit * 0.5f, shirtRectTop), Size(unit, shirtHeight))
                    // Ribbed neckline
                    scope.drawArc(
                        color = Color(0xFFFFCC80),
                        startAngle = 0f,
                        sweepAngle = 180f,
                        useCenter = false,
                        topLeft = Offset(cx - unit * 0.18f, neckY - unit * 0.05f),
                        size = Size(unit * 0.36f, unit * 0.11f),
                        style = Stroke(width = unit * 0.036f, cap = StrokeCap.Round)
                    )
                    // Cute embroidered bear face in center
                    val by = neckY + unit * 0.13f
                    scope.drawCircle(item.secondaryColor, unit * 0.030f, Offset(cx - unit * 0.065f, by - unit * 0.055f))
                    scope.drawCircle(item.secondaryColor, unit * 0.030f, Offset(cx + unit * 0.065f, by - unit * 0.055f))
                    scope.drawCircle(item.secondaryColor, unit * 0.075f, Offset(cx, by))
                    scope.drawOval(Color(0xFFFFF3E0), Offset(cx - unit * 0.035f, by - unit * 0.005f), Size(unit * 0.07f, unit * 0.045f))
                    scope.drawCircle(SumikkoBrown, unit * 0.012f, Offset(cx - unit * 0.028f, by - unit * 0.02f))
                    scope.drawCircle(SumikkoBrown, unit * 0.012f, Offset(cx + unit * 0.028f, by - unit * 0.02f))
                }

                "top_striped_tee" -> {
                    scope.drawRect(Color.White, Offset(cx - unit * 0.5f, shirtRectTop), Size(unit, shirtHeight))
                    for (i in 0..4) {
                        scope.drawRect(
                            color = item.secondaryColor,
                            topLeft = Offset(cx - unit * 0.5f, shirtRectTop + i * unit * 0.055f),
                            size = Size(unit, unit * 0.026f)
                        )
                    }
                }

                "top_watermelon_tee" -> {
                    scope.drawRect(item.primaryColor, Offset(cx - unit * 0.5f, shirtRectTop), Size(unit, shirtHeight))
                    // Green watermelon rind bottom hem + black seeds
                    scope.drawRect(Color.White, Offset(cx - unit * 0.5f, hemY - unit * 0.06f), Size(unit, unit * 0.02f))
                    scope.drawRect(item.secondaryColor, Offset(cx - unit * 0.5f, hemY - unit * 0.04f), Size(unit, unit * 0.045f))
                    listOf(-0.20f to 0.06f, 0f to 0.11f, 0.20f to 0.06f, -0.10f to 0.14f, 0.12f to 0.14f).forEach { (dx, dy) ->
                        scope.drawCircle(SumikkoBrown, unit * 0.017f, Offset(cx + unit * dx, neckY + unit * dy))
                    }
                }

                "top_dino_hoodie" -> {
                    scope.drawRect(item.primaryColor, Offset(cx - unit * 0.5f, shirtRectTop), Size(unit, shirtHeight))
                    // Cute cream dino tummy stripes
                    scope.drawOval(item.secondaryColor, Offset(cx - unit * 0.18f, neckY + unit * 0.04f), Size(unit * 0.36f, unit * 0.19f))
                    scope.drawLine(Color(0xFF81C784), Offset(cx - unit * 0.14f, neckY + unit * 0.11f), Offset(cx + unit * 0.14f, neckY + unit * 0.11f), unit * 0.018f)
                    scope.drawLine(Color(0xFF81C784), Offset(cx - unit * 0.12f, neckY + unit * 0.17f), Offset(cx + unit * 0.12f, neckY + unit * 0.17f), unit * 0.018f)
                }

                "top_hanbok_jeogori" -> {
                    scope.drawRect(item.primaryColor, Offset(cx - unit * 0.5f, shirtRectTop), Size(unit, shirtHeight))
                    // White diagonal dongjeong collar + pink goreum ribbon
                    scope.drawLine(Color.White, Offset(cx - unit * 0.16f, shirtRectTop), Offset(cx + unit * 0.06f, neckY + unit * 0.13f), unit * 0.055f, cap = StrokeCap.Round)
                    scope.drawLine(Color.White, Offset(cx + unit * 0.16f, shirtRectTop), Offset(cx - unit * 0.02f, neckY + unit * 0.10f), unit * 0.055f, cap = StrokeCap.Round)
                    drawRibbonBow(scope, cx + unit * 0.08f, neckY + unit * 0.13f, unit * 0.075f, Color(0xFFFF6B8B))
                }

                "top_idol_jacket" -> {
                    scope.drawRect(Color.White, Offset(cx - unit * 0.5f, shirtRectTop), Size(unit, shirtHeight))
                    scope.drawRect(item.primaryColor, Offset(cx - unit * 0.5f, shirtRectTop), Size(unit * 0.41f, shirtHeight))
                    scope.drawRect(item.primaryColor, Offset(cx + unit * 0.09f, shirtRectTop), Size(unit * 0.41f, shirtHeight))
                    // Gold epaulettes & idol star badge
                    scope.drawLine(item.secondaryColor, Offset(cx - unit * 0.36f, neckY + unit * 0.02f), Offset(cx - unit * 0.20f, neckY + unit * 0.02f), unit * 0.036f, cap = StrokeCap.Round)
                    scope.drawLine(item.secondaryColor, Offset(cx + unit * 0.20f, neckY + unit * 0.02f), Offset(cx + unit * 0.36f, neckY + unit * 0.02f), unit * 0.036f, cap = StrokeCap.Round)
                    drawStar5(scope, cx + unit * 0.22f, neckY + unit * 0.12f, unit * 0.045f, item.secondaryColor)
                }

                "top_princess_corset" -> {
                    val corsBrush = Brush.verticalGradient(listOf(Color(0xFFFF9EBB), Color(0xFFFF6B9D)), shirtRectTop, hemY)
                    scope.drawRect(brush = corsBrush, topLeft = Offset(cx - unit * 0.5f, shirtRectTop), size = Size(unit, shirtHeight))
                    // Lace trim + criss-cross corset ribbons
                    for (i in -3..3) {
                        scope.drawCircle(Color.White, unit * 0.045f, Offset(cx + i * unit * 0.10f, neckY + unit * 0.02f))
                    }
                    scope.drawLine(Color.White, Offset(cx - unit * 0.08f, neckY + unit * 0.07f), Offset(cx + unit * 0.08f, neckY + unit * 0.14f), unit * 0.018f)
                    scope.drawLine(Color.White, Offset(cx + unit * 0.08f, neckY + unit * 0.07f), Offset(cx - unit * 0.08f, neckY + unit * 0.14f), unit * 0.018f)
                    drawMiniHeart(scope, cx, neckY + unit * 0.07f, unit * 0.038f, Color(0xFFFFE082))
                }
            }

            // Soft curved bottom hem line
            scope.drawLine(
                color = SumikkoBrown.copy(alpha = 0.65f),
                start = Offset(cx - unit * 0.44f, hemY - unit * 0.01f),
                end = Offset(cx + unit * 0.44f, hemY - unit * 0.01f),
                strokeWidth = unit * 0.024f
            )
        }
    }

    // =========================================================================
    // 4. SHOES (신발 — 리본 스니커즈, 메리제인, 털부츠, 샌들 등)
    // =========================================================================
    fun drawShoes(
        scope: DrawScope,
        itemId: String?,
        cx: Float,
        cy: Float,
        unit: Float
    ) {
        val item = ShopCatalog.itemById(itemId) ?: return
        val outline = Stroke(width = unit * 0.024f, cap = StrokeCap.Round)
        val shoeY = cy + unit * 0.39f
        val shoeW = unit * 0.23f
        val shoeH = unit * 0.13f

        listOf(-unit * 0.19f, unit * 0.19f).forEach { dx ->
            val left = cx + dx - shoeW / 2f
            // Thick cute sole
            scope.drawRoundRect(
                color = Color.White,
                topLeft = Offset(left, shoeY + shoeH * 0.55f),
                size = Size(shoeW, shoeH * 0.52f),
                cornerRadius = CornerRadius(unit * 0.05f, unit * 0.05f)
            )
            // Main shoe upper
            scope.drawRoundRect(
                color = item.primaryColor,
                topLeft = Offset(left, shoeY),
                size = Size(shoeW, shoeH * 0.85f),
                cornerRadius = CornerRadius(unit * 0.07f, unit * 0.07f)
            )
            scope.drawRoundRect(
                color = SumikkoBrown,
                topLeft = Offset(left, shoeY),
                size = Size(shoeW, shoeH),
                cornerRadius = CornerRadius(unit * 0.07f, unit * 0.07f),
                style = outline
            )

            when (item.id) {
                "shoes_fur_boots" -> {
                    // Fluffy white fur cuff on top of boots
                    for (i in -1..1) {
                        scope.drawCircle(Color.White, unit * 0.042f, Offset(cx + dx + i * unit * 0.06f, shoeY + unit * 0.01f))
                    }
                }

                "shoes_ribbon_sneaker" -> {
                    drawRibbonBow(scope, cx + dx, shoeY + unit * 0.03f, unit * 0.055f, item.secondaryColor)
                }

                "shoes_maryjane" -> {
                    // Glossy strap + gold sparkle buckle
                    scope.drawLine(item.secondaryColor, Offset(left + unit * 0.03f, shoeY + unit * 0.04f), Offset(left + shoeW - unit * 0.03f, shoeY + unit * 0.04f), unit * 0.025f)
                    scope.drawCircle(Color.White.copy(alpha = 0.8f), unit * 0.02f, Offset(cx + dx + unit * 0.05f, shoeY + unit * 0.06f))
                }

                "shoes_heart_sandal" -> {
                    drawMiniHeart(scope, cx + dx, shoeY + unit * 0.05f, unit * 0.04f, item.secondaryColor)
                }

                "shoes_bunny_slipper" -> {
                    // Cute bunny ears popping up from slippers
                    scope.drawOval(Color.White, Offset(cx + dx - unit * 0.065f, shoeY - unit * 0.09f), Size(unit * 0.05f, unit * 0.11f))
                    scope.drawOval(Color.White, Offset(cx + dx + unit * 0.015f, shoeY - unit * 0.09f), Size(unit * 0.05f, unit * 0.11f))
                    scope.drawOval(item.secondaryColor, Offset(cx + dx - unit * 0.052f, shoeY - unit * 0.07f), Size(unit * 0.025f, unit * 0.07f))
                    scope.drawOval(item.secondaryColor, Offset(cx + dx + unit * 0.028f, shoeY - unit * 0.07f), Size(unit * 0.025f, unit * 0.07f))
                }

                "shoes_frog_boots" -> {
                    // Googly frog eyes on top of rain boots!
                    scope.drawCircle(Color.White, unit * 0.042f, Offset(cx + dx - unit * 0.045f, shoeY - unit * 0.01f))
                    scope.drawCircle(Color.White, unit * 0.042f, Offset(cx + dx + unit * 0.045f, shoeY - unit * 0.01f))
                    scope.drawCircle(SumikkoBrown, unit * 0.018f, Offset(cx + dx - unit * 0.045f, shoeY - unit * 0.01f))
                    scope.drawCircle(SumikkoBrown, unit * 0.018f, Offset(cx + dx + unit * 0.045f, shoeY - unit * 0.01f))
                }

                "shoes_ballet" -> {
                    // Criss-cross pink satin ribbons
                    scope.drawLine(item.secondaryColor, Offset(left + unit * 0.04f, shoeY - unit * 0.03f), Offset(left + shoeW - unit * 0.04f, shoeY + unit * 0.06f), unit * 0.02f)
                    scope.drawLine(item.secondaryColor, Offset(left + shoeW - unit * 0.04f, shoeY - unit * 0.03f), Offset(left + unit * 0.04f, shoeY + unit * 0.06f), unit * 0.02f)
                }

                "shoes_roller" -> {
                    // Cute pink wheels under roller skates!
                    scope.drawCircle(item.secondaryColor, unit * 0.036f, Offset(left + unit * 0.055f, shoeY + shoeH + unit * 0.02f))
                    scope.drawCircle(item.secondaryColor, unit * 0.036f, Offset(left + shoeW - unit * 0.055f, shoeY + shoeH + unit * 0.02f))
                }

                "shoes_winged" -> {
                    // Mini angel wings on outer side of sneakers
                    val side = if (dx < 0) -1f else 1f
                    scope.drawOval(Color.White, Offset(cx + dx + side * unit * 0.08f - unit * 0.04f, shoeY - unit * 0.03f), Size(unit * 0.09f, unit * 0.06f))
                    scope.drawOval(SumikkoBrown, Offset(cx + dx + side * unit * 0.08f - unit * 0.04f, shoeY - unit * 0.03f), Size(unit * 0.09f, unit * 0.06f), style = Stroke(unit * 0.014f))
                }

                "shoes_glass_slipper" -> {
                    // Sparkly translucent glass highlights
                    drawSparkle4(scope, cx + dx, shoeY + unit * 0.04f, unit * 0.045f, Color.White)
                }

                else -> {
                    // Accent stripe / laces
                    scope.drawRoundRect(
                        color = item.secondaryColor,
                        topLeft = Offset(left + shoeW * 0.22f, shoeY + unit * 0.025f),
                        size = Size(shoeW * 0.56f, shoeH * 0.28f),
                        cornerRadius = CornerRadius(unit * 0.03f, unit * 0.03f)
                    )
                }
            }
        }
    }

    // =========================================================================
    // 5. FACE EXPRESSIONS (표정 6종)
    // =========================================================================
    fun drawFaceExpression(
        scope: DrawScope,
        itemId: String?,
        cx: Float,
        cy: Float,
        unit: Float
    ): Boolean {
        val item = ShopCatalog.itemById(itemId) ?: return false
        val eyeY = cy - unit * 0.14f
        val eyeDx = unit * 0.14f
        val stroke = Stroke(width = unit * 0.032f, cap = StrokeCap.Round)

        when (item.id) {
            "face_blush" -> {
                scope.drawCircle(SumikkoBrown, unit * 0.038f, Offset(cx - eyeDx, eyeY))
                scope.drawCircle(SumikkoBrown, unit * 0.038f, Offset(cx + eyeDx, eyeY))
                scope.drawOval(item.primaryColor.copy(alpha = 0.78f), Offset(cx - unit * 0.29f, eyeY + unit * 0.04f), Size(unit * 0.13f, unit * 0.08f))
                scope.drawOval(item.primaryColor.copy(alpha = 0.78f), Offset(cx + unit * 0.16f, eyeY + unit * 0.04f), Size(unit * 0.13f, unit * 0.08f))
            }

            "face_wink" -> {
                scope.drawCircle(SumikkoBrown, unit * 0.042f, Offset(cx - eyeDx, eyeY))
                scope.drawCircle(Color.White, unit * 0.015f, Offset(cx - eyeDx - unit * 0.012f, eyeY - unit * 0.012f))
                val wink = Path().apply {
                    moveTo(cx + eyeDx - unit * 0.055f, eyeY + unit * 0.01f)
                    quadraticTo(cx + eyeDx, eyeY - unit * 0.06f, cx + eyeDx + unit * 0.055f, eyeY + unit * 0.01f)
                }
                scope.drawPath(wink, SumikkoBrown, style = stroke)
            }

            "face_music" -> {
                listOf(-eyeDx, eyeDx).forEach { dx ->
                    val arc = Path().apply {
                        moveTo(cx + dx - unit * 0.05f, eyeY + unit * 0.02f)
                        quadraticTo(cx + dx, eyeY - unit * 0.06f, cx + dx + unit * 0.05f, eyeY + unit * 0.02f)
                    }
                    scope.drawPath(arc, SumikkoBrown, style = stroke)
                }
            }

            "face_star" -> {
                listOf(-eyeDx, eyeDx).forEach { dx ->
                    scope.drawCircle(SumikkoBrown, unit * 0.06f, Offset(cx + dx, eyeY))
                    drawStar5(scope, cx + dx, eyeY, unit * 0.038f, item.primaryColor)
                    scope.drawCircle(Color.White, unit * 0.014f, Offset(cx + dx + unit * 0.02f, eyeY + unit * 0.02f))
                }
            }

            "face_heart" -> {
                listOf(-eyeDx, eyeDx).forEach { dx ->
                    drawMiniHeart(scope, cx + dx, eyeY, unit * 0.06f, item.primaryColor)
                }
            }

            "face_sunglass" -> {
                scope.drawLine(SumikkoBrown, Offset(cx - eyeDx, eyeY), Offset(cx + eyeDx, eyeY), unit * 0.03f)
                listOf(-eyeDx, eyeDx).forEach { dx ->
                    drawMiniHeart(scope, cx + dx, eyeY, unit * 0.095f, item.primaryColor)
                    drawMiniHeart(scope, cx + dx, eyeY, unit * 0.095f, item.secondaryColor, isStroke = true, strokeW = unit * 0.020f)
                }
            }

            "face_dizzy" -> {
                // Hilarious swirl eyes (@ @)
                listOf(-eyeDx, eyeDx).forEach { dx ->
                    scope.drawCircle(SumikkoBrown, unit * 0.06f, Offset(cx + dx, eyeY), style = Stroke(unit * 0.022f))
                    scope.drawCircle(SumikkoBrown, unit * 0.03f, Offset(cx + dx, eyeY), style = Stroke(unit * 0.018f))
                }
            }

            "face_glasses" -> {
                // Smart round golden glasses + cute eyes inside
                scope.drawLine(item.primaryColor, Offset(cx - eyeDx + unit * 0.07f, eyeY), Offset(cx + eyeDx - unit * 0.07f, eyeY), unit * 0.024f)
                listOf(-eyeDx, eyeDx).forEach { dx ->
                    scope.drawCircle(item.secondaryColor.copy(alpha = 0.35f), unit * 0.085f, Offset(cx + dx, eyeY))
                    scope.drawCircle(item.primaryColor, unit * 0.085f, Offset(cx + dx, eyeY), style = Stroke(unit * 0.024f))
                    scope.drawCircle(SumikkoBrown, unit * 0.032f, Offset(cx + dx, eyeY))
                }
            }

            "face_cat_mouth" -> {
                // Adorable > ω < face!
                val leftArrow = Path().apply {
                    moveTo(cx - eyeDx - unit * 0.04f, eyeY - unit * 0.04f)
                    lineTo(cx - eyeDx + unit * 0.03f, eyeY)
                    lineTo(cx - eyeDx - unit * 0.04f, eyeY + unit * 0.04f)
                }
                val rightArrow = Path().apply {
                    moveTo(cx + eyeDx + unit * 0.04f, eyeY - unit * 0.04f)
                    lineTo(cx + eyeDx - unit * 0.03f, eyeY)
                    lineTo(cx + eyeDx + unit * 0.04f, eyeY + unit * 0.04f)
                }
                scope.drawPath(leftArrow, SumikkoBrown, style = stroke)
                scope.drawPath(rightArrow, SumikkoBrown, style = stroke)
                val wMouth = Path().apply {
                    moveTo(cx - unit * 0.06f, eyeY + unit * 0.05f)
                    quadraticTo(cx - unit * 0.03f, eyeY + unit * 0.10f, cx, eyeY + unit * 0.05f)
                    quadraticTo(cx + unit * 0.03f, eyeY + unit * 0.10f, cx + unit * 0.06f, eyeY + unit * 0.05f)
                }
                scope.drawPath(wMouth, SumikkoBrown, style = stroke)
            }

            "face_mustache" -> {
                // Distinguished gentleman curly mustache!
                scope.drawCircle(SumikkoBrown, unit * 0.038f, Offset(cx - eyeDx, eyeY))
                scope.drawCircle(SumikkoBrown, unit * 0.038f, Offset(cx + eyeDx, eyeY))
                val stache = Path().apply {
                    moveTo(cx, eyeY + unit * 0.05f)
                    cubicTo(cx - unit * 0.08f, eyeY + unit * 0.01f, cx - unit * 0.16f, eyeY + unit * 0.13f, cx - unit * 0.22f, eyeY + unit * 0.07f)
                    cubicTo(cx - unit * 0.14f, eyeY + unit * 0.16f, cx - unit * 0.04f, eyeY + unit * 0.12f, cx, eyeY + unit * 0.09f)
                    cubicTo(cx + unit * 0.04f, eyeY + unit * 0.12f, cx + unit * 0.14f, eyeY + unit * 0.16f, cx + unit * 0.22f, eyeY + unit * 0.07f)
                    cubicTo(cx + unit * 0.16f, eyeY + unit * 0.13f, cx + unit * 0.08f, eyeY + unit * 0.01f, cx, eyeY + unit * 0.05f)
                    close()
                }
                scope.drawPath(stache, item.primaryColor)
            }

            "face_sleepy" -> {
                // Closed peaceful eyes + funny floating snot bubble!
                listOf(-eyeDx, eyeDx).forEach { dx ->
                    scope.drawLine(SumikkoBrown, Offset(cx + dx - unit * 0.045f, eyeY), Offset(cx + dx + unit * 0.045f, eyeY), unit * 0.028f, cap = StrokeCap.Round)
                }
                scope.drawCircle(item.primaryColor.copy(alpha = 0.78f), unit * 0.075f, Offset(cx + unit * 0.09f, eyeY + unit * 0.09f))
                scope.drawCircle(Color.White, unit * 0.025f, Offset(cx + unit * 0.065f, eyeY + unit * 0.065f))
            }

            "face_teary" -> {
                // Big sparkling teary puppy eyes
                listOf(-eyeDx, eyeDx).forEach { dx ->
                    scope.drawCircle(SumikkoBrown, unit * 0.058f, Offset(cx + dx, eyeY))
                    scope.drawCircle(Color.White, unit * 0.024f, Offset(cx + dx - unit * 0.018f, eyeY - unit * 0.018f))
                    scope.drawCircle(item.primaryColor, unit * 0.024f, Offset(cx + dx + unit * 0.016f, eyeY + unit * 0.022f))
                }
            }

            else -> return false
        }
        return true
    }

    // =========================================================================
    // 6. HATS (모자 6종)
    // =========================================================================
    fun drawHat(
        scope: DrawScope,
        itemId: String?,
        cx: Float,
        cy: Float,
        unit: Float
    ) {
        val item = ShopCatalog.itemById(itemId) ?: return
        val outline = Stroke(width = unit * 0.026f, cap = StrokeCap.Round, join = StrokeJoin.Round)
        val hatY = cy - unit * 0.44f

        when (item.id) {
            "hat_ballcap" -> {
                scope.drawArc(item.primaryColor, 180f, 180f, true, Offset(cx - unit * 0.28f, hatY - unit * 0.12f), Size(unit * 0.56f, unit * 0.36f))
                scope.drawRoundRect(item.primaryColor, Offset(cx - unit * 0.24f, hatY + unit * 0.04f), Size(unit * 0.62f, unit * 0.085f), CornerRadius(unit * 0.04f, unit * 0.04f))
                scope.drawCircle(item.secondaryColor, unit * 0.036f, Offset(cx, hatY - unit * 0.01f))
            }

            "hat_bucket" -> {
                scope.drawRoundRect(item.primaryColor, Offset(cx - unit * 0.26f, hatY - unit * 0.14f), Size(unit * 0.52f, unit * 0.22f), CornerRadius(unit * 0.08f, unit * 0.08f))
                scope.drawOval(item.secondaryColor, Offset(cx - unit * 0.38f, hatY + unit * 0.02f), Size(unit * 0.76f, unit * 0.12f))
            }

            "hat_ribbon" -> {
                drawRibbonBow(scope, cx + unit * 0.22f, hatY + unit * 0.06f, unit * 0.15f, item.primaryColor)
            }

            "hat_strawberry" -> {
                scope.drawArc(item.primaryColor, 180f, 180f, true, Offset(cx - unit * 0.30f, hatY - unit * 0.14f), Size(unit * 0.60f, unit * 0.42f))
                scope.drawOval(item.secondaryColor, Offset(cx - unit * 0.11f, hatY - unit * 0.19f), Size(unit * 0.22f, unit * 0.09f))
                listOf(-0.12f, 0f, 0.12f).forEach { dx ->
                    scope.drawCircle(Color(0xFFFFF59D), unit * 0.02f, Offset(cx + unit * dx, hatY - unit * 0.01f))
                }
            }

            "hat_cat_beret" -> {
                scope.drawOval(item.primaryColor, Offset(cx - unit * 0.34f, hatY - unit * 0.10f), Size(unit * 0.68f, unit * 0.22f))
                listOf(-unit * 0.18f, unit * 0.18f).forEach { dx ->
                    val ear = Path().apply {
                        moveTo(cx + dx - unit * 0.07f, hatY - unit * 0.04f)
                        lineTo(cx + dx, hatY - unit * 0.20f)
                        lineTo(cx + dx + unit * 0.07f, hatY - unit * 0.04f)
                        close()
                    }
                    scope.drawPath(ear, item.primaryColor)
                    scope.drawPath(ear, SumikkoBrown, style = outline)
                }
            }

            "hat_tiara" -> {
                val crown = Path().apply {
                    moveTo(cx - unit * 0.24f, hatY + unit * 0.06f)
                    lineTo(cx - unit * 0.20f, hatY - unit * 0.13f)
                    lineTo(cx - unit * 0.08f, hatY - unit * 0.02f)
                    lineTo(cx, hatY - unit * 0.21f)
                    lineTo(cx + unit * 0.08f, hatY - unit * 0.02f)
                    lineTo(cx + unit * 0.20f, hatY - unit * 0.13f)
                    lineTo(cx + unit * 0.24f, hatY + unit * 0.06f)
                    close()
                }
                scope.drawPath(crown, item.primaryColor)
                scope.drawPath(crown, SumikkoBrown, style = outline)
                drawMiniHeart(scope, cx, hatY - unit * 0.02f, unit * 0.045f, item.secondaryColor)
                scope.drawCircle(Color.White, unit * 0.022f, Offset(cx - unit * 0.14f, hatY - unit * 0.01f))
                scope.drawCircle(Color.White, unit * 0.022f, Offset(cx + unit * 0.14f, hatY - unit * 0.01f))
            }

            "hat_sprout" -> {
                // Cute two-leaf green sprout popping out on top!
                scope.drawLine(item.secondaryColor, Offset(cx, hatY + unit * 0.06f), Offset(cx, hatY - unit * 0.12f), unit * 0.032f, cap = StrokeCap.Round)
                scope.drawOval(item.primaryColor, Offset(cx - unit * 0.16f, hatY - unit * 0.19f), Size(unit * 0.16f, unit * 0.09f))
                scope.drawOval(item.primaryColor, Offset(cx, hatY - unit * 0.19f), Size(unit * 0.16f, unit * 0.09f))
                scope.drawOval(SumikkoBrown, Offset(cx - unit * 0.16f, hatY - unit * 0.19f), Size(unit * 0.16f, unit * 0.09f), style = Stroke(unit * 0.018f))
                scope.drawOval(SumikkoBrown, Offset(cx, hatY - unit * 0.19f), Size(unit * 0.16f, unit * 0.09f), style = Stroke(unit * 0.018f))
            }

            "hat_fried_egg" -> {
                // Hilarious sunny-side-up fried egg plopped right on head!
                scope.drawOval(Color.White, Offset(cx - unit * 0.30f, hatY - unit * 0.05f), Size(unit * 0.60f, unit * 0.18f))
                scope.drawOval(SumikkoBrown, Offset(cx - unit * 0.30f, hatY - unit * 0.05f), Size(unit * 0.60f, unit * 0.18f), style = outline)
                scope.drawCircle(item.secondaryColor, unit * 0.105f, Offset(cx, hatY - unit * 0.01f))
                scope.drawCircle(Color.White.copy(alpha = 0.8f), unit * 0.028f, Offset(cx - unit * 0.035f, hatY - unit * 0.045f))
            }

            "hat_bunny_ears" -> {
                // Tall cute bunny ears headband
                listOf(-unit * 0.14f, unit * 0.14f).forEach { dx ->
                    scope.drawOval(Color.White, Offset(cx + dx - unit * 0.075f, hatY - unit * 0.32f), Size(unit * 0.15f, unit * 0.38f))
                    scope.drawOval(SumikkoBrown, Offset(cx + dx - unit * 0.075f, hatY - unit * 0.32f), Size(unit * 0.15f, unit * 0.38f), style = outline)
                    scope.drawOval(item.secondaryColor, Offset(cx + dx - unit * 0.04f, hatY - unit * 0.25f), Size(unit * 0.08f, unit * 0.24f))
                }
            }

            "hat_chef" -> {
                // Fluffy chef toque hat
                scope.drawRoundRect(Color.White, Offset(cx - unit * 0.22f, hatY - unit * 0.06f), Size(unit * 0.44f, unit * 0.15f), CornerRadius(unit * 0.04f, unit * 0.04f))
                scope.drawCircle(Color.White, unit * 0.13f, Offset(cx - unit * 0.13f, hatY - unit * 0.12f))
                scope.drawCircle(Color.White, unit * 0.15f, Offset(cx, hatY - unit * 0.16f))
                scope.drawCircle(Color.White, unit * 0.13f, Offset(cx + unit * 0.13f, hatY - unit * 0.12f))
                scope.drawRoundRect(SumikkoBrown, Offset(cx - unit * 0.22f, hatY - unit * 0.06f), Size(unit * 0.44f, unit * 0.15f), CornerRadius(unit * 0.04f, unit * 0.04f), style = outline)
            }

            "hat_witch" -> {
                // Starry purple wizard/witch pointy hat
                scope.drawOval(item.primaryColor, Offset(cx - unit * 0.38f, hatY + unit * 0.01f), Size(unit * 0.76f, unit * 0.13f))
                val cone = Path().apply {
                    moveTo(cx - unit * 0.22f, hatY + unit * 0.05f)
                    lineTo(cx + unit * 0.04f, hatY - unit * 0.32f)
                    lineTo(cx + unit * 0.22f, hatY + unit * 0.05f)
                    close()
                }
                scope.drawPath(cone, item.primaryColor)
                scope.drawPath(cone, SumikkoBrown, style = outline)
                drawStar5(scope, cx, hatY - unit * 0.07f, unit * 0.055f, item.secondaryColor)
            }

            "hat_angel_halo" -> {
                // Floating glowing golden angel halo!
                scope.drawOval(
                    color = item.primaryColor,
                    topLeft = Offset(cx - unit * 0.24f, hatY - unit * 0.20f),
                    size = Size(unit * 0.48f, unit * 0.12f),
                    style = Stroke(width = unit * 0.045f)
                )
                drawSparkle4(scope, cx + unit * 0.26f, hatY - unit * 0.16f, unit * 0.04f, Color.White)
            }
        }
    }

    // =========================================================================
    // 7. FRONT ACCESSORIES (진주 하트 목걸이, 골드 체인 하트백, 헤드폰, 5각 별 요술봉)
    // =========================================================================
    fun drawFrontAccessory(
        scope: DrawScope,
        itemId: String?,
        cx: Float,
        cy: Float,
        unit: Float
    ) {
        val item = ShopCatalog.itemById(itemId) ?: return
        val outline = Stroke(width = unit * 0.024f, cap = StrokeCap.Round, join = StrokeJoin.Round)

        when (item.id) {
            "acc_pearl_necklace" -> {
                // Glossy pearl strand curving gracefully + pink heart pendant
                for (i in -4..4) {
                    val t = i / 4f
                    val px = cx + t * unit * 0.28f
                    val py = cy + unit * 0.005f + (1f - t * t) * unit * 0.065f
                    scope.drawCircle(Color(0xFFFFFDF7), unit * 0.032f, Offset(px, py))
                    scope.drawCircle(SumikkoBrown.copy(alpha = 0.55f), unit * 0.032f, Offset(px, py), style = Stroke(unit * 0.013f))
                    scope.drawCircle(Color.White, unit * 0.011f, Offset(px - unit * 0.009f, py - unit * 0.009f))
                }
                drawMiniHeart(scope, cx, cy + unit * 0.105f, unit * 0.048f, Color(0xFFFF80AB))
                drawMiniHeart(scope, cx, cy + unit * 0.105f, unit * 0.048f, SumikkoBrown, isStroke = true, strokeW = unit * 0.016f)
            }

            "acc_heart_bag" -> {
                // Gold beaded crossbody chain + puffy glossy heart purse
                val steps = 11
                for (s in 0..steps) {
                    val f = s / steps.toFloat()
                    val sx = cx - unit * 0.25f + f * unit * 0.54f
                    val sy = cy - unit * 0.01f + f * unit * 0.23f
                    scope.drawCircle(Color(0xFFFFD54F), unit * 0.018f, Offset(sx, sy))
                }
                val hx = cx + unit * 0.30f
                val hy = cy + unit * 0.24f
                drawMiniHeart(scope, hx, hy, unit * 0.125f, item.primaryColor)
                drawMiniHeart(scope, hx, hy, unit * 0.125f, SumikkoBrown, isStroke = true, strokeW = unit * 0.022f)
                // Glossy highlight + gold clasp dot
                scope.drawCircle(Color.White.copy(alpha = 0.7f), unit * 0.025f, Offset(hx - unit * 0.04f, hy - unit * 0.03f))
                scope.drawCircle(Color(0xFFFFE082), unit * 0.022f, Offset(hx, hy + unit * 0.01f))
            }

            "acc_pink_headphone" -> {
                // Cushioned headband
                scope.drawArc(
                    color = item.primaryColor,
                    startAngle = 192f,
                    sweepAngle = 156f,
                    useCenter = false,
                    topLeft = Offset(cx - unit * 0.43f, cy - unit * 0.49f),
                    size = Size(unit * 0.86f, unit * 0.64f),
                    style = Stroke(width = unit * 0.062f, cap = StrokeCap.Round)
                )
                scope.drawArc(
                    color = Color.White.copy(alpha = 0.55f),
                    startAngle = 215f,
                    sweepAngle = 110f,
                    useCenter = false,
                    topLeft = Offset(cx - unit * 0.41f, cy - unit * 0.47f),
                    size = Size(unit * 0.82f, unit * 0.60f),
                    style = Stroke(width = unit * 0.018f, cap = StrokeCap.Round)
                )
                listOf(-unit * 0.42f, unit * 0.42f).forEach { dx ->
                    scope.drawOval(Color.White, Offset(cx + dx - unit * 0.08f, cy - unit * 0.23f), Size(unit * 0.16f, unit * 0.24f))
                    scope.drawOval(item.primaryColor, Offset(cx + dx - unit * 0.065f, cy - unit * 0.21f), Size(unit * 0.13f, unit * 0.20f))
                    scope.drawOval(SumikkoBrown, Offset(cx + dx - unit * 0.08f, cy - unit * 0.23f), Size(unit * 0.16f, unit * 0.24f), style = outline)
                    drawMiniHeart(scope, cx + dx, cy - unit * 0.11f, unit * 0.032f, Color.White)
                }
            }

            "acc_star_wand" -> {
                // Real 5-point golden magic wand + pink ribbon + sparkles!
                val topX = cx + unit * 0.48f
                val topY = cy - unit * 0.20f
                val botX = cx + unit * 0.41f
                val botY = cy + unit * 0.25f

                // Wand shaft
                scope.drawLine(Color(0xFFFFE082), Offset(topX, topY), Offset(botX, botY), unit * 0.044f, cap = StrokeCap.Round)
                scope.drawLine(SumikkoBrown.copy(alpha = 0.7f), Offset(topX, topY), Offset(botX, botY), unit * 0.014f, cap = StrokeCap.Round)

                // Twin fluttering pink ribbon tails under star
                drawRibbonBow(scope, topX - unit * 0.015f, topY + unit * 0.12f, unit * 0.085f, item.secondaryColor)

                // 5-point golden star head + pink center gem
                drawStar5(scope, topX, topY, unit * 0.145f, item.primaryColor, outlineColor = SumikkoBrown, outlineWidth = unit * 0.022f)
                scope.drawCircle(item.secondaryColor, unit * 0.045f, Offset(topX, topY))
                scope.drawCircle(Color.White.copy(alpha = 0.85f), unit * 0.018f, Offset(topX - unit * 0.015f, topY - unit * 0.015f))

                // Floating magic sparkles around wand
                drawSparkle4(scope, topX + unit * 0.15f, topY - unit * 0.12f, unit * 0.04f, Color(0xFFFFD54F))
                drawSparkle4(scope, topX - unit * 0.14f, topY - unit * 0.14f, unit * 0.032f, Color(0xFFFF80AB))
            }

            "acc_green_onion" -> {
                // Hilarious giant grocery-store green onion bundle hugged on the right side!
                val ox = cx + unit * 0.42f
                val oy = cy + unit * 0.08f
                // White lower stalk
                scope.drawLine(Color(0xFFFAFAFA), Offset(ox - unit * 0.05f, oy + unit * 0.22f), Offset(ox, oy + unit * 0.02f), unit * 0.085f, cap = StrokeCap.Round)
                // Two vibrant green upper stalks
                scope.drawLine(Color(0xFF66BB6A), Offset(ox, oy + unit * 0.03f), Offset(ox - unit * 0.06f, oy - unit * 0.30f), unit * 0.065f, cap = StrokeCap.Round)
                scope.drawLine(Color(0xFF43A047), Offset(ox + unit * 0.02f, oy + unit * 0.02f), Offset(ox + unit * 0.11f, oy - unit * 0.26f), unit * 0.058f, cap = StrokeCap.Round)
                // Little red rubber band tying the bundle
                scope.drawLine(Color(0xFFFF5252), Offset(ox - unit * 0.06f, oy + unit * 0.05f), Offset(ox + unit * 0.06f, oy + unit * 0.05f), unit * 0.028f, cap = StrokeCap.Round)
                // Cute root whiskers at bottom
                scope.drawLine(SumikkoBrown.copy(alpha = 0.5f), Offset(ox - unit * 0.05f, oy + unit * 0.25f), Offset(ox - unit * 0.08f, oy + unit * 0.30f), unit * 0.015f)
                scope.drawLine(SumikkoBrown.copy(alpha = 0.5f), Offset(ox - unit * 0.04f, oy + unit * 0.25f), Offset(ox - unit * 0.02f, oy + unit * 0.31f), unit * 0.015f)
            }

            "acc_icecream" -> {
                // Cute double-scoop strawberry & vanilla ice cream cone with cherry on top!
                val ix = cx + unit * 0.45f
                val iy = cy + unit * 0.05f
                val cone = Path().apply {
                    moveTo(ix - unit * 0.09f, iy + unit * 0.02f)
                    lineTo(ix + unit * 0.09f, iy + unit * 0.02f)
                    lineTo(ix, iy + unit * 0.26f)
                    close()
                }
                scope.drawPath(cone, Color(0xFFE0B07B))
                scope.drawPath(cone, SumikkoBrown, style = outline)
                // Vanilla bottom scoop
                scope.drawCircle(Color(0xFFFFF8E1), unit * 0.105f, Offset(ix, iy - unit * 0.02f))
                scope.drawCircle(SumikkoBrown, unit * 0.105f, Offset(ix, iy - unit * 0.02f), style = outline)
                // Strawberry top scoop
                scope.drawCircle(Color(0xFFFFB3C6), unit * 0.095f, Offset(ix, iy - unit * 0.13f))
                scope.drawCircle(SumikkoBrown, unit * 0.095f, Offset(ix, iy - unit * 0.13f), style = outline)
                // Bright red cherry on top
                scope.drawCircle(Color(0xFFFF4D6D), unit * 0.038f, Offset(ix + unit * 0.02f, iy - unit * 0.23f))
            }

            "acc_watermelon_tube" -> {
                // Chunky summer watermelon swim tube wrapped right around the tummy!
                val tubeTop = cy + unit * 0.14f
                val tubeH = unit * 0.22f
                // Green outer rind
                scope.drawOval(Color(0xFF4CAF50), Offset(cx - unit * 0.54f, tubeTop), Size(unit * 1.08f, tubeH))
                // Pink-red watermelon inner ring
                scope.drawOval(Color(0xFFFF6B8B), Offset(cx - unit * 0.47f, tubeTop + unit * 0.025f), Size(unit * 0.94f, tubeH - unit * 0.05f))
                scope.drawOval(SumikkoBrown, Offset(cx - unit * 0.54f, tubeTop), Size(unit * 1.08f, tubeH), style = outline)
                // Cute black watermelon seeds
                listOf(-0.32f, -0.16f, 0f, 0.16f, 0.32f).forEach { dx ->
                    scope.drawCircle(SumikkoBrown, unit * 0.018f, Offset(cx + unit * dx, tubeTop + tubeH * 0.54f))
                }
            }

            "acc_rubber_duck" -> {
                // Adorable yellow rubber ducky floating right beside the character!
                val dx = cx + unit * 0.50f
                val dy = cy + unit * 0.24f
                // Duck body
                scope.drawOval(Color(0xFFFFEB3B), Offset(dx - unit * 0.15f, dy), Size(unit * 0.30f, unit * 0.19f))
                scope.drawOval(SumikkoBrown, Offset(dx - unit * 0.15f, dy), Size(unit * 0.30f, unit * 0.19f), style = outline)
                // Duck head
                scope.drawCircle(Color(0xFFFFEB3B), unit * 0.105f, Offset(dx - unit * 0.05f, dy - unit * 0.05f))
                scope.drawCircle(SumikkoBrown, unit * 0.105f, Offset(dx - unit * 0.05f, dy - unit * 0.05f), style = outline)
                // Orange beak & cute dot eye
                scope.drawOval(Color(0xFFFF9800), Offset(dx - unit * 0.19f, dy - unit * 0.06f), Size(unit * 0.09f, unit * 0.055f))
                scope.drawCircle(SumikkoBrown, unit * 0.018f, Offset(dx - unit * 0.08f, dy - unit * 0.07f))
                // Water splash droplet
                scope.drawCircle(Color(0xFF81D4FA), unit * 0.026f, Offset(dx + unit * 0.14f, dy - unit * 0.06f))
            }

            "acc_royal_cape" -> {
                // White fluffy fur collar + shiny gold heart brooch in front of neck
                for (i in -3..3) {
                    scope.drawCircle(Color.White, unit * 0.055f, Offset(cx + i * unit * 0.09f, cy + unit * 0.01f))
                }
                scope.drawCircle(Color(0xFFFFD54F), unit * 0.052f, Offset(cx, cy + unit * 0.04f))
                scope.drawCircle(SumikkoBrown, unit * 0.052f, Offset(cx, cy + unit * 0.04f), style = Stroke(unit * 0.018f))
                drawMiniHeart(scope, cx, cy + unit * 0.04f, unit * 0.028f, Color(0xFFFF4D79))
            }
        }
    }

    // =========================================================================
    // 8. STANDALONE SHOP THUMBNAIL PREVIEW (상점 카드 실제 아이템 일러스트)
    // =========================================================================
    fun drawShopThumbnail(
        scope: DrawScope,
        itemId: String
    ) {
        val item = ShopCatalog.itemById(itemId) ?: return
        val w = scope.size.width
        val h = scope.size.height
        val cx = w / 2f
        val cy = h / 2f
        val u = scope.size.minDimension

        when (item.category) {
            com.jjstudy.app.domain.model.ItemCategory.HAT -> {
                drawHat(scope, item.id, cx, cy + u * 0.44f, u * 0.95f)
            }

            com.jjstudy.app.domain.model.ItemCategory.FACE -> {
                // Soft cream mini face circle as backdrop for expression
                scope.drawCircle(Color(0xFFFFFDF7), u * 0.42f, Offset(cx, cy))
                scope.drawCircle(SumikkoBrown.copy(alpha = 0.35f), u * 0.42f, Offset(cx, cy), style = Stroke(u * 0.03f))
                drawFaceExpression(scope, item.id, cx, cy + u * 0.14f, u * 0.95f)
            }

            com.jjstudy.app.domain.model.ItemCategory.TOP -> {
                drawTop(scope, item.id, cx, cy - u * 0.08f, u * 0.96f)
            }

            com.jjstudy.app.domain.model.ItemCategory.BOTTOM -> {
                drawBottom(scope, item.id, cx, cy - u * 0.28f, u * 0.94f)
            }

            com.jjstudy.app.domain.model.ItemCategory.SHOES -> {
                drawShoes(scope, item.id, cx, cy - u * 0.44f, u * 1.15f)
            }

            com.jjstudy.app.domain.model.ItemCategory.ACCESSORY -> {
                when (item.id) {
                    "acc_aurora_wings" -> drawBackAccessory(scope, item.id, cx, cy, u * 0.62f)
                    "acc_rainbow_aura" -> drawBackAccessory(scope, item.id, cx, cy + u * 0.16f, u * 0.62f)
                    "acc_royal_cape" -> {
                        drawBackAccessory(scope, item.id, cx, cy - u * 0.20f, u * 0.78f)
                        drawFrontAccessory(scope, item.id, cx, cy - u * 0.20f, u * 0.78f)
                    }
                    "acc_keyring_backpack" -> drawBackAccessory(scope, item.id, cx - u * 0.34f, cy - u * 0.14f, u * 1.15f)
                    "acc_star_wand" -> drawFrontAccessory(scope, item.id, cx - u * 0.44f, cy, u * 1.05f)
                    "acc_green_onion" -> drawFrontAccessory(scope, item.id, cx - u * 0.42f, cy - u * 0.04f, u * 1.05f)
                    "acc_icecream" -> drawFrontAccessory(scope, item.id, cx - u * 0.45f, cy - u * 0.02f, u * 1.15f)
                    "acc_watermelon_tube" -> drawFrontAccessory(scope, item.id, cx, cy - u * 0.20f, u * 0.85f)
                    "acc_rubber_duck" -> drawFrontAccessory(scope, item.id, cx - u * 0.50f, cy - u * 0.24f, u * 1.25f)
                    "acc_pink_headphone" -> drawFrontAccessory(scope, item.id, cx, cy + u * 0.22f, u * 0.85f)
                    "acc_heart_bag" -> drawFrontAccessory(scope, item.id, cx - u * 0.16f, cy - u * 0.12f, u * 1.1f)
                    else -> drawFrontAccessory(scope, item.id, cx, cy - u * 0.04f, u * 1.25f)
                }
            }
        }
    }

    // =========================================================================
    // SHARED VECTOR SHAPE HELPERS
    // =========================================================================
    private fun drawRibbonBow(scope: DrawScope, cx: Float, cy: Float, r: Float, color: Color) {
        val outline = Stroke(width = r * 0.18f, cap = StrokeCap.Round, join = StrokeJoin.Round)
        val left = Path().apply {
            moveTo(cx, cy)
            cubicTo(cx - r * 1.15f, cy - r * 0.85f, cx - r * 1.25f, cy + r * 0.85f, cx, cy)
            close()
        }
        val right = Path().apply {
            moveTo(cx, cy)
            cubicTo(cx + r * 1.15f, cy - r * 0.85f, cx + r * 1.25f, cy + r * 0.85f, cx, cy)
            close()
        }
        scope.drawPath(left, color)
        scope.drawPath(right, color)
        scope.drawPath(left, SumikkoBrown.copy(alpha = 0.75f), style = outline)
        scope.drawPath(right, SumikkoBrown.copy(alpha = 0.75f), style = outline)
        scope.drawCircle(Color.White.copy(alpha = 0.9f), r * 0.28f, Offset(cx, cy))
        scope.drawCircle(color, r * 0.20f, Offset(cx, cy))
    }

    private fun drawStar5(
        scope: DrawScope,
        cx: Float,
        cy: Float,
        outerR: Float,
        color: Color,
        outlineColor: Color? = null,
        outlineWidth: Float = 2f
    ) {
        val innerR = outerR * 0.45f
        val path = Path()
        for (i in 0 until 10) {
            val angle = -PI / 2.0 + i * PI / 5.0
            val r = if (i % 2 == 0) outerR else innerR
            val x = cx + (cos(angle) * r).toFloat()
            val y = cy + (sin(angle) * r).toFloat()
            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        path.close()
        scope.drawPath(path, color)
        if (outlineColor != null) {
            scope.drawPath(path, outlineColor, style = Stroke(width = outlineWidth, join = StrokeJoin.Round))
        }
    }

    private fun drawSparkle4(scope: DrawScope, cx: Float, cy: Float, r: Float, color: Color) {
        val path = Path().apply {
            moveTo(cx, cy - r)
            quadraticTo(cx, cy, cx + r, cy)
            quadraticTo(cx, cy, cx, cy + r)
            quadraticTo(cx, cy, cx - r, cy)
            quadraticTo(cx, cy, cx, cy - r)
            close()
        }
        scope.drawPath(path, color)
    }

    private fun drawMiniHeart(
        scope: DrawScope,
        cx: Float,
        cy: Float,
        r: Float,
        color: Color,
        isStroke: Boolean = false,
        strokeW: Float = 2f
    ) {
        val path = Path().apply {
            moveTo(cx, cy + r * 0.75f)
            cubicTo(cx - r * 1.15f, cy + r * 0.1f, cx - r * 0.9f, cy - r * 0.95f, cx, cy - r * 0.3f)
            cubicTo(cx + r * 0.9f, cy - r * 0.95f, cx + r * 1.15f, cy + r * 0.1f, cx, cy + r * 0.75f)
            close()
        }
        if (isStroke) {
            scope.drawPath(path, color, style = Stroke(width = strokeW))
        } else {
            scope.drawPath(path, color)
        }
    }
}
