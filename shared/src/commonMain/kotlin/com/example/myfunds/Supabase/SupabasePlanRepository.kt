package com.example.myfunds.Supabase

import com.example.myfunds.Models.FixedExpense
import com.example.myfunds.Models.MonthlyPlan
import com.example.myfunds.Repositories.PlanRepository
import io.github.jan.supabase.postgrest.from
import kotlinx.datetime.LocalDate
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// No default values on the nullable fields on purpose: they are always sent,
// so clearing an estimate really sets the column back to null.
@Serializable
private data class PlanRow(
    @SerialName("user_id") val userId: String,
    val income: Double,
    val payday: String,
    @SerialName("savings_goal") val savingsGoal: Double,
    @SerialName("groceries_estimate") val groceriesEstimate: Double?,
    @SerialName("entertainment_estimate") val entertainmentEstimate: Double?,
)

@Serializable
private data class FixedExpenseRow(
    @SerialName("user_id") val userId: String,
    val name: String,
    val amount: Double,
)

/** Stores the signed-in user's plan in Supabase. Row Level Security limits every query to that user. */
class SupabasePlanRepository : PlanRepository {

    private val db get() = SupabaseProvider.client

    override suspend fun getPlan(): MonthlyPlan? {
        val userId = AuthRepository.currentUserId() ?: return null

        val plan = db.from("monthly_plans")
            .select { filter { eq("user_id", userId) } }
            .decodeSingleOrNull<PlanRow>() ?: return null

        val expenses = db.from("fixed_expenses")
            .select { filter { eq("user_id", userId) } }
            .decodeList<FixedExpenseRow>()

        return MonthlyPlan(
            income = plan.income,
            payday = LocalDate.parse(plan.payday),
            savingsGoal = plan.savingsGoal,
            fixedExpenses = expenses.map { FixedExpense(it.name, it.amount) },
            groceriesEstimate = plan.groceriesEstimate,
            entertainmentEstimate = plan.entertainmentEstimate,
        )
    }

    override suspend fun savePlan(plan: MonthlyPlan) {
        val userId = AuthRepository.currentUserId()
            ?: throw IllegalStateException("You must be signed in to save your plan.")

        // One plan per user: upsert on the primary key (user_id), so no duplicates.
        db.from("monthly_plans").upsert(
            PlanRow(
                userId = userId,
                income = plan.income,
                payday = plan.payday.toString(),
                savingsGoal = plan.savingsGoal,
                groceriesEstimate = plan.groceriesEstimate,
                entertainmentEstimate = plan.entertainmentEstimate,
            )
        )

        // Replace the fixed expenses so editing never double-counts.
        db.from("fixed_expenses").delete { filter { eq("user_id", userId) } }
        if (plan.fixedExpenses.isNotEmpty()) {
            db.from("fixed_expenses").insert(
                plan.fixedExpenses.map { FixedExpenseRow(userId, it.name, it.amount) }
            )
        }
    }
}