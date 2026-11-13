package com.example.myfunds.Calculation

import com.example.myfunds.Models.MonthlyPlan
import kotlinx.datetime.LocalDate
import kotlinx.datetime.daysUntil

/** Every derived amount shown on Dashboard, Budget and Can I Afford It?. */
data class PlanSummary(
    val plannedIncome: Double,
    val savingsGoal: Double,
    val flexibleSpending: Double,   // income - savings goal
    val recordedSpending: Double,   // total spent across the budget categories
    val remainingBudget: Double,    // flexible spending - recorded spending
    val daysUntilPayday: Int,
    val safeToSpendToday: Double,   // remaining budget / days until payday, never below 0
    val isOverBudget: Boolean,      // remaining budget < 0
    val isOverCommitted: Boolean,   // savings goal > income
)

/**
 * Single source of truth for all financial formulas.
 * Screens must call this and never recompute amounts themselves.
 */
object PlanCalculator {

    private const val EPSILON = 0.005 // half a cent

    /** Days left before payday, at least 1 so we never divide by zero. */
    fun daysUntilPayday(today: LocalDate, payday: LocalDate): Int =
        today.daysUntil(payday).coerceAtLeast(1)

    fun summarize(
        plan: MonthlyPlan,
        recordedSpending: Double,
        today: LocalDate,
    ): PlanSummary {
        val flexible = plan.income - plan.savingsGoal
        val remaining = flexible - recordedSpending
        val days = daysUntilPayday(today, plan.payday)
        val safe = (remaining / days).coerceAtLeast(0.0)

        return PlanSummary(
            plannedIncome = plan.income,
            savingsGoal = plan.savingsGoal,
            flexibleSpending = flexible,
            recordedSpending = recordedSpending,
            remainingBudget = remaining,
            daysUntilPayday = days,
            safeToSpendToday = safe,
            isOverBudget = remaining < -EPSILON,
            isOverCommitted = flexible < -EPSILON,
        )
    }

    /** Returns a list of error messages. Empty list = the plan can be saved. */
    fun validate(plan: MonthlyPlan): List<String> {
        val errors = mutableListOf<String>()

        if (plan.income < 0) errors += "Income cannot be negative."
        if (plan.savingsGoal < 0) errors += "Savings goal cannot be negative."
        plan.groceriesEstimate?.let { if (it < 0) errors += "Groceries estimate cannot be negative." }
        plan.entertainmentEstimate?.let { if (it < 0) errors += "Entertainment estimate cannot be negative." }

        if (errors.isEmpty() && plan.savingsGoal > plan.income + EPSILON) {
            errors += "Savings goal cannot exceed your income."
        }
        return errors
    }
}