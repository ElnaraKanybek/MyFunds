/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.UI.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.myfunds.ViewModels.AuthViewModel
import com.example.myfunds.theme.MyFundsColors

@Composable
fun LoginScreen(viewModel: AuthViewModel, onGoToRegister: () -> Unit) {
    var email by rememberSaveable { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MyFundsColors.White)
            .statusBarsPadding()
            .imePadding()
            .verticalScroll(rememberScrollState()),
    ) {
        LoginBanner()

        Column(Modifier.padding(horizontal = 24.dp, vertical = 28.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Text("Welcome back", style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.ExtraBold, color = MyFundsColors.TextPrimary)
            Text("Check what you can safely spend today.", style = MaterialTheme.typography.bodyLarge, color = MyFundsColors.TextSecondary)
            Spacer(Modifier.height(6.dp))

            AuthField(email, { email = it }, "Email", Icons.Default.Email, MyFundsColors.IconBackground, KeyboardType.Email)
            PasswordField(password, "Password", MyFundsColors.PeriwinkleLight) { password = it }

            AuthMessages(viewModel)

            Button(
                onClick = { viewModel.login(email, password) },
                enabled = !viewModel.loading,
                shape = RoundedCornerShape(30.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MyFundsColors.Teal, contentColor = MyFundsColors.TextPrimary),
                modifier = Modifier.fillMaxWidth().height(60.dp),
            ) { Text(if (viewModel.loading) "Signing in..." else "Sign in", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium) }

            AuthSwitchRow("New here?", "Create an account") { viewModel.clearMessages(); onGoToRegister() }
        }
    }
}