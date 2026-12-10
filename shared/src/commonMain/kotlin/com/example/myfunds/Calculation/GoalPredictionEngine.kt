package com.example.myfunds.Calculation.AI

import com.example.myfunds.Models.AI.FinancialSnapshot
import com.example.myfunds.Models.AI.GoalPrediction
import com.example.myfunds.Models.AI.GoalStatus

/** This file is AI-generated. (AI-Level-Up)
 * By: Youana*/

class GoalPredictionEngine {
    fun predict(snapshot: FinancialSnapshot): GoalPrediction {
        val goals = snapshot.savingsGoals.map { goal ->
            val remaining = (goal.targetAmount - goal.currentAmount).coerceAtLeast(0.0)
            val monthlyNeeded = goal.monthlyContribution
            val requiredMonthly = if (goal.monthsRemaining != null && goal.monthsRemaining > 0)
                remaining / goal.monthsRemaining else null
            val onTrack = when {
                remaining <= 0.0 -> true
                requiredMonthly == null -> null
                else -> monthlyNeeded >= requiredMonthly
            }
            GoalStatus(
                goalName = goal.name,
                progressPercent = if (goal.targetAmount <= 0.0) 0.0 else (goal.currentAmount / goal.targetAmount * 100.0).coerceIn(0.0, 100.0),
                onTrack = onTrack,
                explanation = when {
                    remaining <= 0.0 -> "This goal has reached its target."
                    requiredMonthly == null -> "Provide the number of months remaining to estimate whether this goal can be reached on time."
                    monthlyNeeded <= 0.0 -> "A planned monthly contribution is needed to assess this goal."
                    onTrack == true -> "Your planned monthly contribution meets the estimated amount needed to reach this goal."
                    else -> "Your planned monthly contribution is below the estimated amount needed to reach this goal."
                }
            )
        }
        val monthlyAssessment = when {
            snapshot.summary.isOverCommitted -> "Your monthly savings target is higher than your income. Review the target before making optional purchases."
            snapshot.summary.savingsGoal > 0.0 -> "Your monthly savings target is included in the flexible-spending calculation. Keep that amount reserved."
            else -> "No monthly savings target is currently set. Consider adding one to support future goals."
        }
        return GoalPrediction(snapshot.savingsGoals.isNotEmpty(), goals, monthlyAssessment)
    }
}
