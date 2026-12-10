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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myfunds.theme.MyFundsColors

/** Shown before a challenge starts. Level name, difficulty and text change with the tab. */
@Composable
fun StartChallengeCard(durationDays: Int, busy: Boolean, onStart: () -> Unit) {
    val level = ChallengeLevel.forDays(durationDays)
    val shape = RoundedCornerShape(24.dp)
    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(MyFundsColors.White)
            .border(BorderStroke(1.dp, MyFundsColors.Border), shape)
            .padding(horizontal = 22.dp, vertical = 20.dp),
    ) {
        Text(
            "${level.title} · ${level.difficulty}",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = MyFundsColors.TextPrimary,
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .background(level.backdrop)
                .border(BorderStroke(1.dp, level.accent), RoundedCornerShape(50))
                .padding(horizontal = 12.dp, vertical = 4.dp),
        )
        Text("Ready for $durationDays days?", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.ExtraBold)
        Text(level.description, color = MyFundsColors.TextSecondary)
        Button(
            onClick = onStart,
            enabled = !busy,
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(containerColor = MyFundsColors.Teal, contentColor = MyFundsColors.TextPrimary),
            modifier = Modifier.fillMaxWidth().height(54.dp),
        ) {
            Text(if (busy) "Starting..." else "Start Challenge", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }
    }
}
