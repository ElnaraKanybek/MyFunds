/*
 * Owner: Elnara Kanybek
 * AI Level Up feature: No-Spend Challenge
 * AI usage: 100% (code generated with AI)
 */

package com.example.myfunds.UI.nospend

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myfunds.theme.MyFundsColors

/** Small pill on the summary card, such as "Streak: 4". */
@Composable
fun StatChip(label: String, value: Int) {
    Text(
        "$label: $value",
        style = MaterialTheme.typography.bodyMedium,
        fontWeight = FontWeight.Bold,
        color = MyFundsColors.TextPrimary,
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(NoSpendColors.ChipBackground)
            .padding(horizontal = 14.dp, vertical = 6.dp),
    )
}
