package com.jjstudy.app.ui.character.canvas

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.unit.dp
import com.jjstudy.app.data.catalog.ShopCatalog
import com.jjstudy.app.domain.model.ItemCategory
import com.jjstudy.app.domain.model.SumikkoCharacterId
import com.jjstudy.app.ui.math.CharacterMood
import com.jjstudy.app.ui.theme.SumikkoBrown
import kotlin.math.sin

/**
 * 스미코구라시 감성의 5종 캐릭터 + 6부위 장착 아이템 + 리듬 춤 애니메이션 Canvas 컴포넌트.
 */
@Composable
fun SumikkoCharacterCanvas(
    characterId: SumikkoCharacterId,
    equippedItems: Map<String, String> = emptyMap(),
    isDancing: Boolean = true,
    isLocked: Boolean = false,
    mood: CharacterMood = CharacterMood.DANCING,
    modifier: Modifier = Modifier
) {
    val transition = rememberInfiniteTransition(label = "sumikko_dance")
    val phase by transition.animateFloat(
        initialValue = 0f,
        targetValue = (2f * Math.PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = when (mood) {
                    CharacterMood.COMBO -> 520
                    CharacterMood.HAPPY -> 680
                    CharacterMood.SURPRISED -> 420
                    CharacterMood.DANCING -> 1150
                },
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = "dance_phase"
    )

    val character = ShopCatalog.characterById(characterId)
    val effectiveBodyColor = if (isLocked) Color(0xFF4A4A52) else character.bodyColor
    val effectiveAccentColor = if (isLocked) Color(0xFF3A3A42) else character.accentColor

    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .alpha(if (isLocked) 0.78f else 1f)
        ) {
            val unit = size.minDimension * 0.84f
            val cx = size.width / 2f
            val cy = size.height * 0.56f

            val bounceAmp = when {
                !isDancing || isLocked -> 0f
                mood == CharacterMood.COMBO -> unit * 0.11f
                mood == CharacterMood.HAPPY -> unit * 0.08f
                else -> unit * 0.055f
            }
            val swayDeg = when {
                !isDancing || isLocked -> 0f
                mood == CharacterMood.SURPRISED -> sin(phase * 2f) * 10f
                mood == CharacterMood.COMBO -> sin(phase) * 11f
                else -> sin(phase) * 7f
            }
            val dy = -kotlin.math.abs(sin(phase)) * bounceAmp

            // Soft ground shadow
            drawOval(
                color = SumikkoBrown.copy(alpha = 0.13f),
                topLeft = Offset(cx - unit * 0.34f, cy + unit * 0.45f),
                size = Size(unit * 0.68f, unit * 0.12f)
            )

            translate(left = 0f, top = dy) {
                rotate(degrees = swayDeg, pivot = Offset(cx, cy + unit * 0.15f)) {
                    // 1. Back accessory (wings / backpack) + Outfit back (shark fins / crab claws / whale tail)
                    if (!isLocked) {
                        ItemOverlayDrawer.drawBackAccessory(
                            scope = this,
                            itemId = equippedItems[ItemCategory.ACCESSORY.id],
                            cx = cx,
                            cy = cy,
                            unit = unit
                        )
                        OutfitDrawer.drawOutfitBack(
                            scope = this,
                            itemId = equippedItems[ItemCategory.OUTFIT.id],
                            cx = cx,
                            cy = cy,
                            unit = unit
                        )
                    }

                    // 2. Character base body & species features
                    drawCharacterBody(
                        characterId = characterId,
                        bodyColor = effectiveBodyColor,
                        accentColor = effectiveAccentColor,
                        isLocked = isLocked,
                        cx = cx,
                        cy = cy,
                        unit = unit,
                        armWave = if (isDancing && !isLocked) sin(phase) * unit * 0.07f else 0f
                    )

                    // 3. Shoes, Bottom, Top, or Full Outfit (원피스/코스튬)
                    if (!isLocked) {
                        ItemOverlayDrawer.drawShoes(this, equippedItems[ItemCategory.SHOES.id], cx, cy, unit)
                        val outfitId = equippedItems[ItemCategory.OUTFIT.id]
                        if (outfitId != null) {
                            OutfitDrawer.drawOutfitFront(this, outfitId, cx, cy, unit)
                        } else {
                            ItemOverlayDrawer.drawBottom(this, equippedItems[ItemCategory.BOTTOM.id], cx, cy, unit)
                            ItemOverlayDrawer.drawTop(this, equippedItems[ItemCategory.TOP.id], cx, cy, unit)
                        }
                    }

                    // 4. Face expression (custom or default)
                    val customFaceDrawn = if (!isLocked) {
                        ItemOverlayDrawer.drawFaceExpression(
                            scope = this,
                            itemId = equippedItems[ItemCategory.FACE.id],
                            cx = cx,
                            cy = cy,
                            unit = unit
                        )
                    } else {
                        false
                    }
                    if (!customFaceDrawn) {
                        drawDefaultFace(characterId, isLocked, mood, cx, cy, unit)
                    }

                    // 5. Hat
                    if (!isLocked) {
                        ItemOverlayDrawer.drawHat(this, equippedItems[ItemCategory.HAT.id], cx, cy, unit)
                    }

                    // 6. Front accessory (necklace / heart bag / headphones / magic wand)
                    if (!isLocked) {
                        ItemOverlayDrawer.drawFrontAccessory(this, equippedItems[ItemCategory.ACCESSORY.id], cx, cy, unit)
                    }
                }
            }

            // Dancing sparkle / music note accent
            if (isDancing && !isLocked) {
                val noteY = cy - unit * 0.56f + sin(phase) * unit * 0.05f
                val noteColor = when (mood) {
                    CharacterMood.COMBO -> Color(0xFFFF8A4C)
                    CharacterMood.HAPPY -> Color(0xFFFFC947)
                    else -> Color(0xFFFF9EB5)
                }
                drawCircle(noteColor, unit * 0.036f, Offset(cx + unit * 0.42f, noteY))
                drawLine(
                    color = noteColor,
                    start = Offset(cx + unit * 0.45f, noteY),
                    end = Offset(cx + unit * 0.45f, noteY - unit * 0.12f),
                    strokeWidth = unit * 0.025f
                )
            }
        }
    }
}

