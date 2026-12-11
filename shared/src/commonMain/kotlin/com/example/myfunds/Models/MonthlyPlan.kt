/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.Models

import kotlinx.datetime.LocalDate

/**
 * The user's saved monthly plan. One plan per user.
 * Recurring costs (rent, bills...) are handled by the Budget categories, not here.
 */
data class MonthlyPlan(
    val income: Double,
    val payday: LocalDate,
    val savingsGoal: Double,
)