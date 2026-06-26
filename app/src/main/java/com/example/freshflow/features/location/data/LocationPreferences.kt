package com.example.freshflow.features.location.data

import android.content.Context
import androidx.datastore.dataStore
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.locationDataStore by preferencesDataStore(
    name = "location_prefs"
)

class LocationPreferences(
    private val context: Context
) {

    companion object {
        private val ADDRESS_KEY =
            stringPreferencesKey("address")
    }

    val addressFlow: Flow<String> =
        context.locationDataStore.data.map { prefs ->
            prefs[ADDRESS_KEY] ?: ""
        }

    suspend fun saveAddress(address: String) {
        context.locationDataStore.edit { prefs ->
            prefs[ADDRESS_KEY] = address
        }
    }
}