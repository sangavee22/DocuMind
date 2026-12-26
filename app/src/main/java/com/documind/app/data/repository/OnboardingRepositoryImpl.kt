package com.documind.app.data.repository



import com.documind.app.data.local.OnboardingDataStore
import com.documind.app.domain.repository.OnboardingRepository
import kotlinx.coroutines.flow.Flow

// Implements the onboarding repository contract.
class OnboardingRepositoryImpl(
    private val onboardingDataStore: OnboardingDataStore
) : OnboardingRepository {

    // Returns onboarding completion status from DataStore.
    override fun isOnboardingCompleted(): Flow<Boolean> {
        return onboardingDataStore.isOnboardingCompleted
    }

    // Saves onboarding completion status in DataStore.
    override suspend fun completeOnboarding() {
        onboardingDataStore.saveOnboardingCompleted()
    }
}
