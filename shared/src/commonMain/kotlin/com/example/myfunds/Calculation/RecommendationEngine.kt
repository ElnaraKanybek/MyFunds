package com.example.myfunds.Calculation.AI

import com.example.myfunds.Models.AI.FinancialSnapshot
import com.example.myfunds.Models.AI.FinancialRisk
import com.example.myfunds.Models.AI.RecommendationPriority
import com.example.myfunds.Models.AI.SmartRecommendation
import com.example.myfunds.Models.PurchaseCheckResult

/** This file is AI-generated. (AI-Level-Up)
 * By: Youana*/

class RecommendationEngine {
    fun recommend(snapshot: FinancialSnapshot, risk: FinancialRisk): SmartRecommendation {
        return when (val purchase = snapshot.purchase) {
            is PurchaseCheckResult.AffordableItem -> {
                if (purchase.status == PurchaseCheckResult.Status.TIGHT || risk.score >= 25) {
                    SmartRecommendation(
                        title = "Affordable, but be cautious",
                        message = "The purchase fits the current limits, but it may leave less room for unexpected expenses. Check your remaining category budget and savings plan.",
                        priority = RecommendationPriority.MEDIUM,
                        alternatives = listOf("Wait until your next payday and recheck your available spending.", "Compare prices or choose a lower-cost option."),
                        financialTip = "Try to keep optional purchases within today's safe-to-spend amount."
                    )
                } else {
                    SmartRecommendation(
                        title = "This purchase fits your plan",
                        message = "The purchase is within your available spending and selected category allocation. Make sure it remains a priority.",
                        priority = RecommendationPriority.LOW,
                        alternatives = listOf("Compare prices before buying.", "Keep the planned savings amount untouched."),
                        financialTip = "Continue tracking your category spending after the purchase."
                    )
                }
            }
            is PurchaseCheckResult.UnaffordableItem -> SmartRecommendation(
                title = "Wait before purchasing",
                message = "The item exceeds your available spending by ${purchase.overBudget}. Buying it now would put your plan under pressure.",
                priority = RecommendationPriority.HIGH,
                alternatives = listOf("Save toward the ${purchase.itemName} and check again later.", "Look for a less expensive alternative.", "Reduce optional spending only if doing so does not affect essential expenses."),
                financialTip = "Set aside a realistic amount regularly without using money reserved for bills or savings."
            )
            is PurchaseCheckResult.CategoryBudgetExceed -> SmartRecommendation(
                title = "Review your category budget",
                message = "The purchase exceeds the remaining ${purchase.categoryName} allocation by ${purchase.amountOverCategoryBudget}. Your overall spending may still be sufficient, but this category is over its limit for this purchase.",
                priority = RecommendationPriority.HIGH,
                alternatives = listOf("Wait until more money is available in ${purchase.categoryName}.", "Compare lower-priced options.", "Review whether another category has genuinely unused funds."),
                financialTip = "Avoid moving money away from essential or locked categories to fund an optional purchase."
            )
            else -> SmartRecommendation(
                title = "Analysis unavailable",
                message = "Complete the required purchase and financial information to receive a recommendation.",
                priority = RecommendationPriority.LOW,
                alternatives = emptyList(),
                financialTip = "Keep your monthly plan and category budgets up to date."
            )
        }
    }
}
