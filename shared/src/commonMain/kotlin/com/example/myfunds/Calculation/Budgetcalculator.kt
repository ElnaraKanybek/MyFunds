package com.example.myfunds.Calculation

import com.example.myfunds.Models.CategoryBudget

enum class CategoryStatus { OK, AT_LIMIT, OVER }

/** All the formulas for the Budget screen (and the rebalancer later). */
object BudgetCalculator {

    private const val EPSILON = 0.005 // half a cent

    fun totalBudgeted(budgets: List<CategoryBudget>): Double = budgets.sumOf { it.budgeted }

    fun totalSpent(budgets: List<CategoryBudget>): Double = budgets.sumOf { it.spent }

    fun remaining(budget: CategoryBudget): Double = budget.budgeted - budget.spent

    /** OVER = spent more than the limit, AT_LIMIT = used the whole limit. */
    fun status(budget: CategoryBudget): CategoryStatus {
        if (budget.spent > budget.budgeted + EPSILON) return CategoryStatus.OVER
        if (budget.budgeted > 0.0 && budget.spent >= budget.budgeted - EPSILON) return CategoryStatus.AT_LIMIT
        return CategoryStatus.OK
    }

    /** How full the progress bar is: 0.0 to 1.0. */
    fun progress(budget: CategoryBudget): Float {
        if (budget.budgeted <= 0.0) return if (budget.spent > 0.0) 1f else 0f
        return (budget.spent / budget.budgeted).toFloat().coerceIn(0f, 1f)
    }

    /** Categories at their limit or over it. The ones that are over come first. */
    fun watchlist(budgets: List<CategoryBudget>): List<CategoryBudget> =
        budgets
            .filter { status(it) != CategoryStatus.OK }
            .sortedBy { if (status(it) == CategoryStatus.OVER) 0 else 1 }

    /** Returns a list of error messages. Empty list = the budgets can be saved. */
    fun validate(budgets: List<CategoryBudget>, flexibleSpending: Double): List<String> {
        val errors = mutableListOf<String>()

        for (b in budgets) {
            if (b.budgeted < 0) errors += "${b.category} budget cannot be negative."
        }

        // Only meaningful once the individual amounts are valid
        if (errors.isEmpty() && totalBudgeted(budgets) > flexibleSpending + EPSILON) {
            errors += "Your category budgets add up to more than your flexible spending."
        }
        return errors
    }
}