package com.example.myfunds

import com.example.myfunds.Calculation.PlanFormParser
import com.example.myfunds.Utils.formatMoney
import com.example.myfunds.Utils.formatMoneyCompact
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class PlanFormParserTest {

    @Test
    fun validFormProducesPlan() {
        val r = PlanFormParser.parse("2000", "2026-11-15", "200,5")
        assertTrue(r.errors.isEmpty())
        val plan = assertNotNull(r.plan)
        assertEquals(2000.0, plan.income, 0.001)
        assertEquals(200.5, plan.savingsGoal, 0.001)
    }

    @Test
    fun invalidNumbersAndDateAreReported() {
        val r = PlanFormParser.parse("abc", "15/11/2026", "")
        assertNull(r.plan)
        assertEquals(3, r.errors.size)
    }

    @Test
    fun nanAndInfinityAreRejected() {
        assertNull(PlanFormParser.parseAmount("NaN"))
        assertNull(PlanFormParser.parseAmount("Infinity"))
    }

    @Test
    fun savingsAboveIncomeBlocksSaving() {
        assertNull(PlanFormParser.parse("1000", "2026-11-15", "1500").plan)
    }

    @Test
    fun negativeIncomeBlocksSaving() {
        assertNull(PlanFormParser.parse("-5", "2026-11-15", "0").plan)
    }

    @Test
    fun compactMoneyDropsZeroCents() {
        assertEquals("\$311", formatMoneyCompact(311.0))
        assertEquals("\$311.50", formatMoneyCompact(311.5))
        assertEquals("-\$50", formatMoneyCompact(-50.0))
    }

    @Test
    fun moneyFormatting() {
        assertEquals("\$12.50", formatMoney(12.5))
        assertEquals("-\$0.05", formatMoney(-0.05))
        assertEquals("\$950.00", formatMoney(950.0))
    }
}