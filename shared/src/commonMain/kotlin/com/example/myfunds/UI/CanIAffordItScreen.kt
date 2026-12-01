
package com.example.myfunds.UI

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

import com.example.myfunds.Composables.*
import com.example.myfunds.Models.PurchaseCheckResult
import com.example.myfunds.Repositories.PlanRepositoryProvider
import com.example.myfunds.ViewModels.CanIAffordItViewModel
import com.example.myfunds.theme.MyFundsColors

@Composable
fun CanIAffordItScreen(
    onAskAIAdvisor: (PurchaseCheckResult) -> Unit,
    viewModel: CanIAffordItViewModel = viewModel {
        CanIAffordItViewModel(PlanRepositoryProvider.repository)
    }
) {

    LaunchedEffect(Unit) {
        viewModel.loadFinancialInformation()
    }

    // Wishlist state
    val wishlistItems = remember {
        mutableStateListOf<WishlistItem>()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MyFundsColors.Background)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        // HEADER

        Text(
            text = "Can I Afford It?",
            style = MaterialTheme.typography.headlineMedium,
            color = MyFundsColors.TextPrimary,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Let's check if it fits your budget.",
            style = MaterialTheme.typography.bodyMedium,
            color = MyFundsColors.TextSecondary
        )

        // 1. PURCHASE FORM

        PurchaseForm(
            itemName = viewModel.itemName,
            price = viewModel.price,
            categoryName = viewModel.categoryName,
            onItemNameChange = viewModel::onItemNameChange,
            onPriceChange = viewModel::onPriceChange,
            onCategoryChange = viewModel::onCategoryChange
        )

        // AVAILABLE SPENDING

        AvailableSpendingCard(
            viewModel = viewModel
        )

        // CHECK PURCHASE BUTTON

        Button(
            onClick = viewModel::checkPurchase,
            enabled = !viewModel.isLoading,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            Text("Check Purchase")
        }

        // 2. PURCHASE RESULTS

        when (val result = viewModel.purchaseResult) {

            is PurchaseCheckResult.AffordableItem -> {

                AffordableResultCard(
                    result = result
                )

                SmartAnalysisCard(result)
            }

            is PurchaseCheckResult.UnaffordableItem -> {

                UnaffordableResultCard(
                    result = result
                )

                viewModel.timingResult?.let { timing ->

                    PurchaseTimingCard(
                        timingResult = timing
                    )
                }

                SmartAnalysisCard(result)
            }

            is PurchaseCheckResult.CategoryBudgetExceed -> {

                MessageCard(
                    message = "This purchase exceeds your remaining budget for ${result.categoryName}.",
                    backgroundColor = MyFundsColors.WarningBackground
                )

                SmartAnalysisCard(result)
            }

            is PurchaseCheckResult.InvalidInput -> {

                MessageCard(
                    message = result.message,
                    backgroundColor = MyFundsColors.ErrorBackground
                )
            }

            PurchaseCheckResult.MissingFinancialInformation -> {

                MessageCard(
                    message = "Please complete Monthly Setup before checking a purchase.",
                    backgroundColor = MyFundsColors.WarningBackground
                )
            }

            null -> Unit
        }

        // 3. WISHLIST

        WishlistCard(
            items = wishlistItems,
            onAddToWishlist = {
                val name = viewModel.itemName.trim()
                val price = viewModel.price.toDoubleOrNull()

                if (name.isNotBlank() && price != null && price > 0) {
                    val alreadyExists = wishlistItems.any {
                        it.name.equals(name, ignoreCase = true)
                    }

                    if (!alreadyExists) {
                        wishlistItems.add(
                            WishlistItem(
                                name = name,
                                price = price
                            )
                        )
                    }
                }
            },
            onBought = { item ->
                wishlistItems.remove(item)
            }
        )

        // DISCLAIMER

        Text(
            text = "This result is an estimate based on your saved monthly financial plan. It does not guarantee your actual bank balance.",
            style = MaterialTheme.typography.bodySmall,
            color = MyFundsColors.TextSecondary
        )
    }
}
