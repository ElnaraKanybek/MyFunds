package com.example.myfunds.Composables.Budget

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myfunds.Calculation.BudgetCalculator
import com.example.myfunds.Calculation.CategoryStatus
import com.example.myfunds.Models.CategoryBudget

// The row of category icons above the carousel.
// It scrolls sideways if the screen is too narrow for all six icons.
@Composable
fun CategoryIconRow(
    budgets: List<CategoryBudget>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        // One icon per category, in the same order as the pages of the carousel
        budgets.forEachIndexed { index, budget ->
            CategoryIconItem(
                category = budget.category,
                isSelected = index == selectedIndex,
                isOver = BudgetCalculator.status(budget) == CategoryStatus.OVER,
                onClick = { onSelect(index) }
            )
        }
    }
}
