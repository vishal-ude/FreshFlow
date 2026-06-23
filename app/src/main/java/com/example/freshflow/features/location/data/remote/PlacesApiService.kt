package com.example.freshflow.features.location.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface PlacesApiService {
    @GET("maps/api/place/autocomplete/json")
    suspend fun getAutocompletePredictions(
        @Query("input") input: String,
        @Query("key") apiKey: String,
        @Query("components") components: String = "country:in", // Restricted to India (or change as needed)
        @Query("types") types: String = "geocode"
    ): AutocompleteResponse
}

data class AutocompleteResponse(
    val predictions: List<Prediction>,
    val status: String
)

data class Prediction(
    val description: String,
    val place_id: String
)