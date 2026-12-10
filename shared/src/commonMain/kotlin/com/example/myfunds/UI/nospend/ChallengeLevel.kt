/*
 * Owner: Elnara Kanybek
 * AI Level Up feature: No-Spend Challenge
 * AI usage: 100% (code generated with AI)
 */

package com.example.myfunds.UI.nospend

import androidx.compose.ui.graphics.Color
import com.example.myfunds.theme.MyFundsColors

/** How each duration looks before it starts: its own mascot, colours and words. */
enum class ChallengeLevel(
    val days: Int,
    val title: String,
    val difficulty: String,
    val bubble: String,
    val description: String,
    val accent: Color,
    val backdrop: Color,
) {
    STARTER(
        7, "Starter", "Easy",
        "Let's save together! One week, no extras?",
        "A short first step. Skip takeout, snacks and impulse buys for 7 days.",
        MyFundsColors.Lavender, MyFundsColors.LavenderLight,
    ),
    BUILDER(
        14, "Builder", "Medium",
        "Two weeks of smart choices. You've got this!",
        "Two weeks to turn skipping extras into a habit. Build a real streak.",
        MyFundsColors.Periwinkle, MyFundsColors.PeriwinkleLight,
    ),
    MASTER(
        30, "Master", "Hard",
        "A whole month? Let's fill this jar!",
        "The big one: a full month of essentials only. Earn every badge on the way.",
        MyFundsColors.Teal, MyFundsColors.TealLight,
    );

    companion object {
        fun forDays(days: Int): ChallengeLevel = entries.firstOrNull { it.days == days } ?: STARTER
    }
}
