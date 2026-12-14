package com.example.myfunds.UI

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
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
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import com.example.myfunds.Composables.Dashboard.NoPlanCard
import com.example.myfunds.Composables.Dashboard.WarningBanner
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myfunds.Calculation.BudgetCalculator
import com.example.myfunds.Composables.Budget.CategoryCard
import com.example.myfunds.Composables.Budget.ConfirmDialog
import com.example.myfunds.Composables.Budget.RebalancePreviewCard
import com.example.myfunds.Composables.Budget.CategoryIconRow
import com.example.myfunds.Composables.Budget.CategoryTotalsCard
import com.example.myfunds.ViewModels.BudgetState
import com.example.myfunds.ViewModels.BudgetViewModel
import kotlinx.coroutines.launch

@Composable
fun BudgetScreen(
    onOpenSetup: () -> Unit,
    startCategory: String? = null,   // category to show first (from the Dashboard Watchlist)
    viewModel: BudgetViewModel = viewModel { BudgetViewModel() }
) {
    val state by viewModel.state.collectAsState()

    // What the user is typing: one budget box and one "spending" box per category.
    // These maps live here (not inside the pager pages), so typed text is kept when swiping.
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

    // The carousel: one page per category. It remembers which page is showing.
    val pagerState = rememberPagerState(pageCount = { ready?.budgets?.size ?: 0 })
    // If we came from the Watchlist, jump to that category once the budgets are loaded
    LaunchedEffect(ready?.budgets?.size, startCategory) {
        val index = ready?.budgets?.indexOfFirst { it.category == startCategory } ?: -1
        if (index >= 0) pagerState.scrollToPage(index)
    }

    // "Start new month" asks for confirmation first
    var showNewMonthConfirm by remember { mutableStateOf(false) }
    if (showNewMonthConfirm) {
        ConfirmDialog(
            title = "Start a new month?",
            message = "The spent amount of every category goes back to 0. Your budget amounts stay the same.",
            confirmLabel = "Start new month",
            onConfirm = {
                showNewMonthConfirm = false
                viewModel.startNewMonth(amountTexts.toMap())
            },
            onDismiss = { showNewMonthConfirm = false }
        )
    }

    // Needed to start the slide animation when an icon is tapped
    val scope = rememberCoroutineScope()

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

                // The rebalancer's suggestion (only shown after tapping "Rebalance budget") AI MARIYA
                s.proposal?.let { proposal ->
                    RebalancePreviewCard(
                        result = proposal,
                        onAccept = { viewModel.acceptRebalance() },
                        onDiscard = { viewModel.discardRebalance() }
                    )
                }

                // Icon row: the highlighted icon follows the pager.
                // Tapping an icon slides the pager to that category.
                CategoryIconRow(
                    budgets = s.budgets,
                    selectedIndex = pagerState.currentPage,
                    onSelect = { index ->
                        scope.launch { pagerState.animateScrollToPage(index) }
                    }
                )

                // Carousel: shows ONE category card at a time. Swipe left/right to change category.
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier.fillMaxWidth(),
                    pageSpacing = 16.dp,
                    verticalAlignment = Alignment.Top
                ) { page ->
                    val budget = s.budgets[page]
                    CategoryCard(
                        budget = budget,
                        amountText = amountTexts[budget.category] ?: "",
                        onAmountChange = { amountTexts[budget.category] = it },
                        spendText = spendTexts[budget.category] ?: "",
                        onSpendChange = { spendTexts[budget.category] = it },
                        onAddSpending = {
                            viewModel.addSpending(budget.category, spendTexts[budget.category] ?: "", amountTexts.toMap())
                            spendTexts[budget.category] = ""
                        },
                        onToggleLock = { viewModel.toggleLock(budget.category, amountTexts.toMap()) },
                        onSetSpent = {
                            viewModel.setSpent(budget.category, spendTexts[budget.category] ?: "", amountTexts.toMap())
                            spendTexts[budget.category] = ""
                        },
                        onResetSpending = { viewModel.resetSpending(budget.category, amountTexts.toMap()) }
                    )
                }

                OutlinedButton(
                    onClick = { viewModel.rebalance(amountTexts.toMap()) },
                    modifier = Modifier.fillMaxWidth().height(52.dp)
                ) {
                    Text("Rebalance budget", fontWeight = FontWeight.Bold)
                }

                OutlinedButton(
                    onClick = { showNewMonthConfirm = true },
                    modifier = Modifier.fillMaxWidth().height(52.dp)
                ) {
                    Text("Start new month", fontWeight = FontWeight.Bold)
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
