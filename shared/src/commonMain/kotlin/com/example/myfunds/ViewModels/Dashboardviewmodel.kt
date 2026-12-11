

package com.example.myfunds.ViewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfunds.Calculation.BudgetCalculator
import com.example.myfunds.Calculation.PlanCalculator
import com.example.myfunds.Models.CategoryBudget
import com.example.myfunds.Calculation.PlanSummary
import com.example.myfunds.Repositories.BudgetRepository
import com.example.myfunds.Repositories.BudgetRepositoryProvider
import com.example.myfunds.Repositories.PlanRepository
import com.example.myfunds.Repositories.PlanRepositoryProvider
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.datetime.TimeZone
import kotlinx.datetime.todayIn
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

// The screen is always in one of these four states
sealed interface DashboardState {
    object Loading : DashboardState                          // waiting for the saved plan
    object NoPlan : DashboardState                           // Monthly Setup not done yet
    data class Error(val message: String) : DashboardState   // could not load the plan
    data class Ready(
        val summary: PlanSummary,
        val ringProgress: Float,
        val watchlist: List<CategoryBudget>    // categories at their limit or over it
    ) : DashboardState
}

// How full the ring is: 0.0 (empty) to 1.0 (full)
fun ringProgress(summary: PlanSummary): Float {
    // Over budget or over committed: full ring (the screen draws it red)
    if (summary.isOverBudget || summary.isOverCommitted) return 1f
    // Nothing to spend: empty ring
    if (summary.flexibleSpending <= 0.0) return 0f
    // Otherwise: the share of flexible spending that is left
    return (summary.remainingBudget / summary.flexibleSpending).toFloat().coerceIn(0f, 1f)
}

class DashboardViewModel(
    private val repository: PlanRepository = PlanRepositoryProvider.repository,
    private val budgetRepository: BudgetRepository = BudgetRepositoryProvider.repository
) : ViewModel() {

    private val _state = MutableStateFlow<DashboardState>(DashboardState.Loading)
    val state: StateFlow<DashboardState> = _state

    init {
        refresh()
    }

    // Loads the saved plan and recalculates everything.
    // The screen also calls this each time it opens, so changes made in Monthly Setup show up.
    fun refresh() {
        viewModelScope.launch {
            try {
                val plan = repository.getPlan()
                if (plan == null) {
                    _state.value = DashboardState.NoPlan
                } else {
                    val today = Clock.System.todayIn(TimeZone.currentSystemDefault())
                    // Recorded spending = everything added to the category budgets on the Budget screen
                    val budgets = budgetRepository.getBudgets()
                    val recordedSpending = BudgetCalculator.totalSpent(budgets)
                    // All formulas live in PlanCalculator, we never recompute them here
                    val summary = PlanCalculator.summarize(plan, recordedSpending, today)
                    _state.value = DashboardState.Ready(
                        summary,
                        ringProgress(summary),
                        BudgetCalculator.watchlist(budgets)
                    )
                }
            } catch (e: Exception) {
                e.printStackTrace()   // to show the full error in the Run console
                _state.value = DashboardState.Error("Could not load your plan: ${e.message}")
            }
        }
    }
}