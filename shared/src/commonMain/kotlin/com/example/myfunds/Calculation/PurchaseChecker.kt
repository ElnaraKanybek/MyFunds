
package com.example.myfunds.Calculation

import com.example.myfunds.Models.CategoryBudget
import com.example.myfunds.Models.PurchaseCheckResult

/**
 * Handles validation and affordability checking of a potential purchase.
 *
 * Validates the item name and price, verifies that financial information
 * is available, and checks whether the purchase fits within the user's
 * remaining overall budget.
 *
 * If a spending category is selected, it also checks the remaining
 * budget for that category.
 *
 * Returns the appropriate PurchaseCheckResult, indicating whether
 * the purchase is affordable, unaffordable, exceeds the category budget,
 * or contains invalid input.
 *
 * For affordable purchases, determines whether the purchase is
 * comfortable or tight based on the user's safe-to-spend-today amount.
 *
 * By: Youana
 *
 * AI Contribution: 0%.
 * This class was implemented without AI assistance.
 */
class PurchaseChecker {

    fun checkPurchase(
        itemName: String,
        price: String,
        categoryName: String,
        summary: PlanSummary?,
        budget: List<CategoryBudget>
    ): PurchaseCheckResult {

        // Validate item name
        if (itemName.isBlank()) {
            return PurchaseCheckResult.InvalidInput(
                message = "Item name field cannot be empty."
            )
        }

        // Validate price
        if (price.isBlank()) {
            return PurchaseCheckResult.InvalidInput(
                message = "Price input field cannot be empty."
            )
        }

        val priceToPurchase = PlanFormParser.parseAmount(price)

        if (priceToPurchase == null || priceToPurchase <= 0.0) {
            return PurchaseCheckResult.InvalidInput(
                message = "Please enter a valid price greater than zero."
            )
        }

        // Validate financial information
        if (summary == null) {
            return PurchaseCheckResult.MissingFinancialInformation
        }

        val availableSpending = summary.remainingBudget

        // Check overall available spending first
        if (priceToPurchase > availableSpending) {
            return PurchaseCheckResult.UnaffordableItem(
                itemName = itemName,
                priceOfItem = priceToPurchase,
                availableSpending = availableSpending,
                overBudget = priceToPurchase - availableSpending
            )
        }

        // Category checking is optional
        val selectedCategory = if (categoryName.isNotBlank()) {
            budget.find {
                it.category.equals(categoryName, ignoreCase = true)
            }
        } else {
            null
        }

        // If a category was selected, check that its budget exists
        if (categoryName.isNotBlank() && selectedCategory == null) {
            return PurchaseCheckResult.InvalidInput(
                message = "No budget was found for this category."
            )
        }

        // Check remaining category budget only when a category is selected
        if (selectedCategory != null) {

            val categorySpendingRemaining =
                BudgetCalculator.remaining(selectedCategory)

            if (priceToPurchase > categorySpendingRemaining) {
                return PurchaseCheckResult.CategoryBudgetExceed(
                    itemName = itemName,
                    priceOfItem = priceToPurchase,
                    availableSpending = availableSpending,
                    categoryName = selectedCategory.category,
                    amountOverCategoryBudget =
                        priceToPurchase - categorySpendingRemaining
                )
            }
        }

        // Determine affordability status
        val status =
            if (priceToPurchase <= summary.safeToSpendToday) {
                PurchaseCheckResult.Status.COMFORTABLE
            } else {
                PurchaseCheckResult.Status.TIGHT
            }

        // Calculate projected remaining spending
        val projectedRemaining = availableSpending - priceToPurchase

        return PurchaseCheckResult.AffordableItem(
            itemName = itemName,
            priceOfItem = priceToPurchase,
            availableSpending = availableSpending,
            remainingBudget = projectedRemaining,
            categoryName = selectedCategory?.category,
            categoryBudget = selectedCategory?.let {
                BudgetCalculator.remaining(it) - priceToPurchase
            },
            status = status
        )
    }
}
