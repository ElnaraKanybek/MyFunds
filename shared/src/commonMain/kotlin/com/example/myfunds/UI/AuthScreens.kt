package com.example.myfunds.UI

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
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
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.myfunds.Utils.AuthValidator
import com.example.myfunds.ViewModels.AuthViewModel
import com.example.myfunds.theme.MyFundsColors

// ------------------------------------------------------------------ Login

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
        // Banner with logo and wallet illustration
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
                .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
                .background(MyFundsColors.LavenderLight),
        ) {
            Blob(MyFundsColors.PeriwinkleLight, 190.dp, Alignment.TopEnd, 40.dp, (-60).dp)
            Blob(MyFundsColors.Lavender, 170.dp, Alignment.BottomStart, (-50).dp, 60.dp)
            Blob(MyFundsColors.LavenderLight, 150.dp, Alignment.BottomEnd, 40.dp, 50.dp)
            Row(
                modifier = Modifier.align(Alignment.TopStart).padding(start = 24.dp, top = 24.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier.size(52.dp).clip(RoundedCornerShape(16.dp)).background(MyFundsColors.Teal),
                    contentAlignment = Alignment.Center,
                ) { Icon(Icons.Default.AttachMoney, contentDescription = null, tint = MyFundsColors.TextPrimary) }
                Spacer(Modifier.width(14.dp))
                Text("MyFunds", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = MyFundsColors.TextPrimary)
            }
            Icon(
                Icons.Default.AccountBalanceWallet,
                contentDescription = null,
                tint = MyFundsColors.Periwinkle,
                modifier = Modifier.align(Alignment.Center).padding(top = 40.dp).size(110.dp),
            )
        }

        Column(Modifier.padding(horizontal = 24.dp, vertical = 28.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Text("Welcome back", style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.ExtraBold, color = MyFundsColors.TextPrimary)
            Text("Check what you can safely spend today.", style = MaterialTheme.typography.bodyLarge, color = MyFundsColors.TextSecondary)
            Spacer(Modifier.height(6.dp))

            AuthField(email, { email = it }, "Email", Icons.Default.Email, MyFundsColors.IconBackground, KeyboardType.Email)
            PasswordField(password, "Password", MyFundsColors.PeriwinkleLight) { password = it }

            Messages(viewModel)

            Button(
                onClick = { viewModel.login(email, password) },
                enabled = !viewModel.loading,
                shape = RoundedCornerShape(30.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MyFundsColors.Teal, contentColor = MyFundsColors.TextPrimary),
                modifier = Modifier.fillMaxWidth().height(60.dp),
            ) { Text(if (viewModel.loading) "Signing in..." else "Sign in", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium) }

            SwitchRow("New here?", "Create an account") { viewModel.clearMessages(); onGoToRegister() }
        }
    }
}

// --------------------------------------------------------------- Register

@Composable
fun RegisterScreen(viewModel: AuthViewModel, onGoToLogin: () -> Unit) {
    var name by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val longEnough = password.length >= AuthValidator.MIN_PASSWORD_LENGTH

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

        // Banner card
        Box(
            modifier = Modifier
                .padding(horizontal = 20.dp)
                .fillMaxWidth()
                .height(160.dp)
                .clip(RoundedCornerShape(28.dp))
                .background(MyFundsColors.LavenderLight),
        ) {
            Blob(MyFundsColors.Periwinkle, 170.dp, Alignment.BottomStart, (-40).dp, 50.dp)
            Blob(MyFundsColors.Lavender, 150.dp, Alignment.TopEnd, 30.dp, (-50).dp)
            Blob(MyFundsColors.Periwinkle.copy(alpha = 0.7f), 90.dp, Alignment.BottomCenter, 40.dp, 40.dp)
            Row(Modifier.align(Alignment.Center), verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(56.dp).clip(RoundedCornerShape(16.dp)).background(MyFundsColors.White),
                    contentAlignment = Alignment.Center,
                ) { Icon(Icons.Default.AccountBalanceWallet, contentDescription = null, tint = MyFundsColors.Teal) }
                Spacer(Modifier.width(14.dp))
                Text("MyFunds", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = MyFundsColors.TextPrimary)
            }
        }

        Column(Modifier.padding(horizontal = 24.dp, vertical = 24.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Text("Create your account", style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.ExtraBold, color = MyFundsColors.TextPrimary)
            Text("Set up once, then check your budget in seconds.", style = MaterialTheme.typography.bodyLarge, color = MyFundsColors.TextSecondary)
            Spacer(Modifier.height(6.dp))

            AuthField(name, { name = it }, "Full name", Icons.Default.Person, MyFundsColors.IconBackground)
            AuthField(email, { email = it }, "Email", Icons.Default.Email, MyFundsColors.IconBackground, KeyboardType.Email)
            PasswordField(password, "Password", MyFundsColors.IconBackground) { password = it }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = if (longEnough) MyFundsColors.Success else MyFundsColors.TextDisabled,
                    modifier = Modifier.size(24.dp),
                )
                Spacer(Modifier.width(10.dp))
                Text(
                    "At least ${AuthValidator.MIN_PASSWORD_LENGTH} characters",
                    fontWeight = FontWeight.SemiBold,
                    color = if (longEnough) MyFundsColors.Success else MyFundsColors.TextSecondary,
                )
            }

            Messages(viewModel)

            Button(
                onClick = { viewModel.register(name, email, password) },
                enabled = !viewModel.loading,
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MyFundsColors.Teal, contentColor = MyFundsColors.TextPrimary),
                modifier = Modifier.fillMaxWidth().height(60.dp),
            ) { Text(if (viewModel.loading) "Creating account..." else "Create account", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium) }

            SwitchRow("Already have an account?", "Sign in") { viewModel.clearMessages(); onGoToLogin() }
        }
    }
}

