package com.jjx51.workshoptesting.onboarding.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jjx51.workshoptesting.core.data.repository.UserPreferencesRepository
import com.jjx51.workshoptesting.onboarding.ui.mapper.OnboardingViewStateMapper
import com.jjx51.workshoptesting.onboarding.ui.models.OnboardingIntent
import com.jjx51.workshoptesting.onboarding.ui.models.OnboardingViewState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class OnboardingViewModel(
    private val userPreferencesRepository: UserPreferencesRepository
) : ViewModel() {

    private val mapper = OnboardingViewStateMapper

    private val _uiState = MutableStateFlow(mapper.map(currentPageIndex = 0))
    val uiState: StateFlow<OnboardingViewState> = _uiState.asStateFlow()

    fun onIntent(intent: OnboardingIntent) {
        when (intent) {
            is OnboardingIntent.OnNextClicked -> handleNextClicked()
        }
    }

    private fun handleNextClicked() {
        val currentState = _uiState.value
        if (currentState.isLastPage) {
            viewModelScope.launch {
                userPreferencesRepository.setOnboardingCompleted(true)
                _uiState.update { mapper.map(currentPageIndex = currentState.currentPageIndex, isFinished = true) }
            }
        } else {
            val nextIndex = currentState.currentPageIndex + 1
            _uiState.update { mapper.map(currentPageIndex = nextIndex) }
        }
    }
}
