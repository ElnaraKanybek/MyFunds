package com.example.myfunds

import android.content.Context
import android.content.Intent
import androidx.compose.ui.platform.LocalContext


lateinit var appContext: Context

actual fun sendDashboardSummaryToLauncher(summary: String) {
    // 1. Send the broadcast containing the result
    val intent = Intent("com.example.myfunds.DASHBOARD_RESULT").apply {
        putExtra("dashboard_summary", summary)
        setPackage("com.example.myfundslauncher") // Essential for Android 14+ THESE FIXES WERE DONE WITH THE HELP OF AI
    }
    appContext.sendBroadcast(intent)

    // 2. Bring MyFundsLauncher back to the foreground so the user actually sees the result!
    val launchIntent = appContext.packageManager.getLaunchIntentForPackage("com.example.myfundslauncher")?.apply {
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
    }

    if (launchIntent != null) {
        appContext.startActivity(launchIntent)
    }
}