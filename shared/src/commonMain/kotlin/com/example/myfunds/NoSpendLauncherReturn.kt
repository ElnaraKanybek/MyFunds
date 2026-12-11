/*
 * Owner: Elnara Kanybek
 * Sends the No-Spend Challenge result back to the Impulse Pause launcher.
 * AI assisted
 */

package com.example.myfunds

/** Hands [result] back to the launcher that opened the No-Spend Challenge. */
expect fun sendNoSpendResultToLauncher(result: String)
