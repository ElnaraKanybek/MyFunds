package com.example.myfunds.Models

import kotlinx.datetime.LocalDate

/**
 * The user's saved monthly plan. One plan per user.
 * Recurring costs (rent, bills...) are handled by the Budget categories, not here.
 * The two estimates are optional notes from Monthly Setup; they do not change any calculation.
 */
data class MonthlyPlan(
    val income: Double,
    val payday: LocalDate,
    val savingsGoal: Double,
    val groceriesEstimate: Double? = null,
    val entertainmentEstimate: Double? = null,
)