package com.example.myfunds.Composables

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight
import com.example.myfunds.Models.PurchaseCheckResult
import com.example.myfunds.Utils.formatMoney
import com.example.myfunds.theme.MyFundsColors

/**
 * Displays the result when a user can afford a selected purchase.
 *
 * This composable presents a success message and summarizes the
 * purchase information, including:
 * - The item's price.
 * - The user's available spending.
 * - The projected remaining budget after the purchase.
 *
 * The component uses the AffordableItem result to display the
 * calculated financial values. Monetary amounts are formatted
 * using the formatMoney utility.
 *
 * @param result Contains the purchase price, available spending,
 * and projected remaining budget.
 *
 * AI Contribution: Approximately 30%.
 * AI was used to refactor the original CanIAffordIt screen by
 * extracting the existing affordable purchase result UI into
 * a reusable Composable function.
 *
 * By: Youana
 *
 * The original UI elements, displayed information, and purchase
 * functionality were already present in the original screen.
 * AI assisted with code organization and separation of UI
 * components. No new purchase calculation or business logic
 * was introduced through this refactoring.
 */
@Composable
fun AffordableResultCard(
    result: PurchaseCheckResult.AffordableItem,
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MyFundsColors.SuccessBackground
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "Affordable",
                    tint = MyFundsColors.Success,
                    modifier = Modifier.size(38.dp)
                )

                Spacer(Modifier.width(12.dp))

                Column {

                    Text(
                        text = "You can afford this!",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MyFundsColors.TextPrimary
                    )

                    Text(
                        text = "This purchase fits within your available spending.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MyFundsColors.TextSecondary
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MyFundsColors.White
                ),
                shape = RoundedCornerShape(16.dp)
            ) {

                Column(
                    modifier = Modifier.padding(12.dp)
                ) {

                    ResultLine(
                        label = "Item price",
                        value = formatMoney(result.priceOfItem)
                    )

                    ResultLine(
                        label = "Available spending",
                        value = formatMoney(result.availableSpending)
                    )

                    ResultLine(
                        label = "Projected remaining",
                        value = formatMoney(result.remainingBudget),
                        valueColor = MyFundsColors.Success
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

        }
    }
}
