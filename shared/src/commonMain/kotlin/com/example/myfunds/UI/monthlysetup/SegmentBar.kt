/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.UI.monthlysetup

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.myfunds.theme.MyFundsColors

@Composable
fun SegmentBar(savings: Double, flexible: Double) {
    val segments = listOf(
        SavingsColor to savings.coerceAtLeast(0.0),
        MyFundsColors.Teal to flexible.coerceAtLeast(0.0),
    ).filter { it.second > 0.0 }

    Row(
        modifier = Modifier.fillMaxWidth().height(12.dp).clip(RoundedCornerShape(50)),
        horizontalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        if (segments.isEmpty()) {
            Box(Modifier.weight(1f).fillMaxHeight().background(Color.White.copy(alpha = 0.5f)))
        } else {
            segments.forEach { (color, value) ->
                Box(Modifier.weight(value.toFloat()).fillMaxHeight().background(color))
            }
        }
    }
}