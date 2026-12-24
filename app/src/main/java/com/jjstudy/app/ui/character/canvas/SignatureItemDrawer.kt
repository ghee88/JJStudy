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
import com.jjstudy.app.ui.theme.SumikkoBrown

/**
 * 7개 카테고리 × 5종 = 35종의 캐릭터 특색 전용(E/L 등급) 고급 아이템 드로어.
 */
object SignatureItemDrawer {

    private fun stroke(unit: Float, w: Float = 0.028f) =
        Stroke(width = unit * w, cap = StrokeCap.Round, join = StrokeJoin.Round)

    fun isSignature(itemId: String?): Boolean = itemId?.startsWith("sig_") == true

    fun drawHat(scope: DrawScope, itemId: String, cx: Float, cy: Float, unit: Float) {
        val item = ShopCatalog.itemById(itemId) ?: return
        val hatY = cy - unit * 0.44f
        val outline = stroke(unit)

        when (item.id) {
            "sig_hat_shirokuma" -> {
                // Folded warm onsen towel with pink polka dots resting on head
                scope.drawRoundRect(item.primaryColor, Offset(cx - unit * 0.28f, hatY - unit * 0.08f), Size(unit * 0.56f, unit * 0.16f), CornerRadius(unit * 0.06f, unit * 0.06f))
                scope.drawRoundRect(SumikkoBrown, Offset(cx - unit * 0.28f, hatY - unit * 0.08f), Size(unit * 0.56f, unit * 0.16f), CornerRadius(unit * 0.06f, unit * 0.06f), style = outline)
                listOf(-0.16f, 0f, 0.16f).forEach { dx ->
                    scope.drawCircle(item.secondaryColor, unit * 0.028f, Offset(cx + unit * dx, hatY))
                }
            }

            "sig_hat_penguin" -> {
                // Golden Kappa dish glowing on head with emerald jewel!
                scope.drawOval(item.primaryColor, Offset(cx - unit * 0.28f, hatY - unit * 0.06f), Size(unit * 0.56f, unit * 0.14f))
                scope.drawOval(SumikkoBrown, Offset(cx - unit * 0.28f, hatY - unit * 0.06f), Size(unit * 0.56f, unit * 0.14f), style = outline)
                scope.drawOval(item.secondaryColor, Offset(cx - unit * 0.16f, hatY - unit * 0.03f), Size(unit * 0.32f, unit * 0.08f))
                scope.drawCircle(Color.White, unit * 0.03f, Offset(cx - unit * 0.06f, hatY))
            }

            "sig_hat_tonkatsu" -> {
                // Crispy golden royal crown with shrimp-pink velvet puff!
                scope.drawCircle(item.secondaryColor, unit * 0.15f, Offset(cx, hatY - unit * 0.08f))
                val crown = Path().apply {
                    moveTo(cx - unit * 0.25f, hatY + unit * 0.06f)
                    lineTo(cx - unit * 0.22f, hatY - unit * 0.14f)
                    lineTo(cx - unit * 0.08f, hatY - unit * 0.03f)
                    lineTo(cx, hatY - unit * 0.22f)
                    lineTo(cx + unit * 0.08f, hatY - unit * 0.03f)
                    lineTo(cx + unit * 0.22f, hatY - unit * 0.14f)
                    lineTo(cx + unit * 0.25f, hatY + unit * 0.06f)
                    close()
                }
                scope.drawPath(crown, item.primaryColor)
                scope.drawPath(crown, SumikkoBrown, style = outline)
                scope.drawCircle(Color(0xFFFFE082), unit * 0.035f, Offset(cx, hatY - unit * 0.22f))
            }

            "sig_hat_neko" -> {
                // Cute golden fish hair clip on right ear
                val fx = cx + unit * 0.22f
                val fy = hatY + unit * 0.05f
                scope.drawOval(item.primaryColor, Offset(fx - unit * 0.12f, fy - unit * 0.06f), Size(unit * 0.22f, unit * 0.12f))
                val tail = Path().apply {
                    moveTo(fx + unit * 0.08f, fy)
                    lineTo(fx + unit * 0.18f, fy - unit * 0.07f)
                    lineTo(fx + unit * 0.18f, fy + unit * 0.07f)
                    close()
                }
                scope.drawPath(tail, item.secondaryColor)
                scope.drawOval(SumikkoBrown, Offset(fx - unit * 0.12f, fy - unit * 0.06f), Size(unit * 0.22f, unit * 0.12f), style = Stroke(unit * 0.02f))
                scope.drawCircle(SumikkoBrown, unit * 0.016f, Offset(fx - unit * 0.06f, fy - unit * 0.01f))
            }

            "sig_hat_tokage" -> {
                // Ocean pearl tiara with shimmering sky gems!
                val tiara = Path().apply {
                    moveTo(cx - unit * 0.26f, hatY + unit * 0.06f)
                    quadraticTo(cx, hatY - unit * 0.26f, cx + unit * 0.26f, hatY + unit * 0.06f)
                    close()
                }
                scope.drawPath(tiara, item.primaryColor)
                scope.drawPath(tiara, SumikkoBrown, style = outline)
                scope.drawCircle(item.secondaryColor, unit * 0.052f, Offset(cx, hatY - unit * 0.06f))
                scope.drawCircle(Color.White, unit * 0.034f, Offset(cx - unit * 0.14f, hatY + unit * 0.01f))
                scope.drawCircle(Color.White, unit * 0.034f, Offset(cx + unit * 0.14f, hatY + unit * 0.01f))
            }
        }
    }

