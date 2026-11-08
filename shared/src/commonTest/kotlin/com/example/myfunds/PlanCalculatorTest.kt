package com.example.myfunds

import com.example.myfunds.Calculation.PlanCalculator
import com.example.myfunds.Models.FixedExpense
import com.example.myfunds.Models.MonthlyPlan
import kotlinx.datetime.LocalDate
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class PlanCalculatorTest {
    private val today = LocalDate(2026, 11, 5)

    // income 2000, fixed 850, savings 200 -> available 1150, flexible 950
    private fun plan(
        income: Double = 2000.0,
        savings: Double = 200.0,
        payday: LocalDate = LocalDate(2026, 11, 15),
        fixed: List<FixedExpense> =
            listOf(
            FixedExpense("Rent", 800.0),
            FixedExpense("Phone", 50.0),
        ),
    ) = MonthlyPlan(income, payday, savings, fixed)

    private fun assertMoney(expected: Double, actual: Double) =
        assertEquals(
            expected, actual, 0.001
        )

    @Test
    fun formulasAreCorrect() {
        val s = PlanCalculator.summarize(plan(), recordedSpending = 150.0, today = today)
        assertMoney(850.0, s.fixedExpensesTotal)
        assertMoney(1150.0, s.availableBalance)
        assertMoney(950.0, s.flexibleSpending)
        assertMoney(800.0, s.remainingBudget)
        assertEquals(10, s.daysUntilPayday)
        assertMoney(80.0, s.safeToSpendToday)
        assertFalse(s.isOverBudget)
        assertFalse(s.isOverCommitted)
    }

    @Test
    fun safeToSpendNeverBelowZero() {
        val s = PlanCalculator.summarize(plan(), recordedSpending = 1200.0, today = today)
        assertMoney(-250.0, s.remainingBudget)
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
        val s = PlanCalculator.summarize(plan(), recordedSpending = 950.0, today = today)
        assertMoney(0.0, s.remainingBudget)
        assertFalse(s.isOverBudget)
    }

    @Test
    fun overCommittedPlanIsFlagged() {
        val s = PlanCalculator.summarize(plan(income = 800.0), 0.0, today)
        assertTrue(s.isOverCommitted)
        assertTrue(s.isOverBudget)
        assertMoney(0.0, s.safeToSpendToday)
    }

    @Test
    fun validPlanHasNoErrors() {
        assertTrue(PlanCalculator.validate(plan()).isEmpty())
    }

    @Test
    fun savingsEqualToAvailableBalanceIsAllowed() {
        assertTrue(PlanCalculator.validate(plan(savings = 1150.0)).isEmpty())
    }

    @Test
    fun savingsAboveAvailableBalanceIsRejected() {
        val errors = PlanCalculator.validate(plan(savings = 1150.01))
        assertEquals(1, errors.size)
    }

    @Test
    fun negativeAmountsAreRejected() {
        assertTrue(PlanCalculator.validate(plan(income = -1.0)).isNotEmpty())
        assertTrue(PlanCalculator.validate(plan(savings = -1.0)).isNotEmpty())
        assertTrue(
            PlanCalculator.validate(plan(fixed = listOf(FixedExpense("Rent", -5.0)))).isNotEmpty()
        )
    }

    @Test
    fun fixedExpenseNeedsAName() {
        val errors = PlanCalculator.validate(plan(fixed = listOf(FixedExpense("  ", 10.0))))
        assertEquals(1, errors.size)
    }
}