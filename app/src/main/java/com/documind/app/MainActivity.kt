
package com.documind.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.documind.app.presentation.splash.SplashScreen
import com.documind.app.ui.theme.DocuMindTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            DocuMindTheme {
                SplashScreen()
            }
        }
    }
}
