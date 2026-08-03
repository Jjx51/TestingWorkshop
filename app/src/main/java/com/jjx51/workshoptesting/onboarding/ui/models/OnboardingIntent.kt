package com.jjx51.workshoptesting.onboarding.ui.models

sealed interface OnboardingIntent {
    data object OnNextClicked : OnboardingIntent
}
