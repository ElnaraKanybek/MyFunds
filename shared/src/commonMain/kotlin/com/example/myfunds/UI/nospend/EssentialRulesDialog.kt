/*
 * Owner: Elnara Kanybek
 * AI Level Up feature: No-Spend Challenge
 * AI usage: 100% (code generated with AI)
 */

package com.example.myfunds.UI.nospend

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myfunds.theme.MyFundsColors

/** Explains which purchases are allowed during the challenge. */
@Composable
fun EssentialRulesDialog(onClose: () -> Unit) {
    AlertDialog(
        onDismissRequest = onClose,
        title = { Text("What counts as essential?", fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Allowed (still a completed day):", fontWeight = FontWeight.Bold)
                Text("• Rent, bills and phone plan\n• Groceries for meals at home\n• Transit pass or gas to get to school or work\n• Medicine and school supplies you need")
                Text("Not allowed (mark it as a slip):", fontWeight = FontWeight.Bold)
                Text("• Takeout, coffee runs and snacks\n• Clothes, games and other extras\n• Impulse buys and online shopping")
                Text(
                    "Be honest with yourself: a slip resets your streak but keeps your total.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MyFundsColors.TextSecondary,
                )
            }
        },
        confirmButton = { TextButton(onClick = onClose) { Text("Got it") } },
    )
}
