package com.jjx51.workshoptesting.onboarding.ui

import com.jjx51.workshoptesting.core.data.repository.FakeUserPreferencesRepository

data class OnboardingViewModelTestSubject(
    val viewModel: OnboardingViewModel,
    val fakeRepository: FakeUserPreferencesRepository
)

object OnboardingViewModelTestFactory {
    fun createOnboardingViewModel(): OnboardingViewModelTestSubject {
        val fakeRepository = FakeUserPreferencesRepository()
        val viewModel = OnboardingViewModel(userPreferencesRepository = fakeRepository)
        return OnboardingViewModelTestSubject(viewModel, fakeRepository)
    }
}
