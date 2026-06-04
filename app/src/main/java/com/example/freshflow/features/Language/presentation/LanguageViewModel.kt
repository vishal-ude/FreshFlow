package com.example.freshflow.features.language.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.example.freshflow.features.language.data.Language

class LanguageViewModel : ViewModel() {

    private val _uiState =
        MutableStateFlow(
            LanguageUiState(
                languages = listOf(

                    Language(
                        "en",
                        "English",
                        "Default Language"
                    ),

                    Language(
                        "hi",
                        "हिन्दी",
                        "Hindi"
                    ),

                    Language(
                        "mr",
                        "मराठी",
                        "Marathi"
                    ),

                    Language(
                        "es",
                        "Español",
                        "Spanish"
                    ),

                    Language(
                        "fr",
                        "Français",
                        "French"
                    )
                )
            )
        )

    val uiState: StateFlow<LanguageUiState>
            = _uiState.asStateFlow()

    fun selectLanguage(
        code: String
    ) {
        _uiState.value =
            _uiState.value.copy(
                selectedLanguage = code
            )
    }
}