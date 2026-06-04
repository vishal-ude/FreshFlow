package com.example.freshflow.features.ai_assistant.presentation

data class ChatMessage(
    val text: String,
    val isUser: Boolean
)

data class AiUiState(
    val messages: List<ChatMessage> = listOf(
        ChatMessage(
            text = "Hi Vishal 👋 I'm FreshBot. Ask me recipes, grocery suggestions, or healthy meal ideas.",
            isUser = false
        )
    ),
    val currentMessage: String = "",
    val isListening: Boolean = false
)