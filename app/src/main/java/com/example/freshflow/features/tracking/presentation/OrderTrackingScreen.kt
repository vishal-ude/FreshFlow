package com.example.freshflow.features.tracking.presentation

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.freshflow.core.components.AppCard
import com.example.freshflow.core.navigation.Routes
import com.example.freshflow.features.home.presentation.components.BottomNavBar
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.maps.android.compose.*
import androidx.hilt.navigation.compose.hiltViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrderTrackingScreen(
    navController: NavController,
    viewModel: OrderTrackingViewModel =  hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()

    val context = LocalContext.current

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(state.riderLocation, 15f)
    }

    LaunchedEffect(state.riderLocation) {
        cameraPositionState.animate(
            CameraUpdateFactory.newLatLng(state.riderLocation),
            durationMs = 1000
        )
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, null)
                    }
                },
                title = { Text("Track Order") },
                actions = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Share, null)
                    }
                }
            )
        },
        bottomBar = {
            BottomNavBar(
                navController = navController,
                currentRoute = Routes.ORDERS
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {

            // 🗺️ Google Map
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
            ) {
                GoogleMap(
                    modifier = Modifier.fillMaxSize(),
                    cameraPositionState = cameraPositionState,
                    properties = MapProperties(mapType = MapType.NORMAL),
                    uiSettings = MapUiSettings(zoomControlsEnabled = false)
                ) {
                    // 🛵 Rider
                    Marker(
                        state = MarkerState(position = state.riderLocation),
                        title = state.deliveryPartner,
                        icon = BitmapDescriptorFactory.defaultMarker(
                            BitmapDescriptorFactory.HUE_ORANGE
                        )
                    )

                    // 🏠 Customer
                    Marker(
                        state = MarkerState(position = state.customerLocation),
                        title = "Your Location",
                        icon = BitmapDescriptorFactory.defaultMarker(
                            BitmapDescriptorFactory.HUE_GREEN
                        )
                    )

                    // Completed route
                    if (state.routePoints.size >= 2) {
                        Polyline(
                            points = state.routePoints,
                            color = Color(0xFF4CAF50),
                            width = 8f
                        )
                    }

                    // Remaining route
                    Polyline(
                        points = listOf(state.riderLocation, state.customerLocation),
                        color = Color(0xFF9E9E9E),
                        width = 5f
                    )
                }

                // ETA Badge
                Card(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    ),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    AnimatedContent(targetState = state.eta, label = "eta") { eta ->
                        Text(
                            text = "🕐 $eta",
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                // Distance Badge — ETA ke neeche
                Card(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    ),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Text(
                        text = "📍 ${state.distanceKm}",
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Progress Steps
            AppCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        "Order Status",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TrackStep(icon = "🛒", label = "Placed",    done = state.currentStep >= 1)
                        StepLine(done = state.currentStep >= 2)
                        TrackStep(icon = "📦", label = "Packed",    done = state.currentStep >= 2)
                        StepLine(done = state.currentStep >= 3)
                        TrackStep(icon = "🛵", label = "On Way",    done = state.currentStep >= 3)
                        StepLine(done = state.currentStep >= 4)
                        TrackStep(icon = "✅", label = "Delivered", done = state.currentStep >= 4)
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Delivery Partner
            AppCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .background(
                                MaterialTheme.colorScheme.primaryContainer,
                                CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🛵", style = MaterialTheme.typography.headlineSmall)
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            state.deliveryPartner,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.Star,
                                null,
                                tint = Color(0xFFFFB800),
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                "${state.rating} Rating",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    FilledTonalIconButton(
                        onClick = {
                            // Phone dial karo
                            val intent = Intent(Intent.ACTION_DIAL).apply {
                                data = Uri.parse("tel:${state.partnerPhone}")
                            }
                            context.startActivity(intent)
                        }
                    ) {
                        Icon(Icons.Default.Call, null)
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    FilledTonalIconButton(onClick = {}) {
                        Icon(Icons.Default.Chat, null)
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Order Summary
            AppCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .background(
                                MaterialTheme.colorScheme.surfaceVariant,
                                RoundedCornerShape(14.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🛍️")
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "Order #${state.orderId}",
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            "${state.itemCount} Items • ${state.total}",
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            style = MaterialTheme.typography.bodySmall
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.LocationOn,
                                null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                state.deliveryAddress,    // ← apni jagah yahan
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                style = MaterialTheme.typography.bodySmall,
                                maxLines = 2
                            )
                        }
                    }

                    Icon(Icons.Default.ReceiptLong, null)
                }
            }



            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun TrackStep(icon: String, label: String, done: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .background(
                    if (done) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.surfaceVariant,
                    CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(icon, style = MaterialTheme.typography.titleMedium)
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            label,
            style = MaterialTheme.typography.labelSmall,
            color = if (done) MaterialTheme.colorScheme.primary
            else MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun StepLine(done: Boolean) {
    Box(
        modifier = Modifier
            .width(32.dp)
            .height(3.dp)
            .clip(RoundedCornerShape(2.dp))
            .background(
                if (done) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.surfaceVariant
            )
    )
}