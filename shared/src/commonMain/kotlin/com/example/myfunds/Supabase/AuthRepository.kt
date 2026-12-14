/*
 * Owner: Elnara Kanybek
 * AI usage: 100% (backend/database setup, code generated with AI)
 */

package com.example.myfunds.Supabase

import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

/** Registration, sign-in and sign-out. Screens call this, never Supabase directly. */
object AuthRepository {
    private val auth get() = SupabaseProvider.client.auth

    /** Waits until a saved session (if any) has been loaded from storage. */
    suspend fun awaitReady() = auth.awaitInitialization()

    suspend fun register(name: String, email: String, password: String) {
        auth.signUpWith(Email) {
            this.email = email
            this.password = password
            data = buildJsonObject { put("name", name) } // the DB trigger copies this into profiles
        }
    }

    suspend fun login(email: String, password: String) {
        auth.signInWith(Email) {
            this.email = email
            this.password = password
        }
    }

    suspend fun logout() = auth.signOut()

    fun currentUserId(): String? = auth.currentUserOrNull()?.id

    fun isSignedIn(): Boolean = currentUserId() != null
}