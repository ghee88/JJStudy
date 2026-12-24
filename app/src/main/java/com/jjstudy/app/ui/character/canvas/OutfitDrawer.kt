package com.jjstudy.app.ui.character.canvas

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import com.jjstudy.app.data.catalog.ShopCatalog
import com.jjstudy.app.ui.theme.SumikkoBrown

/**
 * 공식 스미코구라시 의상 레퍼런스(대남극전, 아쿠아리움, 스미코 섬, 스미코 타운)를
 * 벤치마킹한 12종 원피스(상+하의) 풀 코스튬/드레스 드로어.
 */
object OutfitDrawer {

    private fun outline(unit: Float) =
        Stroke(width = unit * 0.032f, cap = StrokeCap.Round, join = StrokeJoin.Round)

    /**
     * 캐릭터 뒤쪽 레이어 (상어 꼬리·등지느러미, 꽃게 집게발, 고래 꼬리 등)
     */
    fun drawOutfitBack(
        scope: DrawScope,
        itemId: String?,
        cx: Float,
        cy: Float,
        unit: Float
    ) {
        val item = ShopCatalog.itemById(itemId) ?: return
        val stroke = outline(unit)

        when (item.id) {
            "outfit_shark_suit", "outfit_pink_shark", "outfit_orca_suit", "outfit_tiger_shark" -> {
                // Cute shark/orca side fins + bottom tail fin
                val sideFinR = Path().apply {
                    moveTo(cx + unit * 0.40f, cy + unit * 0.05f)
                    quadraticTo(cx + unit * 0.62f, cy + unit * 0.02f, cx + unit * 0.56f, cy + unit * 0.22f)
                    lineTo(cx + unit * 0.38f, cy + unit * 0.20f)
                    close()
                }
                val sideFinL = Path().apply {
                    moveTo(cx - unit * 0.40f, cy + unit * 0.05f)
                    quadraticTo(cx - unit * 0.62f, cy + unit * 0.02f, cx - unit * 0.56f, cy + unit * 0.22f)
                    lineTo(cx - unit * 0.38f, cy + unit * 0.20f)
                    close()
                }
                scope.drawPath(sideFinR, item.primaryColor)
                scope.drawPath(sideFinR, SumikkoBrown, style = stroke)
                scope.drawPath(sideFinL, item.primaryColor)
                scope.drawPath(sideFinL, SumikkoBrown, style = stroke)
            }

            "outfit_crab_suit" -> {
                // Adorable giant pink crab claws sticking up on left & right (ref1!)
                listOf(-1f, 1f).forEach { dir ->
                    val claw = Path().apply {
                        moveTo(cx + dir * unit * 0.28f, cy - unit * 0.22f)
                        cubicTo(
                            cx + dir * unit * 0.56f, cy - unit * 0.45f,
                            cx + dir * unit * 0.52f, cy - unit * 0.68f,
                            cx + dir * unit * 0.32f, cy - unit * 0.60f
                        )
                        lineTo(cx + dir * unit * 0.28f, cy - unit * 0.46f)
                        lineTo(cx + dir * unit * 0.20f, cy - unit * 0.56f)
                        cubicTo(
                            cx + dir * unit * 0.14f, cy - unit * 0.44f,
                            cx + dir * unit * 0.18f, cy - unit * 0.30f,
                            cx + dir * unit * 0.24f, cy - unit * 0.22f
                        )
                        close()
                    }
                    scope.drawPath(claw, item.primaryColor)
                    scope.drawPath(claw, SumikkoBrown, style = stroke)
                }
                // Tiny crab legs on lower sides
                listOf(-1f, 1f).forEach { dir ->
                    listOf(0.14f, 0.26f, 0.36f).forEach { dy ->
                        scope.drawLine(
                            color = SumikkoBrown,
                            start = Offset(cx + dir * unit * 0.42f, cy + unit * dy),
                            end = Offset(cx + dir * unit * 0.54f, cy + unit * (dy + 0.04f)),
                            strokeWidth = unit * 0.03f,
                            cap = StrokeCap.Round
                        )
                    }
                }
            }

            "outfit_whale_suit" -> {
                // Whale tail fin sticking out right + water spout on top (ref1!)
                val tail = Path().apply {
                    moveTo(cx + unit * 0.36f, cy + unit * 0.10f)
                    cubicTo(cx + unit * 0.58f, cy + unit * 0.06f, cx + unit * 0.66f, cy - unit * 0.10f, cx + unit * 0.58f, cy - unit * 0.16f)
                    lineTo(cx + unit * 0.50f, cy + unit * 0.02f)
                    lineTo(cx + unit * 0.66f, cy + unit * 0.16f)
                    cubicTo(cx + unit * 0.60f, cy + unit * 0.24f, cx + unit * 0.46f, cy + unit * 0.22f, cx + unit * 0.36f, cy + unit * 0.20f)
                    close()
                }
                scope.drawPath(tail, item.primaryColor)
                scope.drawPath(tail, SumikkoBrown, style = stroke)
                // Cute blue water spout droplets on top
                val spoutL = Path().apply {
                    moveTo(cx, cy - unit * 0.44f)
                    quadraticTo(cx - unit * 0.06f, cy - unit * 0.62f, cx - unit * 0.16f, cy - unit * 0.58f)
                }
                val spoutR = Path().apply {
                    moveTo(cx, cy - unit * 0.44f)
                    quadraticTo(cx + unit * 0.06f, cy - unit * 0.62f, cx + unit * 0.16f, cy - unit * 0.58f)
                }
                scope.drawPath(spoutL, Color(0xFF64B5F6), style = Stroke(unit * 0.032f, cap = StrokeCap.Round))
                scope.drawPath(spoutR, Color(0xFF64B5F6), style = Stroke(unit * 0.032f, cap = StrokeCap.Round))
            }
        }
    }

