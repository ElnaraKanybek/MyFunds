package com.example.myfunds.Calculation

import com.example.myfunds.Models.PurchaseCheckResult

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
     * @param summary The user's calculated financial summary.
     *
     * @return A PurchaseCheckResult indicating whether the purchase
     * is affordable, unaffordable, invalid, or missing financial information.
     */
    fun checkPurchase(
        itemName: String,
        price: String,
        summary: PlanSummary?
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

        val priceToPurchase = PlanFormParser.parseAmount((price))

        if (priceToPurchase === null || priceToPurchase < 0.0) {
            return PurchaseCheckResult.InvalidInput(
                message = "Please enter a valid & non-negative price."
            )
        }

        if (summary === null) {
            return PurchaseCheckResult.MissingFinancialInformation
        }

        val availableSpending = summary.remainingBudget

        if (priceToPurchase <= availableSpending) {
            // Return an affordable result and calculate the projected remaining amount
            return PurchaseCheckResult.AffordableItem(
                itemName = itemName.trim(),
                priceOfItem = priceToPurchase,
                availableSpending = availableSpending,
                remainingBudget = availableSpending - priceToPurchase
            )
        }
        else {
            // Return an unaffordable result and calculate the amount over budget
            return PurchaseCheckResult.UnaffordableItem(
                itemName = itemName.trim(),
                priceOfItem = priceToPurchase,
                availableSpending = availableSpending,
                overBudget = priceToPurchase - availableSpending
            )
        }
    }
}