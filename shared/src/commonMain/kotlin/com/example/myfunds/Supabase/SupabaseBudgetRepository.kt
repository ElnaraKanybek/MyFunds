package com.example.myfunds.Supabase

import com.example.myfunds.Models.CategoryBudget
import com.example.myfunds.Repositories.BudgetRepository
import io.github.jan.supabase.postgrest.from
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// One row of the category_budgets table (one row per user per category)
@Serializable
private data class BudgetRow(
    @SerialName("user_id") val userId: String,
    val category: String,
    val budgeted: Double,
    val spent: Double,
    val locked: Boolean,
)

/** Stores the signed-in user's category budgets in Supabase. Row Level Security limits every query to that user. */
class SupabaseBudgetRepository : BudgetRepository {

    private val db get() = SupabaseProvider.client

    override suspend fun getBudgets(): List<CategoryBudget> {
        val userId = AuthRepository.currentUserId() ?: return emptyList()

        val rows = db.from("category_budgets")
            .select { filter { eq("user_id", userId) } }
            .decodeList<BudgetRow>()

        return rows.map { CategoryBudget(it.category, it.budgeted, it.spent, it.locked) }
    }

    override suspend fun saveBudgets(budgets: List<CategoryBudget>) {
        val userId = AuthRepository.currentUserId()
            ?: throw IllegalStateException("You must be signed in to save your budget.")

        // The primary key is (user_id, category), so upsert updates the existing rows
        // instead of adding duplicates.
        val rows = budgets.map { BudgetRow(userId, it.category, it.budgeted, it.spent, it.locked) }
        db.from("category_budgets").upsert(rows)
    }
}
