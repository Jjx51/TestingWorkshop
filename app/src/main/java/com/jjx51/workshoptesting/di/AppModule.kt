package com.jjx51.workshoptesting.di

import com.jjx51.workshoptesting.onboarding.ui.OnboardingViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val onboardingModule = module {
    viewModelOf(::OnboardingViewModel)
}

val appModule = listOf(
    onboardingModule
)
