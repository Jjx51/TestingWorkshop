package com.jjx51.workshoptesting.onboarding.ui.mapper

import com.jjx51.workshoptesting.R
import com.jjx51.workshoptesting.onboarding.ui.models.OnboardingPageUiModel
import com.jjx51.workshoptesting.onboarding.ui.models.OnboardingViewState

object OnboardingViewStateMapper {

    fun getOnboardingPages(): List<OnboardingPageUiModel> {
        return listOf(
            OnboardingPageUiModel(
                imageRes = R.drawable.onboarding_1,
                imageContentDescriptionRes = R.string.onboarding_cd_image_1,
                titleRes = R.string.onboarding_title_1,
                bodyRes = R.string.onboarding_body_1,
                buttonTextRes = R.string.onboarding_btn_next
            ),
            OnboardingPageUiModel(
                imageRes = R.drawable.onboarding_2,
                imageContentDescriptionRes = R.string.onboarding_cd_image_2,
                titleRes = R.string.onboarding_title_2,
                bodyRes = R.string.onboarding_body_2,
                buttonTextRes = R.string.onboarding_btn_next
            ),
            OnboardingPageUiModel(
                imageRes = R.drawable.onboarding_3,
                imageContentDescriptionRes = R.string.onboarding_cd_image_3,
                titleRes = R.string.onboarding_title_3,
                bodyRes = R.string.onboarding_body_3,
                buttonTextRes = R.string.onboarding_btn_finish
            )
        )
    }

    fun map(currentPageIndex: Int, isFinished: Boolean = false): OnboardingViewState {
        val pages = getOnboardingPages()
        val safeIndex = currentPageIndex.coerceIn(0, pages.lastIndex)
        val isLast = safeIndex == pages.lastIndex

        return OnboardingViewState(
            currentPageIndex = safeIndex,
            pages = pages,
            isLastPage = isLast,
            isFinished = isFinished
        )
    }
}
