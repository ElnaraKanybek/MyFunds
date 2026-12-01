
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
import com.example.myfunds.theme.MyFundsColors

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
                    Text("$")
                },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Decimal
                ),
                modifier = Modifier.fillMaxWidth()
            )

            // Category

            Text(
                text = "Category",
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
