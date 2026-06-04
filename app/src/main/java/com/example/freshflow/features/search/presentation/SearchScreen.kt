package com.example.freshflow.features.search.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.freshflow.core.navigation.Routes
import com.example.freshflow.features.home.presentation.components.ProductCard
import com.example.freshflow.features.product.data.FakeProducts

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    navController: NavController
) {

    var query by remember {
        mutableStateOf("")
    }

    val filteredProducts = remember(query) {

        if (query.isBlank()) {
            FakeProducts.products
        } else {
            FakeProducts.products.filter {
                it.title.contains(
                    query,
                    ignoreCase = true
                )
            }
        }
    }

    Scaffold(

        topBar = {

            TopAppBar(

                navigationIcon = {

                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = null
                        )
                    }
                },

                title = {

                    OutlinedTextField(

                        value = query,

                        onValueChange = {
                            query = it
                        },

                        modifier = Modifier.fillMaxWidth()
                        .height(56.dp),


                        placeholder = {
                            Text("Search...")
                        },

                        singleLine = true,

                        leadingIcon = {
                            Icon(
                                Icons.Default.Search,
                                contentDescription = null
                            )
                        },

                        trailingIcon = {

                            Row {

                                Icon(
                                    Icons.Default.Mic,
                                    contentDescription = null
                                )

                                Spacer(
                                    modifier = Modifier.width(8.dp)
                                )

                                Icon(
                                    Icons.Default.QrCodeScanner,
                                    contentDescription = null
                                )
                            }
                        }
                    )
                }
            )
        }

    ) { padding ->

        LazyVerticalGrid(

            columns = GridCells.Fixed(2),

            modifier = Modifier
                .fillMaxSize()
                .padding(padding),

            contentPadding = PaddingValues(12.dp),

            verticalArrangement =
                Arrangement.spacedBy(14.dp),

            horizontalArrangement =
                Arrangement.spacedBy(12.dp)

        ) {

            items(filteredProducts) { product ->

                ProductCard(

                    product = product,

                    onProductClick = { selected ->

                        navController
                            .currentBackStackEntry
                            ?.savedStateHandle
                            ?.set(
                                "product",
                                selected
                            )

                        navController.navigate(
                            Routes.PRODUCT_DETAIL
                        )
                    },

                    onFavoriteClick = {

                    }
                )
            }
        }
    }
}