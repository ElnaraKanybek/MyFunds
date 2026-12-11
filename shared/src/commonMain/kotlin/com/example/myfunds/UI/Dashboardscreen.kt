package com.example.myfunds.UI

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myfunds.Calculation.PlanSummary
import com.example.myfunds.Utils.formatMoney
import com.example.myfunds.ViewModels.DashboardState
import com.example.myfunds.ViewModels.DashboardViewModel

import com.example.myfunds.sendDashboardSummaryToLauncher

// Colors come from our theme (Theme.kt) through MaterialTheme.colorScheme:
// primary = teal, secondary = lavender, tertiary = periwinkle, error = red

@Composable
fun DashboardScreen(
    onOpenSetup: () -> Unit,     // AppNavigation decides where these go
    onOpenBudget: () -> Unit,
    onOpenAfford: () -> Unit,
    viewModel: DashboardViewModel = viewModel { DashboardViewModel() }
) {
    val state by viewModel.state.collectAsState()

    // Reload the plan every time the Dashboard opens (for example after saving Monthly Setup)
    LaunchedEffect(Unit) {
        viewModel.refresh()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            "Dashboard",
            fontSize = 30.sp,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onSurface
        )

        when (val s = state) {
            is DashboardState.Loading -> {
                Text("Loading your plan...", color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            is DashboardState.Error -> {
                WarningBanner(s.message)
                Button(
                    onClick = { viewModel.refresh() },
                    modifier = Modifier.fillMaxWidth().height(52.dp)
                ) {
                    Text("Try again", fontWeight = FontWeight.Bold)
                }
            }
            is DashboardState.NoPlan -> NoPlanCard(onOpenSetup)
            is DashboardState.Ready -> {
                val summary = s.summary

                SafeToSpendCard(summary, s.ringProgress)

                // Warning banners (only one can show at a time)
                if (summary.isOverCommitted) {
                    // Over-committed now means: savings goal is bigger than income
                    WarningBanner(
                        "Your savings goal is higher than your income. " +
                                "Lower your savings goal in Monthly Setup."
                    )
                } else if (summary.isOverBudget) {
                    WarningBanner("You have spent more than your flexible budget this month.")
                }

                // The four labelled cards (all values come from PlanCalculator)
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    InfoCard("Remaining budget", formatMoney(summary.remainingBudget), Modifier.weight(1f))
                    InfoCard("Planned income", formatMoney(summary.plannedIncome), Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    InfoCard("Savings goal", formatMoney(summary.savingsGoal), Modifier.weight(1f))
                    InfoCard("Flexible spending", formatMoney(summary.flexibleSpending), Modifier.weight(1f))
                }

                // Shortcut buttons (unchanged)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ShortcutButton("Monthly Setup", onOpenSetup, Modifier.weight(1f))
                    ShortcutButton("Budget", onOpenBudget, Modifier.weight(1f))
                    ShortcutButton("Can I Afford It?", onOpenAfford, Modifier.weight(1f))
                }

                Button(
                    onClick = {

                        val summaryText = "Safe to spend: ${formatMoney(summary.safeToSpendToday)}"

                        sendDashboardSummaryToLauncher(summaryText)
                    },
                    modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    )
                ) {
                    Text("Return to Launcher", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

// Shown when the user has not completed Monthly Setup
@Composable
fun NoPlanCard(
    onOpenSetup: () -> Unit,
    message: String = "Set up your monthly plan to see what is safe to spend."
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.tertiary, RoundedCornerShape(20.dp))
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            message,
            color = MaterialTheme.colorScheme.onTertiary,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold
        )
        Button(
            onClick = onOpenSetup,
            modifier = Modifier.fillMaxWidth().height(52.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        ) {
            Text("Create your plan", fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun WarningBanner(message: String) {
    Text(
        message,
        color = MaterialTheme.colorScheme.onErrorContainer,
        fontSize = 13.sp,
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.errorContainer, RoundedCornerShape(20.dp))
            .padding(14.dp)
    )
}

// The big card: "safe to spend" on the left, the ring on the right
@Composable
fun SafeToSpendCard(summary: PlanSummary, ringProgress: Float) {
    val isOver = summary.isOverBudget || summary.isOverCommitted
    val textColor = MaterialTheme.colorScheme.onTertiary

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.tertiary, RoundedCornerShape(20.dp))
            .padding(18.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text("Safe to spend today", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = textColor)
            Text(formatMoney(summary.safeToSpendToday), fontSize = 44.sp, fontWeight = FontWeight.ExtraBold, color = textColor)
            // Every calculated amount is labelled as an estimate
            Text(
                "Estimate",
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSecondary,
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.secondary, RoundedCornerShape(10.dp))
                    .padding(horizontal = 8.dp, vertical = 2.dp)
            )
        }

        // Red ring when over budget, teal ring otherwise
        if (isOver) {
            ProgressRing(ringProgress, MaterialTheme.colorScheme.error, formatMoney(summary.remainingBudget), "over budget")
        } else {
            ProgressRing(ringProgress, MaterialTheme.colorScheme.primary, formatMoney(summary.remainingBudget), "left")
        }
    }
}

// A ring drawn with two arcs: a light track and a colored arc on top
@Composable
fun ProgressRing(progress: Float, color: Color, centerText: String, smallText: String) {
    val trackColor = MaterialTheme.colorScheme.surface
    val textColor = MaterialTheme.colorScheme.onTertiary

    Box(contentAlignment = Alignment.Center, modifier = Modifier.size(104.dp)) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokeWidth = 12.dp.toPx()
            val inset = strokeWidth / 2
            val arcSize = Size(size.width - strokeWidth, size.height - strokeWidth)

            // Background track (full circle)
            drawArc(
                color = trackColor,
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )
            // Colored arc (the part that is left)
            drawArc(
                color = color,
                startAngle = -90f,
                sweepAngle = 360f * progress,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
            )
        }
        // The amount is written inside so it does not depend on color alone
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(centerText, fontSize = 19.sp, fontWeight = FontWeight.ExtraBold, color = textColor)
            Text(smallText, fontSize = 10.sp, color = textColor)
        }
    }
}

@Composable
fun InfoCard(label: String, value: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(20.dp))
            .padding(horizontal = 14.dp, vertical = 12.dp)
    ) {
        Text(label, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.onSurface)
    }
}

@Composable
fun ShortcutButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(
        onClick = onClick,
        modifier = modifier.height(48.dp),
        contentPadding = PaddingValues(horizontal = 4.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.secondary,
            contentColor = MaterialTheme.colorScheme.onSecondary
        )
    ) {
        Text(text, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
    }
}