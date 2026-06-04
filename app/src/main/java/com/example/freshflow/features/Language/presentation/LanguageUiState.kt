package com.example.freshflow.features.language.presentation

import com.example.freshflow.features.language.data.Language

data class LanguageUiState(
    val languages: List<Language> = emptyList(),
    val selectedLanguage: String = "en"
)