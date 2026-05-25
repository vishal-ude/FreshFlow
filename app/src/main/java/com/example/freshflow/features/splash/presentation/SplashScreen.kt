package com.example.freshflow.features.splash.presentation

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalMall
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController

@Composable
fun SplashScreen(
    navController: NavController,
    viewModel: SplashViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()

    LaunchedEffect(state.destination) {
        when (state.destination) {
            SplashDestination.Onboarding -> {
                navController.navigate("onboarding") {
                    popUpTo("splash") { inclusive = true }
                }
            }

            SplashDestination.Login -> {
                navController.navigate("login") {
                    popUpTo("splash") { inclusive = true }
                }
            }

            SplashDestination.Location -> {
                navController.navigate("location") {
                    popUpTo("splash") { inclusive = true }
                }
            }

            SplashDestination.Home -> {
                navController.navigate("home") {
                    popUpTo("splash") { inclusive = true }
                }
            }

            null -> Unit
        }
    }

    val infiniteTransition = rememberInfiniteTransition()

    val floatAnim by infiniteTransition.animateFloat(
        initialValue = -10f,
        targetValue = 10f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000),
            repeatMode = RepeatMode.Reverse
        )
    )

    val scaleAnim by animateFloatAsState(
        targetValue = 1f,
        animationSpec = tween(1200)
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        Color(0xFFF9F9FF),
                        Color(0xFFE8FFF2),
                        Color(0xFFFFF2E5)
                    )
                )
            )
    ) {
        Box(
            modifier = Modifier
                .size(250.dp)
                .offset((-60).dp, (-40).dp)
                .blur(120.dp)
                .background(Color(0xFF12B76A))
        )

        Box(
            modifier = Modifier
                .size(300.dp)
                .align(Alignment.BottomEnd)
                .offset(60.dp, 60.dp)
                .blur(120.dp)
                .background(Color(0xFFFFDDB1))
        )

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            LinearProgressIndicator(
                progress = state.progress,
                modifier = Modifier.fillMaxWidth(),
                color = Color(0xFF12B76A)
            )

            Spacer(modifier = Modifier.weight(1f))

            Box(
                contentAlignment = Alignment.Center
            ) {
                Card(
                    modifier = Modifier
                        .size(140.dp)
                        .offset(y = floatAnim.dp)
                        .scale(scaleAnim),
                    shape = RoundedCornerShape(32.dp)
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.LocalMall,
                            contentDescription = null,
                            tint = Color(0xFF12B76A),
                            modifier = Modifier.size(70.dp)
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .size(45.dp)
                        .offset(x = 45.dp, y = 45.dp)
                        .background(
                            Color(0xFFFF9412),
                            shape = RoundedCornerShape(50)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Bolt,
                        contentDescription = null,
                        tint = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(30.dp))

            Text(
                text = "FreshFlow",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF006D3C)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "FAST DELIVERY",
                style = MaterialTheme.typography.labelMedium,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.weight(1f))

            CircularProgressIndicator(
                color = Color(0xFF12B76A)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = state.loadingText,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}