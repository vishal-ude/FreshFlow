package com.example.freshflow.features.wishlist.presentation

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material.icons.Icons
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.compose.material.icons.filled.ArrowBack
import com.example.freshflow.core.navigation.Routes
import com.example.freshflow.features.cart.presentation.CartViewModel
import com.example.freshflow.features.wishlist.presentation.components.EmptyWishlist
import com.example.freshflow.features.wishlist.presentation.components.WishlistCard
import com.example.freshflow.features.cart.presentation.CartRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WishlistScreen(
    navController: NavController,
    viewModel: WishlistViewModel = viewModel()
) {

    val state by viewModel
        .uiState
        .collectAsStateWithLifecycle()

    Scaffold(

        topBar = {

            CenterAlignedTopAppBar(

                title = {
                    Text("Wishlist")
                },

                navigationIcon = {

                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {

                        Icon(
                            imageVector =
                                Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }

    ) { padding ->

        if (state.products.isEmpty()) {

            EmptyWishlist(
                onExploreClick = {
                    navController.navigate(Routes.HOME)

                }
            )

        } else {

            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
            ) {

                Text(
                    text =
                        "${state.products.size} items saved",

                    modifier = Modifier.padding(
                        horizontal = 16.dp,
                        vertical = 12.dp
                    )
                )

                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    contentPadding =
                        PaddingValues(12.dp),

                    verticalArrangement =
                        Arrangement.spacedBy(12.dp),

                    horizontalArrangement =
                        Arrangement.spacedBy(12.dp)
                ) {

                    items(state.products) { product ->

                        WishlistCard(
                            product = product,

                            onRemove = {
                                viewModel.removeFromWishlist(product.id)
                            },

                            onAddToCart = {

                                CartRepository.addToCart(product)

                                viewModel.removeFromWishlist(product.id)

                                navController.navigate(Routes.CART)


                            },

                            onClick = {

                                navController.currentBackStackEntry
                                    ?.savedStateHandle
                                    ?.set(
                                        "product",
                                        product
                                    )

                                navController.navigate(
                                    Routes.PRODUCT_DETAIL
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}