    fun drawFace(scope: DrawScope, itemId: String, cx: Float, cy: Float, unit: Float): Boolean {
        val item = ShopCatalog.itemById(itemId) ?: return false
        val eyeY = cy - unit * 0.14f
        val eyeDx = unit * 0.14f

        when (item.id) {
            "sig_face_shirokuma" -> {
                // Cozy blushing eyes + cute frosty breath puff!
                scope.drawCircle(SumikkoBrown, unit * 0.038f, Offset(cx - eyeDx, eyeY))
                scope.drawCircle(SumikkoBrown, unit * 0.038f, Offset(cx + eyeDx, eyeY))
                scope.drawOval(item.secondaryColor, Offset(cx - unit * 0.28f, eyeY + unit * 0.04f), Size(unit * 0.11f, unit * 0.065f))
                scope.drawOval(item.secondaryColor, Offset(cx + unit * 0.17f, eyeY + unit * 0.04f), Size(unit * 0.11f, unit * 0.065f))
                scope.drawCircle(item.primaryColor.copy(alpha = 0.8f), unit * 0.055f, Offset(cx + unit * 0.11f, eyeY + unit * 0.09f))
                scope.drawCircle(Color.White.copy(alpha = 0.85f), unit * 0.038f, Offset(cx + unit * 0.17f, eyeY + unit * 0.06f))
            }

            "sig_face_penguin" -> {
                // Big curious sparkling emerald eyes
                listOf(-eyeDx, eyeDx).forEach { dx ->
                    scope.drawCircle(SumikkoBrown, unit * 0.056f, Offset(cx + dx, eyeY))
                    scope.drawCircle(item.primaryColor, unit * 0.030f, Offset(cx + dx, eyeY + unit * 0.012f))
                    scope.drawCircle(Color.White, unit * 0.020f, Offset(cx + dx - unit * 0.018f, eyeY - unit * 0.018f))
                }
            }

            "sig_face_tonkatsu" -> {
                // Happy closed ^ ^ eyes + tasty brown sauce drop on cheek!
                listOf(-eyeDx, eyeDx).forEach { dx ->
                    val arc = Path().apply {
                        moveTo(cx + dx - unit * 0.045f, eyeY + unit * 0.01f)
                        quadraticTo(cx + dx, eyeY - unit * 0.055f, cx + dx + unit * 0.045f, eyeY + unit * 0.01f)
                    }
                    scope.drawPath(arc, SumikkoBrown, style = stroke(unit))
                }
                scope.drawCircle(item.secondaryColor, unit * 0.045f, Offset(cx, eyeY + unit * 0.05f))
                scope.drawCircle(item.primaryColor, unit * 0.035f, Offset(cx + unit * 0.18f, eyeY + unit * 0.07f))
            }

            "sig_face_neko" -> {
                // Diamond-sparkling jewel eyes!
                listOf(-eyeDx, eyeDx).forEach { dx ->
                    scope.drawCircle(SumikkoBrown, unit * 0.060f, Offset(cx + dx, eyeY))
                    scope.drawCircle(item.primaryColor, unit * 0.026f, Offset(cx + dx - unit * 0.015f, eyeY - unit * 0.015f))
                    scope.drawCircle(item.secondaryColor, unit * 0.020f, Offset(cx + dx + unit * 0.018f, eyeY + unit * 0.018f))
                }
            }

            "sig_face_tokage" -> {
                // Shimmering aurora ocean eyes!
                listOf(-eyeDx, eyeDx).forEach { dx ->
                    scope.drawCircle(SumikkoBrown, unit * 0.062f, Offset(cx + dx, eyeY))
                    scope.drawCircle(item.primaryColor, unit * 0.032f, Offset(cx + dx, eyeY + unit * 0.01f))
                    scope.drawCircle(item.secondaryColor, unit * 0.018f, Offset(cx + dx + unit * 0.02f, eyeY - unit * 0.015f))
                    scope.drawCircle(Color.White, unit * 0.020f, Offset(cx + dx - unit * 0.02f, eyeY - unit * 0.02f))
                }
            }

            else -> return false
        }
        return true
    }

