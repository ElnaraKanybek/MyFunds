/*
 * Owner: Elnara Kanybek
 * AI Level Up feature: No-Spend Challenge
 * AI usage: 100% (code generated with AI)
 */

package com.example.myfunds.UI.nospend

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.unit.sp
import com.example.myfunds.Models.DayState
import com.example.myfunds.theme.MyFundsColors

/** One round day in "Your days". Today gets a teal ring and a "Today" label. */
@Composable
fun DayCell(day: Int, state: DayState, modifier: Modifier = Modifier) {
    val background = when (state) {
        DayState.COMPLETED -> NoSpendColors.CompletedGreen
        DayState.SLIPPED -> NoSpendColors.SlipBackground
        DayState.TODAY -> MyFundsColors.Lavender
        DayState.MISSED, DayState.UPCOMING -> NoSpendColors.Upcoming
    }
    val label = when (state) {
        DayState.COMPLETED -> "completed"
        DayState.SLIPPED -> "slipped"
        DayState.TODAY -> "today"
        DayState.MISSED -> "not marked"
        DayState.UPCOMING -> "upcoming"
    }

    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = modifier) {
        var circle = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .clip(CircleShape)
            .background(background)
        if (state == DayState.TODAY) circle = circle.border(2.dp, MyFundsColors.Teal, CircleShape)

        Box(
            contentAlignment = Alignment.Center,
            modifier = circle.semantics { contentDescription = "Day $day, $label" },
        ) {
            when (state) {
                DayState.COMPLETED -> Icon(Icons.Default.Check, null, tint = NoSpendColors.CompletedCheck, modifier = Modifier.size(18.dp))
                DayState.SLIPPED -> Icon(Icons.Default.Close, null, tint = NoSpendColors.SlipRed, modifier = Modifier.size(18.dp))
                else -> Text(
                    "$day",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = if (state == DayState.TODAY) FontWeight.ExtraBold else FontWeight.SemiBold,
                    color = when (state) {
                        DayState.TODAY -> MyFundsColors.TextPrimary
                        DayState.MISSED -> MyFundsColors.TextDisabled
                        else -> MyFundsColors.TextSecondary
                    },
                )
            }
        }
        if (state == DayState.TODAY) {
            Text("Today", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = MyFundsColors.TealDark)
        }
    }
}
