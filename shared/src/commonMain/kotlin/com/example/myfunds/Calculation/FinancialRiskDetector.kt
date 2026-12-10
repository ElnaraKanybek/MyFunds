package com.example.myfunds.Calculation.AI

import com.example.myfunds.Models.AI.FinancialSnapshot
import com.example.myfunds.Models.AI.FinancialRisk
import com.example.myfunds.Models.AI.RiskLevel
import com.example.myfunds.Models.PurchaseCheckResult

/** This file is AI-generated. (AI-Level-Up)
 * By: Youana*/

class FinancialRiskDetector {
    fun detect(snapshot: FinancialSnapshot): FinancialRisk {
        var score = 0
        val factors = mutableListOf<String>()
        if (snapshot.summary.isOverCommitted) {
            score += 40; factors += "Planned savings exceed the available income."
        }
        if (snapshot.summary.isOverBudget) {
            score += 35; factors += "Recorded spending exceeds flexible spending."
        }
        if (snapshot.budgets.any { it.budgeted > 0.0 && it.spent > it.budgeted }) {
            score += 25; factors += "At least one category is over its budget."
        } else if (snapshot.budgets.any { it.budgeted > 0.0 && it.spent / it.budgeted >= 0.90 }) {
            score += 15; factors += "At least one category is close to its budget limit."
        }
        when (val purchase = snapshot.purchase) {
            is PurchaseCheckResult.UnaffordableItem -> { score += 20; factors += "The selected purchase exceeds available spending." }
            is PurchaseCheckResult.CategoryBudgetExceed -> { score += 15; factors += "The selected purchase exceeds its category allocation." }
            is PurchaseCheckResult.AffordableItem -> if (purchase.status == PurchaseCheckResult.Status.TIGHT) {
                score += 10; factors += "The purchase is affordable but exceeds today's safe-to-spend amount."
            }
            else -> Unit
        }
        score = score.coerceIn(0, 100)
        val level = when {
            score >= 50 -> RiskLevel.HIGH
            score >= 15 -> RiskLevel.MODERATE
            else -> RiskLevel.LOW
        }
        if (factors.isEmpty()) factors += "No major risk indicator was detected in the available information."
        return FinancialRisk(score, level, factors)
    }
}
