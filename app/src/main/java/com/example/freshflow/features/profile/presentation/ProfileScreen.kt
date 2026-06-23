package com.example.freshflow.features.profile.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.clickable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Help
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.freshflow.core.components.AppCard
import com.example.freshflow.core.navigation.Routes
import com.example.freshflow.features.cart.presentation.CartRepository
import com.example.freshflow.ui.theme.ThemeViewModel
import com.example.freshflow.features.home.presentation.components.BottomNavBar

@Composable
fun ProfileScreen(
    navController: NavController,
    themeViewModel: ThemeViewModel,
    viewModel: ProfileViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()
    val isDark by themeViewModel.isDarkMode.collectAsState()

    val cartItems by CartRepository.cartItems.collectAsState()

    Scaffold(
        bottomBar = {
            BottomNavBar(
                navController = navController,
                currentRoute = Routes.PROFILE,
                cartCount = cartItems.sumOf { it.quantity }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .fillMaxSize()
                .padding(16.dp)
        ) {

            AppCard {
                Row(
                    modifier = Modifier.padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .background(
                                MaterialTheme.colorScheme.primary,
                                CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Default.Person,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Column {
                        Text(
                            text = state.userName,
                            style = MaterialTheme.typography.headlineSmall
                        )

                        Text(state.subtitle)

                        Text(
                            text = state.phone,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                "Quick Actions",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(10.dp))

            ProfileMenuItem(
                title = "My Orders",
                icon = Icons.Default.ReceiptLong,
                onClick = {
                    navController.navigate(Routes.ORDERS)
                }
            )

            ProfileMenuItem(
                title = "Wishlist",
                icon = Icons.Default.Favorite,
                onClick = {
                    navController.navigate(Routes.WISHLIST)
                }
            )

            ProfileMenuItem(
                title = "Saved Addresses",
                icon = Icons.Default.LocationOn,
                onClick = {
                    navController.navigate(Routes.ADDRESSES)
                }
            )

            ProfileMenuItem(
                title = "Payment Methods",
                icon = Icons.Default.Payments,
                onClick = {
                    navController.navigate(Routes.PAYMENTS)
                }
            )

            ProfileMenuItem(
                title = "Offers & Coupons",
                icon = Icons.Default.LocalOffer,
                onClick = {
                    navController.navigate(Routes.OFFERS)
                }
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                "Settings",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(10.dp))

            ProfileSwitchItem(
                title = "Dark Mode",
                icon = Icons.Default.DarkMode,
                checked = isDark,
                onToggle = {
                    themeViewModel.toggleDarkMode()
                }
            )

            ProfileSwitchItem(
                title = "Notifications",
                icon = Icons.Default.Notifications,
                checked = state.notificationsEnabled,
                onToggle = {
                    viewModel.toggleNotifications()
                }
            )

            ProfileMenuItem(
                title = "Language",
                icon = Icons.Default.Language,
                onClick = {
                    navController.navigate(Routes.LANGUAGE)
                }
            )

            ProfileMenuItem(
                title = "FreshBot Preferences",
                icon = Icons.Default.Psychology,
                onClick = {
                    navController.navigate(Routes.FRESHBOT)
                }
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                "Support",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(10.dp))

            ProfileMenuItem(
                title = "Privacy Policy",
                icon = Icons.Default.Gavel,
                onClick = {
                    navController.navigate(Routes.PRIVACY_POLICY)
                }
            )

            ProfileMenuItem(
                title = "Help & Support",
                icon = Icons.Default.Help,
                onClick = {
                    navController.navigate(Routes.HELP_SUPPORT)
                }
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = { navController.navigate(Routes.LOGIN) {
                    popUpTo(0) {
                        inclusive = true
                    }
                    launchSingleTop = true
                }},

                modifier = Modifier.fillMaxWidth(),

                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error,
                    contentColor = MaterialTheme.colorScheme.onError
                )
            ) {
                Text("Logout")
            }



            Spacer(modifier = Modifier.height(100.dp))
        }
    }
}

@Composable
fun ProfileMenuItem(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit = {}
) {
    AppCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .clickable {
                onClick()
            }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),

            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                icon,
                contentDescription = null
            )

            Spacer(
                modifier = Modifier.width(14.dp)
            )

            Text(
                text = title,
                modifier = Modifier.weight(1f)
            )

            Icon(
                Icons.Default.ChevronRight,
                contentDescription = null
            )
        }
    }
}

@Composable
fun ProfileSwitchItem(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    checked: Boolean,
    onToggle: () -> Unit
) {
    AppCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),

    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null)

            Spacer(modifier = Modifier.width(14.dp))

            Text(
                text = title,
                modifier = Modifier.weight(1f)
            )

            Switch(
                checked = checked,
                onCheckedChange = {
                    onToggle()
                }
            )
        }
    }
}