package com.example.freshflow.features.cart.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.freshflow.core.components.AppCard
import com.example.freshflow.core.navigation.Routes
import com.example.freshflow.features.home.presentation.components.BottomNavBar
import com.example.freshflow.features.home.presentation.components.ProductCard
import com.example.freshflow.features.product.data.FakeProducts

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    navController: NavController,
    viewModel: CartViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()

    val total = state.items.sumOf {
        it.product.price * it.quantity
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                navigationIcon = {
                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {
                        Icon(Icons.Default.ArrowBack, null)
                    }
                },
                title = {
                    Text("Cart")
                }
            )
        },

        bottomBar = {
            BottomNavBar(
                navController = navController,
                currentRoute = Routes.CART
            )
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    top = 12.dp,
                    bottom = 140.dp
                ),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {

                itemsIndexed(state.items) { index, item ->

                    AppCard {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp)
                        ) {

                            AsyncImage(
                                model = item.product.thumbnail,
                                contentDescription = item.product.title,
                                modifier = Modifier
                                    .size(90.dp)
                                    .clip(RoundedCornerShape(16.dp)),
                                contentScale = ContentScale.Crop
                            )

                            Spacer(modifier = Modifier.width(12.dp))

                            Column(
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    item.product.title,
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Text(
                                    item.product.unit,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )

                                Spacer(modifier = Modifier.height(12.dp))

                                Row(
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        "₹${item.product.price}",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.primary
                                    )

                                    Row(
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        IconButton(
                                            onClick = {
                                                viewModel.decreaseQty(index)
                                            }
                                        ) {

                                            Icon(

                                                imageVector =
                                                    if (item.quantity == 1)
                                                        Icons.Default.Delete

                                                    else
                                                        Icons.Default.Remove,
                                                tint = MaterialTheme.colorScheme.primary,


                                                contentDescription = null

                                            )
                                        }

                                        Text("${item.quantity}")

                                        IconButton(
                                            onClick = {
                                                viewModel.increaseQty(index)
                                            }
                                        ) {
                                            Icon(
                                                Icons.Default.Add,
                                                null,
                                                tint = MaterialTheme.colorScheme.primary
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                item {
                    AppCard {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    Icons.Default.LocalOffer,
                                    null,
                                    tint = MaterialTheme.colorScheme.secondary
                                )

                                Spacer(modifier = Modifier.width(10.dp))

                                Column {
                                    Text("Coupons & Offers")

                                    Text(
                                        "Save ₹50 today",
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            TextButton(
                                onClick = {}
                            ) {
                                Text("APPLY")
                            }
                        }
                    }
                }

                item {
                    Text(
                        "You may also like",
                        style = MaterialTheme.typography.titleMedium
                    )
                }

                item {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(FakeProducts.products.take(6)) { product ->
                            Box(
                                modifier = Modifier.width(180.dp)
                            ) {
                                ProductCard(
                                    product = product,
                                    onProductClick = {},
                                    onFavoriteClick = {}
                                )
                            }
                        }
                    }
                }

                item {
                    AppCard {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                "Bill Details",
                                style = MaterialTheme.typography.titleMedium
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Item Total")
                                Text("₹$total")
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Delivery Fee")
                                Text("FREE")
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Taxes")
                                Text("₹20")
                            }

                            HorizontalDivider(
                                modifier = Modifier.padding(vertical = 12.dp)
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Grand Total")

                                Text(
                                    "₹${total + 20}",
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                }
            }

            Button(
                onClick = {
                    navController.navigate(Routes.CHECKOUT)
                },
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(16.dp)
                    .fillMaxWidth()
                    .height(58.dp),
                shape = RoundedCornerShape(18.dp)
            ) {
                Text("Checkout • ₹${total + 20}")
            }
        }
    }
}