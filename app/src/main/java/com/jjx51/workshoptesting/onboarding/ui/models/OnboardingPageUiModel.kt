package com.jjx51.workshoptesting.onboarding.ui.models

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class OnboardingPageUiModel(
    @param:DrawableRes val imageRes: Int,
    @param:StringRes val imageContentDescriptionRes: Int,
    @param:StringRes val titleRes: Int,
    @param:StringRes val bodyRes: Int,
    @param:StringRes val buttonTextRes: Int
)
