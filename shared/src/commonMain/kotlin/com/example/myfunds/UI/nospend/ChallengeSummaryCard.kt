/*
 * Owner: Elnara Kanybek
 * AI Level Up feature: No-Spend Challenge
 * AI usage: 100% (code generated with AI)
 */

package com.example.myfunds.UI.nospend

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myfunds.Models.ChallengeProgress
import com.example.myfunds.theme.MyFundsColors

/** Periwinkle card: "Day 6 of 14", days completed, Streak and Slips pills, progress bar. */
@Composable
fun ChallengeSummaryCard(progress: ChallengeProgress) {
    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(NoSpendColors.Summary)
            .padding(horizontal = 22.dp, vertical = 18.dp),
    ) {
        Text(
            "Day ${progress.currentDay} of ${progress.durationDays}",
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.SemiBold,
            color = MyFundsColors.TextSecondary,
        )
        Text(
            "${progress.completedDays} ${if (progress.completedDays == 1) "day" else "days"} completed",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.ExtraBold,
            color = MyFundsColors.TextPrimary,
        )
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            StatChip("Streak", progress.currentStreak)
            StatChip("Slips", progress.slips)
        }
        // Progress bar: teal fill on a light track
        Box(
            Modifier
                .fillMaxWidth()
                .height(10.dp)
                .clip(RoundedCornerShape(50))
                .background(NoSpendColors.ProgressTrack),
        ) {
            Box(
                Modifier
                    .fillMaxWidth(progress.progress.coerceIn(0f, 1f))
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(50))
                    .background(MyFundsColors.Teal),
            )
        }
    }
}
