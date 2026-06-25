package com.example.freshflow.features.productdetail.presentation

import android.app.Activity
import android.widget.Toast
import androidx.activity.compose.LocalActivity
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.freshflow.core.components.AppCard
import com.example.freshflow.features.cart.presentation.CartRepository
import com.example.freshflow.features.home.presentation.components.ProductCard
import com.example.freshflow.features.product.data.FakeProducts
import com.example.freshflow.features.product.data.Product
import com.example.freshflow.core.navigation.Routes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailScreen(
    navController: NavController,
    product: Product,
    onFavoriteClick: (Product) -> Unit,
    viewModel: ProductDetailViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()

    var showDescription by remember {
        mutableStateOf(false)
    }

    var showNutrition by remember {
        mutableStateOf(false)
    }

    // 1. Fixed isFavorite State: product बदलल्यावर state reset होईल
    var isFavorite by remember(product.id) {
        mutableStateOf(product.isFavorite)
    }

    val listState = rememberLazyListState()

    val showToolbar by remember {
        derivedStateOf {
            listState.firstVisibleItemScrollOffset > 200
        }
    }

    val context = LocalContext.current
    val activity = LocalActivity.current

    val statusBarHeight = WindowInsets.statusBars
        .asPaddingValues()
        .calculateTopPadding()



    // Status bar logic
    val window = activity?.window

// ✅ HE NAV ADD KAR - screen sodताना reset
    DisposableEffect(Unit) {
        onDispose {
            if (window != null) {
                val insetsController = WindowCompat.getInsetsController(window, window.decorView)
                window.statusBarColor = android.graphics.Color.TRANSPARENT
                insetsController.isAppearanceLightStatusBars = true
            }
        }
    }

// existing code
    LaunchedEffect(showToolbar) {
        if (window != null) {
            val insetsController = WindowCompat.getInsetsController(window, window.decorView)
            if (showToolbar) {
                window.statusBarColor = android.graphics.Color.WHITE
                insetsController.isAppearanceLightStatusBars = true
            } else {
                window.statusBarColor = android.graphics.Color.TRANSPARENT
                insetsController.isAppearanceLightStatusBars = false
            }
        }
    }

    Scaffold(
        bottomBar = {
            Surface(
                tonalElevation = 10.dp,
                shadowElevation = 10.dp,
                color = MaterialTheme.colorScheme.surface.copy(
                    alpha = 0.96f
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        modifier = Modifier
                            .background(
                                MaterialTheme.colorScheme.surfaceVariant,
                                RoundedCornerShape(18.dp)
                            )
                            .padding(2.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = {
                                viewModel.decreaseQty()
                            }
                        ) {
                            Icon(Icons.Default.Remove, null)
                        }

                        Text(
                            text = "${state.quantity}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )

                        IconButton(
                            onClick = {
                                viewModel.increaseQty()
                            }
                        ) {
                            Icon(Icons.Default.Add, null)
                        }
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Button(
                        onClick = {
                            // 3. Fixed Quantity Parameter: निवडलेली quantity cart मध्ये add होईल
                            CartRepository.addToCart(product, state.quantity)

                            Toast.makeText(
                                context,
                                "${product.title} added to cart 🛒",
                                Toast.LENGTH_SHORT
                            ).show()
                        },
                        modifier = Modifier
                            .weight(1f)
                            .padding(16.dp)
                            .height(48.dp),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Add to Cart",
                                style = MaterialTheme.typography.titleSmall
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Icon(Icons.Default.ShoppingCart, null)
                        }
                    }
                }
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            AnimatedVisibility(
                visible = showToolbar
            ) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    tonalElevation = 8.dp,
                    shadowElevation = 8.dp,
                    color = MaterialTheme.colorScheme.surface
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                top = statusBarHeight + 8.dp,
                                start = 16.dp,
                                end = 16.dp,
                                bottom = 12.dp
                            ),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        IconButton(
                            onClick = {
                                navController.popBackStack()
                            }
                        ) {
                            Icon(Icons.Default.ArrowBack, null)
                        }

                        Spacer(modifier = Modifier.width(10.dp))

                        Text(
                            text = product.title,
                            style = MaterialTheme.typography.titleMedium,
                            maxLines = 1,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = 100.dp),
                contentPadding = PaddingValues(bottom = 20.dp)
            ) {
                item {
                    Box {
                        AsyncImage(
                            model = product.image,
                            contentDescription = product.title,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(350.dp),
                            contentScale = ContentScale.Crop
                        )

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(180.dp)
                                .background(
                                    Brush.verticalGradient(
                                        listOf(
                                            Color.Black.copy(alpha = 0.35f),
                                            Color.Transparent
                                        )
                                    )
                                )
                        )

                        AnimatedVisibility(
                            visible = !showToolbar
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .statusBarsPadding()
                                    .padding(horizontal = 16.dp, vertical = 12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Card(
                                    shape = CircleShape,
                                    colors = CardDefaults.cardColors(
                                        containerColor = Color.White.copy(alpha = 0.82f)
                                    )
                                ) {
                                    IconButton(
                                        onClick = {
                                            navController.popBackStack()
                                        }
                                    ) {
                                        Icon(Icons.Default.ArrowBack, null)
                                    }
                                }

                                Row {
                                    Card(
                                        shape = CircleShape,
                                        colors = CardDefaults.cardColors(
                                            containerColor = Color.White.copy(alpha = 0.82f)
                                        )
                                    ) {
                                        IconButton(
                                            onClick = {
                                                onFavoriteClick(product)
                                                isFavorite = !isFavorite
                                            }
                                        ) {
                                            Icon(
                                                imageVector = if (isFavorite)
                                                    Icons.Default.Favorite
                                                else
                                                    Icons.Default.FavoriteBorder,
                                                contentDescription = null,
                                                tint = if (isFavorite)
                                                    Color.Red
                                                else
                                                    MaterialTheme.colorScheme.onBackground
                                            )
                                        }
                                    }

                                    Spacer(modifier = Modifier.width(10.dp))

                                    Card(
                                        shape = CircleShape,
                                        colors = CardDefaults.cardColors(
                                            containerColor = Color.White.copy(alpha = 0.82f)
                                        )
                                    ) {
                                        IconButton(
                                            onClick = {}
                                        ) {
                                            Icon(Icons.Default.Share, null)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                item {
                    Column(
                        modifier = Modifier
                            .offset(y = (-30).dp)
                            .clip(
                                RoundedCornerShape(
                                    topStart = 32.dp,
                                    topEnd = 32.dp
                                )
                            )
                            .background(MaterialTheme.colorScheme.background)
                            .padding(20.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    text = product.title,
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = product.unit,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }

                            Column(
                                horizontalAlignment = Alignment.End
                            ) {
                                Card(
                                    colors = CardDefaults.cardColors(
                                        containerColor = MaterialTheme.colorScheme.primary
                                    )
                                ) {
                                    Text(
                                        text = "20% OFF",
                                        color = Color.White,
                                        modifier = Modifier.padding(
                                            horizontal = 10.dp,
                                            vertical = 6.dp
                                        ),
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = "₹${product.price + 50}",
                                    textDecoration = TextDecoration.LineThrough,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )

                                Text(
                                    text = "₹${product.price}",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(18.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Default.Star,
                                null,
                                tint = Color(0xFFFFB800)
                            )

                            Spacer(modifier = Modifier.width(4.dp))

                            Text(
                                text = "4.8",
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.width(8.dp))

                            Text(
                                text = "(124 reviews)",
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }

                        Spacer(modifier = Modifier.height(22.dp))

                        AppCard(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(18.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(50.dp)
                                        .background(
                                            MaterialTheme.colorScheme.primary,
                                            CircleShape
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(text = "⚡")
                                }

                                Spacer(modifier = Modifier.width(14.dp))

                                Column {
                                    Text(
                                        text = "Priority Express Delivery",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.SemiBold
                                    )

                                    Spacer(modifier = Modifier.height(4.dp))

                                    Text(
                                        text = "Arriving in 15-20 mins",
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surface
                            )
                        ) {
                            Column(
                                modifier = Modifier.padding(18.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Product Story",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )

                                    TextButton(
                                        onClick = {
                                            showDescription = !showDescription
                                        }
                                    ) {
                                        Text(if (showDescription) "Hide" else "Show")
                                    }
                                }

                                AnimatedVisibility(visible = showDescription) {
                                    Text(
                                        text = "Fresh premium quality ${product.title} sourced directly from trusted farms. Carefully packed for freshness and instant delivery.",
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surface
                            )
                        ) {
                            Column(
                                modifier = Modifier.padding(18.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "Nutrition",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )

                                    TextButton(
                                        onClick = {
                                            showNutrition = !showNutrition
                                        }
                                    ) {
                                        Text(if (showNutrition) "Hide" else "Show")
                                    }
                                }

                                AnimatedVisibility(visible = showNutrition) {
                                    Column {
                                        Spacer(modifier = Modifier.height(12.dp))

                                        Row(
                                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                                        ) {
                                            NutritionCard(
                                                title = "Calories",
                                                value = "160"
                                            )

                                            NutritionCard(
                                                title = "Protein",
                                                value = "12g"
                                            )
                                        }

                                        Spacer(modifier = Modifier.height(12.dp))

                                        Row(
                                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                                        ) {
                                            NutritionCard(
                                                title = "Fiber",
                                                value = "8g"
                                            )

                                            NutritionCard(
                                                title = "Healthy Fat",
                                                value = "15g"
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "You may also like",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(2.dp))
                    }
                }

                item {
                    // 4. Fixed LazyRow Modifier: horizontal height fixed केली आहे
                    LazyRow(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(250.dp), // ✅ fillMaxHeight() ऐवजी fixed height दिली आहे
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        contentPadding = PaddingValues(horizontal = 20.dp)
                    ) {
                        items(
                            FakeProducts.products
                                .filter { it.id != product.id }
                                .take(6)
                        ) { relatedProduct ->
                            Box(
                                modifier = Modifier.width(180.dp)
                            ) {
                                ProductCard(
                                    product = relatedProduct,
                                    onProductClick = { clickedProduct ->
                                        navController.currentBackStackEntry
                                            ?.savedStateHandle
                                            ?.set("product", clickedProduct)

                                        navController.navigate(
                                            Routes.PRODUCT_DETAIL
                                        )
                                    },
                                    onFavoriteClick = {
                                        onFavoriteClick(relatedProduct)
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun NutritionCard(
    title: String,
    value: String
) {
    AppCard(
        modifier = Modifier.width(150.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = title,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodySmall
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}