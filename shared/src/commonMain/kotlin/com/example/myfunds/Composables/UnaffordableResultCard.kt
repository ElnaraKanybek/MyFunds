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
