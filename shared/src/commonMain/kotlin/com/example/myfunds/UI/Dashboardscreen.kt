package com.example.myfunds.UI

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myfunds.Composables.Dashboard.InfoCard
import com.example.myfunds.Composables.Dashboard.SafeToSpendCard
import com.example.myfunds.Composables.Dashboard.ShortcutButton
import com.example.myfunds.Composables.Dashboard.Watchlist
import com.example.myfunds.Composables.Dashboard.NoPlanCard
import com.example.myfunds.Composables.Dashboard.WarningBanner
import com.example.myfunds.theme.MyFundsColors
import com.example.myfunds.Utils.formatMoney
import com.example.myfunds.ViewModels.DashboardState
import com.example.myfunds.ViewModels.DashboardViewModel

import com.example.myfunds.sendDashboardSummaryToLauncher

// Colors come from our theme (Theme.kt) through MaterialTheme.colorScheme:
// primary = teal, secondary = lavender, tertiary = periwinkle, error = red

@Composable
fun DashboardScreen(
    onOpenSetup: () -> Unit,     // AppNavigation decides where these go
    onOpenBudget: () -> Unit,
    onOpenBudgetCategory: (String) -> Unit,   // opens Budget on one category (from the Watchlist)
    onOpenAfford: () -> Unit,
    viewModel: DashboardViewModel = viewModel { DashboardViewModel() }
) {
    val state by viewModel.state.collectAsState()

    // Reload the plan every time the Dashboard opens (for example after saving Monthly Setup)
    LaunchedEffect(Unit) {
        viewModel.refresh()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            "Dashboard",
            fontSize = 30.sp,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onSurface
        )

        when (val s = state) {
            is DashboardState.Loading -> {
                Text("Loading your plan...", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            is DashboardState.Error -> {
                WarningBanner(s.message)
                Button(
                    onClick = { viewModel.refresh() },
                    modifier = Modifier.fillMaxWidth().height(52.dp)
                ) {
                    Text("Try again", fontWeight = FontWeight.Bold)
                }
            }
            is DashboardState.NoPlan -> NoPlanCard(onOpenSetup)
            is DashboardState.Ready -> {
                val summary = s.summary

                SafeToSpendCard(summary, s.ringProgress)

                // Warning banners (only one can show at a time)
                if (summary.isOverCommitted) {
                    // Over-committed now means: savings goal is bigger than income
                    WarningBanner(
                        "Your savings goal is higher than your income. " +
                                "Lower your savings goal in Monthly Setup."
                    )
                } else if (summary.isOverBudget) {
                    WarningBanner("You have spent more than your flexible budget this month.")
                }

                // The four labelled cards (all values come from PlanCalculator)
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    InfoCard("Remaining budget", formatMoney(summary.remainingBudget), MyFundsColors.PeriwinkleLight, Modifier.weight(1f))
                    InfoCard("Planned income", formatMoney(summary.plannedIncome), MyFundsColors.Teal, Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    InfoCard("Savings goal", formatMoney(summary.savingsGoal), MyFundsColors.Lavender, Modifier.weight(1f))
                    InfoCard("Flexible spending", formatMoney(summary.flexibleSpending), MyFundsColors.PeriwinkleLight, Modifier.weight(1f))
                }

                // Extra space so the Watchlist and the buttons sit lower on the screen
                Spacer(modifier = Modifier.height(96.dp))

                // Categories at their limit or over it. Tapping one opens that category in Budget.
                if (s.watchlist.isNotEmpty()) {
                    Watchlist(s.watchlist, onOpenBudgetCategory)
                }

                // Shortcut buttons
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ShortcutButton("Monthly Setup", onOpenSetup, Modifier.weight(1f))
                    ShortcutButton("Budget", onOpenBudget, Modifier.weight(1f))
                    ShortcutButton("Can I Afford It?", onOpenAfford, Modifier.weight(1f))
                }

                Button(
                    onClick = {

                        val summaryText = "Safe to spend: ${formatMoney(summary.safeToSpendToday)}"

                        sendDashboardSummaryToLauncher(summaryText)
                    },
                    modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    )
                ) {
                    Text("Return to Launcher", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
