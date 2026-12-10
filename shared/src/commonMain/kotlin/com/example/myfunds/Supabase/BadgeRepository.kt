/*
 * Owner: Elnara Kanybek
 * AI Level Up feature: No-Spend Challenge
 * AI usage: 100% (code generated with AI)
 */

package com.example.myfunds.Supabase

import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.from
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
private data class BadgeRow(
    @SerialName("user_id") val userId: String,
    @SerialName("badge_id") val badgeId: String,
)

/**
 * The badges the signed-in user has earned (table user_badges).
 * Row Level Security makes every query return only that user's rows.
 */
object BadgeRepository {
    private val db get() = SupabaseProvider.client

    private fun requireUserId() =
        db.auth.currentUserOrNull()?.id ?: throw IllegalStateException("You must be signed in.")

    /** Ids of the badges this user has earned. */
    suspend fun loadEarned(): Set<String> {
        val userId = requireUserId()
        return db.from("user_badges")
            .select { filter { eq("user_id", userId) } }
            .decodeList<BadgeRow>()
            .mapTo(mutableSetOf()) { it.badgeId }
    }

    /** Saves new badges. A badge the user already has is skipped, so there are never duplicates. */
    suspend fun award(badgeIds: Collection<String>) {
        if (badgeIds.isEmpty()) return
        val userId = requireUserId()
        db.from("user_badges").upsert(badgeIds.distinct().map { BadgeRow(userId, it) }) {
            onConflict = "user_id,badge_id"
            ignoreDuplicates = true
        }
    }
}
