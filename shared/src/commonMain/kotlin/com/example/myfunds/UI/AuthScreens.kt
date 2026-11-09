package com.example.myfunds.UI

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.myfunds.ViewModels.AuthViewModel
import com.example.myfunds.theme.MyFundsColors

@Composable
fun LoginScreen(viewModel: AuthViewModel, onGoToRegister: () -> Unit) {
    var email by rememberSaveable { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    AuthLayout(title = "Welcome back", subtitle = "Sign in to see your plan.") {
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth(),
        )
        PasswordField(password) { password = it }
        Messages(viewModel)
        Button(
            onClick = { viewModel.login(email, password) },
            enabled = !viewModel.loading,
            modifier = Modifier.fillMaxWidth().height(52.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MyFundsColors.Teal,
                contentColor = MyFundsColors.TextPrimary,
            ),
        ) { Text(if (viewModel.loading) "Signing in..." else "Sign In") }
        TextButton(onClick = { viewModel.clearMessages(); onGoToRegister() }) {
            Text("Create an account")
        }
    }
}

@Composable
fun RegisterScreen(viewModel: AuthViewModel, onGoToLogin: () -> Unit) {
    var name by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    AuthLayout(title = "Create your account", subtitle = "Your data stays private to you.") {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Name") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
        )
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth(),
        )
        PasswordField(password, label = "Password (at least 8 characters)") { password = it }
        Messages(viewModel)
        Button(
            onClick = { viewModel.register(name, email, password) },
            enabled = !viewModel.loading,
            modifier = Modifier.fillMaxWidth().height(52.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MyFundsColors.Teal,
                contentColor = MyFundsColors.TextPrimary,
            ),
        ) { Text(if (viewModel.loading) "Creating account..." else "Create Account") }
        TextButton(onClick = { viewModel.clearMessages(); onGoToLogin() }) {
            Text("Already have an account?")
        }
    }
}

@Composable
private fun AuthLayout(
    title: String,
    subtitle: String,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MyFundsColors.Background)
            .statusBarsPadding()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text("MyFunds", style = MaterialTheme.typography.headlineLarge, color = MyFundsColors.TextPrimary)
        Text(title, style = MaterialTheme.typography.titleLarge, color = MyFundsColors.TextPrimary)
        Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = MyFundsColors.TextSecondary)
        Spacer(Modifier.height(8.dp))
        content()
    }
}

@Composable
private fun PasswordField(
    value: String,
    label: String = "Password",
    onValueChange: (String) -> Unit,
) {
    var visible by remember { mutableStateOf(false) }
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        singleLine = true,
        visualTransformation = if (visible) VisualTransformation.None else PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        trailingIcon = {
            IconButton(onClick = { visible = !visible }) {
                Icon(
                    imageVector = if (visible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                    contentDescription = if (visible) "Hide password" else "Show password",
                )
            }
        },
        modifier = Modifier.fillMaxWidth(),
    )
}

@Composable
private fun Messages(viewModel: AuthViewModel) {
    if (viewModel.errors.isNotEmpty()) {
        Card(
            colors = CardDefaults.cardColors(containerColor = MyFundsColors.ErrorBackground),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(Modifier.padding(12.dp)) {
                viewModel.errors.forEach { Text(it, color = MyFundsColors.TextPrimary) }
            }
        }
    }
    viewModel.notice?.let {
        Card(
            colors = CardDefaults.cardColors(containerColor = MyFundsColors.InfoBackground),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(it, modifier = Modifier.padding(12.dp), color = MyFundsColors.TextPrimary)
        }
    }
}