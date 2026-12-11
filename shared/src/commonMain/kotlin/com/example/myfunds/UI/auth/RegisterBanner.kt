/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.UI.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myfunds.UI.components.Blob
import com.example.myfunds.theme.MyFundsColors

/** Rounded banner card at the top of the registration screen. */
@Composable
fun RegisterBanner() {
    Box(
        modifier = Modifier
            .padding(horizontal = 20.dp)
            .fillMaxWidth()
            .height(160.dp)
            .clip(RoundedCornerShape(28.dp))
            .background(MyFundsColors.LavenderLight),
    ) {
        Blob(MyFundsColors.Periwinkle, 170.dp, Alignment.BottomStart, (-40).dp, 50.dp)
        Blob(MyFundsColors.Lavender, 150.dp, Alignment.TopEnd, 30.dp, (-50).dp)
        Blob(MyFundsColors.Periwinkle.copy(alpha = 0.7f), 90.dp, Alignment.BottomCenter, 40.dp, 40.dp)
        Row(Modifier.align(Alignment.Center), verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier.size(56.dp).clip(RoundedCornerShape(16.dp)).background(MyFundsColors.White),
                contentAlignment = Alignment.Center,
            ) { Icon(Icons.Default.AccountBalanceWallet, contentDescription = null, tint = MyFundsColors.Teal) }
            Spacer(Modifier.width(14.dp))
            Text("MyFunds", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = MyFundsColors.TextPrimary)
        }
    }
}