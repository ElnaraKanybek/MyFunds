/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.UI.monthlysetup

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myfunds.theme.MyFundsColors

/** "Payday" label with a button showing the chosen date; opens the date picker. */
@Composable
fun PaydayRow(payday: String, onClick: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text("Payday", fontWeight = FontWeight.Bold, color = MyFundsColors.TextPrimary)
            Text(
                "Next monthly deposit",
                style = MaterialTheme.typography.bodySmall,
                color = MyFundsColors.TextSecondary,
            )
        }
        OutlinedButton(
            onClick = onClick,
            shape = RoundedCornerShape(16.dp),
            border = BorderStroke(1.dp, MyFundsColors.Border),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = MyFundsColors.SurfaceVariant,
                contentColor = MyFundsColors.TextPrimary,
            ),
        ) {
            Icon(Icons.Default.CalendarToday, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
            Text(paydayLabel(payday), fontWeight = FontWeight.Bold)
        }
    }
}