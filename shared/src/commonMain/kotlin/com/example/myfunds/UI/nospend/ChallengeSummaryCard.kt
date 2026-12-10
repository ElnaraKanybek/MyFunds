/*
 * Owner: Elnara Kanybek
 * AI Level Up feature: No-Spend Challenge
 * AI usage: 100% (code generated with AI)
 */

package com.example.myfunds.UI.nospend

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myfunds.Models.ChallengeProgress
import com.example.myfunds.theme.MyFundsColors

/** "Day 6 of 14", days completed, Streak and Slips chips, and the progress bar. */
@Composable
fun ChallengeSummaryCard(progress: ChallengeProgress) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MyFundsColors.White),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(
                        "Day ${progress.currentDay} of ${progress.durationDays}",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.ExtraBold,
                    )
                    Text(
                        "${progress.completedDays} ${if (progress.completedDays == 1) "day" else "days"} completed",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MyFundsColors.TextSecondary,
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    StatChip(Icons.Default.LocalFireDepartment, "Streak", progress.currentStreak, MyFundsColors.WarningBackground)
                    StatChip(Icons.Default.Replay, "Slips", progress.slips, MyFundsColors.ErrorBackground)
                }
            }
            LinearProgressIndicator(
                progress = { progress.progress },
                color = MyFundsColors.Teal,
                trackColor = MyFundsColors.TealLight,
                modifier = Modifier.fillMaxWidth().height(8.dp).clip(MaterialTheme.shapes.small),
            )
        }
    }
}
