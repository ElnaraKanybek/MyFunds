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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.MoneyOff
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.material.icons.filled.ShoppingCart
import com.example.myfunds.UI.components.HomeMenuButton
import com.example.myfunds.UI.nospend.NoSpendChallengeScreen
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import com.example.myfunds.ExternalUriHandler

import com.example.myfunds.UI.AboutUsScreen
import com.example.myfunds.UI.BudgetScreen
import com.example.myfunds.UI.BudgetingGuideScreen
import com.example.myfunds.UI.profile.ProfileScreen
import com.example.myfunds.Supabase.ProfileRepository
import com.example.myfunds.Utils.AppCurrency
import com.example.myfunds.Utils.CurrencySettings
import com.example.myfunds.UI.monthlysetup.MonthlySetupScreen
import com.example.myfunds.UI.CanIAffordItScreen
import com.example.myfunds.UI.DashboardScreen
import com.example.myfunds.theme.MyFundsTheme
import com.example.myfunds.theme.MyFundsColors

import androidx.compose.runtime.LaunchedEffect
import androidx.navigation3.runtime.deeplink.DeepLinkUri
import com.example.myfunds.dashboardMatcher
import com.example.myfunds.NoSpendScreenKey
import com.example.myfunds.decodeUriText
import com.example.myfunds.noSpendMatcher
import com.example.myfunds.sendNoSpendResultToLauncher
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.deeplink.DeepLinkRequest
import androidx.compose.runtime.LaunchedEffect
import com.example.myfunds.dashboardMatcher
@Composable
fun AppNavigation(onSignOut: () -> Unit = {}) {

    // Load the user's currency once, so every screen shows the right symbol.
    LaunchedEffect(Unit) {
        try {
            CurrencySettings.current = AppCurrency.fromCode(ProfileRepository.load().currency)
        } catch (e: Exception) {
            if (e is kotlinx.coroutines.CancellationException) throw e
            CurrencySettings.reset()
        }
    }

    // The next user who signs in on this device starts with the default currency.
    val signOut = {
        CurrencySettings.reset()
        onSignOut()
    }

    var currentScreen by rememberSaveable {
        mutableStateOf("home")
    }
    LaunchedEffect(Unit) {
        ExternalUriHandler.listener = { uriString ->

            val matchResult = dashboardMatcher.match(DeepLinkRequest(DeepLinkUri(uriString)))

            if (matchResult != null) {

                currentScreen = "dashboard"
            }
        }
    }

    // Category the Budget screen should open on (null = the first one)
    var budgetCategory by rememberSaveable {
        mutableStateOf<String?>(null)
    }

    // True when the user opened a screen from the Dashboard, so Back returns to the Dashboard
    var cameFromDashboard by rememberSaveable {
        mutableStateOf(false)
    }

    // Set when the Impulse Pause launcher opened the No-Spend Challenge, so the
    // screen can show why and offer a way back. Null when opened from Home.
    var noSpendRequest by remember {
        mutableStateOf<NoSpendScreenKey?>(null)
    }

    // One listener for every launcher. ExternalUriHandler holds a single
    // listener, so setting it twice would make the second replace the first.
    DisposableEffect(Unit) {
        ExternalUriHandler.listener = { uri ->
            val request = DeepLinkRequest(DeepLinkUri(uri))
            val noSpendKey = noSpendMatcher.match(request)?.key as? NoSpendScreenKey
            val path = uri.substringBefore("?").substringAfterLast("/")

            when {
                // Mariya's launcher
                dashboardMatcher.match(request) != null -> currentScreen = "dashboard"

                // Elnara's launcher (Impulse Pause)
                noSpendKey != null -> {
                    noSpendRequest = noSpendKey.copy(item = decodeUriText(noSpendKey.item))
                    currentScreen = "noSpend"
                }

                // Youana's launcher
                path == "guide" -> currentScreen = "guide"
            }
        }
        onDispose {
            ExternalUriHandler.listener = null
        }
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
                                .padding(horizontal = 24.dp, vertical = 16.dp),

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
                                modifier = Modifier.height(24.dp)
                            )

                            HomeMenuButton(
                                icon = Icons.Default.Person,
                                title = "Profile",
                                color = MyFundsColors.Teal,
                                onClick = { currentScreen = "profile" }
                            )

                            Spacer(modifier = Modifier.height(10.dp))
                            HomeMenuButton(
                                icon = Icons.Default.CalendarMonth,
                                title = "Monthly Setup",
                                color = MyFundsColors.Teal,
                                onClick = { currentScreen = "setup" }
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            HomeMenuButton(
                                icon = Icons.Default.PieChart,
                                title = "Budget",
                                color = MyFundsColors.Periwinkle,
                                onClick = {
                                    // Open on the first category, not the last one viewed
                                    budgetCategory = null
                                    currentScreen = "budget"
                                }
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            HomeMenuButton(
                                icon = Icons.Default.Dashboard,
                                title = "Dashboard",
                                color = MyFundsColors.Periwinkle,
                                onClick = { currentScreen = "dashboard" }
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            HomeMenuButton(
                                icon = Icons.Default.ShoppingCart,
                                title = "Can I Afford It?",
                                color = MyFundsColors.Lavender,
                                onClick = { currentScreen = "purchaseChecker" }
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            HomeMenuButton(
                                icon = Icons.Default.MoneyOff,
                                title = "No-Spend Challenge",
                                color = MyFundsColors.LavenderLight,
                                onClick = { currentScreen = "noSpend" }
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            HomeMenuButton(
                                icon = Icons.AutoMirrored.Filled.MenuBook,
                                title = "Budgeting Guide",
                                color = MyFundsColors.TealLight,
                                onClick = { currentScreen = "guide" }
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            // ABOUT US BUTTON (plain text button)

                            TextButton(onClick = { currentScreen = "about" }) {
                                Text("About Us")
                            }
                        }
                    }
                }

                // ==================================
                // NO-SPEND CHALLENGE SCREEN
                // ==================================

                "noSpend" -> {

                    NoSpendChallengeScreen(
                        onBack = {
                            currentScreen = "home"
                        },
                        launchRequest = noSpendRequest,
                        onReturnToLauncher = { result ->
                            // Hand the result back, and leave MyFunds on Home
                            // in case the user comes back to it later.
                            noSpendRequest = null
                            currentScreen = "home"
                            sendNoSpendResultToLauncher(result)
                        }
                    )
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

                        ProfileScreen(onSignOut = signOut)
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

                        CanIAffordItScreen()
                    }
                }
            }
        }
    }
}
