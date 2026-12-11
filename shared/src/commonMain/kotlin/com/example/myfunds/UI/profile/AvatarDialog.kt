/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.UI.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.myfunds.ViewModels.ProfileViewModel
import com.example.myfunds.theme.MyFundsColors

/** Dialog to paste / change / remove the profile photo link. */
@Composable
fun AvatarDialog(viewModel: ProfileViewModel) {
    AlertDialog(
        onDismissRequest = viewModel::closeAvatarDialog,
        title = { Text("Profile photo", fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    "Paste the link of an image. It must start with https://",
                    style = MaterialTheme.typography.bodySmall,
                    color = MyFundsColors.TextSecondary,
                )
                OutlinedTextField(
                    value = viewModel.avatarUrlField,
                    onValueChange = viewModel::onAvatarUrlChange,
                    label = { Text("Image link") },
                    singleLine = true,
                    isError = viewModel.avatarError != null,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Uri),
                    modifier = Modifier.fillMaxWidth(),
                )
                viewModel.avatarError?.let {
                    Text(it, color = MyFundsColors.Error, style = MaterialTheme.typography.bodySmall)
                }
            }
        },
        confirmButton = {
            TextButton(onClick = viewModel::saveAvatarUrl, enabled = !viewModel.avatarBusy) {
                Text(if (viewModel.avatarBusy) "Saving..." else "Save", fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            Row {
                if (viewModel.profile.avatarUrl != null) {
                    TextButton(onClick = viewModel::removePhoto, enabled = !viewModel.avatarBusy) {
                        Text("Remove", color = MyFundsColors.Error)
                    }
                }
                TextButton(onClick = viewModel::closeAvatarDialog) { Text("Cancel") }
            }
        },
    )
}