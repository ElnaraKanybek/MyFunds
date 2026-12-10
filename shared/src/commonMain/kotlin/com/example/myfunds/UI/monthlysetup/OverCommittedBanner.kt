/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.UI.monthlysetup

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myfunds.theme.MyFundsColors

/** Warning shown when the savings goal is higher than the income. */
@Composable
fun OverCommittedBanner() {
    Card(
        colors = CardDefaults.cardColors(containerColor = MyFundsColors.WarningBackground),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Text(
            "Your savings goal is higher than your income.",
            modifier = Modifier.padding(14.dp),
            color = MyFundsColors.TextPrimary,
        )
    }
}