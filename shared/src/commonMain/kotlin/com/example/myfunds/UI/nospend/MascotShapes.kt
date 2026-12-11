/*
 * Owner: Elnara Kanybek
 * AI Level Up feature: No-Spend Challenge
 * AI usage: 100% (code generated with AI)
 */

package com.example.myfunds.UI.nospend

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import com.example.myfunds.theme.MyFundsColors

// Shared drawing helpers for the mascots. Positions are fractions of the canvas width.

internal val MascotInk = MyFundsColors.TextPrimary
internal val MascotCheek = Color(0xFFF6C9D6)
internal val MascotGold = MyFundsColors.Warning
internal val MascotGoldLight = Color(0xFFF6D3A3)

internal fun DrawScope.at(x: Float, y: Float) = Offset(x * size.width, y * size.width)

/** Two shiny eyes, pink cheeks and a smile, centred on the canvas, eyes at height [y]. */
internal fun DrawScope.drawCuteFace(y: Float, eyeLeft: Float = 0.40f, eyeRight: Float = 0.60f) {
    val w = size.width
    listOf(eyeLeft, eyeRight).forEach { x ->
        drawCircle(MascotInk, radius = 0.032f * w, center = at(x, y))
        drawCircle(Color.White, radius = 0.011f * w, center = at(x + 0.011f, y - 0.011f))
    }
    listOf(eyeLeft - 0.09f, eyeRight + 0.09f).forEach { x ->
        drawCircle(MascotCheek, radius = 0.04f * w, center = at(x, y + 0.08f))
    }
    drawArc(
        color = MascotInk, startAngle = 20f, sweepAngle = 140f, useCenter = false,
        topLeft = at(0.44f, y + 0.06f), size = Size(0.12f * w, 0.08f * w),
        style = Stroke(width = 0.018f * w, cap = StrokeCap.Round),
    )
}

/** Four-point sparkle; [alpha] lets it twinkle. */
internal fun DrawScope.drawSparkle(x: Float, y: Float, r: Float, color: Color, alpha: Float = 1f) {
    val w = size.width
    val cx = x * w
    val cy = y * w
    val R = r * w
    val k = 0.3f * R
    drawPath(Path().apply {
        moveTo(cx, cy - R); lineTo(cx + k, cy - k); lineTo(cx + R, cy); lineTo(cx + k, cy + k)
        lineTo(cx, cy + R); lineTo(cx - k, cy + k); lineTo(cx - R, cy); lineTo(cx - k, cy - k); close()
    }, color, alpha = alpha)
}

/** Small gold coin. */
internal fun DrawScope.drawCoin(x: Float, y: Float, r: Float) {
    val w = size.width
    drawCircle(MascotGold, radius = r * w, center = at(x, y))
    drawCircle(MascotGoldLight, radius = r * 0.62f * w, center = at(x, y))
}
