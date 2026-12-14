package com.example.myfunds

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import coil3.ImageLoader
import coil3.compose.setSingletonImageLoaderFactory
import coil3.network.ktor3.KtorNetworkFetcherFactory
import com.example.myfunds.Navigation.AppNavigation
import com.example.myfunds.Navigation.AuthGate

@Composable
fun App() {
    // Lets Coil download images from links (used for the profile photo) on every platform.
    setSingletonImageLoaderFactory { context ->
        ImageLoader.Builder(context)
            .components { add(KtorNetworkFetcherFactory()) }
            .build()
    }

    MaterialTheme {
        AuthGate { onSignOut ->
            AppNavigation(onSignOut = onSignOut)
        }
    }
}