
package com.example.myfunds.ViewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfunds.Calculation.PlanCalculator
import com.example.myfunds.Calculation.PlanSummary
import com.example.myfunds.Calculation.PurchaseChecker
import com.example.myfunds.Calculation.PurchaseTimingCalculator
import com.example.myfunds.Calculation.PurchaseTimingResult
import com.example.myfunds.Models.CategoryBudget
import com.example.myfunds.Models.PurchaseCheckResult
import com.example.myfunds.Repositories.BudgetRepositoryProvider
import com.example.myfunds.Repositories.PlanRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import kotlinx.datetime.TimeZone
import kotlinx.datetime.todayIn
import kotlin.time.Clock

class CanIAffordItViewModel(
    private val repository: PlanRepository
) : ViewModel() {

    private val purchaseChecker = PurchaseChecker()
    private val purchaseTimingCalculator = PurchaseTimingCalculator()
    private val budgetRepository = BudgetRepositoryProvider.repository

    var itemName by mutableStateOf("")
        private set

    var price by mutableStateOf("")
        private set

    var categoryName by mutableStateOf("")
        private set

    var budgets by mutableStateOf<List<CategoryBudget>>(emptyList())
        private set

    var summary by mutableStateOf<PlanSummary?>(null)
        private set

    var purchaseResult by mutableStateOf<PurchaseCheckResult?>(null)
        private set

    var timingResult by mutableStateOf<PurchaseTimingResult?>(null)
        private set

    var isLoading by mutableStateOf(false)
        private set

    var loadingError by mutableStateOf<String?>(null)
        private set

    fun onItemNameChange(value: String) {
        itemName = value
        clearResults()
    }

    fun onPriceChange(value: String) {
        price = value
        clearResults()
    }

    fun onCategoryChange(value: String) {
        categoryName = value
        clearResults()
    }

    private fun clearResults() {
        purchaseResult = null
        timingResult = null
    }

    /**
     * Loads the monthly plan using the original working logic.
     * Category budgets are loaded separately.
     */
    fun loadFinancialInformation() {
        viewModelScope.launch {

            isLoading = true
            loadingError = null

            try {
                // Retrieve the saved monthly plan.
                val plan = repository.getPlan()

                if (plan == null) {
                    summary = null
                    budgets = emptyList()
                    clearResults()

                    loadingError =
                        "No saved monthly plan was found for your account."

                    return@launch
                }

                // Preserve the original financial summary calculation.
                summary = PlanCalculator.summarize(
                    plan = plan,
                    recordedSpending = 0.0,
                    today = Clock.System.todayIn(
                        TimeZone.currentSystemDefault()
                    )
                )

                // Load category budgets independently.
                budgets = budgetRepository.getBudgets()

                clearResults()

            } catch (e: CancellationException) {
                throw e

            } catch (e: Exception) {
                summary = null
                budgets = emptyList()
                clearResults()

                loadingError =
                    "Could not load financial information: ${e.message ?: "Unknown error"}"

            } finally {
                isLoading = false
            }
        }
    }

    /**
     * Checks the purchase using the financial summary
     * and the selected category's saved budget.
     */
    fun checkPurchase() {

        if (isLoading) return

        if (summary == null) {
            purchaseResult =
                PurchaseCheckResult.MissingFinancialInformation
            return
        }

        purchaseResult = purchaseChecker.checkPurchase(
            itemName = itemName,
            price = price,
            categoryName = categoryName,
            summary = summary,
            budget = budgets
        )

        val result = purchaseResult

        timingResult =
            if (result is PurchaseCheckResult.UnaffordableItem) {
                purchaseTimingCalculator.calculate(
                    purchasePrice = result.priceOfItem,
                    availableSpending = result.availableSpending,
                    daysUntilPayday = summary?.daysUntilPayday ?: 1
                )
            } else {
                null
            }
    }
}
