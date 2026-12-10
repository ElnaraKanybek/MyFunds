/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.UI.profile

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myfunds.Utils.AppCurrency
import com.example.myfunds.Utils.CurrencySettings
import com.example.myfunds.ViewModels.AccountSettingsViewModel
import com.example.myfunds.theme.MyFundsColors

/** Pick the currency symbol shown next to amounts. Amounts are not converted. */
@Composable
fun CurrencyDialog(viewModel: AccountSettingsViewModel) {
    AlertDialog(
        onDismissRequest = viewModel::closeCurrencyDialog,
        title = { Text("Currency", fontWeight = FontWeight.Bold) },
        text = {
            Column {
                Text(
                    "Changes the symbol shown next to your amounts. Your amounts are not converted.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MyFundsColors.TextSecondary,
                )
                AppCurrency.entries.forEach { currency ->
                    val selected = currency == CurrencySettings.current
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .selectable(
                                selected = selected,
                                enabled = !viewModel.currencySaving,
                                role = Role.RadioButton,
                                onClick = { viewModel.selectCurrency(currency) },
                            ),
                    ) {
                        RadioButton(
                            selected = selected,
                            onClick = null,
                            colors = RadioButtonDefaults.colors(selectedColor = MyFundsColors.TealDark),
                        )
                        Spacer(Modifier.width(8.dp))
                        Text("${currency.symbol}  ${currency.label} (${currency.code})")
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = viewModel::closeCurrencyDialog) { Text("Close") }
        },
    )
}