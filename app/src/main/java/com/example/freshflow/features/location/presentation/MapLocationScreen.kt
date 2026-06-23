//package com.example.freshflow.features.location.presentation
//import android.widget.Toast
//import androidx.compose.animation.AnimatedVisibility
//import androidx.compose.foundation.background
//import androidx.compose.foundation.clickable
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.lazy.items
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.ArrowBack
//import androidx.compose.material.icons.filled.CheckCircle
//import androidx.compose.material.icons.filled.LocationOn
//import androidx.compose.material.icons.filled.Search
//import androidx.compose.material.icons.filled.Warning
//import androidx.compose.material3.*
//import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.platform.LocalContext
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.unit.dp
//import androidx.navigation.NavController
//import com.example.freshflow.core.navigation.Routes
//import com.example.freshflow.features.address.domain.model.AddressType
//import com.google.android.gms.maps.model.CameraPosition
//import com.google.android.gms.maps.model.LatLng
//import com.google.maps.android.compose.*
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun MapLocationScreen(
//    navController: NavController,
//    viewModel: MapLocationViewModel
//) {
//    val uiState by viewModel.uiState.collectAsState()
//    val context = LocalContext.current
//
//    // Pune coordinates default
//    val defaultLocation = LatLng(18.5204, 73.8567)
//    val cameraPositionState = rememberCameraPositionState {
//        position = CameraPosition.fromLatLngZoom(defaultLocation, 16f)
//    }
//    var searchQuery by remember { mutableStateOf("") }
//    var isSearchFocused by remember { mutableStateOf(false) }
//    var selectedType by remember { mutableStateOf(AddressType.HOME) }
//    var addressTitle by remember { mutableStateOf("Home") }
//    // Geocode center coordinates when camera movement finishes
//    LaunchedEffect(cameraPositionState.isMoving) {
//        if (!cameraPositionState.isMoving) {
//            val target = cameraPositionState.position.target
//            viewModel.onCameraMoved(context, target.latitude, target.longitude)
//        }
//    }
//    Scaffold(
//        topBar = {
//            TopAppBar(
//                title = { Text("Pin Delivery Location") },
//                navigationIcon = {
//                    IconButton(onClick = { navController.popBackStack() }) {
//                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
//                    }
//                }
//            )
//        }
//    ) { paddingValues ->
//        Box(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(paddingValues)
//        ) {
//            // 1. Google Map View
//            GoogleMap(
//                modifier = Modifier.fillMaxSize(),
//                cameraPositionState = cameraPositionState,
//                uiSettings = MapUiSettings(
//                    zoomControlsEnabled = false,
//                    myLocationButtonEnabled = true
//                )
//            )
//            // 2. Static Center Pin Overlay (Uber style)
//            Box(
//                modifier = Modifier
//                    .fillMaxSize()
//                    .align(Alignment.Center),
//                contentAlignment = Alignment.Center
//            ) {
//                Column(
//                    horizontalAlignment = Alignment.CenterHorizontally,
//                    modifier = Modifier.offset(y = (-22).dp) // Offset tip of pin to exact center
//                ) {
//                    Icon(
//                        imageVector = Icons.Default.LocationOn,
//                        contentDescription = "Center Pin",
//                        tint = MaterialTheme.colorScheme.primary,
//                        modifier = Modifier.size(48.dp)
//                    )
//                    // Visual anchor point shadow under pin
//                    Box(
//                        modifier = Modifier
//                            .size(8.dp, 4.dp)
//                            .background(Color.Black.copy(alpha = 0.2f), RoundedCornerShape(50))
//                    )
//                }
//            }
//            // 3. Floating Search Bar & Predictions List
//            Column(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(16.dp)
//                    .align(Alignment.TopCenter)
//            ) {
//                OutlinedTextField(
//                    value = searchQuery,
//                    onValueChange = {
//                        searchQuery = it
//                        viewModel.searchAddress(it)
//                    },
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(8.dp)),
//                    placeholder = { Text("Search location or area...") },
//                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
//                    singleLine = true,
//                    colors = OutlinedTextFieldDefaults.colors(
//                        focusedContainerColor = MaterialTheme.colorScheme.surface,
//                        unfocusedContainerColor = MaterialTheme.colorScheme.surface
//                    )
//                )
//                AnimatedVisibility(visible = uiState.searchPredictions.isNotEmpty()) {
//                    Card(
//                        modifier = Modifier
//                            .fillMaxWidth()
//                            .padding(top = 4.dp),
//                        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
//                    ) {
//                        LazyColumn(modifier = Modifier.heightIn(max = 200.dp)) {
//                            items(uiState.searchPredictions) { prediction ->
//                                Text(
//                                    text = prediction.description,
//                                    modifier = Modifier
//                                        .fillMaxWidth()
//                                        .clickable {
//                                            searchQuery = prediction.description
//                                            // Handle selecting search autocomplete item
//                                            // Usually, we would fetch place details (lat/long) for this place_id
//                                            // and animate map camera to it.
//                                            Toast.makeText(context, "Moving map to search location...", Toast.LENGTH_SHORT).show()
//                                            viewModel.searchAddress("") // Clear suggestions
//                                        }
//                                        .padding(16.dp),
//                                    style = MaterialTheme.typography.bodyMedium
//                                )
//                                Divider()
//                            }
//                        }
//                    }
//                }
//            }
//            // 4. Detailed Address & Saving Card
//            Card(
//                modifier = Modifier
//                    .align(Alignment.BottomCenter)
//                    .fillMaxWidth()
//                    .padding(16.dp),
//                shape = RoundedCornerShape(16.dp),
//                elevation = CardDefaults.cardElevation(defaultElevation = 12.dp)
//            ) {
//                Column(
//                    modifier = Modifier.padding(20.dp)
//                ) {
//                    Text(
//                        text = "Delivery Address",
//                        style = MaterialTheme.typography.titleMedium,
//                        fontWeight = FontWeight.Bold
//                    )
//                    Spacer(modifier = Modifier.height(8.dp))
//                    if (uiState.isLoading) {
//                        CircularProgressIndicator(modifier = Modifier.size(24.dp))
//                    } else {
//                        Text(
//                            text = uiState.currentAddress,
//                            style = MaterialTheme.typography.bodyMedium,
//                            color = MaterialTheme.colorScheme.onSurfaceVariant
//                        )
//                    }
//                    Spacer(modifier = Modifier.height(12.dp))
//                    // Pincode & Delivery Serviceability Badge
//                    if (uiState.pincode.isNotEmpty()) {
//                        Row(
//                            verticalAlignment = Alignment.CenterVertically,
//                            modifier = Modifier.padding(vertical = 4.dp)
//                        ) {
//                            Icon(
//                                imageVector = if (uiState.isServiceable) Icons.Default.CheckCircle else Icons.Default.Warning,
//                                contentDescription = null,
//                                tint = if (uiState.isServiceable) Color(0xFF2E7D32) else Color(0xFFC62828),
//                                modifier = Modifier.size(20.dp)
//                            )
//                            Spacer(modifier = Modifier.width(8.dp))
//                            Text(
//                                text = if (uiState.isServiceable)
//                                    "We deliver to ${uiState.pincode}"
//                                else "Delivery unavailable for ${uiState.pincode}",
//                                style = MaterialTheme.typography.bodyMedium,
//                                fontWeight = FontWeight.SemiBold,
//                                color = if (uiState.isServiceable) Color(0xFF2E7D32) else Color(0xFFC62828)
//                            )
//                        }
//                    }
//                    Divider(modifier = Modifier.padding(vertical = 12.dp))
//                    // Address Type Picker (Home, Work, Other)
//                    Text(
//                        text = "Save Address As",
//                        style = MaterialTheme.typography.bodyMedium,
//                        fontWeight = FontWeight.Bold
//                    )
//                    Spacer(modifier = Modifier.height(8.dp))
//                    Row(
//                        horizontalArrangement = Arrangement.spacedBy(8.dp),
//                        modifier = Modifier.fillMaxWidth()
//                    ) {
//                        AddressType.values().forEach { type ->
//                            FilterChip(
//                                selected = selectedType == type,
//                                onClick = {
//                                    selectedType = type
//                                    addressTitle = when (type) {
//                                        AddressType.HOME -> "Home"
//                                        AddressType.WORK -> "Office"
//                                        AddressType.OTHER -> "Other"
//                                    }
//                                },
//                                label = { Text(type.name) }
//                            )
//                        }
//                    }
//                    if (selectedType == AddressType.OTHER) {
//                        OutlinedTextField(
//                            value = addressTitle,
//                            onValueChange = { addressTitle = it },
//                            modifier = Modifier
//                                .fillMaxWidth()
//                                .padding(top = 8.dp),
//                            placeholder = { Text("E.g., Friend's House, Gym") },
//                            singleLine = true
//                        )
//                    }
//                    Spacer(modifier = Modifier.height(16.dp))
//                    // Confirm Button
//                    Button(
//                        onClick = {
//                            viewModel.saveSelectedAddress(addressTitle, selectedType) {
//                                Toast.makeText(context, "Address saved successfully!", Toast.LENGTH_SHORT).show()
//                                navController.navigate(Routes.HOME) {
//                                    popUpTo(Routes.LOCATION) { inclusive = true }
//                                }
//                            }
//                        },
//                        enabled = uiState.isServiceable && !uiState.isLoading,
//                        modifier = Modifier.fillMaxWidth()
//                    ) {
//                        Text("Confirm & Save Address")
//                    }
//                }
//            }
//        }
//    }
//}
