/*
 * Owner: Elnara Kanybek
 * AI assisted
 */

package com.example.myfunds

import android.content.Intent

/** Package of the Impulse Pause launcher app. */
private const val LAUNCHER_PACKAGE = "com.example.impulsepause"

/**
 * Reopens Impulse Pause with the result in the intent. The result rides on
 * the launch intent itself (not a broadcast), so it arrives even if Android
 * recreates the launcher's screen.
 */
actual fun sendNoSpendResultToLauncher(result: String) {
    val launchIntent = appContext.packageManager
        .getLaunchIntentForPackage(LAUNCHER_PACKAGE)
        ?.apply {
            putExtra("nospend_result", result)
            addFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_CLEAR_TOP or
                    Intent.FLAG_ACTIVITY_SINGLE_TOP
            )
        }
        ?: return

    appContext.startActivity(launchIntent)
}
