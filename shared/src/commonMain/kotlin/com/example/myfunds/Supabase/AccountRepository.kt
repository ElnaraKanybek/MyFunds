/*
 * Owner: Elnara Kanybek
 * AI usage: 100% (backend/database setup, code generated with AI)
 */

package com.example.myfunds.Supabase

import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import io.github.jan.supabase.exceptions.RestException
import io.github.jan.supabase.postgrest.postgrest

/** Thrown when the current password typed in Change Password is wrong. */
class WrongPasswordException : Exception("Current password is incorrect.")

/** Account Settings actions: change password and delete account. */
object AccountRepository {
    private val db get() = SupabaseProvider.client
    private val auth get() = db.auth

    /**
     * Checks the current password by signing in again with it, then sets the new one.
     * Signing in again also gives a fresh session, which Supabase wants before a password change.
     */
    suspend fun changePassword(currentPassword: String, newPassword: String) {
        val email = auth.currentUserOrNull()?.email
            ?: throw IllegalStateException("You must be signed in.")
        try {
            auth.signInWith(Email) {
                this.email = email
                this.password = currentPassword
            }
        } catch (e: RestException) {
            throw WrongPasswordException()
        }
        auth.updateUser { password = newPassword }
    }

    /**
     * Calls the delete_my_account database function (see Documentation/supabase/account_settings.sql).
     * It deletes the user's plan, wishlist, badges, profile and login in one step.
     * Afterwards the local session is cleared, because it belongs to an account that no longer exists.
     */
    suspend fun deleteAccount() {
        db.postgrest.rpc("delete_my_account")
        try {
            auth.clearSession()
        } catch (e: Exception) {
            // The account is already gone; signing out locally is best effort.
        }
    }
}