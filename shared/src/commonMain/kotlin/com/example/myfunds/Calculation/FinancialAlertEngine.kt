package com.example.myfunds.Calculation.AI

import com.example.myfunds.Models.AI.FinancialAlert
import com.example.myfunds.Models.AI.FinancialSnapshot
import com.example.myfunds.Models.AI.RiskLevel
import com.example.myfunds.Models.PurchaseCheckResult

/** This file is AI-generated. (AI-Level-Up)
 * By: Youana*/

class FinancialAlertEngine {
    fun generate(snapshot: FinancialSnapshot): List<FinancialAlert> {
        val alerts = mutableListOf<FinancialAlert>()
        if (snapshot.summary.isOverBudget) alerts += FinancialAlert(
            "Overall spending is over budget", "Recorded spending is greater than the flexible amount in your plan.", RiskLevel.HIGH,
            "Pause optional purchases and review recent expenses."
        )
        snapshot.budgets.filter { it.budgeted > 0.0 && it.spent > it.budgeted }.forEach {
            alerts += FinancialAlert("${it.category} budget exceeded", "This category has exceeded its planned allocation.", RiskLevel.HIGH,
                "Review this category's transactions and adjust future spending.")
        }
        snapshot.budgets.filter { it.budgeted > 0.0 && it.spent >= it.budgeted * 0.90 && it.spent <= it.budgeted }.forEach {
            alerts += FinancialAlert("${it.category} budget nearly used", "At least 90% of this category's allocation has been used.", RiskLevel.MODERATE,
                "Check remaining planned expenses before spending more in this category.")
        }
        when (snapshot.purchase) {
            is PurchaseCheckResult.UnaffordableItem -> alerts += FinancialAlert(
                "Purchase exceeds available spending", "This item is currently above your available spending.", RiskLevel.HIGH,
                "Wait, save toward the item, or consider a lower-cost alternative."
            )
            is PurchaseCheckResult.CategoryBudgetExceed -> alerts += FinancialAlert(
                "Purchase exceeds category allocation", "This item does not fit the remaining category budget.", RiskLevel.MODERATE,
                "Review the category allocation before proceeding."
            )
            else -> Unit
        }
        if (snapshot.summary.isOverCommitted) alerts += FinancialAlert(
            "Savings target needs review", "Your monthly savings target is greater than your planned income.", RiskLevel.HIGH,
            "Review the monthly savings target and essential expenses."
        )
        return alerts.distinctBy { it.title }
    }
}
