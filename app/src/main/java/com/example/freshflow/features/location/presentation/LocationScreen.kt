package com.example.freshflow.features.location.presentation

import android.content.Intent
import android.provider.Settings
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.freshflow.core.navigation.Routes
import com.example.freshflow.features.location.data.LocationPreferences
import com.google.accompanist.permissions.*
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class, ExperimentalPermissionsApi::class)
@Composable
fun LocationScreen(
    navController: NavController,
    viewModel: LocationViewModel
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val uiState by viewModel.uiState.collectAsState()

    val prefs = remember { LocationPreferences(context) }
    val helper = remember { LocationHelper(context) }

    var isLocating by remember { mutableStateOf(false) }
    var locationError by remember { mutableStateOf<String?>(null) }

    val locationPermissionState = rememberPermissionState(
        android.Manifest.permission.ACCESS_FINE_LOCATION
    )

    // Permission मिळाल्यावर location fetch
    LaunchedEffect(locationPermissionState.status) {
        if (locationPermissionState.status.isGranted && isLocating) {
            if (!helper.isGpsEnabled()) {
                isLocating = false
                locationError = "GPS बंद आहे."
                val intent = Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS)
                context.startActivity(intent)
                return@LaunchedEffect
            }
            helper.getCurrentLocation(
                onLocationReceived = { lat, lng ->
                    val address = getAddressFromLocation(context, lat, lng)
                    scope.launch {
                        prefs.saveAddress(address)
                        isLocating = false
                        navController.navigate(Routes.HOME) {
                            popUpTo(Routes.LOCATION) { inclusive = true }
                        }
                    }
                },
                onError = {
                    isLocating = false
                    locationError = "Location मिळाली नाही. पुन्हा प्रयत्न करा."
                }
            )
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Set Delivery Location") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            // Search Bar
            OutlinedTextField(
                value = uiState.searchQuery,
                onValueChange = { viewModel.onSearchQueryChange(it) },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Search city, area, street...") },
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = null)
                },
                trailingIcon = {
                    when {
                        uiState.isSearching -> {
                            CircularProgressIndicator(
                                modifier = Modifier.size(20.dp),
                                strokeWidth = 2.dp
                            )
                        }
                        uiState.searchQuery.isNotBlank() -> {
                            IconButton(onClick = { viewModel.onSearchQueryChange("") }) {
                                Icon(Icons.Default.Clear, contentDescription = "Clear")
                            }
                        }
                    }
                },
                singleLine = true
            )

            // Suggestions Dropdown
            if (uiState.suggestions.isNotEmpty()) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Column {
                        uiState.suggestions.forEachIndexed { index, suggestion ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        viewModel.selectSuggestion(suggestion)
                                    }
                                    .padding(horizontal = 16.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    Icons.Default.LocationOn,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = suggestion.displayName,
                                    style = MaterialTheme.typography.bodyMedium,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            if (index < uiState.suggestions.lastIndex) {
                                HorizontalDivider(
                                    modifier = Modifier.padding(horizontal = 16.dp)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Continue Button
            Button(
                onClick = {
                    val suggestion = uiState.selectedSuggestion
                    if (suggestion != null) {
                        val shortAddress = suggestion.displayName
                            .split(",")
                            .take(2)
                            .joinToString(",")
                            .trim()
                        viewModel.saveAddress(shortAddress) {
                            navController.navigate(Routes.HOME) {
                                popUpTo(Routes.LOCATION) { inclusive = true }
                            }
                        }
                    } else {
                        navController.navigate(Routes.HOME) {
                            popUpTo(Routes.LOCATION) { inclusive = true }
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = if (uiState.selectedSuggestion != null)
                        "✓ Set करा — ${uiState.selectedSuggestion!!.displayName.split(",").first().trim()}"
                    else
                        "Continue"
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Current Location Card
            Card(
                onClick = {
                    locationError = null
                    if (locationPermissionState.status.isGranted) {
                        isLocating = true
                        if (!helper.isGpsEnabled()) {
                            isLocating = false
                            locationError = "GPS बंद आहे."
                            val intent = Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS)
                            context.startActivity(intent)
                        } else {
                            helper.getCurrentLocation(
                                onLocationReceived = { lat, lng ->
                                    val address = getAddressFromLocation(context, lat, lng)
                                    scope.launch {
                                        prefs.saveAddress(address)
                                        isLocating = false
                                        navController.navigate(Routes.HOME) {
                                            popUpTo(Routes.LOCATION) { inclusive = true }
                                        }
                                    }
                                },
                                onError = {
                                    isLocating = false
                                    locationError = "Location मिळाली नाही. पुन्हा प्रयत्न करा."
                                }
                            )
                        }
                    } else {
                        isLocating = true
                        locationPermissionState.launchPermissionRequest()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (isLocating) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(24.dp),
                            strokeWidth = 2.dp,
                            color = MaterialTheme.colorScheme.primary
                        )
                    } else {
                        Icon(
                            Icons.Default.MyLocation,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = if (isLocating) "Location शोधतोय..." else "Current Location वापरा",
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "GPS वरून आत्ताची location",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Error message
            if (locationError != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = locationError!!,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
            }
        }
    }
}