    /**
     * 캐릭터 앞쪽 원피스/코스튬 레이어.
     * - 키구루미(상어/남극파카/물범/꽃게/고래 등)는 얼굴 창(Face Window)만 열어두고 몸 전체를 감쌉니다.
     * - 원피스 드레스(공방 앞치마세트/하와이안/프린세스/오로라)는 목선부터 밑단까지 자연스럽게 감쌉니다.
     */
    fun drawOutfitFront(
        scope: DrawScope,
        itemId: String?,
        cx: Float,
        cy: Float,
        unit: Float
    ) {
        val item = ShopCatalog.itemById(itemId) ?: return
        if (SignatureItemDrawer.isSignature(item.id)) {
            SignatureItemDrawer.drawOutfitFront(scope, item.id, cx, cy, unit)
            return
        }
        val stroke = outline(unit)

        when (item.id) {
            // 1. 대남극전 주황색 털후드 파카 (ref1.webp)
            "outfit_antarctica_parka" -> {
                val hoodOuter = createKigurumiOuterPath(cx, cy, unit, pointyTop = false)
                val faceHole = Rect(cx - unit * 0.28f, cy - unit * 0.34f, cx + unit * 0.28f, cy + unit * 0.05f)
                drawKigurumiShellWithFaceHole(scope, hoodOuter, faceHole, item.primaryColor, stroke)

                // Dark gray shoulders/sleeves + center zipper + two orange parka pockets (ref1 exact details!)
                scope.drawRoundRect(
                    color = Color(0xFF6B6E75),
                    topLeft = Offset(cx - unit * 0.44f, cy + unit * 0.06f),
                    size = Size(unit * 0.14f, unit * 0.22f),
                    cornerRadius = CornerRadius(unit * 0.06f, unit * 0.06f)
                )
                scope.drawRoundRect(
                    color = Color(0xFF6B6E75),
                    topLeft = Offset(cx + unit * 0.30f, cy + unit * 0.06f),
                    size = Size(unit * 0.14f, unit * 0.22f),
                    cornerRadius = CornerRadius(unit * 0.06f, unit * 0.06f)
                )
                // Center zipper & pockets
                scope.drawLine(SumikkoBrown, Offset(cx, cy + unit * 0.06f), Offset(cx, cy + unit * 0.45f), unit * 0.025f)
                scope.drawRoundRect(
                    color = Color(0xFFFFB067),
                    topLeft = Offset(cx - unit * 0.26f, cy + unit * 0.23f),
                    size = Size(unit * 0.18f, unit * 0.13f),
                    cornerRadius = CornerRadius(unit * 0.03f, unit * 0.03f),
                    style = Stroke(unit * 0.022f)
                )
                scope.drawRoundRect(
                    color = Color(0xFFFFB067),
                    topLeft = Offset(cx + unit * 0.08f, cy + unit * 0.23f),
                    size = Size(unit * 0.18f, unit * 0.13f),
                    cornerRadius = CornerRadius(unit * 0.03f, unit * 0.03f),
                    style = Stroke(unit * 0.022f)
                )

                // Fluffy cream fur ring around face opening!
                for (angleDeg in 0 until 360 step 24) {
                    val rad = Math.toRadians(angleDeg.toDouble())
                    val fx = faceHole.center.x + (kotlin.math.cos(rad) * faceHole.width * 0.52f).toFloat()
                    val fy = faceHole.center.y + (kotlin.math.sin(rad) * faceHole.height * 0.52f).toFloat()
                    scope.drawCircle(item.secondaryColor, unit * 0.062f, Offset(fx, fy))
                }
                scope.drawOval(SumikkoBrown, faceHole.topLeft, faceHole.size, style = Stroke(unit * 0.022f))
                // Cute dark gray ribbon/drawstring bow at chin
                scope.drawCircle(Color(0xFF5D5E63), unit * 0.045f, Offset(cx - unit * 0.05f, cy + unit * 0.09f))
                scope.drawCircle(Color(0xFF5D5E63), unit * 0.045f, Offset(cx + unit * 0.05f, cy + unit * 0.09f))
            }

            // 2. 아쿠아리움 상어 / 핑크 상어 / 호랑이 상어 잠옷 (ref2.jpg)
            "outfit_shark_suit", "outfit_pink_shark", "outfit_tiger_shark" -> {
                val sharkOuter = createKigurumiOuterPath(cx, cy, unit, pointyTop = true)
                val faceHole = Rect(cx - unit * 0.27f, cy - unit * 0.30f, cx + unit * 0.27f, cy + unit * 0.07f)
                drawKigurumiShellWithFaceHole(scope, sharkOuter, faceHole, item.primaryColor, stroke)

                // White shark belly patch on lower front
                scope.drawOval(
                    color = Color.White.copy(alpha = 0.88f),
                    topLeft = Offset(cx - unit * 0.24f, cy + unit * 0.12f),
                    size = Size(unit * 0.48f, unit * 0.31f)
                )

                // Tiger stripes for tiger shark
                if (item.id == "outfit_tiger_shark") {
                    listOf(-0.26f to 0.16f, -0.28f to 0.28f, 0.26f to 0.16f, 0.28f to 0.28f).forEach { (dx, dy) ->
                        scope.drawLine(
                            color = item.secondaryColor,
                            start = Offset(cx + unit * dx, cy + unit * dy),
                            end = Offset(cx + unit * (dx * 1.45f), cy + unit * (dy - 0.02f)),
                            strokeWidth = unit * 0.036f,
                            cap = StrokeCap.Round
                        )
                    }
                }

                // Cute tiny shark eyes on top hood + zigzag shark teeth along upper face arch!
                scope.drawCircle(SumikkoBrown, unit * 0.025f, Offset(cx - unit * 0.18f, cy - unit * 0.38f))
                scope.drawCircle(SumikkoBrown, unit * 0.025f, Offset(cx + unit * 0.18f, cy - unit * 0.38f))
                val teethColor = if (item.id == "outfit_pink_shark") Color(0xFFFFF59D) else Color.White
                for (i in -3..3) {
                    val tx = cx + i * unit * 0.062f
                    val ty = faceHole.top + unit * 0.02f + kotlin.math.abs(i) * unit * 0.012f
                    val tooth = Path().apply {
                        moveTo(tx - unit * 0.03f, ty)
                        lineTo(tx, ty + unit * 0.06f)
                        lineTo(tx + unit * 0.03f, ty)
                        close()
                    }
                    scope.drawPath(tooth, teethColor)
                    scope.drawPath(tooth, SumikkoBrown, style = Stroke(unit * 0.014f))
                }
            }

            // 3. 범고래 & 아기 물범 잠옷 (ref1, ref2)
            "outfit_orca_suit", "outfit_seal_suit" -> {
                val suitOuter = createKigurumiOuterPath(cx, cy, unit, pointyTop = false)
                val faceHole = Rect(cx - unit * 0.27f, cy - unit * 0.32f, cx + unit * 0.27f, cy + unit * 0.06f)
                drawKigurumiShellWithFaceHole(scope, suitOuter, faceHole, item.primaryColor, stroke)

                if (item.id == "outfit_orca_suit") {
                    // Iconic white orca eye patches on forehead + white belly
                    scope.drawOval(Color.White, Offset(cx - unit * 0.33f, cy - unit * 0.33f), Size(unit * 0.12f, unit * 0.07f))
                    scope.drawOval(Color.White, Offset(cx + unit * 0.21f, cy - unit * 0.33f), Size(unit * 0.12f, unit * 0.07f))
                    scope.drawOval(Color.White, Offset(cx - unit * 0.22f, cy + unit * 0.12f), Size(unit * 0.44f, unit * 0.31f))
                } else {
                    // Cute seal spots & whiskers on hood
                    listOf(-0.26f to 0.18f, 0.24f to 0.22f, -0.18f to 0.32f, 0.18f to 0.34f).forEach { (dx, dy) ->
                        scope.drawCircle(item.secondaryColor, unit * 0.042f, Offset(cx + unit * dx, cy + unit * dy))
                    }
                }
            }

            // 4. 핑크 꽃게 & 하늘 고래 코스튬 (ref1.webp)
            "outfit_crab_suit", "outfit_whale_suit" -> {
                val suitOuter = createKigurumiOuterPath(cx, cy, unit, pointyTop = false)
                val faceHole = Rect(cx - unit * 0.26f, cy - unit * 0.30f, cx + unit * 0.26f, cy + unit * 0.06f)
                drawKigurumiShellWithFaceHole(scope, suitOuter, faceHole, item.primaryColor, stroke)

                if (item.id == "outfit_crab_suit") {
                    // Cute red-coral bow on top of crab hood
                    scope.drawCircle(item.secondaryColor, unit * 0.055f, Offset(cx - unit * 0.06f, cy - unit * 0.45f))
                    scope.drawCircle(item.secondaryColor, unit * 0.055f, Offset(cx + unit * 0.06f, cy - unit * 0.45f))
                } else {
                    // Whale grooved white belly lines
                    scope.drawOval(item.secondaryColor, Offset(cx - unit * 0.26f, cy + unit * 0.10f), Size(unit * 0.52f, unit * 0.34f))
                    for (i in -2..2) {
                        scope.drawLine(
                            color = SumikkoBrown.copy(alpha = 0.35f),
                            start = Offset(cx + i * unit * 0.085f, cy + unit * 0.16f),
                            end = Offset(cx + i * unit * 0.085f, cy + unit * 0.42f),
                            strokeWidth = unit * 0.016f
                        )
                    }
                }
            }

            // 5. 스미코 공방 앞치마 원피스 세트 (ref4.jpg)
            "outfit_craft_set" -> {
                val dress = createFullDressPath(cx, cy, unit)
                scope.drawPath(dress, item.primaryColor)
                // Brown craft waist apron with leaf emblem & pocket
                val apron = Path().apply {
                    moveTo(cx - unit * 0.39f, cy + unit * 0.16f)
                    quadraticTo(cx, cy + unit * 0.21f, cx + unit * 0.39f, cy + unit * 0.16f)
                    lineTo(cx + unit * 0.42f, cy + unit * 0.44f)
                    quadraticTo(cx, cy + unit * 0.49f, cx - unit * 0.42f, cy + unit * 0.44f)
                    close()
                }
                scope.drawPath(apron, item.secondaryColor)
                scope.drawPath(apron, SumikkoBrown, style = Stroke(unit * 0.025f))
                // Cream pocket + green leaf icon
                scope.drawRoundRect(
                    color = Color(0xFFFFFDF7),
                    topLeft = Offset(cx - unit * 0.22f, cy + unit * 0.24f),
                    size = Size(unit * 0.18f, unit * 0.14f),
                    cornerRadius = CornerRadius(unit * 0.03f, unit * 0.03f)
                )
                scope.drawOval(Color(0xFF81C784), Offset(cx - unit * 0.17f, cy + unit * 0.28f), Size(unit * 0.08f, unit * 0.06f))
                // Cute collar bow at neck
                scope.drawCircle(Color(0xFFE57373), unit * 0.042f, Offset(cx - unit * 0.045f, cy + unit * 0.04f))
                scope.drawCircle(Color(0xFFE57373), unit * 0.042f, Offset(cx + unit * 0.045f, cy + unit * 0.04f))
                scope.drawPath(dress, SumikkoBrown, style = stroke)
            }

            // 6. 스미코 섬 하와이안 원피스 (ref3.jpg)
            "outfit_hawaiian_dress" -> {
                val dress = createFullDressPath(cx, cy, unit)
                scope.drawPath(dress, item.primaryColor)
                scope.clipPath(dress) {
                    // Hibiscus flowers across the dress
                    listOf(-0.22f to 0.22f, 0.18f to 0.26f, -0.04f to 0.36f, 0.26f to 0.38f).forEach { (dx, dy) ->
                        drawHibiscusFlower(scope, cx + unit * dx, cy + unit * dy, unit * 0.065f, item.secondaryColor)
                    }
                }
                scope.drawPath(dress, SumikkoBrown, style = stroke)
                // Flower lei necklace around neckline!
                val leiColors = listOf(Color(0xFFFF8FAB), Color(0xFFFFE082), Color(0xFFFFFFFF), Color(0xFFFF8FAB), Color(0xFFFFE082))
                leiColors.forEachIndexed { idx, c ->
                    val t = (idx - 2) / 2f
                    val lx = cx + t * unit * 0.24f
                    val ly = cy + unit * 0.01f + (1f - t * t) * unit * 0.055f
                    scope.drawCircle(c, unit * 0.052f, Offset(lx, ly))
                    scope.drawCircle(SumikkoBrown.copy(alpha = 0.45f), unit * 0.052f, Offset(lx, ly), style = Stroke(unit * 0.014f))
                }
            }

            // 7. 핑크 리본 프린세스 원피스 & 오로라 요정 원피스
            "outfit_princess_dress", "outfit_aurora_dress" -> {
                val dress = createFullDressPath(cx, cy, unit)
                val brush = if (item.id == "outfit_aurora_dress") {
                    Brush.linearGradient(
                        colors = listOf(Color(0xFFE1BEE7), Color(0xFFB3E5FC), Color(0xFFFFCDD2), Color(0xFFFFF59D)),
                        start = Offset(cx - unit * 0.45f, cy),
                        end = Offset(cx + unit * 0.45f, cy + unit * 0.48f)
                    )
                } else {
                    Brush.verticalGradient(
                        colors = listOf(Color(0xFFFFC8D6), Color(0xFFFF9EB5)),
                        startY = cy,
                        endY = cy + unit * 0.48f
                    )
                }
                scope.drawPath(dress, brush = brush)
                // Scalloped white lace hem
                for (i in -4..4) {
                    scope.drawCircle(Color.White, unit * 0.058f, Offset(cx + i * unit * 0.105f, cy + unit * 0.44f))
                }
                scope.drawPath(dress, SumikkoBrown, style = stroke)
                // Big satin chest bow + sparkles
                val bowColor = if (item.id == "outfit_aurora_dress") Color(0xFF9575CD) else Color(0xFFFF5C8D)
                scope.drawCircle(bowColor, unit * 0.06f, Offset(cx - unit * 0.065f, cy + unit * 0.07f))
                scope.drawCircle(bowColor, unit * 0.06f, Offset(cx + unit * 0.065f, cy + unit * 0.07f))
                scope.drawCircle(Color.White, unit * 0.03f, Offset(cx, cy + unit * 0.07f))
                // White lace collar
                for (i in -3..3) {
                    scope.drawCircle(Color.White, unit * 0.042f, Offset(cx + i * unit * 0.095f, cy + unit * 0.015f))
                }
            }
        }
    }

