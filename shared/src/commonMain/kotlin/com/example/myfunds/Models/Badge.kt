/*
 * Owner: Elnara Kanybek
 * AI Level Up feature: No-Spend Challenge
 * AI usage: 100% (code generated with AI)
 */

package com.example.myfunds.Models

/** The five No-Spend Challenge badges. The id is what is saved in Supabase, so never rename it. */
enum class Badge(val id: String, val title: String, val description: String) {
    FIRST_DAY("first_day", "First step", "Complete your first no-spend day."),
    STREAK_3("streak_3", "3-day streak", "Complete 3 no-spend days in a row."),
    STREAK_7("streak_7", "Week strong", "Complete 7 no-spend days in a row."),
    STREAK_14("streak_14", "Two weeks", "Complete 14 no-spend days in a row."),
    CHALLENGE_DONE("challenge_done", "Finisher", "Finish a No-Spend Challenge.");

    companion object {
        fun fromId(id: String): Badge? = entries.firstOrNull { it.id == id }
    }
}

/**
 * Decides which badges a challenge's progress has earned.
 * The No-Spend Challenge screen calls this after each marked day, then saves the
 * result with BadgeRepository.award (which never stores the same badge twice).
 */
object BadgeRules {
    fun earned(completedDays: Int, longestStreak: Int, challengeFinished: Boolean): Set<Badge> {
        val result = mutableSetOf<Badge>()
        if (completedDays >= 1) result += Badge.FIRST_DAY
        if (longestStreak >= 3) result += Badge.STREAK_3
        if (longestStreak >= 7) result += Badge.STREAK_7
        if (longestStreak >= 14) result += Badge.STREAK_14
        if (challengeFinished) result += Badge.CHALLENGE_DONE
        return result
    }

    /** Only the badges that are not already saved, so each one is awarded once. */
    fun newlyEarned(alreadyEarned: Set<String>, completedDays: Int, longestStreak: Int, challengeFinished: Boolean): Set<Badge> =
        earned(completedDays, longestStreak, challengeFinished).filterTo(mutableSetOf()) { it.id !in alreadyEarned }
}
