package com.example.myfunds.Models

/**
 * Represents the possible results of checking whether a user
 * can afford a potential purchase.
 *
 * This sealed class defines four affordability statuses:
 * - COMFORTABLE: The purchase fits within the available spending
 *   and selected category budget.
 * - TIGHT: The purchase is affordable but leaves limited
 *   available spending.
 * - OVER_BUDGET: The purchase exceeds the user's overall
 *   available spending.
 * - EXCEED_CATEGORY: The purchase exceeds the remaining budget
 *   allocated to the selected category.
 *
 * Additional outcomes are:
 * - InvalidInput: The item name or purchase price is invalid.
 * - MissingFinancialInformation: The user's saved monthly
 *   financial information is missing or unavailable.
 *
 * AffordableItem contains the purchase details, available
 * spending, projected remaining budget, optional category
 * information, and affordability status.
 *
 * UnaffordableItem contains the purchase details and the
 * amount exceeding the overall available spending.
 *
 * CategoryBudgetExceed contains the purchase details,
 * selected category, and amount exceeding its budget.
 *
 * AI Contribution: 0%.
 * This class is part of the original purchase-checking
 * business logic implemented for the Can I Afford It feature.
 * It defines the result types used by the application to
 * represent and handle different purchase-checking outcomes.
 *
 * The sealed class allows the application to handle each
 * purchase-checking result separately.
 *
 * By:Youana
 */
sealed class PurchaseCheckResult {


    enum class Status {
        COMFORTABLE, TIGHT, OVER_BUDGET, EXCEED_CATEGORY
    }

    data class AffordableItem(
        val itemName: String,
        val priceOfItem: Double,
        val availableSpending: Double,
        val remainingBudget: Double,
        val categoryName: String?,
        val categoryBudget: Double?,
        val status: Status = Status.COMFORTABLE
    ) : PurchaseCheckResult()

    data class UnaffordableItem(
        val itemName: String,
        val priceOfItem: Double,
        val availableSpending: Double,
        val overBudget : Double,
        val status : Status = Status.OVER_BUDGET
    ) : PurchaseCheckResult()

    data class CategoryBudgetExceed(
        val itemName: String,
        val priceOfItem: Double,
        val availableSpending: Double,
        val categoryName: String,
        val amountOverCategoryBudget: Double,
        val status : Status = Status.EXCEED_CATEGORY
    ) : PurchaseCheckResult()

    data class InvalidInput(
        val message: String
    ) : PurchaseCheckResult()

    data object MissingFinancialInformation : PurchaseCheckResult()

}