package com.example.myfunds

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        appContext = applicationContext


        intent?.data?.toString()?.let { ExternalUriHandler.onNewUri(it) }

        setContent {
            App()
        }
    }


    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        intent.data?.toString()?.let { ExternalUriHandler.onNewUri(it) }
    }
}