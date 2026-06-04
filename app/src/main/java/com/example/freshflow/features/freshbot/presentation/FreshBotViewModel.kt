package com.example.freshflow.features.freshbot.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

data class FreshBotUiState(
    val voiceResponses: Boolean = true,
    val showRecipes: Boolean = true,
    val orderSuggestions: Boolean = false
)

class FreshBotViewModel : ViewModel() {

    private val _uiState =
        MutableStateFlow(FreshBotUiState())

    val uiState =
        _uiState.asStateFlow()

    fun toggleVoice() {
        _uiState.value =
            _uiState.value.copy(
                voiceResponses =
                    !_uiState.value.voiceResponses
            )
    }

    fun toggleRecipes() {
        _uiState.value =
            _uiState.value.copy(
                showRecipes =
                    !_uiState.value.showRecipes
            )
    }

    fun toggleSuggestions() {
        _uiState.value =
            _uiState.value.copy(
                orderSuggestions =
                    !_uiState.value.orderSuggestions
            )
    }
}