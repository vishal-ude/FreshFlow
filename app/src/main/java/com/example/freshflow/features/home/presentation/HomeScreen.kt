package com.example.freshflow.features.home.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.freshflow.features.home.presentation.components.*

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()

    Scaffold(
        bottomBar = {
            BottomNavBar()
        },
        floatingActionButton = {
            FloatingAiButton()
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .fillMaxSize()
        ) {
            TopHeader(
                deliveryTime = state.deliveryTime,
                address = state.userAddress
            )

            SearchBar()

            Spacer(modifier = Modifier.height(12.dp))

            HeroBanner()

            Spacer(modifier = Modifier.height(8.dp))

            DealSection()

            Spacer(modifier = Modifier.height(20.dp))

            RecommendedSection()

            CategorySection()

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}