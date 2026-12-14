/*
 * Owner: Elnara Kanybek
 * AI Level Up feature: No-Spend Challenge
 * AI usage: 100% (code generated with AI)
 */

package com.example.myfunds.UI.nospend

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.myfunds.theme.MyFundsColors

/** 7 days: lavender piggy bank. [bob] (0..1) moves the coin above the slot. */
@Composable
fun PiggyMascot(bob: Float, size: Dp = 150.dp) {
    val body = MyFundsColors.Lavender
    val bodyDark = MyFundsColors.LavenderDark
    Canvas(Modifier.size(size).semantics { contentDescription = "Piggy bank mascot" }) {
        val w = this.size.width
        drawCircle(MyFundsColors.LavenderLight, radius = 0.46f * w, center = at(0.5f, 0.54f))

        listOf(0.27f, 0.60f).forEach { x ->
            drawRoundRect(bodyDark, topLeft = at(x, 0.74f), size = Size(0.12f * w, 0.14f * w), cornerRadius = CornerRadius(0.04f * w))
        }
        drawPath(Path().apply { moveTo(0.22f * w, 0.42f * w); lineTo(0.25f * w, 0.22f * w); lineTo(0.40f * w, 0.33f * w); close() }, bodyDark)
        drawPath(Path().apply { moveTo(0.60f * w, 0.33f * w); lineTo(0.75f * w, 0.22f * w); lineTo(0.78f * w, 0.42f * w); close() }, bodyDark)
        drawOval(body, topLeft = at(0.15f, 0.28f), size = Size(0.70f * w, 0.56f * w))
        drawLine(bodyDark, at(0.42f, 0.34f), at(0.58f, 0.34f), strokeWidth = 0.03f * w, cap = StrokeCap.Round)

        val coinY = 0.12f + 0.05f * bob
        drawCoin(0.5f, coinY, 0.085f)

        listOf(0.38f, 0.62f).forEach { x ->
            drawCircle(MascotInk, radius = 0.035f * w, center = at(x, 0.50f))
            drawCircle(Color.White, radius = 0.012f * w, center = at(x + 0.012f, 0.488f))
        }
        listOf(0.28f, 0.72f).forEach { x -> drawCircle(MascotCheek, radius = 0.045f * w, center = at(x, 0.60f)) }
        drawOval(Color(0xFFF2BFD0), topLeft = at(0.39f, 0.55f), size = Size(0.22f * w, 0.14f * w))
        listOf(0.46f, 0.54f).forEach { x -> drawCircle(Color(0xFFC97E98), radius = 0.017f * w, center = at(x, 0.62f)) }
        drawArc(
            color = MascotInk, startAngle = 20f, sweepAngle = 140f, useCenter = false,
            topLeft = at(0.44f, 0.66f), size = Size(0.12f * w, 0.08f * w),
            style = androidx.compose.ui.graphics.drawscope.Stroke(width = 0.018f * w, cap = StrokeCap.Round),
        )
    }
}
