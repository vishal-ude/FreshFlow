package com.example.freshflow.features.auth.presentation.otp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OtpViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(OtpUiState())
    val uiState: StateFlow<OtpUiState> = _uiState.asStateFlow()

    private var timerJob: Job? = null

    init {
        startTimer()
    }

    fun updateOtp(index: Int, value: String) {
        if (value.length <= 1 && value.all { it.isDigit() }) {
            val updated = _uiState.value.otp.toMutableList()
            updated[index] = value
            _uiState.value = _uiState.value.copy(
                otp = updated,
                errorMessage = null
            )
        }
    }

    private fun startTimer() {
        timerJob?.cancel()

        timerJob = viewModelScope.launch {
            for (i in 45 downTo 0) {
                _uiState.value = _uiState.value.copy(resendTimer = i)
                delay(1000)
            }
        }
    }

    fun resendOtp(phone: String) {
        _uiState.value = _uiState.value.copy(
            errorMessage = "Dummy OTP resent to +91$phone"
        )
        startTimer()
    }

    fun verifyOtp(phone: String) {
        val code = _uiState.value.otp.joinToString("")

        if (code.length != 6) {
            _uiState.value = _uiState.value.copy(
                errorMessage = "Enter valid 6-digit OTP"
            )
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            delay(1500)

            if (code == "123456") {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    verifySuccess = true,
                    isNewUser = true
                )
            } else {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Invalid OTP. Use 123456"
                )
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}