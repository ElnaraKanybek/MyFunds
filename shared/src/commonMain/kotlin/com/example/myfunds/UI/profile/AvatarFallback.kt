/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.UI.profile

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myfunds.theme.MyFundsColors

/** Initials (or a person icon when the name is empty) shown when there is no photo. */
@Composable
fun AvatarFallback(initials: String) {
    if (initials.isEmpty()) {
        Icon(Icons.Default.Person, contentDescription = null, tint = MyFundsColors.TextPrimary, modifier = Modifier.size(44.dp))
    } else {
        Text(initials, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold, color = MyFundsColors.TextPrimary)
    }
}