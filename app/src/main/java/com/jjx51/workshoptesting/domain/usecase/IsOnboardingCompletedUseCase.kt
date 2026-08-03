package com.jjx51.workshoptesting.domain.usecase

import com.jjx51.workshoptesting.core.data.repository.UserPreferencesRepository
import kotlinx.coroutines.flow.Flow

class IsOnboardingCompletedUseCase(
    private val repository: UserPreferencesRepository
) {
    operator fun invoke(): Flow<Boolean> = repository.isOnboardingCompleted()
}
