/*
 * Owner: Elnara Kanybek
 * AI usage: 100% (backend/database setup, code generated with AI)
 */

package com.example.myfunds.Repositories

import com.example.myfunds.Models.MonthlyPlan
import com.example.myfunds.Supabase.SupabasePlanRepository

/**
 * Where the user's plan is stored. Screens only know this interface,
 * so the in-memory version can later be replaced by a Supabase one.
 */
interface PlanRepository {
    suspend fun getPlan(): MonthlyPlan?

    /** Overwrites the existing plan (never adds a second one). */
    suspend fun savePlan(plan: MonthlyPlan)
}

class InMemoryPlanRepository : PlanRepository {
    private var plan: MonthlyPlan? = null
    override suspend fun getPlan(): MonthlyPlan? = plan
    override suspend fun savePlan(plan: MonthlyPlan) { this.plan = plan }
}

/** Single shared instance for now. Swap the implementation here when Supabase is ready. */
object PlanRepositoryProvider {
    val repository: PlanRepository = SupabasePlanRepository()
}