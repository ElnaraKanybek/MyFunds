
package com.example.myfunds.Navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import com.example.myfunds.UI.AboutUsScreen
import com.example.myfunds.UI.BudgetScreen
import com.example.myfunds.UI.BudgetingGuideScreen
import com.example.myfunds.UI.ProfileScreen
import com.example.myfunds.UI.MonthlySetupScreen
import com.example.myfunds.UI.CanIAffordItScreen
import com.example.myfunds.UI.DashboardScreen
import com.example.myfunds.theme.MyFundsTheme
import com.example.myfunds.theme.MyFundsColors

@Composable
fun AppNavigation(onSignOut: () -> Unit = {}) {

    var currentScreen by rememberSaveable {
        mutableStateOf("home")
    }

    // Category the Budget screen should open on (null = the first one)
    var budgetCategory by rememberSaveable {
        mutableStateOf<String?>(null)
    }

    // True when the user opened a screen from the Dashboard, so Back returns to the Dashboard
    var cameFromDashboard by rememberSaveable {
        mutableStateOf(false)
    }

    MyFundsTheme {

        Surface(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding(),
            color = MyFundsColors.Background
        ) {

            when (currentScreen) {

                // ==================================
                // HOME SCREEN
                // ==================================

                "home" -> {

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(MyFundsColors.Background)
                    ) {

                        // Decorative lavender circle
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopStart)
                                .padding(start = 16.dp, top = 35.dp)
                                .height(100.dp)
                                .fillMaxWidth(0.3f)
                                .background(
                                    MyFundsColors.LavenderLight,
                                    CircleShape
                                )
                        )

                        // Decorative blue circle
                        Box(
                            modifier = Modifier
                                .align(Alignment.BottomEnd)
                                .padding(end = 20.dp, bottom = 100.dp)
                                .height(120.dp)
                                .fillMaxWidth(0.35f)
                                .background(
                                    MyFundsColors.PeriwinkleLight,
                                    CircleShape
                                )
                        )

                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .verticalScroll(rememberScrollState())
                                .padding(32.dp),

                            horizontalAlignment = Alignment.CenterHorizontally,

                            verticalArrangement = Arrangement.Center
                        ) {

                            Text(
                                text = "MyFunds",
                                style = MaterialTheme.typography.headlineLarge,
                                color = MyFundsColors.TextPrimary
                            )

                            Spacer(
                                modifier = Modifier.height(8.dp)
                            )

                            Text(
                                text = "Check what you can safely spend today.",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MyFundsColors.TextSecondary
                            )

                            Spacer(
                                modifier = Modifier.height(40.dp)
                            )

                            // 1. PROFILE BUTTON - TEAL

                            Button(
                                onClick = {
                                    currentScreen = "profile"
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(58.dp),

                                shape = MaterialTheme.shapes.large,

                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MyFundsColors.Teal,
                                    contentColor = MyFundsColors.TextPrimary
                                )
                            ) {
                                Text(
                                    text = "Profile",
                                    style = MaterialTheme.typography.titleMedium
                                )
                            }

                            Spacer(
                                modifier = Modifier.height(16.dp)
                            )

                            // 2. MONTHLY BUDGET BUTTON - TEAL

                            Button(
                                onClick = {
                                    currentScreen = "setup"
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(58.dp),

                                shape = MaterialTheme.shapes.large,

                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MyFundsColors.Teal,
                                    contentColor = MyFundsColors.TextPrimary
                                )
                            ) {
                                Text(
                                    text = "Monthly Budget",
                                    style = MaterialTheme.typography.titleMedium
                                )
                            }

                            Spacer(
                                modifier = Modifier.height(16.dp)
                            )

                            // 3. BUDGET BUTTON - PERIWINKLE

                            Button(
                                onClick = {
                                    budgetCategory = null
                                    currentScreen = "budget"
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(58.dp),

                                shape = MaterialTheme.shapes.large,

                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MyFundsColors.Periwinkle,
                                    contentColor = MyFundsColors.TextPrimary
                                )
                            ) {
                                Text(
                                    text = "Budget",
                                    style = MaterialTheme.typography.titleMedium
                                )
                            }

                            Spacer(
                                modifier = Modifier.height(16.dp)
                            )

                            // 4. DASHBOARD BUTTON - PERIWINKLE

                            Button(
                                onClick = {
                                    currentScreen = "dashboard"
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(58.dp),

                                shape = MaterialTheme.shapes.large,

                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MyFundsColors.Periwinkle,
                                    contentColor = MyFundsColors.TextPrimary
                                )
                            ) {
                                Text(
                                    text = "Dashboard",
                                    style = MaterialTheme.typography.titleMedium
                                )
                            }

                            Spacer(
                                modifier = Modifier.height(16.dp)
                            )

                            // 5. CAN I AFFORD IT? BUTTON - LAVENDER

                            Button(
                                onClick = {
                                    currentScreen = "purchaseChecker"
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(58.dp),

                                shape = MaterialTheme.shapes.large,

                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MyFundsColors.Lavender,
                                    contentColor = MyFundsColors.TextPrimary
                                )
                            ) {
                                Text(
                                    text = "Can I Afford It?",
                                    style = MaterialTheme.typography.titleMedium
                                )
                            }

                            Spacer(
                                modifier = Modifier.height(16.dp)
                            )

                            // 6. BUDGETING GUIDE BUTTON - SOFT MINT

                            Button(
                                onClick = {
                                    currentScreen = "guide"
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(58.dp),

                                shape = MaterialTheme.shapes.large,

                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MyFundsColors.TealLight,
                                    contentColor = MyFundsColors.TextPrimary
                                )
                            ) {
                                Text(
                                    text = "Budgeting Guide",
                                    style = MaterialTheme.typography.titleMedium
                                )
                            }

                            Spacer(
                                modifier = Modifier.height(16.dp)
                            )

                            // ABOUT US BUTTON (same style as Sign out)

                            TextButton(onClick = { currentScreen = "about" }) {
                                Text("About Us")
                            }

                            Spacer(
                                modifier = Modifier.height(64.dp)
                            )

                            // SIGN OUT BUTTON

                            TextButton(onClick = onSignOut) {
                                Text("Sign out")
                            }
                        }
                    }
                }

                // ==================================
                // DASHBOARD SCREEN
                // ==================================

                "dashboard" -> {

                    Column(
                        modifier = Modifier.fillMaxSize()
                    ) {

                        Button(
                            onClick = {
                                currentScreen = "home"
                            },
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text("Back")
                        }

                        DashboardScreen(
                            onOpenSetup = {
                                cameFromDashboard = true
                                currentScreen = "setup"
                            },
                            onOpenBudget = {
                                budgetCategory = null
                                cameFromDashboard = true
                                currentScreen = "budget"
                            },
                            onOpenBudgetCategory = { category ->
                                budgetCategory = category
                                cameFromDashboard = true
                                currentScreen = "budget"
                            },
                            onOpenAfford = {
                                cameFromDashboard = true
                                currentScreen = "purchaseChecker"
                            }
                        )
                    }
                }

                // ==================================
                // PROFILE SCREEN
                // ==================================

                "profile" -> {

                    Column(
                        modifier = Modifier.fillMaxSize()
                    ) {

                        Button(
                            onClick = {
                                currentScreen = "home"
                            },
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text("Back")
                        }

                        ProfileScreen(onSignOut = onSignOut)
                    }
                }

                // ==================================
                // BUDGET SCREEN
                // ==================================

                "budget" -> {

                    Column(
                        modifier = Modifier.fillMaxSize()
                    ) {

                        Button(
                            onClick = {
                                currentScreen = if (cameFromDashboard) "dashboard" else "home"
                                cameFromDashboard = false
                            },
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text("Back")
                        }

                        BudgetScreen(
                            onOpenSetup = { currentScreen = "setup" },
                            startCategory = budgetCategory
                        )
                    }
                }

                // ==================================
                // MONTHLY SETUP SCREEN
                // ==================================

                "setup" -> {

                    MonthlySetupScreen(
                        onBack = {
                            currentScreen = if (cameFromDashboard) "dashboard" else "home"
                            cameFromDashboard = false
                        }
                    )
                }

                // ==================================
                // ABOUT US SCREEN
                // ==================================

                "about" -> {

                    Column(
                        modifier = Modifier.fillMaxSize()
                    ) {

                        Button(
                            onClick = {
                                currentScreen = "home"
                            },
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text("Back")
                        }

                        AboutUsScreen()
                    }
                }

                // ==================================
                // BUDGETING GUIDE SCREEN
                // ==================================

                "guide" -> {

                    Column(
                        modifier = Modifier.fillMaxSize()
                    ) {

                        Button(
                            onClick = {
                                currentScreen = "home"
                            },
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text("Back")
                        }

                        BudgetingGuideScreen()
                    }
                }

                // ==================================
                // CAN I AFFORD IT? SCREEN
                // ==================================

                "purchaseChecker" -> {

                    Column(
                        modifier = Modifier.fillMaxSize()
                    ) {

                        Button(
                            onClick = {
                                currentScreen = if (cameFromDashboard) "dashboard" else "home"
                                cameFromDashboard = false
                            },
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text("Back")
                        }

                        CanIAffordItScreen(
                            onAskAIAdvisor = { result ->

                                // AI Purchase Checker navigation
                                // will be connected when that screen is implemented.

                            }
                        )
                    }
                }
            }
        }
    }
}
