package com.example.myfunds.Models

import kotlinx.datetime.LocalDate

/** One fixed monthly expense (rent, phone bill, subscription...). */
data class FixedExpense(
    val name: String,
    val amount: Double,
)

/** The user's saved monthly plan. One plan per user. */
data class MonthlyPlan(
    val income: Double,
    val payday: LocalDate,
    val savingsGoal: Double,
    val fixedExpenses: List<FixedExpense>,
)