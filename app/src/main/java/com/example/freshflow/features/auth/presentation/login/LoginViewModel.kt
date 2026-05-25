package com.example.freshflow.features.auth.presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onPhoneChanged(phone: String) {
        val digitsOnly = phone.filter { it.isDigit() }.take(10)

        _uiState.value = _uiState.value.copy(
            phoneNumber = digitsOnly,
            errorMessage = null
        )
    }

    fun sendOtp() {
        val phone = _uiState.value.phoneNumber

        if (phone.length != 10) {
            _uiState.value = _uiState.value.copy(
                errorMessage = "Enter valid 10-digit mobile number"
            )
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null
            )

            delay(1500)

            _uiState.value = _uiState.value.copy(
                isLoading = false,
                otpSent = true
            )
        }
    }

    fun clearOtpState() {
        _uiState.value = _uiState.value.copy(
            otpSent = false
        )
    }
}