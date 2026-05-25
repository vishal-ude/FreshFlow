package com.example.freshflow.features.splash.presentation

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
class SplashViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(SplashUiState())
    val uiState: StateFlow<SplashUiState> = _uiState.asStateFlow()

    init {
        checkAppFlow()
    }

    private fun updateProgress(
        value: Float,
        text: String
    ) {
        _uiState.value = _uiState.value.copy(
            progress = value,
            loadingText = text
        )
    }

    private fun checkAppFlow() {
        viewModelScope.launch {

            updateProgress(0.2f, "Preparing fresh delivery...")
            delay(700)

            updateProgress(0.5f, "Loading app...")
            delay(700)

            updateProgress(0.8f, "Almost ready...")
            delay(700)

            updateProgress(1f, "Welcome to FreshFlow")
            delay(500)

            _uiState.value = _uiState.value.copy(
                destination = SplashDestination.Login
            )
        }
    }
}