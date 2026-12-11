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
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.myfunds.theme.MyFundsColors

/** 30 days: a savings jar full of coins. [bob] (0..1) twinkles the sparkles. */
@Composable
fun JarMascot(bob: Float, size: Dp = 150.dp) {
    Canvas(Modifier.size(size).semantics { contentDescription = "Savings jar mascot" }) {
        val w = this.size.width
        drawCircle(MyFundsColors.TealLight, radius = 0.46f * w, center = at(0.5f, 0.54f))

        // Glass jar
        drawRoundRect(Color(0xFFB9E0E1), topLeft = at(0.24f, 0.30f), size = Size(0.52f * w, 0.58f * w), cornerRadius = CornerRadius(0.12f * w))
        // Coins stacked inside
        listOf(0.36f to 0.80f, 0.50f to 0.80f, 0.64f to 0.80f, 0.43f to 0.72f, 0.57f to 0.72f, 0.50f to 0.64f)
            .forEach { (x, y) -> drawCoin(x, y, 0.06f) }
        // Lid
        drawRoundRect(MyFundsColors.TealDark, topLeft = at(0.21f, 0.20f), size = Size(0.58f * w, 0.11f * w), cornerRadius = CornerRadius(0.04f * w))
        // Glass shine
        drawRoundRect(Color.White, topLeft = at(0.70f, 0.35f), size = Size(0.03f * w, 0.10f * w), cornerRadius = CornerRadius(0.02f * w))

        drawCuteFace(0.43f)

        drawSparkle(0.14f, 0.22f, 0.04f, MyFundsColors.Teal, alpha = 0.5f + 0.5f * bob)
        drawSparkle(0.87f, 0.40f, 0.035f, MyFundsColors.Teal, alpha = 1f - 0.5f * bob)
        drawSparkle(0.86f, 0.18f, 0.03f, MyFundsColors.Teal, alpha = 0.5f + 0.5f * bob)
    }
}
