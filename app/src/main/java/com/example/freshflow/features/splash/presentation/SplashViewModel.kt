package com.example.freshflow.features.splash.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(SplashUiState())
    val uiState: StateFlow<SplashUiState> = _uiState.asStateFlow()

    private val _navigateNext = MutableSharedFlow<Unit>()
    val navigateNext = _navigateNext.asSharedFlow()

    private var progressDone = false
    private var locationDone = false

    // ViewModel मध्ये — recomposition वर reset होत नाही
    var locationFetched = false
        private set

    fun markLocationFetched() {
        locationFetched = true
    }

    init {
        checkAppFlow()
    }

    private fun updateProgress(value: Float, text: String) {
        _uiState.value = _uiState.value.copy(progress = value, loadingText = text)
    }

    private fun tryNavigate() {
        if (progressDone && locationDone) {
            viewModelScope.launch {
                _navigateNext.emit(Unit)
            }
        }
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
            progressDone = true
            tryNavigate()
        }
    }

    fun onLocationDone() {
        if (!locationDone) {
            locationDone = true
            tryNavigate()
        }
    }
}