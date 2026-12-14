/*
 * Owner: Elnara Kanybek
 * AI Level Up feature: No-Spend Challenge
 * AI usage: 100% (code generated with AI)
 */

package com.example.myfunds.UI.nospend

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myfunds.Models.DayState
import com.example.myfunds.theme.MyFundsColors

/** "Your days" card: 7 circles per row (10 per row for a 30-day challenge, so it still fits). */
@Composable
fun DaysGrid(days: List<DayState>) {
    val perRow = if (days.size <= 14) 7 else 10
    val gap = if (perRow == 7) 10.dp else 6.dp
    val shape = RoundedCornerShape(24.dp)
    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(MyFundsColors.White)
            .border(BorderStroke(1.dp, MyFundsColors.Border), shape)
            .padding(horizontal = 18.dp, vertical = 16.dp),
    ) {
        Text("Your days", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)
        days.chunked(perRow).forEachIndexed { rowIndex, row ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(gap),
                verticalAlignment = Alignment.Top,
                modifier = Modifier.fillMaxWidth(),
            ) {
                row.forEachIndexed { i, state ->
                    DayCell(day = rowIndex * perRow + i + 1, state = state, modifier = Modifier.weight(1f))
                }
                repeat(perRow - row.size) { Spacer(Modifier.weight(1f)) }
            }
        }
    }
}
