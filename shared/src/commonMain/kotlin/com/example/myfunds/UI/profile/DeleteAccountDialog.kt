/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.UI.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myfunds.Utils.AccountValidator
import com.example.myfunds.ViewModels.AccountSettingsViewModel
import com.example.myfunds.theme.MyFundsColors

/** Confirmation before deleting the account. The user must type DELETE. */
@Composable
fun DeleteAccountDialog(viewModel: AccountSettingsViewModel, onDeleted: () -> Unit) {
    AlertDialog(
        onDismissRequest = viewModel::closeDeleteDialog,
        title = { Text("Delete account?", fontWeight = FontWeight.Bold, color = MyFundsColors.Error) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    "This permanently deletes your account, monthly plan, wishlist and badges. " +
                            "It cannot be undone.",
                    color = MyFundsColors.TextPrimary,
                )
                Text(
                    "Type ${AccountValidator.DELETE_CONFIRMATION} to confirm.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MyFundsColors.TextSecondary,
                )
                OutlinedTextField(
                    value = viewModel.deleteConfirmText,
                    onValueChange = viewModel::onDeleteConfirmChange,
                    singleLine = true,
                    enabled = !viewModel.deleting,
                    modifier = Modifier.fillMaxWidth(),
                )
                viewModel.deleteError?.let {
                    Text(it, color = MyFundsColors.Error, style = MaterialTheme.typography.bodySmall)
                }
            }
        },
        confirmButton = {
            TextButton(onClick = { viewModel.deleteAccount(onDeleted) }, enabled = viewModel.canDelete) {
                Text(
                    if (viewModel.deleting) "Deleting..." else "Delete forever",
                    fontWeight = FontWeight.Bold,
                    color = if (viewModel.canDelete) MyFundsColors.Error else MyFundsColors.TextDisabled,
                )
            }
        },
        dismissButton = {
            TextButton(onClick = viewModel::closeDeleteDialog, enabled = !viewModel.deleting) { Text("Cancel") }
        },
    )
}