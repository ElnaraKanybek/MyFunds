/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.Utils

import kotlin.math.abs
import kotlin.math.round

/** Formats an amount as "$12.50" (symbol from the user's currency) without platform APIs. */
fun formatMoney(value: Double, currency: AppCurrency = CurrencySettings.current): String {
    val cents = round(value * 100).toLong()
    val sign = if (cents < 0) "-" else ""
    val absCents = abs(cents)
    return "$sign${currency.symbol}${absCents / 100}.${(absCents % 100).toString().padStart(2, '0')}"
}

/** Like formatMoney, but drops ".00" for whole amounts: "$311" or "$311.50". */
fun formatMoneyCompact(value: Double, currency: AppCurrency = CurrencySettings.current): String {
    val cents = round(value * 100).toLong()
    if (cents % 100L != 0L) return formatMoney(value, currency)
    val sign = if (cents < 0) "-" else ""
    return "$sign${currency.symbol}${abs(cents) / 100}"
}