/*
 * Owner: Elnara Kanybek
 * AI Level Up feature: No-Spend Challenge
 * AI usage: 100% (code generated with AI)
 */

package com.example.myfunds.UI.nospend

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myfunds.Models.challengeDurations
import com.example.myfunds.theme.MyFundsColors

/** 7 / 14 / 30 day tabs. Locked (greyed out) while a challenge is running. */
@Composable
fun DurationTabs(selected: Int, locked: Boolean, onSelect: (Int) -> Unit) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        challengeDurations.forEach { days ->
            val isSelected = days == selected
            Surface(
                onClick = { onSelect(days) },
                enabled = !locked,
                shape = MaterialTheme.shapes.medium,
                color = when {
                    isSelected -> MyFundsColors.Teal
                    locked -> MyFundsColors.SurfaceVariant
                    else -> MyFundsColors.White
                },
                border = BorderStroke(1.dp, if (isSelected) MyFundsColors.TealDark else MyFundsColors.Border),
                modifier = Modifier.weight(1f).height(40.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        "$days days",
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                        color = if (locked && !isSelected) MyFundsColors.TextDisabled else MyFundsColors.TextPrimary,
                    )
                }
            }
        }
    }
}
