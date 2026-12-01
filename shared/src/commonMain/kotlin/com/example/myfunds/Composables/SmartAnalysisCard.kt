package com.example.myfunds.Composables

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myfunds.Models.PurchaseCheckResult
import com.example.myfunds.theme.MyFundsColors

@Composable
fun SmartAnalysisCard(
    result: PurchaseCheckResult
) {

    val recommendation = when (result) {

        is PurchaseCheckResult.AffordableItem -> {
            if (result.status == PurchaseCheckResult.Status.TIGHT) {
                "This purchase fits your budgets, but it is above your daily safe-to-spend amount. Consider waiting or reducing other spending."
            } else {
                "This purchase fits within your available spending and category budget. Make sure it still aligns with your financial priorities."
            }
        }

        is PurchaseCheckResult.UnaffordableItem -> {
            "This purchase exceeds your available spending. Consider saving toward it, reducing optional expenses, or choosing a less expensive alternative."
        }

        is PurchaseCheckResult.CategoryBudgetExceed -> {
            "This purchase exceeds your remaining budget in this category. Consider reducing other spending in this category or adjusting your purchase."
        }

        is PurchaseCheckResult.InvalidInput -> {
            result.message
        }

        PurchaseCheckResult.MissingFinancialInformation -> {
            "Complete your Monthly Setup and budget information before checking this purchase."
        }
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MyFundsColors.PeriwinkleLight
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = Icons.Default.Lightbulb,
                    contentDescription = "Smart analysis",
                    tint = MyFundsColors.TealDark,
                    modifier = Modifier.size(28.dp)
                )

                Spacer(Modifier.width(10.dp))

                Text(
                    text = "Smart Analysis",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MyFundsColors.TextPrimary
                )
            }

            Spacer(Modifier.height(12.dp))

            Text(
                text = recommendation,
                style = MaterialTheme.typography.bodyMedium,
                color = MyFundsColors.TextPrimary
            )
        }
    }
}
