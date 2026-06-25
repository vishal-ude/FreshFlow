package com.example.freshflow.features.cart.presentation

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.freshflow.core.components.AppCard
import com.example.freshflow.core.navigation.Routes
import com.example.freshflow.features.cart.presentation.components.EmptyCart
import com.example.freshflow.features.home.presentation.components.BottomNavBar
import com.example.freshflow.features.home.presentation.components.ProductCard
import com.example.freshflow.features.product.data.Product

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    navController: NavController,
    products: List<Product> = emptyList(),
    viewModel: CartViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()
    val context = LocalContext.current
    val total = state.items.sumOf { it.product.price * it.quantity }
    val tax = (total * 0.05).toInt()
    val grandTotal = total + tax - state.discount
    var couponCode by remember { mutableStateOf("") }

    LaunchedEffect(state.couponCode) {
        if (state.couponCode.isNotEmpty()) {
            Toast.makeText(context, "${state.couponCode} Applied Successfully", Toast.LENGTH_SHORT).show()
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, null)
                    }
                },
                title = { Text("Cart") }
            )
        },
        bottomBar = {
            if (state.items.isNotEmpty()) {
                Column {
                    Button(
                        onClick = { navController.navigate(Routes.CHECKOUT) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 16.dp, end = 16.dp, top = 8.dp)
                            .height(58.dp),
                        shape = RoundedCornerShape(18.dp)
                    ) {
                        Text("Checkout • ₹${grandTotal.toInt()}")
                    }
                    BottomNavBar(
                        navController = navController,
                        currentRoute = Routes.CART,
                        cartCount = state.items.sumOf { it.quantity }
                    )
                }
            }
        }
    ) { padding ->

        if (state.items.isEmpty()) {
            EmptyCart(

                onShopNowClick = { navController.navigate(Routes.HOME) }
            )
        } else {
            Box(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
            ) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(
                        start = 16.dp, end = 16.dp,
                        top = 12.dp, bottom = 140.dp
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
                                    model = item.product.image,
                                    contentDescription = item.product.title,
                                    modifier = Modifier
                                        .size(90.dp)
                                        .clip(RoundedCornerShape(16.dp)),
                                    contentScale = ContentScale.Crop
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(item.product.title, style = MaterialTheme.typography.titleMedium)
                                    Text(item.product.unit, color = MaterialTheme.colorScheme.onSurfaceVariant)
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
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            IconButton(onClick = { viewModel.decreaseQty(index) }) {
                                                Icon(
                                                    imageVector = if (item.quantity == 1) Icons.Default.Delete else Icons.Default.Remove,
                                                    tint = MaterialTheme.colorScheme.primary,
                                                    contentDescription = null
                                                )
                                            }
                                            Text("${item.quantity}")
                                            IconButton(onClick = { viewModel.increaseQty(index) }) {
                                                Icon(Icons.Default.Add, null, tint = MaterialTheme.colorScheme.primary)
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
                                modifier = Modifier.fillMaxWidth().padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.LocalOffer, null, tint = MaterialTheme.colorScheme.secondary)
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text("Coupons & Offers")
                                    Spacer(modifier = Modifier.height(8.dp))
                                    OutlinedTextField(
                                        value = couponCode,
                                        onValueChange = { couponCode = it },
                                        modifier = Modifier.fillMaxWidth(),
                                        label = { Text("Enter Coupon Code") }
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Button(
                                        onClick = {
                                            val applied = viewModel.applyCoupon(couponCode)
                                            if (!applied) Toast.makeText(context, "Invalid Coupon", Toast.LENGTH_SHORT).show()
                                        },
                                        enabled = state.couponCode.isEmpty(),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(if (state.couponCode.isEmpty()) "Apply Coupon" else "Coupon Applied")
                                    }
                                }
                            }
                        }
                    }

                    item {
                        Text("You may also like", style = MaterialTheme.typography.titleMedium)
                    }

                    item {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            items(products.take(6)) { product ->
                                Box(modifier = Modifier.width(180.dp)) {
                                    ProductCard(product = product, onProductClick = {}, onFavoriteClick = {})
                                }
                            }
                        }
                    }

                    item {
                        AppCard {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text("Bill Details", style = MaterialTheme.typography.titleMedium)
                                Spacer(modifier = Modifier.height(12.dp))
                                BillRow("Item Total", "₹$total")
                                BillRow("Product Discount", "-₹0", valueColor = MaterialTheme.colorScheme.tertiary)
                                BillRow("Coupon Discount", "-₹${state.discount}", valueColor = MaterialTheme.colorScheme.primary)
                                BillRow("Delivery Fee", "FREE", valueColor = MaterialTheme.colorScheme.tertiary)
                                BillRow("Taxes (5%)", "₹$tax")
                                Spacer(modifier = Modifier.height(8.dp))
                                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text("Grand Total", style = MaterialTheme.typography.titleSmall)
                                    Text("₹${grandTotal.toInt()}", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BillRow(
    label: String,
    value: String,
    valueColor: Color = MaterialTheme.colorScheme.onSurface
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, style = MaterialTheme.typography.bodyMedium, color = valueColor)
    }
}