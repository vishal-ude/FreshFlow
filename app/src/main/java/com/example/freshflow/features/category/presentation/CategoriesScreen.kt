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
import com.example.freshflow.features.categories.presentation.components.CategoryCard
import com.example.freshflow.features.home.presentation.components.BottomNavBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoriesScreen(
    navController: NavController,
    viewModel: CategoriesViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            Column {
                CenterAlignedTopAppBar(
                    title = {
                        Text("FreshFlow")
                    }
                )

                ScrollableTabRow(
                    selectedTabIndex = state.selectedIndex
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
                currentRoute = Routes.CATEGORIES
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