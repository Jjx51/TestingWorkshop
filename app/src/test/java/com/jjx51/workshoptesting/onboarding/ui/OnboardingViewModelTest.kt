package com.jjx51.workshoptesting.onboarding.ui

import com.google.common.truth.Truth.assertThat
import com.jjx51.workshoptesting.onboarding.ui.models.OnboardingIntent
import com.jjx51.workshoptesting.rules.MainDispatcherRule
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import org.junit.Test

class OnboardingViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun `Given Initial State when Created then Returns Page Zero State`() {
        // --- GIVEN ---
        val harness = OnboardingViewModelTestFactory.createOnboardingViewModel()
        val viewModel = harness.viewModel

        // --- WHEN ---
        val state = viewModel.uiState.value

        // --- THEN ---
        assertThat(state.currentPageIndex).isEqualTo(0)
        assertThat(state.isLastPage).isFalse()
        assertThat(state.isFinished).isFalse()
    }

    @Test
    fun `Given On Page Zero when Next Clicked then Navigates To Page One`() {
        // --- GIVEN ---
        val harness = OnboardingViewModelTestFactory.createOnboardingViewModel()
        val viewModel = harness.viewModel

        // --- WHEN ---
        viewModel.onIntent(OnboardingIntent.OnNextClicked)

        // --- THEN ---
        val state = viewModel.uiState.value
        assertThat(state.currentPageIndex).isEqualTo(1)
        assertThat(state.isLastPage).isFalse()
        assertThat(state.isFinished).isFalse()
    }

    @Test
    fun `Given On Page One when Next Clicked then Navigates To Last Page`() {
        // --- GIVEN ---
        val harness = OnboardingViewModelTestFactory.createOnboardingViewModel()
        val viewModel = harness.viewModel
        viewModel.onIntent(OnboardingIntent.OnNextClicked)

        // --- WHEN ---
        viewModel.onIntent(OnboardingIntent.OnNextClicked)

        // --- THEN ---
        val state = viewModel.uiState.value
        assertThat(state.currentPageIndex).isEqualTo(2)
        assertThat(state.isLastPage).isTrue()
        assertThat(state.isFinished).isFalse()
    }

    @Test
    fun `Given On Last Page when Next Clicked then Saves To Repository And Is Finished True`() = runTest {
        // --- GIVEN ---
        val harness = OnboardingViewModelTestFactory.createOnboardingViewModel()
        val viewModel = harness.viewModel
        val fakeRepo = harness.fakeRepository

        // Go to the last page
        viewModel.onIntent(OnboardingIntent.OnNextClicked)
        viewModel.onIntent(OnboardingIntent.OnNextClicked)

        // --- WHEN ---
        viewModel.onIntent(OnboardingIntent.OnNextClicked)

        // --- THEN ---
        val state = viewModel.uiState.value
        assertThat(fakeRepo.setOnboardingCompleted).isTrue()
        assertThat(state.isFinished).isTrue()
    }
}
