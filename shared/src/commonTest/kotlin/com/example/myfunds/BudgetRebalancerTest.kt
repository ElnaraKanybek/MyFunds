package com.example.myfunds

import com.example.myfunds.Calculation.BudgetRebalancer
import com.example.myfunds.Models.CategoryBudget
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class BudgetRebalancerTest {
//AI MARIYA
    private fun total(list: List<CategoryBudget>) = list.sumOf { it.budgeted }

    @Test
    fun nothingOverMeansNoChanges() {
        val budgets = listOf(CategoryBudget("Food", 100.0, 20.0), CategoryBudget("Bills", 100.0, 50.0))
        val result = BudgetRebalancer.rebalance(budgets, flexibleSpending = 200.0)
        assertTrue(result.changes.isEmpty())
    }

    @Test
    fun overageIsCoveredByUnlockedCategories() {
        val budgets = listOf(
            CategoryBudget("Food", 100.0, 120.0),      // over by 20
            CategoryBudget("School", 100.0, 0.0)       // room: 100 - 50 = 50
        )
        val result = BudgetRebalancer.rebalance(budgets, flexibleSpending = 200.0)
        assertEquals(120.0, result.proposed[0].budgeted, 0.001)
        assertEquals(80.0, result.proposed[1].budgeted, 0.001)
        assertEquals(0.0, result.shortBy, 0.001)
        assertEquals(200.0, total(result.proposed), 0.001)   // the total never changes
    }

    @Test
    fun unassignedMoneyIsUsedFirst() {
        val budgets = listOf(CategoryBudget("Food", 100.0, 120.0), CategoryBudget("School", 100.0, 0.0))
        val result = BudgetRebalancer.rebalance(budgets, flexibleSpending = 230.0)   // 30 unassigned
        assertEquals(120.0, result.proposed[0].budgeted, 0.001)
        assertEquals(100.0, result.proposed[1].budgeted, 0.001)   // School is not touched
    }

    @Test
    fun lockedCategoriesAreNeverChanged() {
        val budgets = listOf(
            CategoryBudget("Food", 100.0, 120.0),
            CategoryBudget("School", 100.0, 0.0, locked = true)
        )
        val result = BudgetRebalancer.rebalance(budgets, flexibleSpending = 200.0)
        assertEquals(100.0, result.proposed[1].budgeted, 0.001)
        assertEquals(20.0, result.shortBy, 0.001)
    }

    @Test
    fun neverGoesBelowSpentOrFloor() {
        val budgets = listOf(
            CategoryBudget("Food", 100.0, 300.0),
            CategoryBudget("School", 100.0, 80.0)      // room: 100 - max(80, 50) = 20
        )
        val result = BudgetRebalancer.rebalance(budgets, flexibleSpending = 200.0)
        assertEquals(80.0, result.proposed[1].budgeted, 0.001)
        assertTrue(result.shortBy > 0.0)                 // unreachable: tells the user
    }

    @Test
    fun roundingKeepsEveryCent() {
        val budgets = listOf(
            CategoryBudget("Food", 100.0, 110.0),
            CategoryBudget("School", 100.0, 0.0),
            CategoryBudget("Bills", 100.0, 0.0),
            CategoryBudget("Shopping", 100.0, 0.0)
        )
        val result = BudgetRebalancer.rebalance(budgets, flexibleSpending = 400.0)
        assertEquals(400.0, total(result.proposed), 0.0001)
    }
}
