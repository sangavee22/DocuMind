
package com.documind.app

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.platform.LocalContext
import com.documind.app.presentation.onboarding.OnboardingScreen
import com.documind.app.ui.theme.DocuMindTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            DocuMindTheme {

                val context = LocalContext.current

                OnboardingScreen(
                    onGetStarted = {
                        Toast.makeText(
                            context,
                            "Welcome to DocuMind!",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                )
            }
        }
    }
}
