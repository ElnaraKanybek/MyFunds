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
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.myfunds.theme.MyFundsColors

/** 14 days: a smiling gold coin that hops gently. [bob] (0..1) drives the hop and sparkles. */
@Composable
fun CoinMascot(bob: Float, size: Dp = 150.dp) {
    Canvas(Modifier.size(size).semantics { contentDescription = "Coin mascot" }) {
        val w = this.size.width
        drawCircle(MyFundsColors.PeriwinkleLight, radius = 0.46f * w, center = at(0.5f, 0.54f))

        val lift = -0.03f * bob
        listOf(0.36f, 0.54f).forEach { x ->
            drawRoundRect(Color(0xFFC98A3E), topLeft = at(x, 0.80f), size = Size(0.10f * w, 0.08f * w), cornerRadius = CornerRadius(0.04f * w))
        }
        drawCircle(MascotGold, radius = 0.31f * w, center = at(0.5f, 0.52f + lift))
        drawCircle(MascotGoldLight, radius = 0.25f * w, center = at(0.5f, 0.52f + lift))
        drawArc(
            color = Color.White, startAngle = 200f, sweepAngle = 50f, useCenter = false,
            topLeft = at(0.30f, 0.32f + lift), size = Size(0.40f * w, 0.40f * w),
            style = Stroke(width = 0.02f * w, cap = StrokeCap.Round),
        )
        drawCuteFace(0.48f + lift)

        drawSparkle(0.17f, 0.25f, 0.045f, MyFundsColors.Periwinkle, alpha = 0.5f + 0.5f * bob)
        drawSparkle(0.84f, 0.30f, 0.035f, MyFundsColors.Periwinkle, alpha = 1f - 0.5f * bob)
        drawSparkle(0.82f, 0.76f, 0.03f, MyFundsColors.Periwinkle, alpha = 0.5f + 0.5f * bob)
    }
}
