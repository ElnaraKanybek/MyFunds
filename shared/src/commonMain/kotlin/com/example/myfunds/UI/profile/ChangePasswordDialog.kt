/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.UI.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myfunds.Utils.AuthValidator
import com.example.myfunds.ViewModels.AccountSettingsViewModel
import com.example.myfunds.theme.MyFundsColors

/** Current password + new password twice. The current one is checked before anything changes. */
@Composable
fun ChangePasswordDialog(viewModel: AccountSettingsViewModel) {
    AlertDialog(
        onDismissRequest = viewModel::closePasswordDialog,
        title = { Text("Change password", fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                DialogPasswordField(viewModel.currentPassword, viewModel::onCurrentPasswordChange, "Current password")
                DialogPasswordField(viewModel.newPassword, viewModel::onNewPasswordChange, "New password")
                DialogPasswordField(viewModel.confirmPassword, viewModel::onConfirmPasswordChange, "Confirm new password")
                Text(
                    "At least ${AuthValidator.MIN_PASSWORD_LENGTH} characters.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MyFundsColors.TextSecondary,
                )
                viewModel.passwordErrors.forEach {
                    Text(it, color = MyFundsColors.Error, style = MaterialTheme.typography.bodySmall)
                }
            }
        },
        confirmButton = {
            TextButton(onClick = viewModel::changePassword, enabled = !viewModel.passwordSaving) {
                Text(if (viewModel.passwordSaving) "Saving..." else "Change", fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = viewModel::closePasswordDialog, enabled = !viewModel.passwordSaving) { Text("Cancel") }
        },
    )
}