    fun drawOutfitFront(scope: DrawScope, itemId: String, cx: Float, cy: Float, unit: Float) {
        val item = ShopCatalog.itemById(itemId) ?: return
        val outline = stroke(unit, 0.032f)
        val dress = Path().apply {
            moveTo(cx - unit * 0.36f, cy - unit * 0.01f)
            quadraticTo(cx, cy + unit * 0.05f, cx + unit * 0.36f, cy - unit * 0.01f)
            cubicTo(cx + unit * 0.46f, cy + unit * 0.14f, cx + unit * 0.50f, cy + unit * 0.34f, cx + unit * 0.48f, cy + unit * 0.45f)
            quadraticTo(cx, cy + unit * 0.52f, cx - unit * 0.48f, cy + unit * 0.45f)
            cubicTo(cx - unit * 0.50f, cy + unit * 0.34f, cx - unit * 0.46f, cy + unit * 0.14f, cx - unit * 0.36f, cy - unit * 0.01f)
            close()
        }

        val grad = Brush.linearGradient(
            colors = listOf(item.primaryColor, item.secondaryColor, item.primaryColor),
            start = Offset(cx - unit * 0.45f, cy),
            end = Offset(cx + unit * 0.45f, cy + unit * 0.48f)
        )
        scope.drawPath(dress, brush = grad)
        scope.clipPath(dress) {
            // Luxury gold sash & tiered lace hem
            scope.drawRect(Color(0xFFFFE082).copy(alpha = 0.7f), Offset(cx - unit * 0.5f, cy + unit * 0.18f), Size(unit, unit * 0.045f))
            for (i in -4..4) {
                scope.drawCircle(Color.White.copy(alpha = 0.9f), unit * 0.06f, Offset(cx + i * unit * 0.105f, cy + unit * 0.45f))
            }
            // Sparkle gems
            listOf(-0.22f to 0.30f, 0f to 0.34f, 0.22f to 0.30f).forEach { (dx, dy) ->
                scope.drawCircle(Color.White, unit * 0.028f, Offset(cx + unit * dx, cy + unit * dy))
            }
        }
        scope.drawPath(dress, SumikkoBrown, style = outline)
        // Royal collar & jewel brooch
        for (i in -3..3) {
            scope.drawCircle(Color.White, unit * 0.045f, Offset(cx + i * unit * 0.095f, cy + unit * 0.015f))
        }
        scope.drawCircle(Color(0xFFFFD54F), unit * 0.058f, Offset(cx, cy + unit * 0.07f))
        scope.drawCircle(SumikkoBrown, unit * 0.058f, Offset(cx, cy + unit * 0.07f), style = Stroke(unit * 0.02f))
    }

