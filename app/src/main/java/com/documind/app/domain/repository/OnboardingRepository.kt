package com.documind.app.domain.repository


import kotlinx.coroutines.flow.Flow

// Defines the operations required by the onboarding feature.
interface OnboardingRepository {

    // Observes whether the user has completed onboarding.
    fun isOnboardingCompleted(): Flow<Boolean>

    // Saves onboarding completion status.
    suspend fun completeOnboarding()
}
