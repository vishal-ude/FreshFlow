package com.example.freshflow.features.category.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.freshflow.core.components.ProductCardShimmer
import com.example.freshflow.core.navigation.Routes
import com.example.freshflow.features.cart.presentation.CartRepository
import com.example.freshflow.features.categories.presentation.components.CategoryCard
import com.example.freshflow.features.home.presentation.components.BottomNavBar
import com.example.freshflow.features.wishlist.presentation.components.WishlistRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoriesScreen(
    navController: NavController,
    viewModel: CategoriesViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()

    val cartItems by CartRepository.cartItems.collectAsState()

    Scaffold(
        topBar = {
            Column {
                CenterAlignedTopAppBar(
                    title = {
                        Text("FreshFlow")
                    }
                )

                ScrollableTabRow(
                    selectedTabIndex = state.selectedIndex,
                    edgePadding = 0.dp
                ) {
                    state.categories.forEachIndexed { index, category ->
                        Tab(
                            selected = state.selectedIndex == index,
                            onClick = {
                                viewModel.selectCategory(index)
                            },
                            text = {
                                Text(category.name)
                            }
                        )
                    }
                }
            }
        },

        bottomBar = {
            BottomNavBar(
                navController = navController,
                currentRoute = Routes.CATEGORIES,
                cartCount = cartItems.sumOf { it.quantity }
            )
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            if (state.isLoading) {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(6) {
                        ProductCardShimmer()
                    }
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        state.categories[state.selectedIndex].subCategories
                    ) { item ->
                        CategoryCard(
                            product = item,


                            onClick = {

                                navController.currentBackStackEntry
                                    ?.savedStateHandle
                                    ?.set(
                                        "product",
                                        item
                                    )

                                navController.navigate(
                                    Routes.PRODUCT_DETAIL
                                )
                            },

                            onFavoriteClick = {
                                viewModel.toggleFavorite(item.id)
                            }
                        )
                    }
                }
            }
        }
    }
}