    fun drawThumbnail(scope: DrawScope, itemId: String) {
        val w = scope.size.width
        val h = scope.size.height
        val cx = w / 2f
        val cy = h * 0.56f
        val u = scope.size.minDimension * 0.85f
        drawOutfitBack(scope, itemId, cx, cy, u)
        // Soft cream mini face hint inside kigurumi thumbnails
        scope.drawCircle(Color(0xFFFFFDF7), u * 0.25f, Offset(cx, cy - u * 0.13f))
        drawOutfitFront(scope, itemId, cx, cy, u)
    }

    private fun createKigurumiOuterPath(cx: Float, cy: Float, unit: Float, pointyTop: Boolean): Path = Path().apply {
        val topY = if (pointyTop) cy - unit * 0.56f else cy - unit * 0.47f
        moveTo(cx, topY)
        cubicTo(
            cx + unit * (if (pointyTop) 0.28f else 0.42f), cy - unit * 0.44f,
            cx + unit * 0.49f, cy - unit * 0.05f,
            cx + unit * 0.47f, cy + unit * 0.26f
        )
        cubicTo(
            cx + unit * 0.45f, cy + unit * 0.47f,
            cx + unit * 0.24f, cy + unit * 0.49f,
            cx, cy + unit * 0.49f
        )
        cubicTo(
            cx - unit * 0.24f, cy + unit * 0.49f,
            cx - unit * 0.45f, cy + unit * 0.47f,
            cx - unit * 0.47f, cy + unit * 0.26f
        )
        cubicTo(
            cx - unit * 0.49f, cy - unit * 0.05f,
            cx - unit * (if (pointyTop) 0.28f else 0.42f), cy - unit * 0.44f,
            cx, topY
        )
        close()
    }

