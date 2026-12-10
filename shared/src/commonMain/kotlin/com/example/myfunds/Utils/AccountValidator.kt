/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.Utils

/** Validation for the Account Settings section of the Profile screen. */
object AccountValidator {
    /** The word the user types to confirm deleting their account. */
    const val DELETE_CONFIRMATION = "DELETE"

    fun validatePasswordChange(current: String, new: String, confirm: String): List<String> {
        val errors = mutableListOf<String>()
        if (current.isEmpty()) errors += "Enter your current password."
        if (new.length < AuthValidator.MIN_PASSWORD_LENGTH)
            errors += "New password must be at least ${AuthValidator.MIN_PASSWORD_LENGTH} characters."
        else if (new != confirm) errors += "The new passwords do not match."
        else if (new == current) errors += "The new password must be different from the current one."
        return errors
    }

    fun isDeleteConfirmed(text: String): Boolean = text.trim() == DELETE_CONFIRMATION
}