/*
 * Owner: Elnara Kanybek
 * AI Level Up feature: No-Spend Challenge
 * AI usage: 100% (code generated with AI)
 */

package com.example.myfunds.UI.nospend

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myfunds.ViewModels.NoSpendViewModel
import com.example.myfunds.theme.MyFundsColors

/** No-Spend Challenge screen. Fits on one view without scrolling. */
@Composable
fun NoSpendChallengeScreen(viewModel: NoSpendViewModel = viewModel { NoSpendViewModel() }) {
    LaunchedEffect(Unit) { viewModel.load() }

    if (viewModel.loading) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(color = MyFundsColors.Teal)
        }
        return
    }

    val progress = viewModel.progress

    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp, vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Text("No-Spend Challenge", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.ExtraBold)

        DurationTabs(
            selected = viewModel.selectedDuration,
            locked = viewModel.challenge != null,
            onSelect = viewModel::selectDuration,
        )

        viewModel.message?.let { Text(it, color = MyFundsColors.Success, fontWeight = FontWeight.Bold) }
        viewModel.error?.let { Text(it, color = MyFundsColors.Error, fontWeight = FontWeight.Bold) }

        if (progress == null) {
            StartChallengeCard(viewModel.selectedDuration, viewModel.busy, viewModel::start)
        } else {
            ChallengeSummaryCard(progress)
            DaysGrid(progress.days)

            Button(
                onClick = viewModel::markCompleted,
                enabled = viewModel.canMarkToday,
                shape = MaterialTheme.shapes.large,
                colors = ButtonDefaults.buttonColors(containerColor = MyFundsColors.Teal, contentColor = MyFundsColors.TextPrimary),
                modifier = Modifier.fillMaxWidth().height(48.dp),
            ) {
                Text(
                    if (progress.todayMarked) "Today is marked. See you tomorrow!" else "Mark today as completed",
                    fontWeight = FontWeight.Bold,
                )
            }
            if (!progress.todayMarked) {
                TextButton(onClick = viewModel::markSlip, enabled = viewModel.canMarkToday, modifier = Modifier.align(Alignment.CenterHorizontally)) {
                    Text("I slipped today", color = MyFundsColors.Error)
                }
            }
        }

        ChallengeBadgesRow(viewModel.earnedBadges)
        EssentialRulesRow(viewModel::openRules)

        if (progress != null) {
            TextButton(onClick = viewModel::openEndDialog, modifier = Modifier.align(Alignment.CenterHorizontally)) {
                Text("End Challenge", color = MyFundsColors.TextSecondary)
            }
        }
    }

    if (viewModel.rulesOpen) EssentialRulesDialog(viewModel::closeRules)
    if (viewModel.endDialogOpen) {
        EndChallengeDialog(viewModel.busy, viewModel::endChallenge, viewModel::closeEndDialog)
    }
}
