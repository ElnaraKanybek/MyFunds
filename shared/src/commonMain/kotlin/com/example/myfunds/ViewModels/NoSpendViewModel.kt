/*
 * Owner: Elnara Kanybek
 * AI Level Up feature: No-Spend Challenge
 * AI usage: 100% (code generated with AI)
 */

package com.example.myfunds.ViewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfunds.Models.BadgeRules
import com.example.myfunds.Models.ChallengeProgress
import com.example.myfunds.Models.DayMark
import com.example.myfunds.Models.NoSpendCalculator
import com.example.myfunds.Models.NoSpendChallenge
import com.example.myfunds.Supabase.BadgeRepository
import com.example.myfunds.Supabase.DayAlreadyMarkedException
import com.example.myfunds.Supabase.NoSpendRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.todayIn
import kotlin.time.Clock

/** State of the No-Spend Challenge screen. */
class NoSpendViewModel : ViewModel() {

    var loading by mutableStateOf(true)
        private set
    var busy by mutableStateOf(false)
        private set
    var error by mutableStateOf<String?>(null)
        private set
    var message by mutableStateOf<String?>(null)
        private set

    /** Duration picked in the tabs before starting. */
    var selectedDuration by mutableStateOf(7)
        private set

    var challenge by mutableStateOf<NoSpendChallenge?>(null)
        private set
    var earnedBadges by mutableStateOf(setOf<String>())
        private set

    var rulesOpen by mutableStateOf(false)
        private set
    var endDialogOpen by mutableStateOf(false)
        private set

    private fun today(): LocalDate = Clock.System.todayIn(TimeZone.currentSystemDefault())

    val progress: ChallengeProgress?
        get() = challenge?.let { NoSpendCalculator.progress(it, today()) }

    val canMarkToday: Boolean
        get() = challenge?.let { NoSpendCalculator.canMarkToday(it, today()) } == true && !busy

    fun load() {
        // This ViewModel outlives sign-out, so clear the previous account's state first.
        loading = true
        error = null
        message = null
        challenge = null
        earnedBadges = emptySet()
        selectedDuration = 7
        rulesOpen = false
        endDialogOpen = false
        viewModelScope.launch {
            try {
                earnedBadges = BadgeRepository.loadEarned()
                val active = NoSpendRepository.loadActive()
                challenge = active
                if (active != null) {
                    selectedDuration = active.durationDays
                    // A challenge whose last day has passed is finished on the next visit.
                    if (NoSpendCalculator.progress(active, today()).finished) finish(active)
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                println("NoSpend error: ${e.message}")
                error = "Couldn't load your challenge. Check your connection and try again."
            } finally {
                loading = false
            }
        }
    }

    /** Duration tabs are locked while a challenge is running. */
    fun selectDuration(days: Int) {
        if (challenge == null) selectedDuration = days
    }

    fun start() {
        if (busy || challenge != null) return
        busy = true
        error = null
        message = null
        viewModelScope.launch {
            try {
                challenge = NoSpendRepository.start(selectedDuration, today())
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                println("NoSpend error: ${e.message}")
                error = "Couldn't start the challenge. Try again."
            } finally {
                busy = false
            }
        }
    }

    fun markCompleted() = markToday(DayMark.COMPLETED)
    fun markSlip() = markToday(DayMark.SLIP)

    private fun markToday(mark: DayMark) {
        val current = challenge ?: return
        val today = today()
        if (busy || !NoSpendCalculator.canMarkToday(current, today)) return

        val day = NoSpendCalculator.dayNumber(current, today)
        busy = true
        error = null
        message = null
        viewModelScope.launch {
            try {
                NoSpendRepository.markDay(current.id, day, mark)
                val updated = current.copy(marks = current.marks + (day to mark))
                challenge = updated
                message = if (mark == DayMark.COMPLETED) "Nice! Day $day completed." else "Slip recorded. Your streak starts again tomorrow."
                awardBadges(updated)
                if (NoSpendCalculator.progress(updated, today).finished) finish(updated)
            } catch (e: CancellationException) {
                throw e
            } catch (e: DayAlreadyMarkedException) {
                error = "Today is already marked."
            } catch (e: Exception) {
                println("NoSpend error: ${e.message}")
                error = "Couldn't save today. Try again."
            } finally {
                busy = false
            }
        }
    }

    /** Saves any new badges. Badges already earned are skipped, so there are no duplicates. */
    private suspend fun awardBadges(current: NoSpendChallenge, finished: Boolean = false) {
        val p = NoSpendCalculator.progress(current, today())
        val new = BadgeRules.newlyEarned(earnedBadges, p.completedDays, p.longestStreak, finished || p.finished)
        if (new.isEmpty()) return
        try {
            BadgeRepository.award(new.map { it.id })
            earnedBadges = earnedBadges + new.map { it.id }
            message = "New badge: ${new.joinToString { it.title }}!"
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            error = "Couldn't save your badge. It will be added next time."
        }
    }

    /** The challenge reached its end: award the Finisher badge and free the slot for a new one. */
    private suspend fun finish(current: NoSpendChallenge) {
        awardBadges(current, finished = true)
        NoSpendRepository.close(current.id, completed = true)
        val p = NoSpendCalculator.progress(current, today())
        challenge = null
        message = "Challenge finished! ${p.completedDays} of ${p.durationDays} days completed."
    }

    fun openRules() { rulesOpen = true }
    fun closeRules() { rulesOpen = false }
    fun openEndDialog() { endDialogOpen = true }
    fun closeEndDialog() { if (!busy) endDialogOpen = false }

    /** Ends the running challenge early, after the user confirmed. */
    fun endChallenge() {
        val current = challenge ?: return
        if (busy) return
        busy = true
        error = null
        viewModelScope.launch {
            try {
                NoSpendRepository.close(current.id, completed = false)
                challenge = null
                endDialogOpen = false
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                println("NoSpend error: ${e.message}")
                error = "Couldn't end the challenge. Try again."
            } finally {
                busy = false
            }
        }
    }
}
