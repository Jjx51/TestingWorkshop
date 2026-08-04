package com.jjx51.workshoptesting.core.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

class FakeUserPreferencesRepository : UserPreferencesRepository {
    private val _isOnboardingCompleted = MutableStateFlow(false)
    var setOnboardingCompleted: Boolean? = null
        private set

    override fun isOnboardingCompleted(): Flow<Boolean> = _isOnboardingCompleted

    override suspend fun setOnboardingCompleted(completed: Boolean) {
        setOnboardingCompleted = completed
        _isOnboardingCompleted.value = completed
    }
}
