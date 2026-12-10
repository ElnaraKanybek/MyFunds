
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
import com.example.myfunds.Models.PurchaseTimingResult
import com.example.myfunds.Calculation.BudgetCalculator
import com.example.myfunds.Calculation.AI.SmartFinancialEngine
import com.example.myfunds.Models.AI.FinancialSnapshot
import com.example.myfunds.Models.AI.SmartAnalysisResult
import com.example.myfunds.Models.CategoryBudget
import com.example.myfunds.Models.PurchaseCheckResult
import com.example.myfunds.Models.WishlistItem
import com.example.myfunds.Repositories.BudgetRepositoryProvider
import com.example.myfunds.Repositories.PlanRepository
import com.example.myfunds.Repositories.WishListRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import kotlinx.datetime.TimeZone
import kotlinx.datetime.todayIn
import kotlin.time.Clock

/**
 * Manages the state and operations of the Can I Afford It screen.
 *
 * This ViewModel handles purchase information, financial summaries,
 * category budgets, purchase results, purchase timing recommendations,
 * smart financial analysis, and wishlist operations.
 *
 * It communicates with the repositories to retrieve and save user data
 * and uses the existing calculation classes to evaluate purchases and
 * determine whether an item is affordable.
 *
 * The SmartFinancialEngine analyzes a FinancialSnapshot containing
 * the user's financial summary, category budgets, and purchase result.
 * Its analysis is stored in smartAnalysis for the screen to display.
 *
 * AI assistance was used to connect the intelligence engine to the
 * ViewModel and implement the financial and wishlist loading functions.
 *
 * AI Contribution: 30%.
 * The original purchase-checking and calculation logic was retained.
 *
 * By:Youana
 */

class CanIAffordItViewModel(
    private val repository: PlanRepository,
    private val wishListRepository: WishListRepository
) : ViewModel() {

    private val purchaseChecker = PurchaseChecker()
    private val purchaseTimingCalculator = PurchaseTimingCalculator()
    private val smartFinancialEngine = SmartFinancialEngine()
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

    var wishListItems by mutableStateOf<List<WishlistItem>>(emptyList())
        private set

    var isWishListLoading by mutableStateOf(false)
        private set
    var wishListError by mutableStateOf<String?>(null)

    var smartAnalysis by mutableStateOf<SmartAnalysisResult?>(null)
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
        smartAnalysis = null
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

                // Load category budgets first so the plan summary uses actual recorded spending.
                budgets = budgetRepository.getBudgets()

                summary = PlanCalculator.summarize(
                    plan = plan,
                    recordedSpending = BudgetCalculator.totalSpent(budgets),
                    today = Clock.System.todayIn(TimeZone.currentSystemDefault())
                )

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


    fun loadWishListInformation() {
        viewModelScope.launch {
            isWishListLoading = true
            wishListError = null

            try {
                wishListItems = wishListRepository.getWishListItems()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                wishListError = "Could not load wishlist: ${e.message}"
            } finally {
                isWishListLoading = false
            }
        }
    }


    fun addToWishList(name: String, price: Double) {
        val normalizedName = name.trim()

        if (normalizedName.isBlank() || price <= 0) return

        viewModelScope.launch {
            wishListError = null

            try {
                val alreadyExists = wishListItems.any {
                    it.name.equals(normalizedName, ignoreCase = true)
                }

                if (!alreadyExists) {
                    val updatedItems = wishListItems + WishlistItem(
                        name = normalizedName,
                        price = price
                    )

                    wishListRepository.saveWishList(updatedItems)
                    wishListItems = updatedItems
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                wishListError = "Could not save wishlist item: ${e.message}"
            }
        }
    }

    fun markAsBought(item: WishlistItem) {
        viewModelScope.launch {
            wishListError = null

            try {
                val updatedItems = wishListItems.filterNot {
                    it == item
                }

                wishListRepository.saveWishList(updatedItems)
                wishListItems = updatedItems
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                wishListError = "Could not remove wishlist item: ${e.message}"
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
            purchaseResult = PurchaseCheckResult.MissingFinancialInformation
            timingResult = null
            smartAnalysis = null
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
            } else null

        val currentSummary = summary
        if (currentSummary != null && result != null &&
            result !is PurchaseCheckResult.InvalidInput &&
            result != PurchaseCheckResult.MissingFinancialInformation
        ) {
            smartAnalysis = smartFinancialEngine.analyze(
                FinancialSnapshot(
                    summary = currentSummary,
                    budgets = budgets,
                    purchase = result
                )
            )
        } else {
            smartAnalysis = null
        }
    }


    fun resetForm() {
        itemName = ""
        price = ""
        categoryName = ""
        clearResults()
    }

}

