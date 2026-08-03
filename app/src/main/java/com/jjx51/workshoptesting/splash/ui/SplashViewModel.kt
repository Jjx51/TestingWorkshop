package com.jjx51.workshoptesting.splash.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jjx51.workshoptesting.domain.usecase.IsOnboardingCompletedUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

sealed interface SplashViewState {
    data object Loading : SplashViewState
    data class Success(val isOnboardingCompleted: Boolean) : SplashViewState
}

class SplashViewModel(
    isOnboardingCompletedUseCase: IsOnboardingCompletedUseCase
) : ViewModel() {

    val uiState: StateFlow<SplashViewState> = isOnboardingCompletedUseCase()
        .map { isCompleted -> SplashViewState.Success(isOnboardingCompleted = isCompleted) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = SplashViewState.Loading
        )
}
