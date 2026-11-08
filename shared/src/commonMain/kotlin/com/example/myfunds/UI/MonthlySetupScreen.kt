package com.example.myfunds.UI

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myfunds.Calculation.PlanCalculator
import com.example.myfunds.Calculation.PlanFormParser
import com.example.myfunds.Utils.formatMoney
import com.example.myfunds.Models.FixedExpense
import com.example.myfunds.Models.MonthlyPlan
import com.example.myfunds.Repositories.PlanRepositoryProvider
import com.example.myfunds.theme.MyFundsColors
import kotlin.time.Clock
import kotlinx.datetime.TimeZone
import kotlinx.datetime.todayIn

@Composable
fun MonthlySetupScreen(
    onBack: () -> Unit,
    viewModel: MonthlySetupViewModel = viewModel {
        MonthlySetupViewModel(PlanRepositoryProvider.repository)
    },
) {
    LaunchedEffect(Unit) { viewModel.load() }

    val today = remember { Clock.System.todayIn(TimeZone.currentSystemDefault()) }

    // Live preview: lenient parsing (blank/invalid = 0), amounts come from PlanCalculator only.
    val previewPlan = MonthlyPlan(
        income = PlanFormParser.parseAmount(viewModel.income) ?: 0.0,
        payday = today,
        savingsGoal = PlanFormParser.parseAmount(viewModel.savings) ?: 0.0,
        fixedExpenses = viewModel.rows.map {
            FixedExpense(it.name, PlanFormParser.parseAmount(it.amount) ?: 0.0)
        },
    )
    val summary = PlanCalculator.summarize(previewPlan, recordedSpending = 0.0, today = today)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MyFundsColors.Background)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
    ) {
        Button(
            onClick = onBack,
            modifier = Modifier.padding(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MyFundsColors.Teal,
                contentColor = MyFundsColors.TextPrimary
            )
        ) {
            Text("Back")
        }

        Text(
            "Monthly Setup",
            style = MaterialTheme.typography.headlineMedium,
            color = MyFundsColors.TextPrimary,
        )
        Text(
            "Enter your plan once. Every screen calculates from it.",
            style = MaterialTheme.typography.bodyMedium,
            color = MyFundsColors.TextSecondary,
        )
        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = viewModel.income,
            onValueChange = viewModel::onIncomeChange,
            label = { Text("Expected monthly income") },
            prefix = { Text("\$") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = viewModel.payday,
            onValueChange = viewModel::onPaydayChange,
            label = { Text("Next payday (YYYY-MM-DD)") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = viewModel.savings,
            onValueChange = viewModel::onSavingsChange,
            label = { Text("Monthly savings goal") },
            prefix = { Text("\$") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            modifier = Modifier.fillMaxWidth(),
        )

        Spacer(Modifier.height(20.dp))
        Text(
            "Fixed expenses",
            style = MaterialTheme.typography.titleMedium,
            color = MyFundsColors.TextPrimary,
        )
        Text(
            "Rent, phone bill, subscriptions...",
            style = MaterialTheme.typography.bodySmall,
            color = MyFundsColors.TextSecondary,
        )
        Spacer(Modifier.height(8.dp))

        viewModel.rows.forEach { row ->
            key(row.id) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    OutlinedTextField(
                        value = row.name,
                        onValueChange = { viewModel.onExpenseNameChange(row.id, it) },
                        label = { Text("Name") },
                        singleLine = true,
                        modifier = Modifier.weight(1f),
                    )
                    Spacer(Modifier.width(8.dp))
                    OutlinedTextField(
                        value = row.amount,
                        onValueChange = { viewModel.onExpenseAmountChange(row.id, it) },
                        label = { Text("Amount") },
                        prefix = { Text("\$") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier.weight(0.7f),
                    )
                    IconButton(onClick = { viewModel.removeExpense(row.id) }) {
                        Icon(Icons.Default.Delete, contentDescription = "Delete expense")
                    }
                }
            }
        }

        OutlinedButton(onClick = viewModel::addExpense) {
            Icon(Icons.Default.Add, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Add expense")
        }

        Spacer(Modifier.height(20.dp))

        // ---- Summary card ----
        Card(
            colors = CardDefaults.cardColors(containerColor = MyFundsColors.TealLight),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(Modifier.padding(16.dp)) {
                Text(
                    "Summary (estimate)",
                    style = MaterialTheme.typography.titleMedium,
                    color = MyFundsColors.TextPrimary,
                )
                Spacer(Modifier.height(8.dp))
                SummaryLine("Fixed expenses", formatMoney(summary.fixedExpensesTotal))
                SummaryLine("Savings goal", formatMoney(previewPlan.savingsGoal))
                SummaryLine("Flexible spending", formatMoney(summary.flexibleSpending), bold = true)
            }
        }

        if (summary.isOverCommitted) {
            Spacer(Modifier.height(12.dp))
            Card(
                colors = CardDefaults.cardColors(containerColor = MyFundsColors.WarningBackground),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(
                    "Your fixed expenses and savings are higher than your income.",
                    modifier = Modifier.padding(16.dp),
                    color = MyFundsColors.TextPrimary,
                )
            }
        }

        if (viewModel.errors.isNotEmpty()) {
            Spacer(Modifier.height(12.dp))
            Card(
                colors = CardDefaults.cardColors(containerColor = MyFundsColors.ErrorBackground),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(Modifier.padding(16.dp)) {
                    viewModel.errors.forEach {
                        Text(it, color = MyFundsColors.TextPrimary)
                    }
                }
            }
        }

        if (viewModel.saved) {
            Spacer(Modifier.height(12.dp))
            Text("Plan saved!", color = MyFundsColors.Success, fontWeight = FontWeight.Bold)
        }

        Spacer(Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(onClick = viewModel::discard, modifier = Modifier.weight(1f)) {
                Text("Discard")
            }
            Button(
                onClick = viewModel::save,
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MyFundsColors.Teal,
                    contentColor = MyFundsColors.TextPrimary,
                ),
            ) { Text("Save plan") }
        }
        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun SummaryLine(label: String, value: String, bold: Boolean = false) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        val weight = if (bold) FontWeight.Bold else FontWeight.Normal
        Text(label, color = MyFundsColors.TextPrimary, fontWeight = weight)
        Text(value, color = MyFundsColors.TextPrimary, fontWeight = weight)
    }
}