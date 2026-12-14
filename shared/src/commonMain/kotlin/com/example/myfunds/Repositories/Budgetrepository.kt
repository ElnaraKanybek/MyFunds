package com.example.myfunds.Repositories

import com.example.myfunds.Models.CategoryBudget
import com.example.myfunds.Supabase.SupabaseBudgetRepository

/** Where the category budgets and recorded spending are stored. */
interface BudgetRepository {
    suspend fun getBudgets(): List<CategoryBudget>

    /** Overwrites the saved budgets (never adds a second copy). */
    suspend fun saveBudgets(budgets: List<CategoryBudget>)
}

// Only for tests or when Supabase is not available: data is lost when the app closes.
class InMemoryBudgetRepository : BudgetRepository {
    private var budgets: List<CategoryBudget> = emptyList()
    override suspend fun getBudgets(): List<CategoryBudget> = budgets
    override suspend fun saveBudgets(budgets: List<CategoryBudget>) { this.budgets = budgets }
}

object BudgetRepositoryProvider {
    val repository: BudgetRepository = SupabaseBudgetRepository()
}