// ---------------------------------------------------------------- Pieces

@Composable
private fun BoxScope.Blob(
    color: Color,
    size: Dp,
    alignment: Alignment,
    x: Dp,
    y: Dp,
    shape: Shape = CircleShape,
) {
    Box(
        modifier = Modifier
            .align(alignment)
            .offset(x = x, y = y)
            .size(size)
            .clip(shape)
            .background(color),
    )
}

@Composable
private fun AuthField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    icon: ImageVector,
    iconBackground: Color,
    keyboardType: KeyboardType = KeyboardType.Text,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    trailing: (@Composable () -> Unit)? = null,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        singleLine = true,
        shape = RoundedCornerShape(24.dp),
        leadingIcon = {
            Box(
                modifier = Modifier.size(40.dp).clip(RoundedCornerShape(14.dp)).background(iconBackground),
                contentAlignment = Alignment.Center,
            ) { Icon(icon, contentDescription = null, tint = MyFundsColors.TextPrimary, modifier = Modifier.size(20.dp)) }
        },
        trailingIcon = trailing,
        visualTransformation = visualTransformation,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedBorderColor = MyFundsColors.Border,
            focusedBorderColor = MyFundsColors.Teal,
        ),
        modifier = Modifier.fillMaxWidth(),
    )
}

@Composable
private fun PasswordField(
    value: String,
    label: String,
    iconBackground: Color,
    onValueChange: (String) -> Unit,
) {
    var visible by remember { mutableStateOf(false) }
    AuthField(
        value = value,
        onValueChange = onValueChange,
        label = label,
        icon = Icons.Default.Lock,
        iconBackground = iconBackground,
        keyboardType = KeyboardType.Password,
        visualTransformation = if (visible) VisualTransformation.None else PasswordVisualTransformation(),
        trailing = {
            IconButton(onClick = { visible = !visible }) {
                Icon(
                    imageVector = if (visible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                    contentDescription = if (visible) "Hide password" else "Show password",
                    tint = MyFundsColors.TextSecondary,
                )
            }
        },
    )
}

@Composable
private fun SwitchRow(question: String, action: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(question, color = MyFundsColors.TextSecondary)
        TextButton(onClick = onClick) {
            Text(action, fontWeight = FontWeight.Bold, color = MyFundsColors.TealDark)
        }
    }
}

@Composable
private fun Messages(viewModel: AuthViewModel) {
    if (viewModel.errors.isNotEmpty()) {
        Card(
            colors = CardDefaults.cardColors(containerColor = MyFundsColors.ErrorBackground),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(Modifier.padding(14.dp)) {
                viewModel.errors.forEach { Text(it, color = MyFundsColors.TextPrimary) }
            }
        }
    }
    viewModel.notice?.let {
        Card(
            colors = CardDefaults.cardColors(containerColor = MyFundsColors.InfoBackground),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(it, modifier = Modifier.padding(14.dp), color = MyFundsColors.TextPrimary)
        }
    }
}