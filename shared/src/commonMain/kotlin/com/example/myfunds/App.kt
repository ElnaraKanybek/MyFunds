package com.example.myfunds

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import com.example.myfunds.Navigation.AppNavigation
import com.example.myfunds.Navigation.AuthGate

@Composable
fun App() {
    MaterialTheme {
        AuthGate { onSignOut ->
            AppNavigation(onSignOut = onSignOut)
        }
    }
}