package com.example.myfunds.Calculation

import com.example.myfunds.Models.MonthlyPlan
import kotlinx.datetime.LocalDate
import kotlinx.datetime.daysUntil

/** Every derived amount shown on Dashboard, Budget and Can I Afford It?. */
data class PlanSummary(
    val plannedIncome: Double,
    val fixedExpensesTotal: Double,
    val availableBalance: Double,   // income - fixed expenses
    val flexibleSpending: Double,   // available balance - savings goal
    val recordedSpending: Double,
    val remainingBudget: Double,    // flexible spending - recorded spending
    val daysUntilPayday: Int,
    val safeToSpendToday: Double,   // remaining budget / days until payday, never below 0
    val isOverBudget: Boolean,      // remaining budget < 0
    val isOverCommitted: Boolean,   // fixed expenses + savings > income
)

/**
 * Single source of truth for all financial formulas.
 * Screens must call this and never recompute amounts themselves.
 */
object PlanCalculator {

    private const val EPSILON = 0.005 // half a cent

    fun fixedExpensesTotal(plan: MonthlyPlan): Double =
        plan.fixedExpenses.sumOf { it.amount }

    /** Days left before payday, at least 1 so we never divide by zero. */
    fun daysUntilPayday(today: LocalDate, payday: LocalDate): Int =
        today.daysUntil(payday).coerceAtLeast(1)

    fun summarize(
        plan: MonthlyPlan,
        recordedSpending: Double,
        today: LocalDate,
    ): PlanSummary {
        val fixed = fixedExpensesTotal(plan)
        val available = plan.income - fixed
        val flexible = available - plan.savingsGoal
        val remaining = flexible - recordedSpending
        val days = daysUntilPayday(today, plan.payday)
        val safe = (remaining / days).coerceAtLeast(0.0)

        return PlanSummary(
            plannedIncome = plan.income,
            fixedExpensesTotal = fixed,
            availableBalance = available,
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

        plan.fixedExpenses.forEachIndexed { i, e ->
            if (e.name.isBlank()) errors += "Fixed expense #${i + 1} needs a name."
            if (e.amount < 0) {
                val label = e.name.ifBlank { "#${i + 1}" }
                errors += "Fixed expense $label cannot be negative."
            }
        }

        // Only meaningful once the individual amounts are valid.
        if (errors.isEmpty() &&
            plan.savingsGoal > plan.income - fixedExpensesTotal(plan) + EPSILON
        ) {
            errors += "Savings goal cannot exceed income minus fixed expenses."
        }
        return errors
    }
}