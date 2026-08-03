package com.jjx51.workshoptesting.domain.usecase

import com.jjx51.workshoptesting.core.data.repository.UserPreferencesRepository

class SaveOnboardingCompletedUseCase(
    private val repository: UserPreferencesRepository
) {
    suspend operator fun invoke(completed: Boolean = true) {
        repository.setOnboardingCompleted(completed)
    }
}
