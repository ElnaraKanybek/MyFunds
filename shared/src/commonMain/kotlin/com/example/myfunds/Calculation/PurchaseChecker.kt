package com.example.myfunds.Calculation

import com.example.myfunds.Models.CategoryBudget
import com.example.myfunds.Models.PurchaseCheckResult
import com.example.myfunds.Calculation.BudgetCalculator
import com.example.myfunds.Calculation.PlanFormParser
import com.example.myfunds.Calculation.PlanSummary

/**
 * Handles the validation and affordability checking of a potential purchase.
 * Uses the user's financial summary to determine whether a purchase
 * fits within their available spending without recording it as an expense.
 */
class PurchaseChecker {

    /**
     * Checks whether the user can afford a potential purchase.
     *
     * @param itemName The name of the item entered by the user.
     * @param price The purchase price entered by the user.
     * @param categoryName The name of the category
     * @param summary The user's calculated financial summary.
     * @param budget The budget of that specific category
     *
     * @return A PurchaseCheckResult indicating whether the purchase
     * is affordable, unaffordable, invalid, or missing financial information.
     */
    fun checkPurchase(
        itemName: String,
        price: String,
        categoryName: String,
        summary: PlanSummary?,
        budget : List<CategoryBudget>
    ): PurchaseCheckResult {
        if (itemName.isBlank()) {
            return PurchaseCheckResult.InvalidInput(
                message = "Item name field cannot be empty."
            )
        }

        if (price.isBlank()) {
            return PurchaseCheckResult.InvalidInput(
                message = "Price input field cannot be empty."
            )
        }

        if (categoryName.isBlank()) {
            return PurchaseCheckResult.InvalidInput(
                message = "Category name field cannot be empty."
            )
        }

        val priceToPurchase = PlanFormParser.parseAmount((price))

        if (priceToPurchase === null || priceToPurchase < 0.0) {
            return PurchaseCheckResult.InvalidInput(
                message = "Please enter a valid and a non-negative price."
            )
        }

        if (summary === null || budget.isEmpty()) {
            return PurchaseCheckResult.MissingFinancialInformation
        }

        val selectedCategory = budget.find {
            it.category.equals(categoryName, ignoreCase = true)
        }

        if (selectedCategory == null) {
            return PurchaseCheckResult.InvalidInput(
                message = "No budget was found for this category."
            )
        }

        val categorySpendingRemaining = BudgetCalculator.remaining(selectedCategory)

        val availableSpending = summary.remainingBudget

        if (priceToPurchase > availableSpending) {

            return PurchaseCheckResult.UnaffordableItem(
                itemName = itemName,
                priceOfItem = priceToPurchase,
                availableSpending = availableSpending,
                overBudget = priceToPurchase - availableSpending
            )
        }

        if(priceToPurchase > categorySpendingRemaining) {
            return PurchaseCheckResult.CategoryBudgetExceed(
                itemName = itemName,
                priceOfItem =  priceToPurchase,
                availableSpending = availableSpending,
                categoryName = selectedCategory.category,
                amountOverCategoryBudget = priceToPurchase - categorySpendingRemaining
            )
        }

        val status =
            if (priceToPurchase <= summary.safeToSpendToday) {
            PurchaseCheckResult.Status.COMFORTABLE
        }
        else {
            PurchaseCheckResult.Status.TIGHT
        }
        val projectedRemaining = availableSpending - priceToPurchase
        return PurchaseCheckResult.AffordableItem(
            itemName = itemName,
            priceOfItem = priceToPurchase,
            availableSpending = availableSpending,
            remainingBudget = projectedRemaining  ,
            categoryName = selectedCategory.category,
            categoryBudget = categorySpendingRemaining - priceToPurchase,
            status = status

        )
    }
}