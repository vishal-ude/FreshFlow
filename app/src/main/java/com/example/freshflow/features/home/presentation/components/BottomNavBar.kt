package com.example.freshflow.features.home.presentation.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.freshflow.core.navigation.Routes

@Composable
fun BottomNavBar(
    navController: NavController,
    currentRoute: String,
    cartCount: Int = 0
) {

    fun navigateTo(route: String) {
        if (currentRoute != route) {
            navController.navigate(route) {
                popUpTo(navController.graph.startDestinationId) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        }
    }

    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 8.dp
    ) {

        NavigationBarItem(
            selected = currentRoute == Routes.HOME,
            onClick = {
                navigateTo(Routes.HOME)
            },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = MaterialTheme.colorScheme.primaryContainer
            ),
            icon = {
                Icon(Icons.Default.Home, null)
            },
            label = {
                Text("Home")
            }
        )

        NavigationBarItem(
            selected = currentRoute == Routes.CATEGORIES,
            onClick = {
                navigateTo(Routes.CATEGORIES)
            },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = MaterialTheme.colorScheme.primaryContainer
            ),
            icon = {
                Icon(Icons.Default.Category, null)
            },
            label = {
                Text("Categories")
            }
        )

        NavigationBarItem(
            selected = currentRoute == Routes.CART,
            onClick = {
                navigateTo(Routes.CART)
            },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = MaterialTheme.colorScheme.primaryContainer
            ),

            icon = {

                BadgedBox(

                    badge = {

                        if (cartCount > 0) {

                            Badge {
                                Text(
                                    text = cartCount.toString()
                                )
                            }
                        }
                    }

                ) {

                    Icon(
                        Icons.Default.ShoppingCart,
                        contentDescription = null
                    )
                }
            },

            label = {
                Text("Cart")
            }
        )

        NavigationBarItem(
            selected = currentRoute == Routes.ORDERS,
            onClick = {
                navigateTo(Routes.ORDERS)
            },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = MaterialTheme.colorScheme.primaryContainer
            ),
            icon = {
                Icon(Icons.Default.ReceiptLong, null)
            },
            label = {
                Text("Orders")
            }
        )

        NavigationBarItem(
            selected = currentRoute == Routes.PROFILE,
            onClick = {
                navigateTo(Routes.PROFILE)
            },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = MaterialTheme.colorScheme.primaryContainer
            ),
            icon = {
                Icon(Icons.Default.Person, null)
            },
            label = {
                Text("Profile")
            }
        )
    }
}