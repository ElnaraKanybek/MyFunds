/*
 * Owner: Elnara Kanybek
 * Shown on the No-Spend Challenge when the Impulse Pause launcher opened it.
 * AI assisted
 */

package com.example.myfunds.UI.nospend

import androidx.compose.foundation.background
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

/**
 * Tells the user why they landed here (the item they paused on in Impulse
 * Pause) and gives them a button back to the launcher.
 */
@Composable
fun LauncherBanner(item: String, days: Int, challengeRunning: Boolean, onReturn: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(MyFundsColors.LavenderLight)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text("Sent from Impulse Pause", fontWeight = FontWeight.ExtraBold, style = MaterialTheme.typography.titleMedium)
        Text(
            if (challengeRunning) {
                "You paused before buying $item. Your challenge is already running, so mark today and keep it going."
            } else {
                "You paused before buying $item. Start a $days-day challenge to prove you can live without it."
            },
            color = MyFundsColors.TextPrimary,
        )
        Button(
            onClick = onReturn,
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(
                containerColor = MyFundsColors.Teal,
                contentColor = MyFundsColors.TextPrimary,
            ),
            modifier = Modifier.fillMaxWidth().height(48.dp),
        ) {
            Text("Back to Impulse Pause", fontWeight = FontWeight.Bold)
        }
    }
}
