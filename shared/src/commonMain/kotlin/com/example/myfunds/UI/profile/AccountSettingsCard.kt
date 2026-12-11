/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.UI.profile

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DeleteForever
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import com.example.myfunds.Utils.CurrencySettings
import com.example.myfunds.ViewModels.AccountSettingsViewModel
import com.example.myfunds.theme.MyFundsColors

/** "Account settings" card: currency, change password and delete account. */
@Composable
fun AccountSettingsCard(viewModel: AccountSettingsViewModel) {
    SectionCard("Account settings") {
        SettingsRow(Icons.Default.Payments, "Currency", viewModel::openCurrencyDialog, value = CurrencySettings.current.code)
        HorizontalDivider(color = MyFundsColors.Divider)
        SettingsRow(Icons.Default.Lock, "Change password", viewModel::openPasswordDialog)
        HorizontalDivider(color = MyFundsColors.Divider)
        SettingsRow(Icons.Default.DeleteForever, "Delete account", viewModel::openDeleteDialog, danger = true)
    }
}