package com.example.freshflow.features.orders.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.freshflow.core.navigation.Routes
import com.example.freshflow.features.cart.presentation.CartRepository
import com.example.freshflow.features.home.presentation.components.BottomNavBar
import com.example.freshflow.features.orders.presentation.components.ActiveOrderCard
import com.example.freshflow.features.orders.presentation.components.PastOrderCard

@Composable
fun OrderHistoryScreen(
    navController: NavController,
    viewModel: OrderHistoryViewModel = viewModel()
) {

    val cartItems by CartRepository.cartItems.collectAsState()

    val state by viewModel
        .uiState
        .collectAsStateWithLifecycle()

    Scaffold(

        bottomBar = {
            BottomNavBar(
                navController = navController,
                currentRoute = Routes.ORDERS,
                cartCount = cartItems.sumOf { it.quantity }
            )
        }

    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),

            contentPadding = PaddingValues(16.dp),

            verticalArrangement =
                Arrangement.spacedBy(16.dp)
        ) {

            item {

                Text(
                    text = "Order History",
                    style =
                        MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(
                    modifier = Modifier.height(4.dp)
                )

                Text(
                    text =
                        "Review and track your previous deliveries",

                    color =
                        MaterialTheme.colorScheme
                            .onSurfaceVariant
                )
            }

            if (state.activeOrders.isNotEmpty()) {

                item {

                    Text(
                        text = "Active Now",
                        style =
                            MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                items(state.activeOrders) { order ->

                    ActiveOrderCard(
                        order = order,
                        onTrackClick = {
                            navController.navigate(
                                Routes.ORDER_TRACKING
                            )
                        }
                    )
                }
            }

            item {

                Text(
                    text = "Past Orders",
                    style =
                        MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold
                )
            }

            items(state.pastOrders) { order ->

                PastOrderCard(
                    order = order,
                    onActionClick = {

                    }
                )
            }

            item {
                Spacer(
                    modifier = Modifier.height(80.dp)
                )
            }
        }
    }
}