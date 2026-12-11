
package com.example.myfunds.Composables

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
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
 * Displays a warning when a purchase exceeds the user's remaining
 * budget for a selected category.
 *
 * The card displays:
 * - A warning icon and an "Over Category Budget" message.
 * - The name of the affected budget category.
 * - The item's price.
 * - The user's available spending.
 * - The amount by which the purchase exceeds the category budget.
 *
 * Monetary values are formatted using the formatMoney utility.
 *
 * @param result Contains the purchase price, available spending,
 *               category name, and amount exceeding the category budget.
 *
 * AI Contribution: 20%.
 * AI was used to extract and refactor the existing category budget
 * warning UI from the original CanIAffordIt screen into a separate
 * reusable Composable function.
 *
 * By: Youana
 *
 * The original purchase result information and functionality were
 * already implemented. AI assisted with code organization and
 * separation of the UI component. No new business logic or
 * financial calculations were introduced.
 */
@Composable
fun CategoryBudgetResultCard(
    result: PurchaseCheckResult.CategoryBudgetExceed
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MyFundsColors.WarningBackground
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Warning,
                    contentDescription = "Category budget exceeded",
                    tint = MyFundsColors.Error,
                    modifier = Modifier.size(38.dp)
                )

                Spacer(Modifier.width(12.dp))

                Column {
                    Text(
                        text = "Over Category Budget",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MyFundsColors.TextPrimary
                    )

                    Text(
                        text = "This purchase exceeds your remaining ${result.categoryName} budget.",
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
                        label = "Amount over category budget",
                        value = formatMoney(result.amountOverCategoryBudget),
                        valueColor = MyFundsColors.Error
                    )
                }
            }
        }
    }
}
