package com.jjx51.workshoptesting.onboarding.ui.models

data class OnboardingViewState(
    val currentPageIndex: Int = 0,
    val pages: List<OnboardingPageUiModel> = emptyList(),
    val isLastPage: Boolean = false,
    val isFinished: Boolean = false
) {
    val currentPage: OnboardingPageUiModel?
        get() = pages.getOrNull(currentPageIndex)
}
