package com.jjx51.workshoptesting.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import com.jjx51.workshoptesting.core.data.repository.UserPreferencesRepository
import com.jjx51.workshoptesting.core.data.repository.UserPreferencesRepositoryImpl
import com.jjx51.workshoptesting.domain.usecase.IsOnboardingCompletedUseCase
import com.jjx51.workshoptesting.domain.usecase.SaveOnboardingCompletedUseCase
import com.jjx51.workshoptesting.onboarding.ui.OnboardingViewModel
import com.jjx51.workshoptesting.splash.ui.SplashViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_preferences")

val dataModule = module {
    single { androidContext().dataStore }
    singleOf(::UserPreferencesRepositoryImpl) { bind<UserPreferencesRepository>() }
}

val domainModule = module {
    factoryOf(::SaveOnboardingCompletedUseCase)
    factoryOf(::IsOnboardingCompletedUseCase)
}

val onboardingModule = module {
    viewModelOf(::OnboardingViewModel)
}

val splashModule = module {
    viewModelOf(::SplashViewModel)
}

val appModule = listOf(
    dataModule,
    domainModule,
    onboardingModule,
    splashModule
)
