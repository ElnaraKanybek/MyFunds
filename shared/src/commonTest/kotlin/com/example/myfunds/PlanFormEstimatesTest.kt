package com.example.myfunds

import com.example.myfunds.Calculation.PlanFormParser
import com.example.myfunds.Utils.formatMoneyCompact
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class PlanFormEstimatesTest {

    @Test
    fun blankEstimatesAreNull() {
        val plan = assertNotNull(PlanFormParser.parse("2000", "2026-11-15", "200").plan)
        assertNull(plan.groceriesEstimate)
        assertNull(plan.entertainmentEstimate)
    }

    @Test
    fun validEstimatesAreParsed() {
        val plan = assertNotNull(PlanFormParser.parse("2000", "2026-11-15", "200", "220", "91,5").plan)
        assertEquals(220.0, plan.groceriesEstimate)
        assertEquals(91.5, plan.entertainmentEstimate)
    }

    @Test
    fun invalidOrNegativeEstimatesBlockSaving() {
        assertNull(PlanFormParser.parse("2000", "2026-11-15", "200", "abc", "").plan)
        val negative = PlanFormParser.parse("2000", "2026-11-15", "200", "", "-5")
        assertNull(negative.plan)
        assertTrue(negative.errors.isNotEmpty())
    }

    @Test
    fun compactMoneyDropsZeroCents() {
        assertEquals("\$311", formatMoneyCompact(311.0))
        assertEquals("\$311.50", formatMoneyCompact(311.5))
        assertEquals("-\$50", formatMoneyCompact(-50.0))
    }
}