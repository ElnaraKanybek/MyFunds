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
import androidx.compose.material.icons.filled.AttachMoney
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

/** Top banner of the sign-in screen: logo + wallet illustration. */
@Composable
fun LoginBanner() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(250.dp)
            .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
            .background(MyFundsColors.LavenderLight),
    ) {
        Blob(MyFundsColors.PeriwinkleLight, 190.dp, Alignment.TopEnd, 40.dp, (-60).dp)
        Blob(MyFundsColors.Lavender, 170.dp, Alignment.BottomStart, (-50).dp, 60.dp)
        Blob(MyFundsColors.LavenderLight, 150.dp, Alignment.BottomEnd, 40.dp, 50.dp)
        Row(
            modifier = Modifier.align(Alignment.TopStart).padding(start = 24.dp, top = 24.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier.size(52.dp).clip(RoundedCornerShape(16.dp)).background(MyFundsColors.Teal),
                contentAlignment = Alignment.Center,
            ) { Icon(Icons.Default.AttachMoney, contentDescription = null, tint = MyFundsColors.TextPrimary) }
            Spacer(Modifier.width(14.dp))
            Text("MyFunds", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = MyFundsColors.TextPrimary)
        }
        Icon(
            Icons.Default.AccountBalanceWallet,
            contentDescription = null,
            tint = MyFundsColors.Periwinkle,
            modifier = Modifier.align(Alignment.Center).padding(top = 40.dp).size(110.dp),
        )
    }
}