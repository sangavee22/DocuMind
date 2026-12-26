
package com.documind.app

import android.os.Bundle

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

import com.documind.app.data.local.createOnboardingDataStore
import com.documind.app.data.repository.OnboardingRepositoryImpl
import com.documind.app.domain.repository.OnboardingRepository

import com.documind.app.presentation.entry.EntryViewModel
import com.documind.app.presentation.entry.EntryDestination

import com.documind.app.presentation.onboarding.OnboardingScreen
import com.documind.app.presentation.auth.navigation.AuthNavHost

import com.documind.app.ui.theme.DocuMindTheme


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        // STEP 1: Create DataStore
        val onboardingDataStore =
            createOnboardingDataStore(applicationContext)

        // STEP 2: Create Repository
        val onboardingRepository: OnboardingRepository =
            OnboardingRepositoryImpl(onboardingDataStore)

        // STEP 3: Create ViewModel Factory
        val viewModelFactory =
            object : ViewModelProvider.Factory {

                override fun <T : ViewModel> create(
                    modelClass: Class<T>
                ): T {

                    if (modelClass.isAssignableFrom(
                            EntryViewModel::class.java
                        )
                    ) {

                        @Suppress("UNCHECKED_CAST")
                        return EntryViewModel(
                            onboardingRepository
                        ) as T
                    }

                    throw IllegalArgumentException(
                        "Unknown ViewModel class"
                    )
                }
            }

        // STEP 4: Initialize EntryViewModel
        val entryViewModel = ViewModelProvider(
            this,
            viewModelFactory
        )[EntryViewModel::class.java]

        // STEP 5: Display Compose UI
        setContent {

            DocuMindTheme {

                // Observe destination changes from ViewModel
                val destination by
                entryViewModel.destination.collectAsState()

                // Display the appropriate screen
                when (destination) {

                    EntryDestination.Loading -> {
                        LoadingScreen()
                    }

                    EntryDestination.Onboarding -> {

                        OnboardingScreen(
                            onGetStarted = {
                                entryViewModel.completeOnboarding()
                            }
                        )
                    }

                    EntryDestination.Login -> {

                        AuthNavHost()
                    }
                }
            }
        }
    }
}


// Loading screen displayed while checking onboarding status
@Composable
fun LoadingScreen() {

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        CircularProgressIndicator()
    }
}
