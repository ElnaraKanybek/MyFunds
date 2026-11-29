package com.example.myfunds.Supabase

import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.storage.storage
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

data class UserProfile(
    val name: String,
    val email: String,
    val phone: String,
    val avatarPath: String? = null,
)

@Serializable
private data class ProfileReadRow(
    val id: String,
    val name: String,
    val phone: String?,
    @SerialName("avatar_path") val avatarPath: String?,
)

// No default on phone on purpose: a cleared phone is sent as null.
// The avatar path is NOT part of this row, so saving name/phone never touches the photo.
@Serializable
private data class ProfileWriteRow(
    val id: String,
    val name: String,
    val phone: String?,
)

// No default on purpose: null (photo removed) must be sent.
@Serializable
private data class AvatarUpdate(
    @SerialName("avatar_path") val avatarPath: String?,
)

/**
 * The signed-in user's profile: name, phone and photo path live in the profiles table,
 * the photo file lives in the private "avatars" bucket, and the email lives on the
 * Supabase account and is read-only (it is the login).
 */
object ProfileRepository {
    private const val AVATAR_BUCKET = "avatars"

    private val db get() = SupabaseProvider.client
    private val auth get() = db.auth
    private val bucket get() = db.storage.from(AVATAR_BUCKET)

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
            avatarPath = row?.avatarPath,
        )
    }

    /** Saves name and phone. The photo is left untouched. */
    suspend fun save(name: String, phone: String): UserProfile {
        val user = requireUser()

        db.from("profiles").upsert(
            ProfileWriteRow(user.id, name.trim(), phone.trim().ifBlank { null })
        )

        return UserProfile(name.trim(), user.email.orEmpty(), phone.trim())
    }

    // ------------------------------------------------------------ Photo

    /** Uploads the photo (replacing the old one) and returns its storage path. */
    suspend fun saveAvatar(jpegBytes: ByteArray): String {
        val user = requireUser()
        val path = "${user.id}/avatar.jpg" // the folder name must be the user's id (security policy)

        bucket.upload(path, jpegBytes) { upsert = true }
        db.from("profiles").update(AvatarUpdate(path)) { filter { eq("id", user.id) } }
        return path
    }

    suspend fun loadAvatar(path: String): ByteArray = bucket.downloadAuthenticated(path)

    suspend fun removeAvatar(path: String) {
        val user = requireUser()
        bucket.delete(path)
        db.from("profiles").update(AvatarUpdate(null)) { filter { eq("id", user.id) } }
    }
}