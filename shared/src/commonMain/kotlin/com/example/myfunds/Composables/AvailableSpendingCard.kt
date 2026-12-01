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
                    text = "Based on your saved monthly budget.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MyFundsColors.TextSecondary
                )
            }
        }
    }
}
