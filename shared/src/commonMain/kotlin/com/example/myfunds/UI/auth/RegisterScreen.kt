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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import com.example.myfunds.Utils.AuthValidator
import com.example.myfunds.ViewModels.AuthViewModel
import com.example.myfunds.theme.MyFundsColors

@Composable
fun RegisterScreen(viewModel: AuthViewModel, onGoToLogin: () -> Unit) {
    var name by rememberSaveable { mutableStateOf("") }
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
        IconButton(onClick = { viewModel.clearMessages(); onGoToLogin() }, modifier = Modifier.padding(start = 8.dp, top = 8.dp)) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = MyFundsColors.TextPrimary)
        }

        RegisterBanner()

        Column(Modifier.padding(horizontal = 24.dp, vertical = 24.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Text("Create your account", style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.ExtraBold, color = MyFundsColors.TextPrimary)
            Text("Set up once, then check your budget in seconds.", style = MaterialTheme.typography.bodyLarge, color = MyFundsColors.TextSecondary)
            Spacer(Modifier.height(6.dp))

            AuthField(name, { name = it }, "Full name", Icons.Default.Person, MyFundsColors.IconBackground)
            AuthField(email, { email = it }, "Email", Icons.Default.Email, MyFundsColors.IconBackground, KeyboardType.Email)
            PasswordField(password, "Password", MyFundsColors.IconBackground) { password = it }

            PasswordRule(met = password.length >= AuthValidator.MIN_PASSWORD_LENGTH)

            AuthMessages(viewModel)

            Button(
                onClick = { viewModel.register(name, email, password) },
                enabled = !viewModel.loading,
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MyFundsColors.Teal, contentColor = MyFundsColors.TextPrimary),
                modifier = Modifier.fillMaxWidth().height(60.dp),
            ) { Text(if (viewModel.loading) "Creating account..." else "Create account", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium) }

            AuthSwitchRow("Already have an account?", "Sign in") { viewModel.clearMessages(); onGoToLogin() }
        }
    }
}