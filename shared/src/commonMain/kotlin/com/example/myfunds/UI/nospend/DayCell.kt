/*
 * Owner: Elnara Kanybek
 * AI Level Up feature: No-Spend Challenge
 * AI usage: 100% (code generated with AI)
 */

package com.example.myfunds.UI.nospend

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myfunds.Models.DayState
import com.example.myfunds.theme.MyFundsColors

/** One square of the "Your days" grid. */
@Composable
fun DayCell(day: Int, state: DayState, modifier: Modifier = Modifier) {
    val background = when (state) {
        DayState.COMPLETED -> MyFundsColors.Teal
        DayState.SLIPPED -> MyFundsColors.ErrorBackground
        DayState.TODAY -> MyFundsColors.TealLight
        DayState.MISSED -> MyFundsColors.SurfaceVariant
        DayState.UPCOMING -> MyFundsColors.White
    }
    val border = if (state == DayState.TODAY) MyFundsColors.TealDark else MyFundsColors.Border
    val label = when (state) {
        DayState.COMPLETED -> "completed"
        DayState.SLIPPED -> "slipped"
        DayState.TODAY -> "today"
        DayState.MISSED -> "not marked"
        DayState.UPCOMING -> "upcoming"
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .height(30.dp)
            .clip(MaterialTheme.shapes.small)
            .background(background)
            .border(BorderStroke(if (state == DayState.TODAY) 2.dp else 1.dp, border), MaterialTheme.shapes.small)
            .semantics { contentDescription = "Day $day, $label" },
    ) {
        when (state) {
            DayState.COMPLETED -> Icon(Icons.Default.Check, null, tint = MyFundsColors.TextPrimary, modifier = Modifier.size(16.dp))
            DayState.SLIPPED -> Icon(Icons.Default.Close, null, tint = MyFundsColors.Error, modifier = Modifier.size(16.dp))
            else -> Text(
                "$day",
                style = MaterialTheme.typography.bodySmall,
                fontWeight = if (state == DayState.TODAY) FontWeight.Bold else FontWeight.Normal,
                color = if (state == DayState.MISSED) MyFundsColors.TextDisabled else MyFundsColors.TextPrimary,
            )
        }
    }
}
