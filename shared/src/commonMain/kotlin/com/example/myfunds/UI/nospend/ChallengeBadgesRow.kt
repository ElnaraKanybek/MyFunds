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
import com.example.myfunds.UI.profile.BadgeItem
import com.example.myfunds.theme.MyFundsColors

/** "Badges": earned in colour, locked greyed out. Tap one to see how it is earned. */
@Composable
fun ChallengeBadgesRow(earnedIds: Set<String>) {
    var selectedId by rememberSaveable { mutableStateOf<String?>(null) }
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("Badges", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)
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
        selectedId?.let { Badge.fromId(it) }?.let {
            Text("${it.title}: ${it.description}", style = MaterialTheme.typography.bodySmall, color = MyFundsColors.TextSecondary)
        }
    }
}
