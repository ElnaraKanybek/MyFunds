/*
 * Owner: Elnara Kanybek
 * AI Level Up feature: No-Spend Challenge
 * AI usage: 100% (code generated with AI)
 */

package com.example.myfunds.Models

import kotlinx.datetime.DatePeriod
import kotlinx.datetime.LocalDate
import kotlinx.datetime.daysUntil
import kotlinx.datetime.plus

/** How a challenge day was marked. A day can be marked only once. */
enum class DayMark(val id: String) {
    COMPLETED("completed"),
    SLIP("slip");

    companion object {
        fun fromId(id: String): DayMark? = entries.firstOrNull { it.id == id }
    }
}

/** What each square of the "Your days" grid shows. */
enum class DayState { COMPLETED, SLIPPED, TODAY, MISSED, UPCOMING }

/** The durations the user can choose. */
val challengeDurations = listOf(7, 14, 30)

/** One No-Spend Challenge. [marks] maps day number (1..duration) to how it was marked. */
data class NoSpendChallenge(
    val id: String,
    val durationDays: Int,
    val startDate: LocalDate,
    val marks: Map<Int, DayMark> = emptyMap(),
)

/** Everything the screen shows, worked out from a challenge and today's date. */
data class ChallengeProgress(
    val currentDay: Int,
    val durationDays: Int,
    val completedDays: Int,
    val slips: Int,
    val currentStreak: Int,
    val longestStreak: Int,
    val progress: Float,
    val todayMarked: Boolean,
    val finished: Boolean,
    val days: List<DayState>,
)

/** Pure rules of the challenge, with no UI or database code. */
object NoSpendCalculator {

    /** Day number of [today] in the challenge: day 1 is the start date. */
    fun dayNumber(challenge: NoSpendChallenge, today: LocalDate): Int =
        challenge.startDate.daysUntil(today) + 1

    fun endDate(challenge: NoSpendChallenge): LocalDate =
        challenge.startDate.plus(DatePeriod(days = challenge.durationDays - 1))

    /** Today can be marked if it is inside the challenge and not marked yet. */
    fun canMarkToday(challenge: NoSpendChallenge, today: LocalDate): Boolean {
        val day = dayNumber(challenge, today)
        return day in 1..challenge.durationDays && day !in challenge.marks
    }

    fun progress(challenge: NoSpendChallenge, today: LocalDate): ChallengeProgress {
        val duration = challenge.durationDays
        val todayNumber = dayNumber(challenge, today)
        val currentDay = todayNumber.coerceIn(1, duration)
        val marks = challenge.marks.filterKeys { it in 1..duration }

        val completed = marks.count { it.value == DayMark.COMPLETED }
        val slips = marks.count { it.value == DayMark.SLIP }

        // Longest run of completed days in a row. A slip or a day left unmarked breaks the run.
        var longest = 0
        var run = 0
        for (day in 1..duration) {
            if (marks[day] == DayMark.COMPLETED) {
                run++
                longest = maxOf(longest, run)
            } else {
                run = 0
            }
        }

        // Current streak counts back from today, or from yesterday while today is still open.
        var streak = 0
        var day = if (marks.containsKey(todayNumber)) todayNumber else todayNumber - 1
        day = day.coerceAtMost(duration)
        while (day >= 1 && marks[day] == DayMark.COMPLETED) {
            streak++
            day--
        }

        val days = (1..duration).map { d ->
            when {
                marks[d] == DayMark.COMPLETED -> DayState.COMPLETED
                marks[d] == DayMark.SLIP -> DayState.SLIPPED
                d == todayNumber -> DayState.TODAY
                d < todayNumber -> DayState.MISSED
                else -> DayState.UPCOMING
            }
        }

        // Finished once the last day is marked or the last day has passed.
        val finished = marks.containsKey(duration) || todayNumber > duration

        return ChallengeProgress(
            currentDay = currentDay,
            durationDays = duration,
            completedDays = completed,
            slips = slips,
            currentStreak = streak,
            longestStreak = longest,
            progress = completed.toFloat() / duration,
            todayMarked = marks.containsKey(todayNumber),
            finished = finished,
            days = days,
        )
    }
}
