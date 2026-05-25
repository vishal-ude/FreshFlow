package com.example.freshflow.features.auth.presentation.login

data class LoginUiState(
    val phoneNumber: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val otpSent: Boolean = false
)