/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.Utils

/** Validation rules for the Profile screen (the email is read-only, so it is not edited here). */
object ProfileValidator {

    private val PHONE_CHARS = Regex("^[+]?[0-9 ()\\-.]+$")

    /** Optional field: callers only check it when it is not blank. */
    fun isValidPhone(phone: String): Boolean {
        val p = phone.trim()
        return PHONE_CHARS.matches(p) && p.count { it.isDigit() } in 7..15
    }

    /** The profile photo is loaded from a link: it must be a plain https address. */
    fun isValidImageUrl(url: String): Boolean {
        val u = url.trim()
        return u.length in 12..500 && u.startsWith("https://") && u.none { it.isWhitespace() }
    }

    fun validate(name: String, phone: String): List<String> {
        val errors = mutableListOf<String>()
        if (name.isBlank()) errors += "Name cannot be empty."
        if (phone.isNotBlank() && !isValidPhone(phone)) errors += "Enter a valid phone number."
        return errors
    }
}