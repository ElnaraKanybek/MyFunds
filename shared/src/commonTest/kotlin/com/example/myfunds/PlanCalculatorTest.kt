package com.example.myfunds

import com.example.myfunds.Calculation.PlanCalculator
import com.example.myfunds.Models.MonthlyPlan
import kotlinx.datetime.LocalDate
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class PlanCalculatorTest {

    private val today = LocalDate(2026, 11, 5)

    // income 2000, savings 200 -> flexible 1800
    private fun plan(
        income: Double = 2000.0,
        savings: Double = 200.0,
        payday: LocalDate = LocalDate(2026, 11, 15),
    ) = MonthlyPlan(income, payday, savings)

    private fun assertMoney(expected: Double, actual: Double) =
        assertEquals(expected, actual, 0.001)

    @Test
    fun formulasAreCorrect() {
        val s = PlanCalculator.summarize(plan(), recordedSpending = 150.0, today = today)
        assertMoney(2000.0, s.plannedIncome)
        assertMoney(200.0, s.savingsGoal)
        assertMoney(1800.0, s.flexibleSpending)
        assertMoney(1650.0, s.remainingBudget)
        assertEquals(10, s.daysUntilPayday)
        assertMoney(165.0, s.safeToSpendToday)
        assertFalse(s.isOverBudget)
        assertFalse(s.isOverCommitted)
    }

    @Test
    fun safeToSpendNeverBelowZero() {
        val s = PlanCalculator.summarize(plan(), recordedSpending = 2000.0, today = today)
        assertMoney(-200.0, s.remainingBudget)
        assertMoney(0.0, s.safeToSpendToday)
        assertTrue(s.isOverBudget)
    }

    @Test
    fun paydayTodayOrPastCountsAsOneDay() {
        assertEquals(1, PlanCalculator.daysUntilPayday(today, today))
        assertEquals(1, PlanCalculator.daysUntilPayday(today, LocalDate(2026, 11, 1)))
    }

    @Test
    fun spendingExactlyFlexibleBudgetIsNotOverBudget() {
        val s = PlanCalculator.summarize(plan(), recordedSpending = 1800.0, today = today)
        assertMoney(0.0, s.remainingBudget)
        assertFalse(s.isOverBudget)
    }

    @Test
    fun savingsAboveIncomeIsOverCommitted() {
        val s = PlanCalculator.summarize(plan(income = 100.0, savings = 150.0), 0.0, today)
        assertTrue(s.isOverCommitted)
        assertTrue(s.isOverBudget)
        assertMoney(0.0, s.safeToSpendToday)
    }

    @Test
    fun validPlanHasNoErrors() {
        assertTrue(PlanCalculator.validate(plan()).isEmpty())
    }

    @Test
    fun savingsEqualToIncomeIsAllowed() {
        assertTrue(PlanCalculator.validate(plan(savings = 2000.0)).isEmpty())
    }

    @Test
    fun savingsAboveIncomeIsRejected() {
        assertEquals(1, PlanCalculator.validate(plan(savings = 2000.01)).size)
    }

    @Test
    fun negativeAmountsAreRejected() {
        assertTrue(PlanCalculator.validate(plan(income = -1.0)).isNotEmpty())
        assertTrue(PlanCalculator.validate(plan(savings = -1.0)).isNotEmpty())
    }
}