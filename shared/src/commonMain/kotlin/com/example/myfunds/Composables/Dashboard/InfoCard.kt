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
import androidx.compose.ui.graphics.Color
import com.example.myfunds.theme.MyFundsColors
import com.example.myfunds.Utils.formatMoney
import com.example.myfunds.ViewModels.DashboardState
import com.example.myfunds.ViewModels.DashboardViewModel

// One small card on the Dashboard. The color is passed in so each card can match the mockup.
@Composable
fun InfoCard(label: String, value: String, cardColor: Color, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .background(cardColor, RoundedCornerShape(20.dp))
            .padding(horizontal = 14.dp, vertical = 12.dp)
    ) {
        Text(label, fontSize = 12.sp, color = MyFundsColors.TextSecondary)
        Text(value, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = MyFundsColors.TextPrimary)
    }
}