    private fun drawKigurumiShellWithFaceHole(
        scope: DrawScope,
        outerPath: Path,
        faceHole: Rect,
        fillColor: Color,
        stroke: Stroke
    ) {
        val shellWithHole = Path().apply {
            fillType = PathFillType.EvenOdd
            addPath(outerPath)
            addOval(faceHole)
        }
        scope.drawPath(shellWithHole, fillColor)
        scope.drawPath(outerPath, SumikkoBrown, style = stroke)
        scope.drawOval(SumikkoBrown, faceHole.topLeft, faceHole.size, style = Stroke(stroke.width * 0.78f))
    }

    private fun createFullDressPath(cx: Float, cy: Float, unit: Float): Path = Path().apply {
        moveTo(cx - unit * 0.35f, cy - unit * 0.01f)
        quadraticTo(cx, cy + unit * 0.05f, cx + unit * 0.35f, cy - unit * 0.01f)
        cubicTo(cx + unit * 0.45f, cy + unit * 0.14f, cx + unit * 0.49f, cy + unit * 0.34f, cx + unit * 0.47f, cy + unit * 0.44f)
        quadraticTo(cx, cy + unit * 0.50f, cx - unit * 0.47f, cy + unit * 0.44f)
        cubicTo(cx - unit * 0.49f, cy + unit * 0.34f, cx - unit * 0.45f, cy + unit * 0.14f, cx - unit * 0.35f, cy - unit * 0.01f)
        close()
    }

    private fun drawHibiscusFlower(scope: DrawScope, cx: Float, cy: Float, r: Float, color: Color) {
        for (i in 0 until 5) {
            val rad = Math.toRadians(i * 72.0)
            val px = cx + (kotlin.math.cos(rad) * r * 0.52f).toFloat()
            val py = cy + (kotlin.math.sin(rad) * r * 0.52f).toFloat()
            scope.drawCircle(color, r * 0.46f, Offset(px, py))
        }
        scope.drawCircle(Color(0xFFFFE082), r * 0.25f, Offset(cx, cy))
    }
}
