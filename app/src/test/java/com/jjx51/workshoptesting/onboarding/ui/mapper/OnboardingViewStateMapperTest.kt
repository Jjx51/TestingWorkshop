package com.jjx51.workshoptesting.onboarding.ui.mapper

import com.google.common.truth.Truth.assertThat
import com.jjx51.workshoptesting.R
import org.junit.Test

class  OnboardingViewStateMapperTest {

    @Test
    fun `given getOnboardingPages when called then returns three pages with correct resource ids`() {
        // --- GIVEN ---
        // OnboardingViewStateMapper object under test

        // --- WHEN ---
        val pages = OnboardingViewStateMapper.getOnboardingPages()

        // --- THEN ---
        assertThat(pages).hasSize(3)

        // Verify Page 1
        assertThat(pages[0].imageRes).isEqualTo(R.drawable.onboarding_1)
        assertThat(pages[0].imageContentDescriptionRes).isEqualTo(R.string.onboarding_cd_image_1)
        assertThat(pages[0].titleRes).isEqualTo(R.string.onboarding_title_1)
        assertThat(pages[0].bodyRes).isEqualTo(R.string.onboarding_body_1)
        assertThat(pages[0].buttonTextRes).isEqualTo(R.string.onboarding_btn_next)

        // Verify Page 2
        assertThat(pages[1].imageRes).isEqualTo(R.drawable.onboarding_2)
        assertThat(pages[1].imageContentDescriptionRes).isEqualTo(R.string.onboarding_cd_image_2)
        assertThat(pages[1].titleRes).isEqualTo(R.string.onboarding_title_2)
        assertThat(pages[1].bodyRes).isEqualTo(R.string.onboarding_body_2)
        assertThat(pages[1].buttonTextRes).isEqualTo(R.string.onboarding_btn_next)

        // Verify Page 3 (Last Page)
        assertThat(pages[2].imageRes).isEqualTo(R.drawable.onboarding_3)
        assertThat(pages[2].imageContentDescriptionRes).isEqualTo(R.string.onboarding_cd_image_3)
        assertThat(pages[2].titleRes).isEqualTo(R.string.onboarding_title_3)
        assertThat(pages[2].bodyRes).isEqualTo(R.string.onboarding_body_3)
        assertThat(pages[2].buttonTextRes).isEqualTo(R.string.onboarding_btn_finish)
    }

    @Test
    fun `given index 0 when map then returns initial page state and isLastPage false`() {
        // --- GIVEN ---
        val pageIndex = 0

        // --- WHEN ---
        val state = OnboardingViewStateMapper.map(currentPageIndex = pageIndex)

        // --- THEN ---
        assertThat(state.currentPageIndex).isEqualTo(0)
        assertThat(state.isLastPage).isFalse()
        assertThat(state.isFinished).isFalse()
        assertThat(state.currentPage).isEqualTo(state.pages[0])
    }

    @Test
    fun `given index 1 when map then returns second page state and isLastPage false`() {
        // --- GIVEN ---
        val pageIndex = 1

        // --- WHEN ---
        val state = OnboardingViewStateMapper.map(currentPageIndex = pageIndex)

        // --- THEN ---
        assertThat(state.currentPageIndex).isEqualTo(1)
        assertThat(state.isLastPage).isFalse()
        assertThat(state.isFinished).isFalse()
        assertThat(state.currentPage).isEqualTo(state.pages[1])
    }

    @Test
    fun `given last page index when map then returns isLastPage true`() {
        // --- GIVEN ---
        val lastPageIndex = 2

        // --- WHEN ---
        val state = OnboardingViewStateMapper.map(currentPageIndex = lastPageIndex)

        // --- THEN ---
        assertThat(state.currentPageIndex).isEqualTo(2)
        assertThat(state.isLastPage).isTrue()
        assertThat(state.isFinished).isFalse()
        assertThat(state.currentPage).isEqualTo(state.pages[2])
    }

    @Test
    fun `given negative index when map then coercively returns first page`() {
        // --- GIVEN ---
        val negativeIndex = -5

        // --- WHEN ---
        val state = OnboardingViewStateMapper.map(currentPageIndex = negativeIndex)

        // --- THEN ---
        assertThat(state.currentPageIndex).isEqualTo(0)
        assertThat(state.isLastPage).isFalse()
        assertThat(state.currentPage).isEqualTo(state.pages[0])
    }

    @Test
    fun `given index out of bounds when map then coercively returns last page`() {
        // --- GIVEN ---
        val outOfBoundsIndex = 99

        // --- WHEN ---
        val state = OnboardingViewStateMapper.map(currentPageIndex = outOfBoundsIndex)

        // --- THEN ---
        assertThat(state.currentPageIndex).isEqualTo(2)
        assertThat(state.isLastPage).isTrue()
        assertThat(state.currentPage).isEqualTo(state.pages[2])
    }

    @Test
    fun `given isFinished true when map then returns state with isFinished true`() {
        // --- GIVEN ---
        val isFinished = true

        // --- WHEN ---
        val state = OnboardingViewStateMapper.map(currentPageIndex = 2, isFinished = isFinished)

        // --- THEN ---
        assertThat(state.isFinished).isTrue()
    }
}
