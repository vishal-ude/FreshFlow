package com.example.freshflow.features.splash.presentation

sealed class SplashDestination {
    data object Onboarding : SplashDestination()
    data object Login : SplashDestination()
    data object Location : SplashDestination()
    data object Home : SplashDestination()
}

data class SplashUiState(
    val progress: Float = 0f,
    val loadingText: String = "Starting FreshFlow...",
    val destination: SplashDestination? = null
)