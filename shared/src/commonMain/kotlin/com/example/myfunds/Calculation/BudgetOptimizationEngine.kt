package com.example.myfunds.Calculation.AI

import com.example.myfunds.Models.AI.BudgetOptimization
import com.example.myfunds.Models.AI.BudgetTransferSuggestion
import com.example.myfunds.Models.AI.FinancialSnapshot
import com.example.myfunds.Models.PurchaseCheckResult

/** This file is AI-generated. (AI-Level-Up)
 * By: Youana*/

/** Produces suggestions only; it never changes or saves the user's budget. */
class BudgetOptimizationEngine {
    fun optimize(snapshot: FinancialSnapshot): BudgetOptimization {
        val target = when (val purchase = snapshot.purchase) {
            is PurchaseCheckResult.CategoryBudgetExceed -> purchase.categoryName
            else -> null
        }
        if (target == null) return BudgetOptimization(emptyList(), "No category reallocation is needed for this purchase result.")

        val targetBudget = snapshot.budgets.firstOrNull { it.category.equals(target, true) }
            ?: return BudgetOptimization(emptyList(), "The selected category allocation is unavailable.")
        val shortfall = (when (val p = snapshot.purchase) {
            is PurchaseCheckResult.CategoryBudgetExceed -> p.amountOverCategoryBudget
            else -> 0.0
        }).coerceAtLeast(0.0)
        var remainingNeed = shortfall
        val suggestions = mutableListOf<BudgetTransferSuggestion>()
        val donors = snapshot.budgets.filter { !it.category.equals(target, true) }
            .sortedByDescending { it.budgeted - it.spent }
        for (donor in donors) {
            if (remainingNeed <= 0.005) break
            val rule = snapshot.allocationRules.entries.firstOrNull { it.key.equals(donor.category, true) }?.value
            if (rule?.locked == true) continue
            val minimum = (rule?.minimumRemaining ?: 0.0).coerceAtLeast(0.0)
            val surplus = (donor.budgeted - donor.spent - minimum).coerceAtLeast(0.0)
            val amount = minOf(surplus, remainingNeed)
            if (amount > 0.005) {
                suggestions += BudgetTransferSuggestion(
                    donor.category, targetBudget.category, amount,
                    "This is an optional reallocation from unused ${donor.category} funds. Review your priorities before changing budgets."
                )
                remainingNeed -= amount
            }
        }
        val explanation = if (suggestions.isEmpty()) {
            "No safe reallocation was identified. Locked categories and minimum remaining allocations are respected when provided."
        } else if (remainingNeed > 0.005) {
            "These suggestions cover part of the category shortfall. They do not fully fund the purchase."
        } else {
            "A possible reallocation could cover the category shortfall. No budget has been changed automatically."
        }
        return BudgetOptimization(suggestions, explanation)
    }
}
