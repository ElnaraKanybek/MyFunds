package com.example.myfunds.Utils

/** Validation rules for the Profile screen (from the proposal). */
object ProfileValidator {

    private val PHONE_CHARS = Regex("^[+]?[0-9 ()\\-.]+$")

    /** Optional field: callers only check it when it is not blank. */
    fun isValidPhone(phone: String): Boolean {
        val p = phone.trim()
        return PHONE_CHARS.matches(p) && p.count { it.isDigit() } in 7..15
    }

    fun validate(name: String, email: String, phone: String): List<String> {
        val errors = mutableListOf<String>()
        if (name.isBlank()) errors += "Name cannot be empty."
        if (email.isBlank()) errors += "Email is required."
        else if (!AuthValidator.isValidEmail(email)) errors += "Enter a valid email address."
        if (phone.isNotBlank() && !isValidPhone(phone)) errors += "Enter a valid phone number."
        return errors
    }
}