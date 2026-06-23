package com.example.freshflow.features.location.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.freshflow.features.location.data.LocationPreferences
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONArray
import java.net.URLEncoder
import javax.inject.Inject

@HiltViewModel
class LocationViewModel @Inject constructor(
    private val prefs: LocationPreferences
) : ViewModel() {

    private val _uiState = MutableStateFlow(LocationUiState())
    val uiState: StateFlow<LocationUiState> = _uiState.asStateFlow()

    private val client = okhttp3.OkHttpClient()

    init {
        viewModelScope.launch {
            prefs.addressFlow.collect { address ->
                _uiState.update { it.copy(currentAddress = address) }
            }
        }
    }

    fun onSearchQueryChange(query: String) {
        _uiState.update {
            it.copy(
                searchQuery = query,
                selectedSuggestion = null, // selection reset करा
                isSearching = query.isNotBlank()
            )
        }

        if (query.isBlank()) {
            _uiState.update { it.copy(suggestions = emptyList(), isSearching = false) }
            return
        }

        viewModelScope.launch {
            kotlinx.coroutines.delay(400) // debounce

            if (_uiState.value.searchQuery != query) return@launch

            try {
                val encodedQuery = URLEncoder.encode(query, "UTF-8")
                val url = "https://nominatim.openstreetmap.org/search?q=$encodedQuery&format=json&limit=5&countrycodes=in"

                val request = okhttp3.Request.Builder()
                    .url(url)
                    .header("User-Agent", "FreshFlowApp/1.0")
                    .build()

                val responseBody = withContext(Dispatchers.IO) {
                    client.newCall(request).execute().body?.string() ?: ""
                }

                val json = JSONArray(responseBody)
                val suggestions = mutableListOf<LocationSuggestion>()

                for (i in 0 until json.length()) {
                    val item = json.getJSONObject(i)
                    suggestions.add(
                        LocationSuggestion(
                            displayName = item.getString("display_name"),
                            lat = item.getString("lat").toDouble(),
                            lng = item.getString("lon").toDouble()
                        )
                    )
                }

                _uiState.update { it.copy(suggestions = suggestions, isSearching = false) }

            } catch (e: Exception) {
                println("❌ Search error: ${e.message}")
                _uiState.update { it.copy(isSearching = false) }
            }
        }
    }

    fun selectSuggestion(suggestion: LocationSuggestion) {
        // Display name चे फक्त पहिले 2 parts घ्या — "Nashik, Maharashtra" style
        val shortName = suggestion.displayName
            .split(",")
            .take(2)
            .joinToString(",")
            .trim()

        _uiState.update {
            it.copy(
                searchQuery = shortName,
                selectedSuggestion = suggestion,
                suggestions = emptyList(),
                isSearching = false
            )
        }
    }

    fun saveAddress(address: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            prefs.saveAddress(address)
            onSuccess()
        }
    }
}