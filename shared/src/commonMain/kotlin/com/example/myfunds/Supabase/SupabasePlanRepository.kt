/*
 * Owner: Elnara Kanybek
 * AI usage: 100% (backend/database setup, code generated with AI)
 */

package com.example.myfunds.Supabase

import com.example.myfunds.Models.MonthlyPlan
import com.example.myfunds.Repositories.PlanRepository
import io.github.jan.supabase.postgrest.from
import kotlinx.datetime.LocalDate
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
private data class PlanRow(
    @SerialName("user_id") val userId: String,
    val income: Double,
    val payday: String,
    @SerialName("savings_goal") val savingsGoal: Double,
)

/** Stores the signed-in user's plan in Supabase. Row Level Security limits every query to that user. */
class SupabasePlanRepository : PlanRepository {

    private val db get() = SupabaseProvider.client

    override suspend fun getPlan(): MonthlyPlan? {
        val userId = AuthRepository.currentUserId() ?: return null

        val plan = db.from("monthly_plans")
            .select { filter { eq("user_id", userId) } }
            .decodeSingleOrNull<PlanRow>() ?: return null

        return MonthlyPlan(
            income = plan.income,
            payday = LocalDate.parse(plan.payday),
            savingsGoal = plan.savingsGoal,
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
            )
        )
    }
}