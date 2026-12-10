/*
 * Owner: Elnara Kanybek
 * AI Level Up feature: No-Spend Challenge
 * AI usage: 100% (code generated with AI)
 */

package com.example.myfunds.UI.nospend

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myfunds.theme.MyFundsColors

/** Shown before a challenge starts. */
@Composable
fun StartChallengeCard(durationDays: Int, busy: Boolean, onStart: () -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MyFundsColors.White),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Ready for $durationDays days?", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)
            Text(
                "Skip unnecessary purchases for $durationDays days. Mark each day as completed or as a slip, " +
                    "build a streak and earn badges.",
                color = MyFundsColors.TextSecondary,
            )
            Button(
                onClick = onStart,
                enabled = !busy,
                shape = MaterialTheme.shapes.large,
                colors = ButtonDefaults.buttonColors(containerColor = MyFundsColors.Teal, contentColor = MyFundsColors.TextPrimary),
                modifier = Modifier.fillMaxWidth().height(50.dp),
            ) {
                Text(if (busy) "Starting..." else "Start Challenge", fontWeight = FontWeight.Bold)
            }
        }
    }
}
