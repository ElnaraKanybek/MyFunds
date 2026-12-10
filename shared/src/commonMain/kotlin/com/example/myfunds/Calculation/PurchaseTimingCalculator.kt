package com.example.myfunds.Calculation

import com.example.myfunds.Models.PurchaseTimingResult

/**
 * Calculates how much a user needs to save to afford a purchase
 * before their next payday.
 *
 * Compares the purchase price with the user's available spending
 * and calculates the daily and weekly savings required.
 *
 * The calculation ensures that the amount still needed is not
 * negative and that at least one day is used in the calculation.
 *
 * AI Contribution: 10%.
 * AI assistance was used for part of the calculate() function.
 * The remaining implementation was completed without AI assistance.
 *
 * By:Youana
 */
class PurchaseTimingCalculator {

    fun calculate(
        purchasePrice: Double,
        availableSpending: Double,
        daysUntilPayday: Int
    ): PurchaseTimingResult {

        val amountStillNeeded =
            (purchasePrice - availableSpending).coerceAtLeast(0.0)

        val days = daysUntilPayday.coerceAtLeast(1)

        val dailySavings = amountStillNeeded / days
        val weeklySavings = dailySavings * 7

        return PurchaseTimingResult(
            amountStillNeeded = amountStillNeeded,
            daysUntilPayday = days,
            dailySavingsNeeded = dailySavings,
            weeklySavingsNeeded = weeklySavings
        )
    }
}