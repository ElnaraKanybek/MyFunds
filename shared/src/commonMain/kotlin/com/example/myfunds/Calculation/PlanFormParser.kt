package com.example.myfunds.Calculation

import com.example.myfunds.Models.MonthlyPlan
import kotlinx.datetime.LocalDate

data class PlanFormResult(val plan: MonthlyPlan?, val errors: List<String>)

/** Turns the raw text typed in the Monthly Setup form into a validated MonthlyPlan. */
object PlanFormParser {

    /** Accepts "12.5" and "12,5". Rejects blanks, NaN and Infinity. */
    fun parseAmount(text: String): Double? =
        text.trim().replace(',', '.').toDoubleOrNull()?.takeIf { it.isFinite() }

    private fun parseDate(text: String): LocalDate? =
        try {
            LocalDate.parse(text.trim())
        } catch (e: IllegalArgumentException) {
            null
        }

    /** Blank = not provided (null). Anything else must be a valid number. */
    private fun parseOptional(text: String, label: String, errors: MutableList<String>): Double? {
        if (text.isBlank()) return null
        val value = parseAmount(text)
        if (value == null) errors += "$label estimate must be a valid number."
        return value
    }

    fun parse(
        income: String,
        payday: String,
        savings: String,
        groceries: String = "",
        entertainment: String = "",
    ): PlanFormResult {
        val errors = mutableListOf<String>()

        val incomeValue = parseAmount(income)
        if (incomeValue == null) errors += "Income must be a valid number."

        val savingsValue = parseAmount(savings)
        if (savingsValue == null) errors += "Savings goal must be a valid number."

        val paydayValue = parseDate(payday)
        if (paydayValue == null) errors += "Choose your next payday."

        val groceriesValue = parseOptional(groceries, "Groceries", errors)
        val entertainmentValue = parseOptional(entertainment, "Entertainment", errors)

        if (errors.isNotEmpty()) return PlanFormResult(null, errors)

        val plan = MonthlyPlan(
            income = incomeValue!!,
            payday = paydayValue!!,
            savingsGoal = savingsValue!!,
            groceriesEstimate = groceriesValue,
            entertainmentEstimate = entertainmentValue,
        )
        val validationErrors = PlanCalculator.validate(plan)
        return if (validationErrors.isEmpty()) PlanFormResult(plan, emptyList())
        else PlanFormResult(null, validationErrors)
    }
}