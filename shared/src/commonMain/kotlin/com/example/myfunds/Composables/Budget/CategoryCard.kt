package com.example.myfunds.Composables.Budget

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myfunds.Calculation.BudgetCalculator
import com.example.myfunds.Calculation.CategoryStatus
import com.example.myfunds.Models.CategoryBudget
import com.example.myfunds.Utils.formatMoney

@Composable
fun CategoryCard(
    budget: CategoryBudget,
    amountText: String,
    onAmountChange: (String) -> Unit,
    spendText: String,
    onSpendChange: (String) -> Unit,
    onAddSpending: () -> Unit,
    onToggleLock: () -> Unit,
    onSetSpent: () -> Unit,
    onResetSpending: () -> Unit
) {
    val status = BudgetCalculator.status(budget)
    val remaining = BudgetCalculator.remaining(budget)
    // The bar is red when the category is over its limit
    val barColor = if (status == CategoryStatus.OVER) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(20.dp))
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(budget.category, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onSurface)

            // Flag: limit reached, over budget, or how much is left
            if (status == CategoryStatus.OVER) {
                Text(
                    "Over by ${formatMoney(-remaining)}",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onErrorContainer,
                    modifier = Modifier
                        .background(MaterialTheme.colorScheme.errorContainer, RoundedCornerShape(10.dp))
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                )
            } else if (status == CategoryStatus.AT_LIMIT) {
                Text(
                    "Limit reached",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSecondary,
                    modifier = Modifier
                        .background(MaterialTheme.colorScheme.secondary, RoundedCornerShape(10.dp))
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                )
            } else {
                Text("${formatMoney(remaining)} left", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }

        Text(
            "${formatMoney(budget.spent)} spent of ${formatMoney(budget.budgeted)}",
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        LinearProgressIndicator(
            progress = { BudgetCalculator.progress(budget) },
            modifier = Modifier.fillMaxWidth().height(8.dp),
            color = barColor,
            trackColor = MaterialTheme.colorScheme.surfaceVariant
        )

        // Lock: a locked category is never changed by the rebalancer AI MARIYA
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                if (budget.locked) "Locked (rebalancer will not change it)" else "Unlocked",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Switch(checked = budget.locked, onCheckedChange = { onToggleLock() })
        }

        OutlinedTextField(
            value = amountText,
            onValueChange = onAmountChange,
            label = { Text("Budget amount") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = spendText,
                onValueChange = onSpendChange,
                label = { Text("Amount spent") },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
            OutlinedButton(onClick = onAddSpending) {
                Text("Add spending")
            }
        }

        // Fix mistakes: replace the spent total, or set it back to 0
        SpendingFixButtons(
            category = budget.category,
            onSetTotal = onSetSpent,
            onReset = onResetSpending
        )
    }
}
