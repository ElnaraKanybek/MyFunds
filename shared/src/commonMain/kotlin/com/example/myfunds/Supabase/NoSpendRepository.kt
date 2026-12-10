/*
 * Owner: Elnara Kanybek
 * AI Level Up feature: No-Spend Challenge
 * AI usage: 100% (code generated with AI)
 */

package com.example.myfunds.Supabase

import com.example.myfunds.Models.DayMark
import com.example.myfunds.Models.NoSpendChallenge
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.from
import kotlinx.datetime.LocalDate
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
private data class ChallengeRow(
    val id: String,
    @SerialName("duration_days") val durationDays: Int,
    @SerialName("start_date") val startDate: String,
    val status: String,
)

@Serializable
private data class NewChallengeRow(
    @SerialName("user_id") val userId: String,
    @SerialName("duration_days") val durationDays: Int,
    @SerialName("start_date") val startDate: String,
    val status: String = "active",
)

@Serializable
private data class DayRow(
    @SerialName("challenge_id") val challengeId: String,
    @SerialName("user_id") val userId: String,
    @SerialName("day_number") val dayNumber: Int,
    val mark: String,
)

@Serializable
private data class StatusUpdate(val status: String)

/** Thrown when a day is marked a second time (the database refuses duplicates). */
class DayAlreadyMarkedException : Exception("Today is already marked.")

/**
 * Saves No-Spend Challenges (table no_spend_challenges) and their days (table no_spend_days).
 * Row Level Security makes every query see only the signed-in user's rows.
 */
object NoSpendRepository {
    private val db get() = SupabaseProvider.client

    private fun requireUserId() =
        db.auth.currentUserOrNull()?.id ?: throw IllegalStateException("You must be signed in.")

    /** The user's running challenge with its marked days, or null if none is running. */
    suspend fun loadActive(): NoSpendChallenge? {
        val userId = requireUserId()
        val row = db.from("no_spend_challenges")
            .select {
                filter {
                    eq("user_id", userId)
                    eq("status", "active")
                }
                limit(1)
            }
            .decodeList<ChallengeRow>()
            .firstOrNull() ?: return null

        val marks = db.from("no_spend_days")
            .select { filter { eq("challenge_id", row.id) } }
            .decodeList<DayRow>()
            .mapNotNull { day -> DayMark.fromId(day.mark)?.let { day.dayNumber to it } }
            .toMap()

        return NoSpendChallenge(row.id, row.durationDays, LocalDate.parse(row.startDate), marks)
    }

    /** Starts a challenge today. The database allows only one active challenge per user. */
    suspend fun start(durationDays: Int, today: LocalDate): NoSpendChallenge {
        val userId = requireUserId()
        val row = db.from("no_spend_challenges")
            .insert(NewChallengeRow(userId, durationDays, today.toString())) { select() }
            .decodeSingle<ChallengeRow>()
        return NoSpendChallenge(row.id, row.durationDays, LocalDate.parse(row.startDate))
    }

    /** Saves one day. Uses insert, not upsert, so a day can never be counted twice. */
    suspend fun markDay(challengeId: String, dayNumber: Int, mark: DayMark) {
        val userId = requireUserId()
        try {
            db.from("no_spend_days").insert(DayRow(challengeId, userId, dayNumber, mark.id))
        } catch (e: Exception) {
            if (e.message.orEmpty().contains("duplicate", ignoreCase = true)) throw DayAlreadyMarkedException()
            throw e
        }
    }

    /** Closes a challenge: "completed" when it reached the end, "ended" when the user stopped it. */
    suspend fun close(challengeId: String, completed: Boolean) {
        val status = if (completed) "completed" else "ended"
        db.from("no_spend_challenges").update(StatusUpdate(status)) { filter { eq("id", challengeId) } }
    }
}
