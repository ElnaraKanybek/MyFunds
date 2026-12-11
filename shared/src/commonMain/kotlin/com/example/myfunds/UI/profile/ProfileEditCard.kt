/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.UI.profile

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.myfunds.ViewModels.ProfileViewModel
import com.example.myfunds.theme.MyFundsColors

/** Edit mode: name / read-only email / phone fields plus Save and Cancel. */
@Composable
fun ProfileEditCard(viewModel: ProfileViewModel) {
    SectionCard("Personal information") {
        ProfileField(viewModel.nameField, viewModel::onNameChange, "Name", Icons.Default.Person)
        Spacer(Modifier.height(12.dp))
        ProfileField(viewModel.profile.email, {}, "Email", Icons.Default.Email, KeyboardType.Email, enabled = false)
        Spacer(Modifier.height(12.dp))
        ProfileField(viewModel.phoneField, viewModel::onPhoneChange, "Phone (optional)", Icons.Default.Phone, KeyboardType.Phone)
    }
    Button(
        onClick = viewModel::save,
        enabled = !viewModel.saving,
        shape = RoundedCornerShape(20.dp),
        colors = ButtonDefaults.buttonColors(containerColor = MyFundsColors.Teal, contentColor = MyFundsColors.TextPrimary),
        modifier = Modifier.fillMaxWidth().height(56.dp),
    ) { Text(if (viewModel.saving) "Saving..." else "Save changes", fontWeight = FontWeight.Bold) }
    TextButton(onClick = viewModel::cancelEdit, modifier = Modifier.fillMaxWidth()) {
        Text("Cancel", fontWeight = FontWeight.Bold, color = MyFundsColors.TextSecondary)
    }
}