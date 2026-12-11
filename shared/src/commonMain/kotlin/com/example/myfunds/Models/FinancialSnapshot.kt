package com.example.myfunds.Models.AI

import com.example.myfunds.Calculation.PlanSummary
import com.example.myfunds.Models.CategoryBudget
import com.example.myfunds.Models.PurchaseCheckResult
import kotlinx.datetime.LocalDate

/** This file is AI-generated. (AI-Level-Up).
 * AI used: 100%*/
/** A dated transaction is optional until the app has a persistent transaction source. */
data class SpendingTransaction(
    val category: String,
    val amount: Double,
    val date: LocalDate? = null
)

data class SavingsGoalInput(
    val name: String,
    val targetAmount: Double,
    val currentAmount: Double,
    val targetDate: LocalDate? = null,
    val monthlyContribution: Double = 0.0,
    val monthsRemaining: Int? = null
)

/** Constraints can be supplied when the budgeting feature supports locked/minimum allocations. */
data class CategoryAllocationRule(
    val locked: Boolean = false,
    val minimumRemaining: Double = 0.0
)

data class FinancialSnapshot(
    val summary: PlanSummary,
    val budgets: List<CategoryBudget>,
    val purchase: PurchaseCheckResult,
    val spendingHistory: List<SpendingTransaction> = emptyList(),
    val savingsGoals: List<SavingsGoalInput> = emptyList(),
    val allocationRules: Map<String, CategoryAllocationRule> = emptyMap()
)