    fun drawTop(scope: DrawScope, itemId: String, cx: Float, cy: Float, unit: Float) {
        val item = ShopCatalog.itemById(itemId) ?: return
        val outline = stroke(unit, 0.030f)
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
                scope.drawCircle(item.secondaryColor, unit * 0.042f, Offset(cx + unit * dx, neckY + unit * 0.15f))
            }
            scope.drawRect(Color.White.copy(alpha = 0.7f), Offset(cx - unit * 0.46f, hemY - unit * 0.04f), Size(unit * 0.92f, unit * 0.04f))
        }
        scope.drawPath(wrap, SumikkoBrown, style = outline)
        scope.drawCircle(Color(0xFFFFE082), unit * 0.045f, Offset(cx, neckY + unit * 0.07f))
    }

    fun drawBottom(scope: DrawScope, itemId: String, cx: Float, cy: Float, unit: Float) {
        val item = ShopCatalog.itemById(itemId) ?: return
        val outline = stroke(unit, 0.030f)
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
            for (i in -3..3) {
                scope.drawCircle(Color.White.copy(alpha = 0.85f), unit * 0.052f, Offset(cx + i * unit * 0.12f, hemY - unit * 0.01f))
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
            scope.drawCircle(item.secondaryColor, unit * 0.04f, Offset(cx + dx, shoeY + shoeH * 0.45f))
            scope.drawCircle(Color.White, unit * 0.018f, Offset(cx + dx - unit * 0.02f, shoeY + shoeH * 0.35f))
        }
    }

    fun drawFrontAccessory(scope: DrawScope, itemId: String, cx: Float, cy: Float, unit: Float) {
        val item = ShopCatalog.itemById(itemId) ?: return
        val outline = stroke(unit, 0.024f)
        val ax = cx + unit * 0.46f
        val ay = cy + unit * 0.16f

        when (item.id) {
            "sig_acc_shirokuma" -> {
                // Cute pink polka-dot furoshiki bundle sitting beside!
                scope.drawCircle(item.primaryColor, unit * 0.15f, Offset(ax, ay + unit * 0.08f))
                scope.drawCircle(SumikkoBrown, unit * 0.15f, Offset(ax, ay + unit * 0.08f), style = outline)
                scope.drawCircle(item.secondaryColor, unit * 0.03f, Offset(ax - unit * 0.06f, ay + unit * 0.05f))
                scope.drawCircle(item.secondaryColor, unit * 0.03f, Offset(ax + unit * 0.06f, ay + unit * 0.11f))
                // Top bundle ears
                scope.drawOval(item.primaryColor, Offset(ax - unit * 0.11f, ay - unit * 0.12f), Size(unit * 0.10f, unit * 0.08f))
                scope.drawOval(item.primaryColor, Offset(ax + unit * 0.01f, ay - unit * 0.12f), Size(unit * 0.10f, unit * 0.08f))
            }

            "sig_acc_penguin" -> {
                // Golden cucumber magic stick!
                scope.drawLine(item.primaryColor, Offset(ax - unit * 0.03f, ay + unit * 0.14f), Offset(ax + unit * 0.05f, ay - unit * 0.24f), unit * 0.085f, cap = StrokeCap.Round)
                scope.drawCircle(item.secondaryColor, unit * 0.065f, Offset(ax + unit * 0.05f, ay - unit * 0.26f))
            }

            "sig_acc_tonkatsu" -> {
                // Iconic Tonkatsu sauce bottle!
                scope.drawRoundRect(item.primaryColor, Offset(ax - unit * 0.09f, ay - unit * 0.06f), Size(unit * 0.18f, unit * 0.26f), CornerRadius(unit * 0.05f, unit * 0.05f))
                scope.drawRoundRect(SumikkoBrown, Offset(ax - unit * 0.09f, ay - unit * 0.06f), Size(unit * 0.18f, unit * 0.26f), CornerRadius(unit * 0.05f, unit * 0.05f), style = outline)
                scope.drawRoundRect(item.secondaryColor, Offset(ax - unit * 0.055f, ay - unit * 0.15f), Size(unit * 0.11f, unit * 0.10f), CornerRadius(unit * 0.03f, unit * 0.03f))
                scope.drawRect(Color(0xFFFFF8E1), Offset(ax - unit * 0.06f, ay + unit * 0.02f), Size(unit * 0.12f, unit * 0.10f))
            }

            "sig_acc_neko" -> {
                // Cute cat-food can purse with pink paw!
                scope.drawRoundRect(item.primaryColor, Offset(ax - unit * 0.11f, ay - unit * 0.02f), Size(unit * 0.22f, unit * 0.22f), CornerRadius(unit * 0.05f, unit * 0.05f))
                scope.drawRoundRect(SumikkoBrown, Offset(ax - unit * 0.11f, ay - unit * 0.02f), Size(unit * 0.22f, unit * 0.22f), CornerRadius(unit * 0.05f, unit * 0.05f), style = outline)
                scope.drawCircle(item.secondaryColor, unit * 0.055f, Offset(ax, ay + unit * 0.09f))
            }

            "sig_acc_tokage" -> {
                // Adorable mini plush Tokage Mom dino floating beside!
                scope.drawCircle(item.primaryColor, unit * 0.13f, Offset(ax, ay + unit * 0.05f))
                scope.drawCircle(SumikkoBrown, unit * 0.13f, Offset(ax, ay + unit * 0.05f), style = outline)
                scope.drawOval(item.secondaryColor, Offset(ax - unit * 0.07f, ay + unit * 0.04f), Size(unit * 0.14f, unit * 0.11f))
                scope.drawCircle(SumikkoBrown, unit * 0.018f, Offset(ax - unit * 0.04f, ay + unit * 0.01f))
                scope.drawCircle(SumikkoBrown, unit * 0.018f, Offset(ax + unit * 0.04f, ay + unit * 0.01f))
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
            ItemCategory.ACCESSORY -> drawFrontAccessory(scope, itemId, cx - u * 0.46f, cy - u * 0.16f, u * 1.15f)
        }
    }
}
