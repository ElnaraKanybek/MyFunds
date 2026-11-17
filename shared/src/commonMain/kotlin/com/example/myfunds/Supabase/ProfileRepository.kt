package com.example.myfunds.Supabase


import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.from
import kotlinx.serialization.Serializable

data class UserProfile(val name: String, val email: String, val phone: String)

enum class EmailChange { NONE, UPDATED, PENDING_CONFIRMATION }

data class SaveResult(val profile: UserProfile, val emailChange: EmailChange)

// No default on phone on purpose: a cleared phone is sent as null.
@Serializable
private data class ProfileRow(
    val id: String,
    val name: String,
    val phone: String?,
)

/**
 * The signed-in user's profile: name and phone live in the profiles table,
 * the email lives on the Supabase account.
 */
object ProfileRepository {
    private val db get() = SupabaseProvider.client
    private val auth get() = db.auth

    suspend fun load(): UserProfile {
        val user = auth.currentUserOrNull()
            ?: throw IllegalStateException("You must be signed in.")

        val row = db.from("profiles")
            .select { filter { eq("id", user.id) } }
            .decodeSingleOrNull<ProfileRow>()

        return UserProfile(
            name = row?.name.orEmpty(),
            email = user.email.orEmpty(),
            phone = row?.phone.orEmpty(),
        )
    }

    suspend fun save(name: String, email: String, phone: String): SaveResult {
        val user = auth.currentUserOrNull()
            ?: throw IllegalStateException("You must be signed in.")

        db.from("profiles").upsert(
            ProfileRow(user.id, name.trim(), phone.trim().ifBlank { null })
        )

        var change = EmailChange.NONE
        val newEmail = email.trim()
        if (!newEmail.equals(user.email.orEmpty(), ignoreCase = true)) {
            auth.updateUser { this.email = newEmail }
            val current = auth.currentUserOrNull()?.email.orEmpty()
            change = if (current.equals(newEmail, ignoreCase = true)) EmailChange.UPDATED
            else EmailChange.PENDING_CONFIRMATION
        }

        val shownEmail = auth.currentUserOrNull()?.email ?: user.email.orEmpty()
        return SaveResult(UserProfile(name.trim(), shownEmail, phone.trim()), change)
    }
}