package com.example.myfunds.UI

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myfunds.Calculation.BudgetCalculator
import com.example.myfunds.Utils.formatMoney
import com.example.myfunds.Calculation.CategoryStatus
import com.example.myfunds.Models.CategoryBudget
import com.example.myfunds.ViewModels.BudgetState
import com.example.myfunds.ViewModels.BudgetViewModel

@Composable
fun BudgetScreen(
    onOpenSetup: () -> Unit,
    viewModel: BudgetViewModel = viewModel { BudgetViewModel() }
) {
    val state by viewModel.state.collectAsState()

    // What the user is typing: one budget box and one "spending" box per category
    val amountTexts = remember { mutableStateMapOf<String, String>() }
    val spendTexts = remember { mutableStateMapOf<String, String>() }

    // Reload every time the screen opens
    LaunchedEffect(Unit) {
        viewModel.refresh()
    }

    // Fill the budget boxes whenever the saved budgets change
    val ready = state as? BudgetState.Ready
    LaunchedEffect(ready?.budgets) {
        ready?.budgets?.forEach { b ->
            amountTexts[b.category] = if (b.budgeted == 0.0) "" else b.budgeted.toString()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            "Budget",
            fontSize = 30.sp,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onSurface
        )

        when (val s = state) {
            is BudgetState.Loading -> Text("Loading your budget...", color = MaterialTheme.colorScheme.onSurfaceVariant)

            is BudgetState.Error -> {
                WarningBanner(s.message)
                Button(onClick = { viewModel.refresh() }, modifier = Modifier.fillMaxWidth().height(52.dp)) {
                    Text("Try again", fontWeight = FontWeight.Bold)
                }
            }

            // No plan yet: ask the user to complete Monthly Setup
            is BudgetState.NoPlan -> NoPlanCard(
                onOpenSetup,
                "Complete Monthly Setup first. Your category budgets come out of your flexible spending."
            )

            is BudgetState.Ready -> {
                CategoryTotalsCard(s.flexibleSpending, BudgetCalculator.totalBudgeted(s.budgets))

                // Validation messages
                for (message in s.errors) {
                    WarningBanner(message)
                }

                // One card per category
                for (budget in s.budgets) {
                    CategoryCard(
                        budget = budget,
                        amountText = amountTexts[budget.category] ?: "",
                        onAmountChange = { amountTexts[budget.category] = it },
                        spendText = spendTexts[budget.category] ?: "",
                        onSpendChange = { spendTexts[budget.category] = it },
                        onAddSpending = {
                            viewModel.addSpending(budget.category, spendTexts[budget.category] ?: "", amountTexts.toMap())
                            spendTexts[budget.category] = ""
                        }
                    )
                }

                Button(
                    onClick = { viewModel.saveBudgets(amountTexts.toMap()) },
                    modifier = Modifier.fillMaxWidth().height(52.dp)
                ) {
                    Text("Save budgets", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

// Top card: flexible spending and how much of it is assigned to categories (cool)
@Composable
fun CategoryTotalsCard(flexibleSpending: Double, totalBudgeted: Double) {
    val textColor = MaterialTheme.colorScheme.onTertiary
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.tertiary, RoundedCornerShape(20.dp))
            .padding(18.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Flexible spending", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = textColor)
            Text(
                "Estimate",
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSecondary,
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.secondary, RoundedCornerShape(10.dp))
                    .padding(horizontal = 8.dp, vertical = 2.dp)
            )
        }
        Text(formatMoney(flexibleSpending), fontSize = 28.sp, fontWeight = FontWeight.ExtraBold, color = textColor)
        Text("${formatMoney(totalBudgeted)} of ${formatMoney(flexibleSpending)} assigned to categories", fontSize = 12.sp, color = textColor)
    }
}

@Composable
fun CategoryCard(
    budget: CategoryBudget,
    amountText: String,
    onAmountChange: (String) -> Unit,
    spendText: String,
    onSpendChange: (String) -> Unit,
    onAddSpending: () -> Unit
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
    }
}