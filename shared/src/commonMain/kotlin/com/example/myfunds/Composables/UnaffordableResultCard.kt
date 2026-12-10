package com.example.myfunds.Composables

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Error
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myfunds.Models.PurchaseCheckResult
import com.example.myfunds.Utils.formatMoney
import com.example.myfunds.theme.MyFundsColors
/**
 * Displays the result when a user cannot currently afford a selected purchase.
 *
 * The card presents:
 * - A warning message indicating that the purchase is unaffordable.
 * - The amount by which the purchase exceeds available spending.
 * - The item's purchase price.
 * - The user's available spending.
 * - The total amount exceeding the available budget.
 *
 * The financial values are retrieved from the UnaffordableItem result
 * and formatted using the formatMoney utility.
 *
 * @param result Contains the purchase price, available spending,
 *               and amount exceeding the available budget.
 *
 * AI Contribution: 20%.
 * AI assisted with extracting and refactoring the existing
 * unaffordable purchase result UI from the original CanIAffordIt
 * screen into a separate reusable Composable function.
 *
 * The original result information and purchase-checking functionality
 * were already part of the existing implementation. AI primarily
 * assisted with organizing the UI and separating it into a reusable
 * component. No new purchase calculations or business logic were
 * introduced through this refactoring.
 *
 * By:Youana
 */

@Composable
fun UnaffordableResultCard(
    result: PurchaseCheckResult.UnaffordableItem,
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MyFundsColors.ErrorBackground
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = Icons.Default.Error,
                    contentDescription = "Not affordable",
                    tint = MyFundsColors.Error,
                    modifier = Modifier.size(38.dp)
                )

                Spacer(Modifier.width(12.dp))

                Column {

                    Text(
                        text = "You can't afford this right now.",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MyFundsColors.TextPrimary
                    )

                    Text(
                        text = "This purchase would exceed your available spending by ${
                            formatMoney(result.overBudget)
                        }.",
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
                        label = "Amount over budget",
                        value = formatMoney(result.overBudget),
                        valueColor = MyFundsColors.Error
                    )
                }
            }

            Spacer(Modifier.height(12.dp))
        }
    }
}
