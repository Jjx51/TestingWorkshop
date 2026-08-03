package com.jjx51.workshoptesting.onboarding.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.jjx51.workshoptesting.onboarding.ui.components.OnboardingActionButton
import com.jjx51.workshoptesting.onboarding.ui.components.OnboardingHeaderImage
import com.jjx51.workshoptesting.onboarding.ui.components.OnboardingPageBody
import com.jjx51.workshoptesting.onboarding.ui.components.OnboardingPageTitle
import com.jjx51.workshoptesting.onboarding.ui.components.PageIndicatorDots
import com.jjx51.workshoptesting.onboarding.ui.models.OnboardingIntent
import com.jjx51.workshoptesting.onboarding.ui.models.OnboardingPageUiModel
import com.jjx51.workshoptesting.onboarding.ui.models.OnboardingViewState
import org.koin.androidx.compose.koinViewModel

@Composable
fun OnboardingScreen(
    onOnboardingFinished: () -> Unit,
    viewModel: OnboardingViewModel = koinViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(uiState.isFinished) {
        if (uiState.isFinished) {
            onOnboardingFinished()
        }
    }

    OnboardingScreenContent(
        viewState = uiState,
        onIntent = viewModel::onIntent
    )
}

@Composable
private fun OnboardingScreenContent(
    viewState: OnboardingViewState,
    onIntent: (OnboardingIntent) -> Unit
) {
    val currentPage = viewState.currentPage ?: return

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OnboardingPageItem(
            page = currentPage,
            modifier = Modifier.weight(1f)
        )

        Spacer(modifier = Modifier.height(16.dp))

        PageIndicatorDots(
            pageCount = viewState.pages.size,
            currentPageIndex = viewState.currentPageIndex
        )

        Spacer(modifier = Modifier.height(24.dp))

        OnboardingActionButton(
            buttonTextRes = currentPage.buttonTextRes,
            onClick = { onIntent(OnboardingIntent.OnNextClicked) }
        )
    }
}

@Composable
private fun OnboardingPageItem(
    page: OnboardingPageUiModel,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        OnboardingHeaderImage(
            imageRes = page.imageRes,
            contentDescriptionRes = page.imageContentDescriptionRes
        )

        OnboardingPageTitle(titleRes = page.titleRes)

        Spacer(modifier = Modifier.height(16.dp))

        OnboardingPageBody(bodyRes = page.bodyRes)
    }
}
