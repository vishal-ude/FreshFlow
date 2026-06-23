package com.example.freshflow.features.home.presentation

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import com.google.accompanist.permissions.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.freshflow.features.home.presentation.components.PremiumHomeHeader
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.freshflow.features.wishlist.presentation.components.WishlistRepository
import com.example.freshflow.core.components.ShimmerProductCard
import com.example.freshflow.core.navigation.Routes
import com.example.freshflow.features.home.presentation.components.*
import com.example.freshflow.features.product.data.FakeProducts // बॅकअप किंवा कॅटेगरी लिस्टसाठी ठेवलं आहे
import androidx.compose.runtime.collectAsState
import com.example.freshflow.features.cart.presentation.CartRepository
import com.example.freshflow.features.location.data.LocationPreferences
import com.example.freshflow.features.location.presentation.getAddressFromLocation
import com.example.freshflow.features.location.presentation.LocationHelper



@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    val locationPermissionState =
        rememberPermissionState(
            android.Manifest.permission.ACCESS_FINE_LOCATION
        )

    var currentAddress by remember {
        mutableStateOf("")
    }

    var selectedCategory by remember {
        mutableStateOf<String?>(null)
    }

    val prefs =
        remember {
            LocationPreferences(context)
        }

    var backPressedTime by remember {
        mutableLongStateOf(0L)
    }
    val wishlistCount by
    WishlistRepository
        .wishlistProducts
        .collectAsState()

    LaunchedEffect(Unit) {

        prefs.addressFlow.collect { address ->

            currentAddress = address
        }
    }




    BackHandler {

        if (System.currentTimeMillis() - backPressedTime < 2000) {
            (context as? android.app.Activity)?.finish()
        } else {
            backPressedTime = System.currentTimeMillis()

            Toast.makeText(
                context,
                "Press back again to exit",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    val cartItems by CartRepository.cartItems.collectAsState()

    Scaffold(
        bottomBar = {
            BottomNavBar(
                navController = navController,
                currentRoute = Routes.HOME,
                cartCount = cartItems.sumOf { it.quantity }
            )
        },
        floatingActionButton = {
            FloatingAiButton(
                onClick = {
                    navController.navigate(Routes.AI_ASSISTANT)
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .fillMaxSize()
        ) {

            PremiumHomeHeader(
                onCategorySelected = {
                    selectedCategory = it
                },
                onWishlistClick = {
                    navController.navigate(Routes.WISHLIST)
                },
                wishlistCount = wishlistCount.size,
                address = currentAddress,

                onLocationClick = {
                    navController.navigate(Routes.LOCATION)
                }
            )



            SearchBar(
                onSearchClick = {
                    navController.navigate(
                        Routes.SEARCH
                    )
                }
            )


            Spacer(modifier = Modifier.height(20.dp))

            if (state.isLoading) {

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.padding(horizontal = 16.dp).fillMaxWidth()
                ) {
                    Box(modifier = Modifier.weight(1f)) { ShimmerProductCard() }
                    Box(modifier = Modifier.weight(1f)) { ShimmerProductCard() }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // बाकीचे Shimmer Rows
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp)
                ) {
                    repeat(4) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            // Weight(1f) मुळे दोन्ही कार्ड्स स्क्रीनवर अर्धे-अर्धे व्यवस्थित सेट होतील
                            Box(modifier = Modifier.weight(1f)) { ShimmerProductCard() }
                            Box(modifier = Modifier.weight(1f)) { ShimmerProductCard() }
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                    }
                }

            } else {

                if (selectedCategory == null) {

                    DealSection(
                        products = state.products.take(6),
                        onProductClick = { product ->
                            navController.currentBackStackEntry
                                ?.savedStateHandle
                                ?.set("product", product)

                            navController.navigate(
                                Routes.PRODUCT_DETAIL
                            )
                        },
                        onFavoriteClick = { product ->
                            viewModel.toggleFavorite(product.id)
                        }
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    RecommendedSection(
                        products = state.products.take(5),
                        onProductClick = { product ->
                            navController.currentBackStackEntry
                                ?.savedStateHandle
                                ?.set("product", product)

                            navController.navigate(
                                Routes.PRODUCT_DETAIL
                            )
                        },
                        onFavoriteClick = { product ->
                            viewModel.toggleFavorite(product.id)
                        }
                    )

                    FakeProducts.getCategories()
                        .forEach { category ->

                            CategoryProductsSection(
                                title = category,

                                products = state.products.filter {
                                    it.category.equals(
                                        category,
                                        ignoreCase = true
                                    )
                                },

                                onProductClick = { product ->

                                    navController.currentBackStackEntry
                                        ?.savedStateHandle
                                        ?.set("product", product)

                                    navController.navigate(
                                        Routes.PRODUCT_DETAIL
                                    )
                                },

                                onFavoriteClick = { product ->
                                    viewModel.toggleFavorite(product.id)
                                }
                            )
                        }

                } else {

                    CategoryProductsSection(
                        title = selectedCategory!!,

                        products = state.products.filter {
                            it.category.equals(
                                selectedCategory,
                                ignoreCase = true
                            )
                        },

                        onProductClick = { product ->

                            navController.currentBackStackEntry
                                ?.savedStateHandle
                                ?.set("product", product)

                            navController.navigate(
                                Routes.PRODUCT_DETAIL
                            )
                        },

                        onFavoriteClick = { product ->
                            viewModel.toggleFavorite(product.id)
                        }
                    )
                }

            }
        }
    }
}