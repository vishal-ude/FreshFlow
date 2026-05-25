package com.example.freshflow.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.freshflow.features.auth.presentation.login.LoginScreen
import com.example.freshflow.features.auth.presentation.otp.OtpScreen
import com.example.freshflow.features.home.presentation.HomeScreen
import com.example.freshflow.features.splash.presentation.SplashScreen

@Composable
fun FreshFlowNavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH
    ) {

        composable(Routes.SPLASH) {
            SplashScreen(navController)
        }

        composable(Routes.LOGIN) {
            LoginScreen(navController)
        }

        composable(Routes.OTP) { backStackEntry ->
            val phone = backStackEntry.arguments?.getString("phone") ?: ""

            OtpScreen(
                navController = navController,
                phone = phone
            )
        }

        composable(Routes.LOCATION) {
            // later
        }

        composable(Routes.HOME) {
            HomeScreen()
        }
    }
}