package com.documind.app.presentation.onboarding


import com.documind.app.R

val onboardingPages = listOf(

    OnboardingPage(
        title = "Smart Document\nManagement",
        description = "All your documents\nin one place.",
        features = listOf(
            "Upload PDF documents",
            "Organize files",
            "Scan physical documents"
        ),
        image = R.drawable.onboarding_upload
    ),

    OnboardingPage(
        title = "AI-Powered\nSummaries",
        description = "Understand lengthy\ndocuments in seconds.",
        features = listOf(
            "Get concise summaries",
            "Extract key insights",
            "Find important dates"
        ),
        image = R.drawable.onboarding_summary
    ),

    OnboardingPage(
        title = "Chat With Your\nDocuments",
        description = "Ask questions. Get\nintelligent answers.",
        features = listOf(
            "Ask questions about PDFs",
            "Receive contextual answers",
            "Find page references"
        ),
        image = R.drawable.onboarding_chat
    )
)
