/*
 * Owner: Elnara Kanybek
 * AI Level Up feature: No-Spend Challenge
 * AI usage: 100% (code generated with AI)
 */

package com.example.myfunds.UI.nospend

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myfunds.NoSpendScreenKey
import com.example.myfunds.ViewModels.NoSpendViewModel
import com.example.myfunds.theme.MyFundsColors

/** No-Spend Challenge screen, styled after the proposal mockup. */
@Composable
fun NoSpendChallengeScreen(
    onBack: () -> Unit,
    launchRequest: NoSpendScreenKey? = null,
    onReturnToLauncher: (String) -> Unit = {},
    viewModel: NoSpendViewModel = viewModel { NoSpendViewModel() },
) {
    LaunchedEffect(Unit) { viewModel.load() }

    // The launcher picks the length; the tabs ignore it if a challenge is already running.
    LaunchedEffect(launchRequest) {
        launchRequest?.let { viewModel.selectDuration(it.days) }
    }

    // What Impulse Pause shows when the user comes back.
    fun launcherResult(item: String): String {
        val p = viewModel.progress ?: return "No challenge started. $item is still on your mind."
        return "Resisting $item: day ${p.currentDay} of ${p.durationDays}, ${p.currentStreak}-day streak."
    }

    // Opened from the launcher, Back returns there instead of to Home.
    val goBack = {
        if (launchRequest != null) onReturnToLauncher(launcherResult(launchRequest.item)) else onBack()
    }

    Column(Modifier.fillMaxSize().background(MyFundsColors.Background)) {
        // Header: back arrow and centred title
        Box(Modifier.fillMaxWidth().background(MyFundsColors.White).padding(horizontal = 8.dp, vertical = 6.dp)) {
            IconButton(onClick = goBack, modifier = Modifier.align(Alignment.CenterStart)) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = MyFundsColors.TextPrimary)
            }
            Text(
                "No-Spend Challenge",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier.align(Alignment.Center),
            )
        }
        HorizontalDivider(color = MyFundsColors.Divider)

        if (viewModel.loading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = MyFundsColors.Teal)
            }
            return@Column
        }

        val progress = viewModel.progress

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            launchRequest?.let { request ->
                LauncherBanner(
                    item = request.item,
                    days = request.days,
                    challengeRunning = progress != null,
                    onReturn = goBack,
                )
            }

            DurationTabs(
                selected = viewModel.selectedDuration,
                locked = viewModel.challenge != null,
                onSelect = viewModel::selectDuration,
            )

            viewModel.message?.let {
                Text(it, color = MyFundsColors.Success, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
            }
            viewModel.error?.let {
                Text(it, color = NoSpendColors.SlipRed, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
            }

            if (progress == null) {
                StartMascot(viewModel.selectedDuration)
                StartChallengeCard(viewModel.selectedDuration, viewModel.busy, viewModel::start)
            } else {
                ChallengeSummaryCard(progress)
                DaysGrid(progress.days)

                Button(
                    onClick = viewModel::markCompleted,
                    enabled = viewModel.canMarkToday,
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MyFundsColors.Teal,
                        contentColor = MyFundsColors.TextPrimary,
                        disabledContainerColor = MyFundsColors.TealLight,
                        disabledContentColor = MyFundsColors.TextSecondary,
                    ),
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                ) {
                    Text(
                        if (progress.todayMarked) "Today is marked. See you tomorrow!" else "Mark today as completed",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                    )
                }
                if (!progress.todayMarked) {
                    TextButton(
                        onClick = viewModel::markSlip,
                        enabled = viewModel.canMarkToday,
                        modifier = Modifier.align(Alignment.CenterHorizontally),
                    ) {
                        Text("I slipped today", color = NoSpendColors.SlipRed, fontWeight = FontWeight.Bold)
                    }
                }
            }

            ChallengeBadgesRow(viewModel.earnedBadges)
            EssentialRulesRow(viewModel::openRules)

            if (progress != null) {
                TextButton(onClick = viewModel::openEndDialog, modifier = Modifier.align(Alignment.CenterHorizontally)) {
                    Text("End Challenge", color = NoSpendColors.SlipRed, fontWeight = FontWeight.Bold)
                }
            }
        }
    }

    if (viewModel.rulesOpen) EssentialRulesDialog(viewModel::closeRules)
    if (viewModel.endDialogOpen) {
        EndChallengeDialog(viewModel.busy, viewModel::endChallenge, viewModel::closeEndDialog)
    }
}
