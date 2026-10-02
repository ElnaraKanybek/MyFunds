package com.example.myfunds

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AppNavigation() {
    var currentScreen by rememberSaveable {
        mutableStateOf("home")
    }

    when (currentScreen) {
        "home" -> {
            Column(
                modifier =
                    Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                Text(
                    text = "My Funds",
                    style = MaterialTheme.typography.headlineLarge,
                )

                Spacer(modifier = Modifier.height(32.dp))

                Button(
                    onClick = {
                        currentScreen = "profile"
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text("Profile")
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        currentScreen = "expenses"
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text("Expenses")
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        currentScreen = "budget"
                    },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text("Budget")
                }
            }
        }

        "profile" -> {
            Column(
                modifier = Modifier.fillMaxSize(),
            ) {
                Button(
                    onClick = {
                        currentScreen = "home"
                    },
                ) {
                    Text("Back")
                }

                ProfileScreen()
            }
        }

        "expenses" -> {
            Column(
                modifier = Modifier.fillMaxSize(),
            ) {
                Button(
                    onClick = {
                        currentScreen = "home"
                    },
                ) {
                    Text("Back")
                }

                ExpensesScreen()
            }
        }

        "budget" -> {
            Column(
                modifier = Modifier.fillMaxSize(),
            ) {
                Button(
                    onClick = {
                        currentScreen = "home"
                    },
                ) {
                    Text("Back")
                }

                BudgetScreen()
            }
        }
    }
}
