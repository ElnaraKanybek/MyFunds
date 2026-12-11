/*
 * Owner: Elnara Kanybek
 * AI assisted
 */

package com.example.myfunds

// The launcher is an Android app, so desktop has no launcher to return to.
actual fun sendNoSpendResultToLauncher(result: String) {
    println("No-Spend result for launcher: $result")
}
