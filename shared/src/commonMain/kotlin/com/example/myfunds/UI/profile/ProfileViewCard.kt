/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.UI.profile

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import com.example.myfunds.ViewModels.ProfileViewModel
import com.example.myfunds.theme.MyFundsColors

/** Read-only "Personal information" card. */
@Composable
fun ProfileViewCard(viewModel: ProfileViewModel) {
    val p = viewModel.profile
    SectionCard("Personal information") {
        InfoRow(Icons.Default.Person, "Name", p.name.ifBlank { "Not added" }, p.name.isNotBlank())
        HorizontalDivider(color = MyFundsColors.Divider)
        InfoRow(Icons.Default.Email, "Email", p.email.ifBlank { "Not added" }, p.email.isNotBlank())
        HorizontalDivider(color = MyFundsColors.Divider)
        InfoRow(Icons.Default.Phone, "Phone", p.phone.ifBlank { "Not added" }, p.phone.isNotBlank())
    }
}