package com.example.myfunds.Composables

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myfunds.Models.PurchaseTimingResult
import com.example.myfunds.Utils.formatMoney
import com.example.myfunds.theme.MyFundsColors

/**
 * Displays a savings recommendation when a user cannot currently
 * afford a selected purchase.
 *
 * The card helps users understand when they may be able to afford
 * the purchase by displaying:
 * - The amount of money still needed.
 * - The number of days until the next payday.
 * - The daily savings target.
 * - The weekly savings target.
 *
 * The financial values are provided through PurchaseTimingResult
 * and formatted using the formatMoney utility.
 *
 * @param timingResult Contains the calculated amount still needed,
 *                     days until payday, and daily and weekly
 *                     savings targets.
 *
 * AI Contribution: 25%.
 * AI assisted with extracting and organizing the purchase timing
 * recommendation UI from the original CanIAffordIt screen into
 * a separate reusable Composable function.
 *
 * The original recommendation information and displayed financial
 * values were already part of the existing feature. AI assisted
 * with separating and structuring the UI. The savings calculations
 * remain handled by the existing calculation logic.
 *
 * By:Youana
 */
@Composable
fun PurchaseTimingCard(
    timingResult: PurchaseTimingResult
) {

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
                    imageVector = Icons.Default.Savings,
                    contentDescription = "Savings recommendation",
                    tint = MyFundsColors.TealDark,
                    modifier = Modifier.size(30.dp)
                )

                Spacer(Modifier.width(10.dp))

                Text(
                    text = "When Can I Afford It?",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MyFundsColors.TextPrimary
                )
            }

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Your savings target to cover the remaining amount by your next payday.",
                style = MaterialTheme.typography.bodySmall,
                color = MyFundsColors.TextSecondary
            )

            Spacer(Modifier.height(16.dp))

            // Amount still needed
            Text(
                text = "Amount still needed",
                style = MaterialTheme.typography.bodyMedium,
                color = MyFundsColors.TextSecondary
            )

            Text(
                text = formatMoney(timingResult.amountStillNeeded),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MyFundsColors.TextPrimary
            )

            Spacer(Modifier.height(16.dp))

            HorizontalDivider()

            Spacer(Modifier.height(12.dp))

            // Days until payday
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = Icons.Default.CalendarMonth,
                    contentDescription = "Next payday",
                    tint = MyFundsColors.TealDark
                )

                Spacer(Modifier.width(8.dp))

                Text(
                    text = "${timingResult.daysUntilPayday} days until next payday",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MyFundsColors.TextPrimary
                )
            }

            Spacer(Modifier.height(16.dp))

            // Daily and weekly savings targets
            ResultLine(
                label = "Daily savings target",
                value = formatMoney(timingResult.dailySavingsNeeded)
            )

            ResultLine(
                label = "Weekly savings target",
                value = formatMoney(timingResult.weeklySavingsNeeded)
            )
        }
    }
}
