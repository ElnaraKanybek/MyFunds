
package com.example.myfunds

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        appContext = applicationContext


        intent?.data?.toString()?.let { ExternalUriHandler.onNewUri(it) }

        // Handle deep links when the app is launched
        intent?.data?.toString()?.let { uri ->
            ExternalUriHandler.onNewUri(uri)
        }

        setContent {
            App()
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)

        // Handle deep links when the app is already running
        intent.data?.toString()?.let { uri ->
            ExternalUriHandler.onNewUri(uri)
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}


