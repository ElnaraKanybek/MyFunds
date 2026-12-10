/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.Utils

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

/**
 * Currencies the user can pick on the Profile screen.
 * This only changes the symbol shown next to amounts; amounts are never converted.
 */
enum class AppCurrency(val code: String, val symbol: String, val label: String) {
    CAD("CAD", "$", "Canadian dollar"),
    USD("USD", "US$", "US dollar"),
    EUR("EUR", "€", "Euro"),
    GBP("GBP", "£", "British pound");

    companion object {
        val DEFAULT = CAD

        /** Unknown or missing codes fall back to the default, so a bad value never crashes the app. */
        fun fromCode(code: String?): AppCurrency =
            entries.firstOrNull { it.code.equals(code?.trim(), ignoreCase = true) } ?: DEFAULT
    }
}

/**
 * The currency of the signed-in user. It is Compose state, so every screen that shows
 * an amount with formatMoney redraws when the user picks another currency.
 */
object CurrencySettings {
    var current by mutableStateOf(AppCurrency.DEFAULT)

    fun reset() { current = AppCurrency.DEFAULT }
}