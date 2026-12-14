/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.UI.monthlysetup

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myfunds.Utils.formatMoneyCompact
import com.example.myfunds.theme.MyFundsColors

/** Gradient card at the top: flexible amount, savings/flexible bar and legend. */
@Composable
fun SummaryCard(flexible: Double, savings: Double) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(Brush.linearGradient(listOf(MyFundsColors.Periwinkle, MyFundsColors.Lavender)))
            .padding(20.dp),
    ) {
        Column {
            Text(
                "Flexible spending available",
                style = MaterialTheme.typography.titleMedium,
                color = MyFundsColors.TextSecondary,
            )
            Text(
                formatMoneyCompact(flexible),
                style = MaterialTheme.typography.displayMedium,
                fontWeight = FontWeight.ExtraBold,
                color = MyFundsColors.TextPrimary,
            )
            Spacer(Modifier.height(14.dp))
            SegmentBar(savings, flexible)
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(18.dp)) {
                LegendItem(SavingsColor, "Savings", savings)
                LegendItem(MyFundsColors.Teal, "Flexible", flexible)
            }
        }
    }
}