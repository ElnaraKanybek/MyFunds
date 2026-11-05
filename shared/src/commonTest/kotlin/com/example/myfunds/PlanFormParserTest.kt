package com.example.myfunds


import com.example.myfunds.Calculation.ExpenseRow
import com.example.myfunds.Calculation.PlanFormParser
import com.example.myfunds.Utils.formatMoney
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class PlanFormParserTest {

    private val rent = ExpenseRow(0, "Rent", "800")

    @Test
    fun validFormProducesPlan() {
        val r = PlanFormParser.parse("2000", "2026-11-15", "200", listOf(rent, ExpenseRow(1, "Phone", "50,5")))
        assertTrue(r.errors.isEmpty())
        val plan = assertNotNull(r.plan)
        assertEquals(2, plan.fixedExpenses.size)
        assertEquals(50.5, plan.fixedExpenses[1].amount, 0.001)
    }

    @Test
    fun blankRowsAreIgnored() {
        val r = PlanFormParser.parse("2000", "2026-11-15", "0", listOf(rent, ExpenseRow(1)))
        assertEquals(1, assertNotNull(r.plan).fixedExpenses.size)
    }

    @Test
    fun invalidNumbersAndDateAreReported() {
        val r = PlanFormParser.parse("abc", "15/11/2026", "", emptyList())
        assertNull(r.plan)
        assertEquals(3, r.errors.size)
    }

    @Test
    fun nanAndInfinityAreRejected() {
        assertNull(PlanFormParser.parseAmount("NaN"))
        assertNull(PlanFormParser.parseAmount("Infinity"))
    }

    @Test
    fun expenseWithAmountButNoNameIsRejected() {
        val r = PlanFormParser.parse("2000", "2026-11-15", "0", listOf(ExpenseRow(0, "", "20")))
        assertNull(r.plan)
        assertTrue(r.errors.isNotEmpty())
    }

    @Test
    fun savingsAboveAvailableBalanceBlocksSaving() {
        val r = PlanFormParser.parse("1000", "2026-11-15", "500", listOf(rent))
        assertNull(r.plan)
    }

    @Test
    fun moneyFormatting() {
        assertEquals("\$12.50", formatMoney(12.5))
        assertEquals("-\$0.05", formatMoney(-0.05))
        assertEquals("\$950.00", formatMoney(950.0))
    }
}