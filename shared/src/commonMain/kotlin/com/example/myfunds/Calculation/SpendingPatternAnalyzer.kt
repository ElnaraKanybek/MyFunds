package com.example.myfunds.Calculation.AI

import com.example.myfunds.Calculation.BudgetCalculator
import com.example.myfunds.Models.AI.FinancialSnapshot
import com.example.myfunds.Models.AI.SpendingPattern

/** This file is AI-generated. (AI-Level-Up)
 * By: Youana*/

class SpendingPatternAnalyzer {
    fun analyze(snapshot: FinancialSnapshot): SpendingPattern {
        val over = snapshot.budgets.filter { BudgetCalculator.status(it) == com.example.myfunds.Calculation.CategoryStatus.OVER }
            .map { it.category }
        val high = snapshot.budgets.filter {
            it.budgeted > 0.0 && it.spent / it.budgeted >= 0.80 && it !in snapshot.budgets.filter { b -> BudgetCalculator.status(b) == com.example.myfunds.Calculation.CategoryStatus.OVER }
        }.map { it.category }
        val insights = mutableListOf<String>()
        over.forEach { insights += "$it spending is above its planned category budget." }
        high.forEach { insights += "$it has used at least 80% of its allocated budget." }

        val historyAvailable = snapshot.spendingHistory.isNotEmpty()
        if (historyAvailable) {
            val totals = snapshot.spendingHistory.groupBy { it.category }
                .mapValues { entry -> entry.value.sumOf { it.amount.coerceAtLeast(0.0) } }
            totals.forEach { (category, amount) ->
                val budget = snapshot.budgets.firstOrNull { it.category.equals(category, true) }
                if (budget != null && budget.budgeted > 0.0 && amount > budget.budgeted) {
                    insights += "Recorded transactions for $category exceed its current allocation."
                }
            }
        } else {
            insights += "Historical transaction records are not connected yet; long-term spending trends cannot be determined."
        }
        if (insights.isEmpty()) insights += "No category budget warning was detected from the currently available data."
        return SpendingPattern(historyAvailable, insights.distinct(), over, high)
    }
}
