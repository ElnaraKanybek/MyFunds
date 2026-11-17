package com.example.myfunds.Models

/**
 * Represents the possible results of checking whether a user
 * can afford a potential purchase.
 *
 * It contains four possible outcomes:
 * - AffordableItem: The purchase fits within the available spending.
 * - UnaffordableItem: The purchase exceeds the available spending.
 * - InvalidInput: The item name or purchase price is invalid.
 * - MissingFinancialInformation: The user's saved monthly budget
 *   is missing or unavailable.
 *
 * This class allows the application to handle each purchase
 * checking outcome separately.
 */
sealed class PurchaseCheckResult {

    data class AffordableItem(
        val itemName : String,
        val priceOfItem : Double,
        val availableSpending : Double,
        val remainingBudget: Double
    ) : PurchaseCheckResult()

    data class UnaffordableItem(
        val itemName: String,
        val priceOfItem: Double,
        val availableSpending: Double,
        val overBudget : Double
    ) : PurchaseCheckResult()

    data class InvalidInput(
        val message: String
    ) : PurchaseCheckResult()

    data object MissingFinancialInformation : PurchaseCheckResult()

}