private fun DrawScope.drawCharacterBody(
    characterId: SumikkoCharacterId,
    bodyColor: Color,
    accentColor: Color,
    isLocked: Boolean,
    cx: Float,
    cy: Float,
    unit: Float,
    armWave: Float
) {
    val outlineColor = if (isLocked) Color(0xFF2B2B30) else SumikkoBrown
    val outline = Stroke(width = unit * 0.034f, cap = StrokeCap.Round)

    // Species-specific ears / fins behind body
    when (characterId) {
        SumikkoCharacterId.SHIROKUMA -> {
            // Round bear ears
            listOf(-unit * 0.24f, unit * 0.24f).forEach { dx ->
                drawCircle(bodyColor, unit * 0.11f, Offset(cx + dx, cy - unit * 0.34f))
                drawCircle(outlineColor, unit * 0.11f, Offset(cx + dx, cy - unit * 0.34f), style = outline)
                if (!isLocked) {
                    drawCircle(accentColor.copy(alpha = 0.55f), unit * 0.055f, Offset(cx + dx, cy - unit * 0.34f))
                }
            }
        }

        SumikkoCharacterId.NEKO -> {
            // Pointy cat ears
            listOf(-unit * 0.22f, unit * 0.22f).forEach { dx ->
                val ear = Path().apply {
                    moveTo(cx + dx - unit * 0.11f, cy - unit * 0.28f)
                    lineTo(cx + dx, cy - unit * 0.48f)
                    lineTo(cx + dx + unit * 0.11f, cy - unit * 0.28f)
                    close()
                }
                drawPath(ear, if (!isLocked && dx > 0) accentColor else bodyColor)
                drawPath(ear, outlineColor, style = outline)
            }
        }

        SumikkoCharacterId.TOKAGE -> {
            // Cute dinosaur back spines on left edge
            listOf(-0.14f, 0.02f, 0.18f).forEach { dy ->
                drawCircle(accentColor, unit * 0.07f, Offset(cx - unit * 0.38f, cy + unit * dy))
            }
        }

        SumikkoCharacterId.EBIFURAI, SumikkoCharacterId.AJIFURAI -> {
            // Iconic fried shrimp / horse-mackerel red/orange V-tail on top!
            val leftFin = Path().apply {
                moveTo(cx, cy - unit * 0.34f)
                lineTo(cx - unit * 0.22f, cy - unit * 0.56f)
                lineTo(cx - unit * 0.04f, cy - unit * 0.46f)
                close()
            }
            val rightFin = Path().apply {
                moveTo(cx, cy - unit * 0.34f)
                lineTo(cx + unit * 0.22f, cy - unit * 0.56f)
                lineTo(cx + unit * 0.04f, cy - unit * 0.46f)
                close()
            }
            drawPath(leftFin, accentColor)
            drawPath(leftFin, outlineColor, style = outline)
            drawPath(rightFin, accentColor)
            drawPath(rightFin, outlineColor, style = outline)
        }

        SumikkoCharacterId.FUROSHIKI -> {
            // Tied cloth bundle bunny-like top knots
            val leftKnot = Path().apply {
                moveTo(cx - unit * 0.05f, cy - unit * 0.36f)
                lineTo(cx - unit * 0.26f, cy - unit * 0.54f)
                lineTo(cx - unit * 0.12f, cy - unit * 0.32f)
                close()
            }
            val rightKnot = Path().apply {
                moveTo(cx + unit * 0.05f, cy - unit * 0.36f)
                lineTo(cx + unit * 0.26f, cy - unit * 0.54f)
                lineTo(cx + unit * 0.12f, cy - unit * 0.32f)
                close()
            }
            drawPath(leftKnot, bodyColor)
            drawPath(leftKnot, outlineColor, style = outline)
            drawPath(rightKnot, bodyColor)
            drawPath(rightKnot, outlineColor, style = outline)
        }

        SumikkoCharacterId.ZASSO -> {
            // 3 cheerful grass sprout blades on top
            listOf(-0.20f, 0f, 0.20f).forEachIndexed { idx, dx ->
                val blade = Path().apply {
                    moveTo(cx + unit * dx * 0.5f, cy - unit * 0.34f)
                    lineTo(cx + unit * dx, cy - unit * (if (idx == 1) 0.58f else 0.50f))
                    lineTo(cx + unit * dx * 0.5f + unit * 0.07f, cy - unit * 0.34f)
                    close()
                }
                drawPath(blade, accentColor)
                drawPath(blade, outlineColor, style = outline)
            }
        }

        SumikkoCharacterId.NISETSUMURI -> {
            // Cute snail shell peeking behind right side
            drawCircle(accentColor, unit * 0.24f, Offset(cx + unit * 0.22f, cy - unit * 0.08f))
            drawCircle(outlineColor, unit * 0.24f, Offset(cx + unit * 0.22f, cy - unit * 0.08f), style = outline)
            if (!isLocked) {
                drawCircle(Color(0xFFFFF8E7), unit * 0.05f, Offset(cx + unit * 0.26f, cy - unit * 0.12f))
            }
        }

        // ==================== 치이카와 8종 고유 귀/꼬리/갈기 ====================
        SumikkoCharacterId.CHIIKAWA, SumikkoCharacterId.KURIMANJU, SumikkoCharacterId.RAKKO -> {
            listOf(-unit * 0.24f, unit * 0.24f).forEach { dx ->
                drawCircle(
                    if (characterId == SumikkoCharacterId.KURIMANJU && !isLocked) accentColor else bodyColor,
                    unit * 0.105f,
                    Offset(cx + dx, cy - unit * 0.35f)
                )
                drawCircle(outlineColor, unit * 0.105f, Offset(cx + dx, cy - unit * 0.35f), style = outline)
                if (!isLocked && characterId == SumikkoCharacterId.CHIIKAWA) {
                    drawCircle(accentColor.copy(alpha = 0.5f), unit * 0.05f, Offset(cx + dx, cy - unit * 0.35f))
                }
            }
        }

        SumikkoCharacterId.HACHIWARE -> {
            listOf(-unit * 0.22f, unit * 0.22f).forEach { dx ->
                val ear = Path().apply {
                    moveTo(cx + dx - unit * 0.11f, cy - unit * 0.28f)
                    lineTo(cx + dx, cy - unit * 0.49f)
                    lineTo(cx + dx + unit * 0.11f, cy - unit * 0.28f)
                    close()
                }
                drawPath(ear, if (!isLocked) accentColor else bodyColor)
                drawPath(ear, outlineColor, style = outline)
            }
        }

        SumikkoCharacterId.USAGI -> {
            // Iconic tall perky yellow bunny ears!
            listOf(-unit * 0.15f, unit * 0.15f).forEach { dx ->
                drawOval(bodyColor, Offset(cx + dx - unit * 0.085f, cy - unit * 0.66f), Size(unit * 0.17f, unit * 0.38f))
                drawOval(outlineColor, Offset(cx + dx - unit * 0.085f, cy - unit * 0.66f), Size(unit * 0.17f, unit * 0.38f), style = outline)
                if (!isLocked) {
                    drawOval(accentColor, Offset(cx + dx - unit * 0.042f, cy - unit * 0.59f), Size(unit * 0.084f, unit * 0.24f))
                }
            }
        }

        SumikkoCharacterId.MOMONGA -> {
            drawCircle(if (!isLocked) accentColor else bodyColor, unit * 0.24f, Offset(cx + unit * 0.36f, cy + unit * 0.14f))
            drawCircle(outlineColor, unit * 0.24f, Offset(cx + unit * 0.36f, cy + unit * 0.14f), style = outline)
            listOf(-unit * 0.25f, unit * 0.25f).forEach { dx ->
                drawCircle(if (!isLocked) accentColor else bodyColor, unit * 0.11f, Offset(cx + dx, cy - unit * 0.34f))
                drawCircle(outlineColor, unit * 0.11f, Offset(cx + dx, cy - unit * 0.34f), style = outline)
            }
        }

        SumikkoCharacterId.SHISA -> {
            val maneColor = if (!isLocked) accentColor else bodyColor
            listOf(-0.34f to -0.26f, -0.20f to -0.38f, 0f to -0.43f, 0.20f to -0.38f, 0.34f to -0.26f).forEach { (dx, dy) ->
                drawCircle(maneColor, unit * 0.12f, Offset(cx + unit * dx, cy + unit * dy))
                drawCircle(outlineColor, unit * 0.12f, Offset(cx + unit * dx, cy + unit * dy), style = outline)
            }
        }

        SumikkoCharacterId.KANI -> {
            listOf(-unit * 0.18f, unit * 0.18f).forEach { dx ->
                drawCircle(if (!isLocked) accentColor else bodyColor, unit * 0.10f, Offset(cx + dx, cy - unit * 0.44f))
                drawCircle(outlineColor, unit * 0.10f, Offset(cx + dx, cy - unit * 0.44f), style = outline)
            }
        }

        else -> Unit
    }

    // Little waving arms
    drawOval(
        color = bodyColor,
        topLeft = Offset(cx - unit * 0.50f, cy - unit * 0.02f - armWave),
        size = Size(unit * 0.16f, unit * 0.12f)
    )
    drawOval(
        color = outlineColor,
        topLeft = Offset(cx - unit * 0.50f, cy - unit * 0.02f - armWave),
        size = Size(unit * 0.16f, unit * 0.12f),
        style = outline
    )
    drawOval(
        color = bodyColor,
        topLeft = Offset(cx + unit * 0.34f, cy - unit * 0.02f + armWave),
        size = Size(unit * 0.16f, unit * 0.12f)
    )
    drawOval(
        color = outlineColor,
        topLeft = Offset(cx + unit * 0.34f, cy - unit * 0.02f + armWave),
        size = Size(unit * 0.16f, unit * 0.12f),
        style = outline
    )

    // Signature round Sumikko pear/mochi silhouette
    val bodyPath = Path().apply {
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
    drawPath(bodyPath, bodyColor)
    drawPath(bodyPath, outlineColor, style = outline)

    if (!isLocked) {
        when (characterId) {
            SumikkoCharacterId.TOKAGE, SumikkoCharacterId.PENGUIN -> {
                // Soft white tummy patch
                drawOval(
                    color = Color(0xFFFFFDF7),
                    topLeft = Offset(cx - unit * 0.22f, cy + unit * 0.02f),
                    size = Size(unit * 0.44f, unit * 0.34f)
                )
            }

            SumikkoCharacterId.TONKATSU, SumikkoCharacterId.EBIFURAI, SumikkoCharacterId.AJIFURAI -> {
                // Crispy breading speckles
                val crumbColor = Color(0xFFC9934E)
                listOf(-0.24f to -0.22f, 0.24f to -0.20f, -0.28f to 0.14f, 0.26f to 0.18f, 0.0f to -0.30f).forEach { (dx, dy) ->
                    drawCircle(crumbColor, unit * 0.022f, Offset(cx + unit * dx, cy + unit * dy))
                }
            }

            SumikkoCharacterId.FUROSHIKI -> {
                // Cream polka dots on pink cloth
                listOf(-0.22f to -0.18f, 0.22f to -0.16f, -0.20f to 0.20f, 0.22f to 0.22f, 0f to 0.08f).forEach { (dx, dy) ->
                    drawCircle(accentColor, unit * 0.036f, Offset(cx + unit * dx, cy + unit * dy))
                }
            }

            SumikkoCharacterId.YAMA -> {
                // Snowy white peak cap on top
                val snow = Path().apply {
                    moveTo(cx - unit * 0.28f, cy - unit * 0.18f)
                    cubicTo(cx - unit * 0.18f, cy - unit * 0.42f, cx + unit * 0.18f, cy - unit * 0.42f, cx + unit * 0.28f, cy - unit * 0.18f)
                    quadraticTo(cx + unit * 0.14f, cy - unit * 0.10f, cx, cy - unit * 0.18f)
                    quadraticTo(cx - unit * 0.14f, cy - unit * 0.10f, cx - unit * 0.28f, cy - unit * 0.18f)
                    close()
                }
                drawPath(snow, accentColor)
            }

            SumikkoCharacterId.HOKORI -> {
                // Fluffy dust cloud bumps around edges
                listOf(-0.34f to -0.16f, 0.34f to -0.16f, -0.32f to 0.22f, 0.32f to 0.22f).forEach { (dx, dy) ->
                    drawCircle(bodyColor, unit * 0.12f, Offset(cx + unit * dx, cy + unit * dy))
                }
            }

            SumikkoCharacterId.OBAKE -> {
                // Cute wavy ghost hem puffs at bottom
                for (i in -2..2) {
                    drawCircle(bodyColor, unit * 0.08f, Offset(cx + i * unit * 0.14f, cy + unit * 0.42f))
                }
            }

            SumikkoCharacterId.SUZUME -> {
                // White sparrow belly/cheek patch
                drawOval(
                    color = accentColor,
                    topLeft = Offset(cx - unit * 0.26f, cy - unit * 0.02f),
                    size = Size(unit * 0.52f, unit * 0.38f)
                )
            }

            SumikkoCharacterId.MOGURA -> {
                // Iconic red rain boots at bottom
                listOf(-unit * 0.16f, unit * 0.16f).forEach { dx ->
                    drawOval(
                        color = accentColor,
                        topLeft = Offset(cx + dx - unit * 0.09f, cy + unit * 0.36f),
                        size = Size(unit * 0.18f, unit * 0.12f)
                    )
                }
            }

            SumikkoCharacterId.NEKO -> {
                // Calico patch on upper right head
                drawOval(
                    color = accentColor.copy(alpha = 0.65f),
                    topLeft = Offset(cx + unit * 0.08f, cy - unit * 0.36f),
                    size = Size(unit * 0.24f, unit * 0.16f)
                )
            }

            SumikkoCharacterId.HACHIWARE -> {
                // Iconic blue 八 (hachiware) parted bangs on forehead!
                val leftBang = Path().apply {
                    moveTo(cx, cy - unit * 0.39f)
                    cubicTo(cx - unit * 0.24f, cy - unit * 0.39f, cx - unit * 0.38f, cy - unit * 0.24f, cx - unit * 0.39f, cy - unit * 0.12f)
                    quadraticTo(cx - unit * 0.16f, cy - unit * 0.24f, cx, cy - unit * 0.30f)
                    close()
                }
                val rightBang = Path().apply {
                    moveTo(cx, cy - unit * 0.39f)
                    cubicTo(cx + unit * 0.24f, cy - unit * 0.39f, cx + unit * 0.38f, cy - unit * 0.24f, cx + unit * 0.39f, cy - unit * 0.12f)
                    quadraticTo(cx + unit * 0.16f, cy - unit * 0.24f, cx, cy - unit * 0.30f)
                    close()
                }
                drawPath(leftBang, accentColor)
                drawPath(rightBang, accentColor)
            }

            SumikkoCharacterId.KURIMANJU -> {
                val cap = Path().apply {
                    moveTo(cx - unit * 0.36f, cy - unit * 0.20f)
                    cubicTo(cx - unit * 0.28f, cy - unit * 0.42f, cx + unit * 0.28f, cy - unit * 0.42f, cx + unit * 0.36f, cy - unit * 0.20f)
                    quadraticTo(cx, cy - unit * 0.25f, cx - unit * 0.36f, cy - unit * 0.20f)
                    close()
                }
                drawPath(cap, accentColor)
            }

            SumikkoCharacterId.MOMONGA -> {
                drawArc(
                    color = accentColor,
                    startAngle = 195f,
                    sweepAngle = 150f,
                    useCenter = true,
                    topLeft = Offset(cx - unit * 0.36f, cy - unit * 0.40f),
                    size = Size(unit * 0.72f, unit * 0.30f)
                )
            }

            SumikkoCharacterId.RAKKO -> {
                val sx = cx
                val sy = cy - unit * 0.27f
                drawLine(Color(0xFFA07050), Offset(sx - unit * 0.045f, sy - unit * 0.045f), Offset(sx + unit * 0.045f, sy + unit * 0.045f), unit * 0.024f, cap = StrokeCap.Round)
                drawLine(Color(0xFFA07050), Offset(sx + unit * 0.045f, sy - unit * 0.045f), Offset(sx - unit * 0.045f, sy + unit * 0.045f), unit * 0.024f, cap = StrokeCap.Round)
            }

            else -> Unit
        }
    }
}

private fun DrawScope.drawDefaultFace(
    characterId: SumikkoCharacterId,
    isLocked: Boolean,
    mood: CharacterMood,
    cx: Float,
    cy: Float,
    unit: Float
) {
    val ink = if (isLocked) Color(0xFF26262B) else SumikkoBrown
    val eyeY = cy - unit * 0.14f
    val eyeDx = unit * 0.14f
    val stroke = Stroke(width = unit * 0.028f, cap = StrokeCap.Round)

    if (mood == CharacterMood.HAPPY || mood == CharacterMood.COMBO) {
        listOf(-eyeDx, eyeDx).forEach { dx ->
            val happyArc = Path().apply {
                moveTo(cx + dx - unit * 0.045f, eyeY + unit * 0.01f)
                quadraticTo(cx + dx, eyeY - unit * 0.055f, cx + dx + unit * 0.045f, eyeY + unit * 0.01f)
            }
            drawPath(happyArc, ink, style = stroke)
        }
    } else {
        drawCircle(ink, unit * 0.036f, Offset(cx - eyeDx, eyeY))
        drawCircle(ink, unit * 0.036f, Offset(cx + eyeDx, eyeY))
    }

    if (isLocked) return

    // Rosy cheeks
    drawOval(
        color = Color(0xFFFFB7C5).copy(alpha = 0.65f),
        topLeft = Offset(cx - unit * 0.27f, eyeY + unit * 0.04f),
        size = Size(unit * 0.11f, unit * 0.065f)
    )
    drawOval(
        color = Color(0xFFFFB7C5).copy(alpha = 0.65f),
        topLeft = Offset(cx + unit * 0.16f, eyeY + unit * 0.04f),
        size = Size(unit * 0.11f, unit * 0.065f)
    )

    // Species nose/mouth
    when (characterId) {
        SumikkoCharacterId.PENGUIN, SumikkoCharacterId.SUZUME -> {
            // Yellow beak
            drawOval(
                color = Color(0xFFFFCA28),
                topLeft = Offset(cx - unit * 0.06f, eyeY + unit * 0.02f),
                size = Size(unit * 0.12f, unit * 0.07f)
            )
        }

        SumikkoCharacterId.TONKATSU, SumikkoCharacterId.MOGURA -> {
            // Pink nose dot
            drawCircle(Color(0xFFFF8FAB), unit * 0.042f, Offset(cx, eyeY + unit * 0.04f))
        }

        SumikkoCharacterId.NEKO, SumikkoCharacterId.CHIIKAWA, SumikkoCharacterId.HACHIWARE, SumikkoCharacterId.USAGI, SumikkoCharacterId.MOMONGA -> {
            // Cute 'w' mouth (+ whiskers only for Neko)
            val mouth = Path().apply {
                moveTo(cx - unit * 0.06f, eyeY + unit * 0.04f)
                quadraticTo(cx - unit * 0.03f, eyeY + unit * 0.08f, cx, eyeY + unit * 0.04f)
                quadraticTo(cx + unit * 0.03f, eyeY + unit * 0.08f, cx + unit * 0.06f, eyeY + unit * 0.04f)
            }
            drawPath(mouth, ink, style = stroke)
            if (characterId == SumikkoCharacterId.NEKO) {
                drawLine(ink, Offset(cx - unit * 0.34f, eyeY + unit * 0.02f), Offset(cx - unit * 0.24f, eyeY + unit * 0.04f), unit * 0.018f)
                drawLine(ink, Offset(cx + unit * 0.24f, eyeY + unit * 0.04f), Offset(cx + unit * 0.34f, eyeY + unit * 0.02f), unit * 0.018f)
            }
        }

        else -> {
            // Gentle small smile
            val smile = Path().apply {
                moveTo(cx - unit * 0.05f, eyeY + unit * 0.04f)
                quadraticTo(cx, eyeY + unit * 0.085f, cx + unit * 0.05f, eyeY + unit * 0.04f)
            }
            drawPath(smile, ink, style = stroke)
        }
    }
}
