package com.documind.app.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Creates a DataStore instance associated with the application Context.
//
// This delegate ensures that we use a single DataStore instance
// for the onboarding preferences.
private val Context.onboardingDataStore by preferencesDataStore(
    name = "onboarding_preferences"
)

// Manages local onboarding preferences.
class OnboardingDataStore(
    private val dataStore: DataStore<Preferences>
) {

    // Defines a Boolean preference key.
    // This key stores whether onboarding has been completed.
    private companion object {
        val ONBOARDING_COMPLETED =
            booleanPreferencesKey("onboarding_completed")
    }

    // Observes onboarding completion status.
    //
    // If the value doesn't exist, return false by default.
    // Flow automatically emits updates when DataStore changes.
    val isOnboardingCompleted: Flow<Boolean> =
        dataStore.data.map { preferences ->

            preferences[ONBOARDING_COMPLETED] ?: false
        }

    // Saves onboarding completion status.
    //
    // This is a suspend function because DataStore performs
    // asynchronous disk operations.
    suspend fun saveOnboardingCompleted() {

        dataStore.edit { preferences ->

            preferences[ONBOARDING_COMPLETED] = true
        }
    }
}

// Creates the DataStore wrapper using application Context.
fun createOnboardingDataStore(
    context: Context
): OnboardingDataStore {

    return OnboardingDataStore(
        context.onboardingDataStore
    )
}
