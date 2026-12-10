/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.UI.monthlysetup

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myfunds.theme.MyFundsColors

@Composable
fun IncomeCard(
    income: String,
    onIncomeChange: (String) -> Unit,
    payday: String,
    onPaydayClick: () -> Unit,
) {
    SetupCard(Icons.Default.AccountBalanceWallet, "Income") {
        FieldLabel("Monthly income")
        MoneyField(income, onIncomeChange)
        HorizontalDivider(color = MyFundsColors.Divider, modifier = Modifier.padding(vertical = 14.dp))
        PaydayRow(payday, onPaydayClick)
    }
}