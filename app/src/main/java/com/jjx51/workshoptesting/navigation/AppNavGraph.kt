package com.jjx51.workshoptesting.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.jjx51.workshoptesting.home.ui.HomeScreen
import com.jjx51.workshoptesting.onboarding.ui.OnboardingScreen

@Composable
fun AppNavGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = OnboardingRoute,
        modifier = modifier
    ) {
        composable<OnboardingRoute> {
            OnboardingScreen(
                onOnboardingFinished = {
                    navController.navigate(HomeRoute) {
                        popUpTo<OnboardingRoute> {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable<HomeRoute> {
            HomeScreen()
        }
    }
}
