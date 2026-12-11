/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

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

    fun parse(
        income: String,
        payday: String,
        savings: String,
    ): PlanFormResult {
        val errors = mutableListOf<String>()

        val incomeValue = parseAmount(income)
        if (incomeValue == null) errors += "Income must be a valid number."

        val savingsValue = parseAmount(savings)
        if (savingsValue == null) errors += "Savings goal must be a valid number."

        val paydayValue = parseDate(payday)
        if (paydayValue == null) errors += "Choose your next payday."

        if (errors.isNotEmpty()) return PlanFormResult(null, errors)

        val plan = MonthlyPlan(
            income = incomeValue!!,
            payday = paydayValue!!,
            savingsGoal = savingsValue!!,
        )
        val validationErrors = PlanCalculator.validate(plan)
        return if (validationErrors.isEmpty()) PlanFormResult(plan, emptyList())
        else PlanFormResult(null, validationErrors)
    }
}