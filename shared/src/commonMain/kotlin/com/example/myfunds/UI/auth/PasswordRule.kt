/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.UI.auth

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myfunds.Utils.AuthValidator
import com.example.myfunds.theme.MyFundsColors

/** "At least N characters" hint that turns green once the password is long enough. */
@Composable
fun PasswordRule(met: Boolean) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            Icons.Default.CheckCircle,
            contentDescription = null,
            tint = if (met) MyFundsColors.Success else MyFundsColors.TextDisabled,
            modifier = Modifier.size(24.dp),
        )
        Spacer(Modifier.width(10.dp))
        Text(
            "At least ${AuthValidator.MIN_PASSWORD_LENGTH} characters",
            fontWeight = FontWeight.SemiBold,
            color = if (met) MyFundsColors.Success else MyFundsColors.TextSecondary,
        )
    }
}