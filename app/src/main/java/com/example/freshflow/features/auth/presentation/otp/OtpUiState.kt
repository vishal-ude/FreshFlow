package com.example.freshflow.features.auth.presentation.otp

data class OtpUiState(
    val otp: List<String> = List(6) { "" },
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val verifySuccess: Boolean = false,
    val isNewUser: Boolean = true,
    val resendTimer: Int = 45
)