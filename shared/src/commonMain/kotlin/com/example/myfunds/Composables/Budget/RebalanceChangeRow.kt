package com.example.myfunds.Composables.Budget

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.myfunds.Calculation.RebalanceChange
import com.example.myfunds.Utils.formatMoney

// One line of the suggestion, for example: Food    $200.00 -> $170.00 AI MARIYA
@Composable
fun RebalanceChangeRow(change: RebalanceChange) {
    val textColor = MaterialTheme.colorScheme.onTertiary
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(change.category, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = textColor)
        Text(
            "${formatMoney(change.oldBudget)} -> ${formatMoney(change.newBudget)}",
            fontSize = 14.sp,
            color = textColor
        )
    }
}
