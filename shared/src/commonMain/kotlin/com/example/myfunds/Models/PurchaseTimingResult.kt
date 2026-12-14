package com.example.myfunds.Models
/**
 * Stores the results of a purchase timing calculation.
 *
 * Contains the amount still needed to afford a purchase,
 * the number of days until payday, and the daily and weekly
 * savings amounts required to reach the purchase goal.
 *
 * @property amountStillNeeded The additional amount needed to afford the item.
 * @property daysUntilPayday The number of days remaining until payday.
 * @property dailySavingsNeeded The amount to save each day.
 * @property weeklySavingsNeeded The amount to save each week.
 *
 * AI Contribution: 0%.
 * This data class only defines the structure for storing
 * calculation results. Its implementation was not AI-generated.
 *
 * By: Youana
 */
data class PurchaseTimingResult(
    val amountStillNeeded: Double,
    val daysUntilPayday: Int,
    val dailySavingsNeeded: Double,
    val weeklySavingsNeeded: Double
)