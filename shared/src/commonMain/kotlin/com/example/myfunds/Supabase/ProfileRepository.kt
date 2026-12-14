/*
 * Owner: Elnara Kanybek
 * AI usage: 100% (backend/database setup, code generated with AI)
 */

package com.example.myfunds.Supabase

import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.from
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

data class UserProfile(
    val name: String,
    val email: String,
    val phone: String,
    val avatarUrl: String? = null,
    val currency: String = "CAD",
)

@Serializable
private data class ProfileReadRow(
    val id: String,
    val name: String,
    val phone: String?,
    @SerialName("avatar_url") val avatarUrl: String?,
    // Default so the app still works before the currency column is added.
    val currency: String? = null,
)

// No default on phone on purpose: a cleared phone is sent as null.
// The photo link is NOT part of this row, so saving name/phone never touches the photo.
@Serializable
private data class ProfileWriteRow(
    val id: String,
    val name: String,
    val phone: String?,
)

@Serializable
private data class CurrencyUpdate(val currency: String)

// No default on purpose: null (photo removed) must be sent.
@Serializable
private data class AvatarUpdate(
    @SerialName("avatar_url") val avatarUrl: String?,
)

/**
 * The signed-in user's profile: name, phone and photo link live in the profiles table,
 * the email lives on the Supabase account and is read-only (it is the login).
 */
object ProfileRepository {
    private val db get() = SupabaseProvider.client
    private val auth get() = db.auth

    private fun requireUser() =
        auth.currentUserOrNull() ?: throw IllegalStateException("You must be signed in.")

    suspend fun load(): UserProfile {
        val user = requireUser()

        val row = db.from("profiles")
            .select { filter { eq("id", user.id) } }
            .decodeSingleOrNull<ProfileReadRow>()

        return UserProfile(
            name = row?.name.orEmpty(),
            email = user.email.orEmpty(),
            phone = row?.phone.orEmpty(),
            avatarUrl = row?.avatarUrl,
            currency = row?.currency ?: "CAD",
        )
    }

    /** Saves name and phone. The photo link is left untouched. */
    suspend fun save(name: String, phone: String): UserProfile {
        val user = requireUser()

        db.from("profiles").upsert(
            ProfileWriteRow(user.id, name.trim(), phone.trim().ifBlank { null })
        )

        return UserProfile(name.trim(), user.email.orEmpty(), phone.trim())
    }

    /** Saves the link of the profile photo, or null to remove the photo. */
    suspend fun saveAvatarUrl(url: String?) {
        val user = requireUser()
        db.from("profiles").update(AvatarUpdate(url?.trim())) { filter { eq("id", user.id) } }
    }

    /** Saves the currency code (CAD, USD...) shown next to every amount. */
    suspend fun saveCurrency(code: String) {
        val user = requireUser()
        db.from("profiles").update(CurrencyUpdate(code)) { filter { eq("id", user.id) } }
    }
}