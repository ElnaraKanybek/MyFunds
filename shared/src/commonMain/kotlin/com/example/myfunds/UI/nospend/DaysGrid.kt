/*
 * Owner: Elnara Kanybek
 * AI Level Up feature: No-Spend Challenge
 * AI usage: 100% (code generated with AI)
 */

package com.example.myfunds.UI.nospend

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myfunds.Models.DayState
import com.example.myfunds.theme.MyFundsColors

/** "Your days": 7 per row for 7 and 14 days, 10 per row for 30 days, so it fits without scrolling. */
@Composable
fun DaysGrid(days: List<DayState>) {
    val perRow = if (days.size <= 14) 7 else 10
    Card(
        colors = CardDefaults.cardColors(containerColor = MyFundsColors.White),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text("Your days", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            days.chunked(perRow).forEachIndexed { rowIndex, row ->
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                    row.forEachIndexed { i, state ->
                        DayCell(day = rowIndex * perRow + i + 1, state = state, modifier = Modifier.weight(1f))
                    }
                    // Keep the last row's squares the same width as the others.
                    repeat(perRow - row.size) { Spacer(Modifier.weight(1f)) }
                }
            }
        }
    }
}
