package com.example.myfunds.Composables.Dashboard

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import com.example.myfunds.Calculation.BudgetCalculator
import com.example.myfunds.Calculation.CategoryStatus
import com.example.myfunds.Calculation.PlanSummary
import com.example.myfunds.Models.CategoryBudget
import com.example.myfunds.Utils.formatMoney
import com.example.myfunds.ViewModels.DashboardState
import com.example.myfunds.ViewModels.DashboardViewModel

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
