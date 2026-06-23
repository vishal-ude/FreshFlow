//package com.example.freshflow.features.location.data.repository
//import com.example.freshflow.features.location.data.remote.PlacesApiService
//import com.example.freshflow.features.location.data.remote.PredictionResponse
//import kotlinx.coroutines.Dispatchers
//import kotlinx.coroutines.withContext
//class PlacesRepository(
//    private val apiService: PlacesApiService,
//    private val apiKey: String
//) {
//    suspend fun getPredictions(query: String): List<PredictionResponse> {
//        if (query.isBlank()) return emptyList()
//        return withContext(Dispatchers.IO) {
//            try {
//                val response = apiService.getAutocompletePredictions(
//                    input = query,
//                    apiKey = apiKey
//                )
//                if (response.status == "OK") {
//                    response.predictions
//                } else {
//                    emptyList()
//                }
//            } catch (e: Exception) {
//                emptyList()
//            }
//        }
//    }
//}