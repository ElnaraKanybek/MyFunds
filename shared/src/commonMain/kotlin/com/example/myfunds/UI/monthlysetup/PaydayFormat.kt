/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.UI.monthlysetup

import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.LocalDate
import kotlinx.datetime.plus

internal const val MILLIS_PER_DAY = 86_400_000L
private val MONTHS = listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec")

/** "2026-12-14" -> "Dec 14"; anything unreadable -> "Select date". */
internal fun paydayLabel(iso: String): String {
    val parts = iso.trim().split("-")
    if (parts.size != 3) return "Select date"
    val month = parts[1].toIntOrNull()?.let { MONTHS.getOrNull(it - 1) } ?: return "Select date"
    val day = parts[2].toIntOrNull() ?: return "Select date"
    return "$month $day"
}

/** ISO date string -> epoch millis for the date picker, or null if it can't be parsed. */
internal fun paydayToMillis(iso: String): Long? =
    runCatching { LocalDate.parse(iso.trim()) }.getOrNull()?.let { it.toEpochDays() * MILLIS_PER_DAY }

/** Epoch millis from the date picker -> ISO date string. */
internal fun millisToPayday(millis: Long): String =
    LocalDate(1970, 1, 1).plus(millis / MILLIS_PER_DAY, DateTimeUnit.DAY).toString()