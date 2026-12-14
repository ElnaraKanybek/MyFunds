/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.UI.monthlysetup

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myfunds.theme.MyFundsColors

@Composable
fun SavingsCard(
    savings: String,
    onSavingsChange: (String) -> Unit,
    tooHigh: Boolean,
) {
    SetupCard(Icons.Default.Savings, "Savings goal") {
        FieldLabel("Monthly savings amount")
        MoneyField(savings, onSavingsChange, isError = tooHigh)
        Text(
            "Cannot exceed your monthly income",
            style = MaterialTheme.typography.bodySmall,
            color = if (tooHigh) MyFundsColors.Error else MyFundsColors.TextSecondary,
            modifier = Modifier.padding(start = 4.dp, top = 8.dp),
        )
    }
}