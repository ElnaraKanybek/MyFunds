package com.example.myfunds.Composables

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.myfunds.Models.budgetCategories
import com.example.myfunds.Utils.CurrencySettings
import com.example.myfunds.theme.MyFundsColors

/**
 * Displays the purchase form used in the Can I Afford It feature.
 *
 * The form allows users to enter:
 * - The name of the item they want to purchase.
 * - The purchase price.
 * - An optional budget category selected from a dropdown menu.
 *
 * The component uses controlled input fields. Changes are passed
 * back to the ViewModel through callback functions.
 *
 * The category dropdown displays the available budget categories
 * and updates the selected category when the user makes a selection.
 *
 * @param itemName The current item name entered by the user.
 * @param price The current purchase price entered by the user.
 * @param categoryName The currently selected budget category.
 * @param onItemNameChange Callback invoked when the item name changes.
 * @param onPriceChange Callback invoked when the purchase price changes.
 * @param onCategoryChange Callback invoked when a category is selected.
 *
 * AI Contribution: 30%.
 * AI assisted with refactoring the original CanIAffordIt screen
 * by extracting the purchase form into a separate reusable
 * Composable function.
 *
 * By: Youana
 *
 * The original purchase form functionality and input requirements
 * were already part of the existing screen. AI assisted with
 * reorganizing the UI, separating its components, and structuring
 * the category dropdown. The purchase validation and financial
 * calculations remain handled by the existing application logic.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PurchaseForm(
    itemName: String,
    price: String,
    categoryName: String,
    onItemNameChange: (String) -> Unit,
    onPriceChange: (String) -> Unit,
    onCategoryChange: (String) -> Unit
) {

    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MyFundsColors.White
        ),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            // Item name

            Text(
                text = "Item name",
                style = MaterialTheme.typography.titleSmall,
                color = MyFundsColors.TextPrimary
            )

            OutlinedTextField(
                value = itemName,
                onValueChange = onItemNameChange,
                placeholder = {
                    Text("e.g. Wireless Headphones")
                },
                leadingIcon = {
                    Icon(
                        Icons.Default.ShoppingBag,
                        contentDescription = "Item"
                    )
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            // Purchase price

            Text(
                text = "Purchase price",
                style = MaterialTheme.typography.titleSmall,
                color = MyFundsColors.TextPrimary
            )

            OutlinedTextField(
                value = price,
                onValueChange = onPriceChange,
                placeholder = {
                    Text("Enter purchase price")
                },
                prefix = {
                    Text(CurrencySettings.current.symbol)
                },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Decimal
                ),
                modifier = Modifier.fillMaxWidth()
            )

            // Category

            Text(
                text = "Category (Optional)",
                style = MaterialTheme.typography.titleSmall,
                color = MyFundsColors.TextPrimary
            )

            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = {
                    expanded = !expanded
                },
                modifier = Modifier.fillMaxWidth()
            ) {

                OutlinedTextField(
                    value = categoryName,
                    onValueChange = {},
                    readOnly = true,
                    placeholder = {
                        Text("Select a category")
                    },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(
                            expanded = expanded
                        )
                    },
                    modifier = Modifier
                        .menuAnchor(
                            ExposedDropdownMenuAnchorType.PrimaryNotEditable
                        )
                        .fillMaxWidth()
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = {
                        expanded = false
                    }
                ) {

                    budgetCategories.forEach { category ->

                        DropdownMenuItem(
                            text = {
                                Text(category)
                            },
                            onClick = {
                                onCategoryChange(category)
                                expanded = false
                            }
                        )
                    }
                }
            }
        }
    }
}