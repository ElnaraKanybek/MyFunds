package com.example.myfunds.ViewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfunds.Calculation.BudgetCalculator
import com.example.myfunds.Calculation.BudgetRebalancer
import com.example.myfunds.Calculation.RebalanceResult
import com.example.myfunds.Calculation.PlanCalculator
import com.example.myfunds.Models.CategoryBudget
import com.example.myfunds.Models.budgetCategories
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

sealed interface BudgetState {
    object Loading : BudgetState
    object NoPlan : BudgetState                              // Monthly Setup not done yet
    data class Error(val message: String) : BudgetState
    data class Ready(
        val flexibleSpending: Double,
        val budgets: List<CategoryBudget>,
        val errors: List<String> = emptyList(),              // validation messages to show
        val proposal: RebalanceResult? = null                // rebalance suggestion waiting for Accept or Discard
    ) : BudgetState
}

class BudgetViewModel(
    private val planRepository: PlanRepository = PlanRepositoryProvider.repository,
    private val budgetRepository: BudgetRepository = BudgetRepositoryProvider.repository
) : ViewModel() {

    private val _state = MutableStateFlow<BudgetState>(BudgetState.Loading)
    val state: StateFlow<BudgetState> = _state

    init {
        refresh()
    }

    // Loads the plan (for flexible spending) and the saved category budgets
    fun refresh() {
        viewModelScope.launch {
            try {
                val plan = planRepository.getPlan()
                if (plan == null) {
                    _state.value = BudgetState.NoPlan
                } else {
                    val today = Clock.System.todayIn(TimeZone.currentSystemDefault())
                    // Flexible spending always comes from PlanCalculator
                    val flexible = PlanCalculator.summarize(plan, 0.0, today).flexibleSpending

                    var budgets = budgetRepository.getBudgets()
                    if (budgets.isEmpty()) {
                        // First time: one empty budget for each of the six categories
                        budgets = budgetCategories.map { CategoryBudget(it, 0.0, 0.0) }
                    }
                    _state.value = BudgetState.Ready(flexible, budgets)
                }
            } catch (e: Exception) {
                _state.value = BudgetState.Error("Could not load your budget: ${e.message}")
            }
        }
    }

    // Turns what the user typed in the budget boxes (category name -> text) into new budgets.
    // Returns the new list and the error messages (empty list = every box was valid).
    private fun readBudgetTexts(
        current: BudgetState.Ready,
        amountTexts: Map<String, String>
    ): Pair<List<CategoryBudget>, List<String>> {
        val errors = mutableListOf<String>()
        val newBudgets = mutableListOf<CategoryBudget>()

        for (b in current.budgets) {
            val text = amountTexts[b.category] ?: ""
            // An empty box means 0
            val amount = if (text.isBlank()) 0.0 else text.toDoubleOrNull()
            if (amount == null) {
                errors += "${b.category}: enter a valid number."
                newBudgets += b
            } else {
                newBudgets += b.copy(budgeted = amount)   // keep the spent amount as it was
            }
        }

        if (errors.isEmpty()) {
            errors += BudgetCalculator.validate(newBudgets, current.flexibleSpending)
        }
        return Pair(newBudgets, errors)
    }

    // "Save budgets" button
    fun saveBudgets(amountTexts: Map<String, String>) {
        val current = _state.value as? BudgetState.Ready ?: return
        val (newBudgets, errors) = readBudgetTexts(current, amountTexts)

        if (errors.isNotEmpty()) {
            // Nothing is saved when anything is invalid
            _state.value = current.copy(errors = errors)
        } else {
            save(current.flexibleSpending, newBudgets)
        }
    }

    // "Add spending" button: adds an amount to the "spent" of one category.
    // It also saves the budget amounts the user typed, so they are not lost.
    fun addSpending(category: String, spendText: String, amountTexts: Map<String, String>) {
        val current = _state.value as? BudgetState.Ready ?: return
        val amount = spendText.toDoubleOrNull()

        if (amount == null || amount <= 0.0) {
            _state.value = current.copy(errors = listOf("$category: enter an amount greater than 0."))
            return
        }

        val (typedBudgets, errors) = readBudgetTexts(current, amountTexts)
        if (errors.isNotEmpty()) {
            _state.value = current.copy(errors = errors)
            return
        }

        val newBudgets = typedBudgets.map {
            if (it.category == category) it.copy(spent = it.spent + amount) else it
        }
        save(current.flexibleSpending, newBudgets)
    }

    // Replaces the spent total of one category (fixes a mistake). help with AI MARIYA
    fun setSpent(category: String, spentText: String, amountTexts: Map<String, String>) {
        val current = _state.value as? BudgetState.Ready ?: return
        val amount = spentText.toDoubleOrNull()

        if (amount == null || amount < 0.0) {
            _state.value = current.copy(errors = listOf("$category: enter a spent amount of 0 or more."))
            return
        }
        changeSpent(current, amountTexts) { if (it.category == category) it.copy(spent = amount) else it }
    }

    // Sets the spent amount of one category back to 0. AI MARIYA
    fun resetSpending(category: String, amountTexts: Map<String, String>) {
        val current = _state.value as? BudgetState.Ready ?: return
        changeSpent(current, amountTexts) { if (it.category == category) it.copy(spent = 0.0) else it }
    }

    // "Start new month": sets the spent amount of every category back to 0. AI MARIYA
    fun startNewMonth(amountTexts: Map<String, String>) {
        val current = _state.value as? BudgetState.Ready ?: return
        changeSpent(current, amountTexts) { it.copy(spent = 0.0) }
    }

    // Shared by the three functions above. It keeps the budget amounts the user typed.
    private fun changeSpent(
        current: BudgetState.Ready,
        amountTexts: Map<String, String>,
        change: (CategoryBudget) -> CategoryBudget
    ) {
        val (typedBudgets, errors) = readBudgetTexts(current, amountTexts)
        if (errors.isNotEmpty()) {
            _state.value = current.copy(errors = errors)
            return
        }
        save(current.flexibleSpending, typedBudgets.map(change))
    }//Ai help till here

    // Lock or unlock one category (also saves the typed budget amounts) AI MARIYA
    fun toggleLock(category: String, amountTexts: Map<String, String>) {
        val current = _state.value as? BudgetState.Ready ?: return
        val (typedBudgets, errors) = readBudgetTexts(current, amountTexts)
        if (errors.isNotEmpty()) {
            _state.value = current.copy(errors = errors)
            return
        }
        val newBudgets = typedBudgets.map {
            if (it.category == category) it.copy(locked = !it.locked) else it
        }
        save(current.flexibleSpending, newBudgets)
    }

    // "Rebalance budget" button: only makes a suggestion, nothing is saved yet
    fun rebalance(amountTexts: Map<String, String>) {
        val current = _state.value as? BudgetState.Ready ?: return
        val (typedBudgets, errors) = readBudgetTexts(current, amountTexts)
        if (errors.isNotEmpty()) {
            _state.value = current.copy(errors = errors)
            return
        }
        val result = BudgetRebalancer.rebalance(typedBudgets, current.flexibleSpending)
        if (result.changes.isEmpty()) {
            _state.value = current.copy(errors = listOf(result.message), proposal = null)
        } else {
            _state.value = current.copy(errors = emptyList(), proposal = result)
        }
    }

    // "Accept": save the suggested budgets
    fun acceptRebalance() {
        val current = _state.value as? BudgetState.Ready ?: return
        val proposal = current.proposal ?: return
        save(current.flexibleSpending, proposal.proposed)
    }

    // "Discard": forget the suggestion, nothing changes AI UNTIL HERE
    fun discardRebalance() {
        val current = _state.value as? BudgetState.Ready ?: return
        _state.value = current.copy(proposal = null)
    }

    private fun save(flexible: Double, budgets: List<CategoryBudget>) {
        viewModelScope.launch {
            try {
                budgetRepository.saveBudgets(budgets)
                _state.value = BudgetState.Ready(flexible, budgets)
            } catch (e: Exception) {
                _state.value = BudgetState.Error("Could not save your budget: ${e.message}")
            }
        }
    }
}