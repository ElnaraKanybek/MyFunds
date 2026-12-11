
package com.example.myfunds.Composables

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myfunds.Utils.formatMoney
import com.example.myfunds.ViewModels.CanIAffordItViewModel
import com.example.myfunds.theme.MyFundsColors

/**
 * Displays the user's currently available spending based on their
 * saved monthly financial plan.
 *
 * The card displays:
 * - A wallet icon and Available Spending title.
 * - A loading indicator while financial information is being retrieved.
 * - The remaining budget when financial information is available.
 * - A "Not available" message when no financial summary exists.
 *
 * The available spending is retrieved from the ViewModel's financial
 * summary using remainingBudget, which represents flexible spending
 * after subtracting recorded expenses.
 *
 * Monetary values are formatted using the formatMoney utility.
 *
 * @param viewModel Provides the financial summary and loading state
 *                  required to display the available spending.
 *
 * AI Contribution: 30%.
 * AI was used to refactor the original CanIAffordIt screen by
 * extracting the available spending UI into a separate reusable
 * Composable function.
 *
 * By: Youana
 *
 * The original UI elements, financial information, and display
 * functionality were already present in the original screen.
 * AI assisted with organizing and separating the existing code
 * into a reusable component. No new financial calculations or
 * business logic were introduced through this refactoring.
 */
@Composable
fun AvailableSpendingCard(
    viewModel: CanIAffordItViewModel
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MyFundsColors.PeriwinkleLight
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.AccountBalanceWallet,
                contentDescription = "Available spending",
                modifier = Modifier.size(48.dp),
                tint = MyFundsColors.TealDark
            )

            Spacer(Modifier.width(14.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = "Available Spending",
                    style = MaterialTheme.typography.titleSmall,
                    color = MyFundsColors.TextSecondary
                )

                Spacer(Modifier.height(4.dp))

                if (viewModel.isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = MyFundsColors.TealDark,
                        strokeWidth = 2.dp
                    )
                } else if (viewModel.summary != null) {
                    Text(
                        text = formatMoney(
                            viewModel.summary!!.remainingBudget
                        ),
                        style = MaterialTheme.typography.headlineMedium,
                        color = MyFundsColors.TextPrimary
                    )
                } else {
                    Text(
                        text = "Not available",
                        style = MaterialTheme.typography.titleMedium,
                        color = MyFundsColors.TextSecondary
                    )
                }

                Text(
                    text = "After recorded expenses.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MyFundsColors.TextSecondary
                )
            }
        }
    }
}
