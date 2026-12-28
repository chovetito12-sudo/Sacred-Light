package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.firebase.configureAppCheck
import com.example.ui.SacredLightApp
import com.example.ui.theme.SacredLightTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // STEP 1: Initialize offline Web App synced catalogs & Firebase App Check before UI renders.
        com.example.data.offline.WebAppCatalogSyncLoader.init(applicationContext)
        configureAppCheck(this, intent)

        // STEP 2: Enable edge-to-edge layout and render Compose UI.
        enableEdgeToEdge()
        setContent {
            SacredLightTheme {
                SacredLightApp()
            }
        }
    }
}
