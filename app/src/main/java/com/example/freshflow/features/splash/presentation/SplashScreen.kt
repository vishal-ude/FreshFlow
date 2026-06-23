@file:OptIn(ExperimentalPermissionsApi::class)
package com.example.freshflow.features.splash.presentation

import android.Manifest
import android.content.Intent
import android.provider.Settings
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.LocalMall
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.google.accompanist.permissions.*
import com.example.freshflow.core.navigation.Routes
import com.example.freshflow.features.location.data.LocationPreferences
import com.example.freshflow.features.location.presentation.LocationHelper
import com.example.freshflow.features.location.presentation.getAddressFromLocation
import kotlinx.coroutines.launch

@Composable
fun SplashScreen(
    navController: NavController,
    viewModel: SplashViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val prefs = remember { LocationPreferences(context) }
    val scope = rememberCoroutineScope()
    val helper = remember { LocationHelper(context) }

    val locationPermissionState = rememberPermissionState(
        Manifest.permission.ACCESS_FINE_LOCATION
    )

    // ViewModel मध्ये track करतो — recomposition वर reset होत नाही
    val doFetchLocation: () -> Unit = {
        if (!viewModel.locationFetched) {
            val gpsOn = helper.isGpsEnabled()
            println("📍 GPS enabled: $gpsOn")

            if (!gpsOn) {
                // GPS बंद — Settings ला पाठवा
                // locationDone call करत नाही — परत आल्यावर ON_RESUME trigger होईल
                val intent = Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS)
                context.startActivity(intent)
            } else {
                viewModel.markLocationFetched()
                helper.getCurrentLocation(
                    onLocationReceived = { lat, lng ->
                        println("✅ LAT = $lat, LNG = $lng")
                        val address = getAddressFromLocation(context, lat, lng)
                        println("✅ ADDRESS = $address")
                        scope.launch {
                            prefs.saveAddress(address)
                        }
                        viewModel.onLocationDone()
                    },
                    onError = {
                        println("❌ LOCATION ERROR — तरी पुढे जा")
                        viewModel.onLocationDone()
                    }
                )
            }
        }
    }

    // Permission request — एकदाच
    LaunchedEffect(Unit) {
        if (!locationPermissionState.status.isGranted) {
            locationPermissionState.launchPermissionRequest()
        }
    }

    // Permission status बदलल्यावर
    LaunchedEffect(locationPermissionState.status) {
        when {
            locationPermissionState.status.isGranted -> {
                doFetchLocation()
            }
            // Permanently denied (दोनदा नाकारलं)
            !locationPermissionState.status.isGranted &&
                    !locationPermissionState.status.shouldShowRationale -> {
                viewModel.onLocationDone()
            }
        }
    }

    // Settings मधून परत आल्यावर GPS check करा
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                if (locationPermissionState.status.isGranted) {
                    doFetchLocation()
                }
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    // Navigation
    LaunchedEffect(Unit) {
        viewModel.navigateNext.collect {
            navController.navigate(Routes.HOME) {
                popUpTo(Routes.SPLASH) { inclusive = true }
            }
        }
    }

    // --- UI ---
    val infiniteTransition = rememberInfiniteTransition(label = "")
    val floatAnim by infiniteTransition.animateFloat(
        initialValue = -10f, targetValue = 10f,
        animationSpec = infiniteRepeatable(tween(3000), RepeatMode.Reverse), label = ""
    )
    val scaleAnim by animateFloatAsState(
        targetValue = 1f, animationSpec = tween(1200), label = ""
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.background,
                        MaterialTheme.colorScheme.surface,
                        MaterialTheme.colorScheme.surfaceVariant
                    )
                )
            )
    ) {
        Box(
            modifier = Modifier.size(250.dp).offset((-60).dp, (-40).dp)
                .blur(120.dp).background(MaterialTheme.colorScheme.primary)
        )
        Box(
            modifier = Modifier.size(300.dp).align(Alignment.BottomEnd)
                .offset(60.dp, 60.dp).blur(120.dp)
                .background(MaterialTheme.colorScheme.secondaryContainer)
        )

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            LinearProgressIndicator(
                progress = { state.progress },
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.weight(1f))
            Box(contentAlignment = Alignment.Center) {
                Card(
                    modifier = Modifier.size(140.dp).offset(y = floatAnim.dp).scale(scaleAnim),
                    shape = RoundedCornerShape(32.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.LocalMall,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(70.dp)
                        )
                    }
                }
                Box(
                    modifier = Modifier.size(45.dp).offset(x = 45.dp, y = 45.dp)
                        .background(
                            MaterialTheme.colorScheme.secondary,
                            RoundedCornerShape(50)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Bolt, null, tint = MaterialTheme.colorScheme.onSecondary)
                }
            }
            Spacer(modifier = Modifier.height(30.dp))
            Text(
                "FreshFlow",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "FAST DELIVERY",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.weight(1f))
            CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                state.loadingText,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}