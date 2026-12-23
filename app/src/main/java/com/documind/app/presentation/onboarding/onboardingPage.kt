package com.documind.app.presentation.onboarding

import androidx.annotation.DrawableRes

data class OnboardingPage(
    val title: String,
    val description: String,
    val features: List<String>,
    @DrawableRes val image: Int
)
