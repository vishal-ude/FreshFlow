package com.example.freshflow.features.profile.presentation

data class ProfileUiState(
    val userName: String = "Vishal",
    val subtitle: String = "Android Developer",
    val phone: String = "+91 9881976211",
    val notificationsEnabled: Boolean = true,
    val darkModeEnabled: Boolean = false,
    val selectedLanguage: String = "English"
)