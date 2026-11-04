package com.example.myfunds.UI

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myfunds.Models.Expense
import com.example.myfunds.Models.isValidAmount
import com.example.myfunds.Models.isValidCategory
import com.example.myfunds.Models.isValidDate
import com.example.myfunds.Models.isValidDescription
import com.example.myfunds.Models.isValidName

@Composable
fun ExpensesScreen(modifier: Modifier = Modifier) {
    // The "expenses" variable stores all the expenses entered by the user.
    // The use of rememberSavable preserves the list when the screen is rendered especially when the device is rotated.
    var expenses by rememberSaveable { mutableStateOf(listOf<Expense>()) }

    // The "showList" variable controls whether the user's saved expenses are displayed.
    var showList by rememberSaveable { mutableStateOf(false) }

    // The "showErrorMessages" variable controls whether an error message should be displayed.
    var showErrorMessages by rememberSaveable { mutableStateOf(false) }

    // This is the main vertical layout containing both the Add Expense and Recent Expenses sections.
    LazyColumn(
        modifier =
            modifier
                .fillMaxSize()
                .padding(8.dp),
    ) {
        item {
            // Card containing the form used to create a new expense.
            Card(
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier.padding(8.dp),
                ) {
                    Text(
                        text = "Add Expense",
                        style = MaterialTheme.typography.headlineSmall,
                    )

                    // Stores the expense name entered by the user.
                    var name by rememberSaveable { mutableStateOf("") }

                    TextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Expense Name: ") },
                        placeholder = { Text("e.g. Groceries") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        // Displays an error when the user tries to submit an empty expense name.
                        isError = showErrorMessages && !isValidName(name),
                        supportingText = {
                            if (showErrorMessages && !isValidName(name)) {
                                Text("Expense name cannot be empty.")
                            }
                        },
                    )

                    // Stores the expense description entered by the user.
                    var description by rememberSaveable { mutableStateOf("") }

                    TextField(
                        value = description,
                        onValueChange = { description = it },
                        label = { Text("Expense Description: ") },
                        placeholder = { Text("e.g. Food Expense of the month") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        // Displays an error when the user tries to submit an empty description.
                        isError = showErrorMessages && !isValidDescription(description),
                        supportingText = {
                            if (showErrorMessages && !isValidDescription(description)) {
                                Text("Expense description cannot be empty.")
                            }
                        },
                    )

                    // Stores the expense amount entered by the user as the text.
                    var amount by rememberSaveable { mutableStateOf("") }

                    TextField(
                        value = amount,
                        onValueChange = { amount = it },
                        label = { Text("Expense Amount: ") },
                        placeholder = { Text("e.g. 0.0") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        supportingText = {
                            if (amount.isNotEmpty()) {
                                // Trying to convert the entered text into a Double before creating the expense.
                                val amountValue = amount.toDoubleOrNull()

                                if (amountValue == null) {
                                    Text("Please enter a valid number.")
                                } else if (showErrorMessages && !isValidAmount(amountValue)) {
                                    Text("Amount cannot be negative.")
                                }
                            }
                        },
                    )

                    // Stores the expense category entered by the user.
                    var category by rememberSaveable { mutableStateOf("") }

                    TextField(
                        value = category,
                        onValueChange = { category = it },
                        label = { Text("Expense Category: ") },
                        placeholder = { Text("e.g. Food") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        // Displays an error when the user tries to submit an empty category.
                        isError = showErrorMessages && !isValidCategory(category),
                        supportingText = {
                            if (showErrorMessages && !isValidCategory(category)) {
                                Text("Expense category cannot be empty.")
                            }
                        },
                    )

                    // Stores the expense date entered by the user.
                    var date by rememberSaveable { mutableStateOf("") }

                    TextField(
                        value = date,
                        onValueChange = { date = it },
                        label = { Text("Expense Date (MM/DD/YYYY): ") },
                        placeholder = { Text("e.g. 09/17/2026") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        // Displays an error when the user tries to submit an empty date.
                        isError = showErrorMessages && !isValidDate(date),
                        supportingText = {
                            if (showErrorMessages && !isValidDate(date)) {
                                Text("Expense date cannot be empty.")
                            }
                        },
                    )

                    // Button used by the user to create and save the expense.
                    Button(onClick = {
                        // Setting the "showErrorMessage" to true to enable validation messages whenever the user attempts to submit the form.
                        showErrorMessages = true

                        val amountValue = amount.toDoubleOrNull()

                        // Only creates the expense if every required field is valid.
                        if (
                            isValidName(name) &&
                            isValidDescription(description) &&
                            amountValue != null &&
                            isValidAmount(amountValue) &&
                            isValidCategory(category) &&
                            isValidDate(date)
                        ) {
                            // Creates a new Expense object using the values entered by the user.
                            val newExpense =
                                Expense(
                                    name,
                                    description,
                                    amountValue,
                                    category,
                                    date,
                                )

                            // Adds the new expense to the existing list.
                            expenses = expenses + newExpense
                        }
                    }) {
                        Text(text = "Add Expense")
                    }
                }
            }

            Spacer(
                modifier = Modifier.height(16.dp),
            )
        }

        item {
            // Card containing the list of expenses entered by the user.
            Card(
                modifier =
                    Modifier
                        .fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier.padding(8.dp),
                ) {
                    Text(
                        text = "Recent Expenses",
                        style = MaterialTheme.typography.headlineSmall,
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp),
                    )

                    // When the user presses the "Display Expense List" button, the expense list becomes visible.
                    Button(
                        onClick = {
                            showList = true
                        },
                    ) {
                        Text("Display Expense List")
                    }
                }
            }
        }

        if (showList) {
            // LazyColumn displays the expenses by creating a list items.
            items(expenses) { item ->

                Card(
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                    ) {
                        Text(
                            text = item.name,
                            style = MaterialTheme.typography.bodyMedium,
                        )
                    }
                }
            }
        }
    }
}
