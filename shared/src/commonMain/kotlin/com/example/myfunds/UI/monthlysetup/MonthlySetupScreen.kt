/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.UI.monthlysetup

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myfunds.Calculation.PlanCalculator
import com.example.myfunds.Calculation.PlanFormParser
import com.example.myfunds.Models.MonthlyPlan
import com.example.myfunds.Repositories.PlanRepositoryProvider
import com.example.myfunds.ViewModels.MonthlySetupViewModel
import com.example.myfunds.theme.MyFundsColors
import kotlin.time.Clock
import kotlinx.datetime.TimeZone
import kotlinx.datetime.todayIn

/** Screen only wires state together; every visual piece lives in its own file in this folder. */
@Composable
fun MonthlySetupScreen(
    onBack: () -> Unit,
    viewModel: MonthlySetupViewModel = viewModel {
        MonthlySetupViewModel(PlanRepositoryProvider.repository)
    },
) {
    LaunchedEffect(Unit) { viewModel.load() }

    val today = remember { Clock.System.todayIn(TimeZone.currentSystemDefault()) }
    var showDatePicker by remember { mutableStateOf(false) }

    // Live preview: lenient parsing (blank/invalid = 0); amounts come from PlanCalculator only.
    val previewPlan = MonthlyPlan(
        income = PlanFormParser.parseAmount(viewModel.income) ?: 0.0,
        payday = today,
        savingsGoal = PlanFormParser.parseAmount(viewModel.savings) ?: 0.0,
    )
    val summary = PlanCalculator.summarize(previewPlan, recordedSpending = 0.0, today = today)

    Column(Modifier.fillMaxSize().background(MyFundsColors.White)) {
        MonthlySetupTopBar(onBack)

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            SummaryCard(flexible = summary.flexibleSpending, savings = previewPlan.savingsGoal)
            Text(
                "An estimate based on your plan, not your bank balance.",
                style = MaterialTheme.typography.bodySmall,
                color = MyFundsColors.TextSecondary,
                modifier = Modifier.padding(start = 4.dp),
            )
            if (summary.isOverCommitted) OverCommittedBanner()

            IncomeCard(
                income = viewModel.income,
                onIncomeChange = viewModel::onIncomeChange,
                payday = viewModel.payday,
                onPaydayClick = { showDatePicker = true },
            )
            SavingsCard(
                savings = viewModel.savings,
                onSavingsChange = viewModel::onSavingsChange,
                tooHigh = summary.isOverCommitted,
            )
        }

        SetupBottomBar(
            errors = viewModel.errors,
            saved = viewModel.saved,
            onSave = viewModel::save,
            onDiscard = viewModel::discard,
        )
    }

    if (showDatePicker) {
        PaydayDatePickerDialog(
            payday = viewModel.payday,
            onConfirm = viewModel::onPaydayChange,
            onDismiss = { showDatePicker = false },
        )
    }
}