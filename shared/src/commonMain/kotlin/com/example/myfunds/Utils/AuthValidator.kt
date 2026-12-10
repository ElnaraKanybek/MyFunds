/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.Utils

/** Validation rules for Login and Registration (from the proposal). */
object AuthValidator {
    const val MIN_PASSWORD_LENGTH = 8

    private val EMAIL_REGEX = Regex("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")

    fun isValidEmail(email: String): Boolean = EMAIL_REGEX.matches(email.trim())

    fun validateRegistration(name: String, email: String, password: String): List<String> {
        val errors = mutableListOf<String>()
        if (name.isBlank()) errors += "Name is required."
        if (email.isBlank()) errors += "Email is required."
        else if (!isValidEmail(email)) errors += "Enter a valid email address."
        if (password.isEmpty()) errors += "Password is required."
        else if (password.length < MIN_PASSWORD_LENGTH)
            errors += "Password must be at least $MIN_PASSWORD_LENGTH characters."
        return errors
    }

    /** Login only checks that both fields are filled; wrong credentials give one general error. */
    fun validateLogin(email: String, password: String): List<String> =
        if (email.isBlank() || password.isEmpty()) listOf("Enter your email and password.")
        else emptyList()
}