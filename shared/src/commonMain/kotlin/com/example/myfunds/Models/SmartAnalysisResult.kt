package com.example.myfunds.Models.AI


/**
 * Defines the data models used by the MyFunds Smart Financial
 * Analysis feature.
 *
 * These models organize the information required to present
 * financial risk assessments, spending insights, budget
 * optimization suggestions, savings goal predictions,
 * recommendations, and financial alerts.
 *
 * RiskLevel represents the overall financial risk:
 * - LOW: Low financial risk.
 * - MODERATE: Moderate financial risk.
 * - HIGH: High financial risk.
 *
 * RecommendationPriority defines the priority of a financial
 * recommendation.
 *
 * SpendingPattern stores spending insights and identifies
 * categories with overspending or high budget utilization.
 *
 * FinancialRisk stores the calculated risk score, risk level,
 * and factors contributing to the assessment.
 *
 * BudgetTransferSuggestion represents a suggested transfer
 * between budget categories.
 *
 * BudgetOptimization groups budget transfer suggestions
 * and provides an explanation of the proposed adjustments.
 *
 * GoalStatus stores the progress and assessment of an
 * individual savings goal.
 *
 * GoalPrediction contains savings goal information and
 * a monthly savings assessment.
 *
 * SmartRecommendation contains a financial recommendation,
 * its priority, alternative actions, and a financial tip.
 *
 * FinancialAlert represents a financial warning and its
 * suggested corrective action.
 *
 * SmartAnalysisResult combines all analysis information into
 * one structured result for the Smart Analysis feature.
 *
 * AI Contribution: 100%.
 * These data models were generated with AI assistance as part
 * of the MyFunds AI Level-Up feature.
 *
 * They define the structure used to organize and transfer
 * financial analysis results between the SmartFinancialEngine
 * and the user interface.
 *
 * By:Youana
 */
enum class RiskLevel { LOW, MODERATE, HIGH }
enum class RecommendationPriority { HIGH, MEDIUM, LOW }

data class SpendingPattern(
    val dataAvailable: Boolean,
    val insights: List<String>,
    val overspendingCategories: List<String>,
    val highUtilizationCategories: List<String>
)

data class FinancialRisk(
    val score: Int,
    val level: RiskLevel,
    val factors: List<String>
)

data class BudgetTransferSuggestion(
    val fromCategory: String,
    val toCategory: String,
    val amount: Double,
    val explanation: String
)

data class BudgetOptimization(
    val suggestions: List<BudgetTransferSuggestion>,
    val explanation: String
)

data class GoalStatus(
    val goalName: String,
    val progressPercent: Double,
    val onTrack: Boolean?,
    val explanation: String
)

data class GoalPrediction(
    val dataAvailable: Boolean,
    val goals: List<GoalStatus>,
    val monthlySavingsAssessment: String
)

data class SmartRecommendation(
    val title: String,
    val message: String,
    val priority: RecommendationPriority,
    val alternatives: List<String>,
    val financialTip: String
)

data class FinancialAlert(
    val title: String,
    val message: String,
    val severity: RiskLevel,
    val suggestedAction: String
)

data class SmartAnalysisResult(
    val recommendation: SmartRecommendation,
    val risk: FinancialRisk,
    val spendingPattern: SpendingPattern,
    val budgetOptimization: BudgetOptimization,
    val goalPrediction: GoalPrediction,
    val alerts: List<FinancialAlert>,
    val analysisNotes: List<String>
)
