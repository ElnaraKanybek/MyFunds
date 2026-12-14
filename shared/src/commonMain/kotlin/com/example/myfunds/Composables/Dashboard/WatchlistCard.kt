package com.example.myfunds.Composables.Dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myfunds.Calculation.BudgetCalculator
import com.example.myfunds.Calculation.CategoryStatus
import com.example.myfunds.Models.CategoryBudget
import com.example.myfunds.Utils.formatMoney

// One watchlist card, same blue as the "Safe to spend today" card
@Composable
fun WatchlistCard(item: CategoryBudget, onClick: () -> Unit) {
    val isOver = BudgetCalculator.status(item) == CategoryStatus.OVER
    val textColor = MaterialTheme.colorScheme.onTertiary

    // The words say the status too, so it does not depend on color alone
    val statusText = if (isOver) {
        "Over by ${formatMoney(-BudgetCalculator.remaining(item))}"
    } else {
        "Limit reached"
    }

    Row(
        modifier = Modifier
            .width(170.dp)
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .background(MaterialTheme.colorScheme.tertiary, RoundedCornerShape(20.dp))
            .padding(14.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(item.category, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = textColor)
            Text(statusText, fontSize = 12.sp, color = textColor)
        }
        // Small colored marker: red when over, lavender at the limit
        Row(
            modifier = Modifier
                .padding(top = 4.dp)
                .size(width = 22.dp, height = 10.dp)
                .background(
                    if (isOver) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.secondary,
                    RoundedCornerShape(5.dp)
                )
        ) {}
    }
}
