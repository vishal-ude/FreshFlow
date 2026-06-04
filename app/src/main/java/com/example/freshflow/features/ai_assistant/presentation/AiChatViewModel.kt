package com.example.freshflow.features.ai_assistant.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AiChatViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(AiUiState())
    val uiState: StateFlow<AiUiState> = _uiState.asStateFlow()

    fun updateMessage(message: String) {
        _uiState.value = _uiState.value.copy(
            currentMessage = message
        )
    }

    fun sendMessage() {
        val msg = _uiState.value.currentMessage.trim()

        if (msg.isEmpty()) return

        val updatedMessages = _uiState.value.messages.toMutableList()

        updatedMessages.add(
            ChatMessage(msg, true)
        )

        updatedMessages.add(
            ChatMessage(
                text = getDummyReply(msg),
                isUser = false
            )
        )

        _uiState.value = _uiState.value.copy(
            messages = updatedMessages,
            currentMessage = ""
        )
    }

    private fun getDummyReply(message: String): String {
        return when {
            message.contains("tomato", true) ->
                "You can make tomato soup 🍅"

            message.contains("milk", true) ->
                "Fresh milk available in Dairy section 🥛"

            message.contains("recipe", true) ->
                "I can suggest healthy recipes 🥗"

            else ->
                "I'm FreshBot 🤖 Ready to help with groceries."
        }
    }

    fun toggleListening() {
        _uiState.value = _uiState.value.copy(
            isListening = !_uiState.value.isListening
        )
    }
}