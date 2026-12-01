package com.example.myfunds.ViewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.myfunds.Calculation.PlanSummary
import com.example.myfunds.Calculation.PurchaseChecker
import com.example.myfunds.Models.PurchaseCheckResult
import com.example.myfunds.Repositories.PlanRepository
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import kotlinx.datetime.TimeZone
import kotlinx.datetime.todayIn
import com.example.myfunds.Calculation.PlanCalculator
import com.example.myfunds.Calculation.PurchaseTimingCalculator
import com.example.myfunds.Calculation.PurchaseTimingResult
import com.example.myfunds.Models.CategoryBudget
import com.example.myfunds.Repositories.BudgetRepositoryProvider
import kotlin.time.Clock

class CanIAffordItViewModel(private val repository: PlanRepository) : ViewModel() {

    private val purchaseChecker = PurchaseChecker()

    // Item name entered by the user
    var itemName by mutableStateOf("")
        private set

    // Purchase price entered by the user
    var price by mutableStateOf("")
        private set

    var categoryName by mutableStateOf("")
        private set

    var budgets by mutableStateOf<List<CategoryBudget>>(emptyList())
        private  set

    // User's calculated financial summary
    var summary by mutableStateOf<PlanSummary?>(null)
        private set

    // Result returned by PurchaseChecker
    var purchaseResult by mutableStateOf<PurchaseCheckResult?>(null)
        private set

    // Indicates whether financial information is loading
    var  isLoading by mutableStateOf(false)
        private set

    private val budgetRepository = BudgetRepositoryProvider.repository

    private val purchaseTimingCalculator = PurchaseTimingCalculator()

    var timingResult by mutableStateOf<PurchaseTimingResult?>(null)
        private set
    /**
     * Updates the item name entered by the user.
     * Clears the previous purchase result because the user has
     * changed the information and needs to check the purchase again.
     */
    fun onItemNameChange(value: String) {
        itemName = value
        purchaseResult = null
        timingResult = null
    }

    /**
     * Updates the purchase price entered by the user.
     * Clears the previous purchase result because the user has
     * changed the information and needs to check the purchase again.
     */
    fun onPriceChange(value: String) {
        price = value
        purchaseResult = null
        timingResult = null
    }

    fun onCategoryChange(value: String) {
        categoryName = value
        purchaseResult = null
        timingResult = null
    }

    /**
     * Retrieves the user's saved monthly plan and calculates their current financial summary.
     * If no financial plan exists or loading fails, the summary
     * and previous purchase result are cleared.
     */
    fun loadFinancialInformation() {
        viewModelScope.launch {

            isLoading = true

            try {

                // Retrieve the user's saved monthly plan
                val plan = repository.getPlan()

                budgets = budgetRepository.getBudgets()

                // Check if a plan exists
                if (plan == null) {
                    summary = null
                    purchaseResult = null
                    timingResult = null
                    return@launch
                }

                // Calculate the user's financial summary
                summary = PlanCalculator.summarize(
                    plan = plan,
                    recordedSpending = 0.0,
                    today = Clock.System.todayIn(
                        TimeZone.currentSystemDefault()
                    )
                )

            } catch (e: Exception) {

                // Clear the summary if loading fails
                summary = null
                purchaseResult = null
                timingResult = null
            } finally {

                // Stop loading regardless of the outcome
                isLoading = false
            }
        }
    }

    /**
     * Checks whether the user can afford the entered purchase.
     * Sends the item name, purchase price and financial summary
     * to PurchaseChecker, then stores the returned result.
     */
    fun checkPurchase() {

        if (isLoading) {
            return
        }

        purchaseResult = purchaseChecker.checkPurchase(
            itemName = itemName,
            price =price,
            categoryName = categoryName,
            summary = summary,
            budget = budgets
        )

        val timeResult = purchaseResult

        if(timeResult is PurchaseCheckResult.UnaffordableItem) {
            timingResult = purchaseTimingCalculator.calculate(
                purchasePrice =  timeResult.priceOfItem,
                availableSpending = timeResult.availableSpending,
                daysUntilPayday = summary?.daysUntilPayday?:1
            )
        }
        else {
            timingResult = null
        }
    }

}