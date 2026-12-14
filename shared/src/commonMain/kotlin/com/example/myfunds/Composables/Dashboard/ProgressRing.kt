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
