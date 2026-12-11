/*
 * Owner: Elnara Kanybek
 * AI usage: 50% (code written with AI assistance)
 */

package com.example.myfunds.Navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myfunds.ViewModels.AuthViewModel
import com.example.myfunds.theme.MyFundsColors
import com.example.myfunds.theme.MyFundsTheme
import com.example.myfunds.UI.auth.LoginScreen
import com.example.myfunds.UI.auth.RegisterScreen

/**
 * Only shows [content] when a user is signed in.
 * Signed-out users can only reach the login and registration screens.
 */
@Composable
fun AuthGate(content: @Composable (onSignOut: () -> Unit) -> Unit) {
    val authViewModel: AuthViewModel = viewModel { AuthViewModel() }
    var showRegister by rememberSaveable { mutableStateOf(false) }

    MyFundsTheme {
        when {
            !authViewModel.ready -> Box(
                modifier = Modifier.fillMaxSize().background(MyFundsColors.Background),
                contentAlignment = Alignment.Center,
            ) { CircularProgressIndicator(color = MyFundsColors.Teal) }

            !authViewModel.signedIn ->
                if (showRegister) RegisterScreen(authViewModel) { showRegister = false }
                else LoginScreen(authViewModel) { showRegister = true }

            else -> content(authViewModel::logout)
        }
    }
}