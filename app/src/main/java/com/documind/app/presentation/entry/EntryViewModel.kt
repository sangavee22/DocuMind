
package com.documind.app.presentation.entry

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.documind.app.domain.repository.OnboardingRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// Represents the possible screens when the application starts.
sealed interface EntryDestination {

    // Displayed while checking onboarding status.
    data object Loading : EntryDestination

    // Displayed for first-time users.
    data object Onboarding : EntryDestination

    // Displayed for returning users.
    data object Login : EntryDestination
}

class EntryViewModel(
    private val onboardingRepository: OnboardingRepository
) : ViewModel() {

    // Private mutable state.
    // Only EntryViewModel can update the destination.
    private val _destination =
        MutableStateFlow<EntryDestination>(
            EntryDestination.Loading
        )

    // Public read-only state for the UI.
    val destination: StateFlow<EntryDestination> =
        _destination.asStateFlow()

    init {

        // Check whether onboarding has already been completed.
        viewModelScope.launch {

            onboardingRepository
                .isOnboardingCompleted()
                .collect { isCompleted ->

                    // Select the appropriate destination.
                    _destination.value =
                        if (isCompleted) {
                            EntryDestination.Login
                        } else {
                            EntryDestination.Onboarding
                        }
                }
        }
    }

    // Called when the user finishes or skips onboarding.
    fun completeOnboarding() {

        viewModelScope.launch {

            // Save onboarding completion in DataStore.
            onboardingRepository.completeOnboarding()

            // Navigate to Login after saving.
            _destination.value = EntryDestination.Login
        }
    }
}
