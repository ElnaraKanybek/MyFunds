/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.UI.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myfunds.Models.Badge
import com.example.myfunds.theme.MyFundsColors

/** "Badges" card: the five No-Spend Challenge badges. Tap one to see how to earn it. */
@Composable
fun BadgesCard(earnedIds: Set<String>, error: String?) {
    var selectedId by rememberSaveable { mutableStateOf<String?>(null) }
    val earnedCount = Badge.entries.count { it.id in earnedIds }

    SectionCard("Badges") {
        Text(
            "$earnedCount of ${Badge.entries.size} earned",
            style = MaterialTheme.typography.bodyMedium,
            color = MyFundsColors.TextSecondary,
        )
        Spacer(Modifier.height(14.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top,
        ) {
            Badge.entries.forEach { badge ->
                BadgeItem(
                    badge = badge,
                    earned = badge.id in earnedIds,
                    selected = badge.id == selectedId,
                    onClick = { selectedId = if (selectedId == badge.id) null else badge.id },
                )
            }
        }
        Spacer(Modifier.height(12.dp))

        val selected = selectedId?.let { Badge.fromId(it) }
        when {
            error != null -> Text(error, color = MyFundsColors.Error, style = MaterialTheme.typography.bodySmall)
            selected != null -> Text(
                "${selected.title}: ${selected.description}" +
                        if (selected.id in earnedIds) " Earned!" else "",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = MyFundsColors.TextPrimary,
            )
            earnedCount == 0 -> Text(
                "Earn badges by completing days in the No-Spend Challenge.",
                style = MaterialTheme.typography.bodySmall,
                color = MyFundsColors.TextSecondary,
            )
            else -> Text(
                "Tap a badge to see how it is earned.",
                style = MaterialTheme.typography.bodySmall,
                color = MyFundsColors.TextSecondary,
            )
        }
    }
}