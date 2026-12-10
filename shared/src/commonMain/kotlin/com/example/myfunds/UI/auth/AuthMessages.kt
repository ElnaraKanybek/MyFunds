/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.UI.auth

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myfunds.ViewModels.AuthViewModel
import com.example.myfunds.theme.MyFundsColors

/** Validation errors (red) and info notice (blue) coming from the AuthViewModel. */
@Composable
fun AuthMessages(viewModel: AuthViewModel) {
    if (viewModel.errors.isNotEmpty()) {
        Card(
            colors = CardDefaults.cardColors(containerColor = MyFundsColors.ErrorBackground),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(Modifier.padding(14.dp)) {
                viewModel.errors.forEach { Text(it, color = MyFundsColors.TextPrimary) }
            }
        }
    }
    viewModel.notice?.let {
        Card(
            colors = CardDefaults.cardColors(containerColor = MyFundsColors.InfoBackground),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(it, modifier = Modifier.padding(14.dp), color = MyFundsColors.TextPrimary)
        }
    }
}