package com.example.freshflow.features.productdetail.presentation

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
import androidx.compose.runtime.derivedStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.freshflow.core.components.AppCard
import com.example.freshflow.features.home.presentation.components.ProductCard
import com.example.freshflow.features.product.data.Product

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailScreen(
    navController: NavController,
    product: Product,
    viewModel: ProductDetailViewModel = viewModel()
) {

    val state by viewModel.uiState.collectAsState()

    var showDescription by remember {
        mutableStateOf(false)
    }

    var showNutrition by remember {
        mutableStateOf(false)
    }

    var isFavorite by remember {
        mutableStateOf(product.isFavorite)
    }

    val listState = rememberLazyListState()

    val showToolbar by remember {
        derivedStateOf {
            listState.firstVisibleItemScrollOffset > 200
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
                        .padding(
                            horizontal = 16.dp,
                            vertical = 14.dp
                        ),

                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Row(
                        modifier = Modifier
                            .background(
                                MaterialTheme.colorScheme.surfaceVariant,
                                RoundedCornerShape(18.dp)
                            )
                            .padding(4.dp),

                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        IconButton(
                            onClick = {
                                viewModel.decreaseQty()
                            }
                        ) {
                            Icon(
                                Icons.Default.Remove,
                                null
                            )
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
                            Icon(
                                Icons.Default.Add,
                                null
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Button(
                        onClick = {},
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp),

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

                            Icon(
                                Icons.Default.ShoppingCart,
                                null
                            )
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
                    color = MaterialTheme.colorScheme.surface.copy(
                        alpha = 0.96f
                    )
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                horizontal = 16.dp,
                                vertical = 12.dp
                            ),

                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        IconButton(
                            onClick = {
                                navController.popBackStack()
                            }
                        ) {
                            Icon(
                                Icons.Default.ArrowBack,
                                null
                            )
                        }

                        Spacer(
                            modifier = Modifier.width(10.dp)
                        )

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
                            model = product.thumbnail,
                            contentDescription = product.title,

                            modifier = Modifier
                                .fillMaxWidth()
                                .height(420.dp),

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
                                    .padding(
                                        horizontal = 16.dp,
                                        vertical = 12.dp
                                    ),

                                horizontalArrangement =
                                    Arrangement.SpaceBetween
                            ) {

                                Card(
                                    shape = CircleShape,
                                    colors = CardDefaults.cardColors(
                                        containerColor =
                                            Color.White.copy(alpha = 0.82f)
                                    )
                                ) {

                                    IconButton(
                                        onClick = {
                                            navController.popBackStack()
                                        }
                                    ) {
                                        Icon(
                                            Icons.Default.ArrowBack,
                                            null
                                        )
                                    }
                                }

                                Row {

                                    Card(
                                        shape = CircleShape,
                                        colors = CardDefaults.cardColors(
                                            containerColor =
                                                Color.White.copy(alpha = 0.82f)
                                        )
                                    ) {

                                        IconButton(
                                            onClick = {
                                                isFavorite = !isFavorite
                                            }
                                        ) {
                                            Icon(
                                                imageVector =
                                                    if (isFavorite)
                                                        Icons.Default.Favorite
                                                    else
                                                        Icons.Default.FavoriteBorder,

                                                contentDescription = null,

                                                tint =
                                                    if (isFavorite)
                                                        Color.Red
                                                    else
                                                        MaterialTheme.colorScheme.onBackground
                                            )
                                        }
                                    }

                                    Spacer(
                                        modifier = Modifier.width(10.dp)
                                    )

                                    Card(
                                        shape = CircleShape,
                                        colors = CardDefaults.cardColors(
                                            containerColor =
                                                Color.White.copy(alpha = 0.82f)
                                        )
                                    ) {

                                        IconButton(
                                            onClick = {}
                                        ) {
                                            Icon(
                                                Icons.Default.Share,
                                                null
                                            )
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
                            .background(
                                MaterialTheme.colorScheme.background
                            )
                            .padding(20.dp)
                    ) {

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement =
                                Arrangement.SpaceBetween
                        ) {

                            Column(
                                modifier = Modifier.weight(1f)
                            ) {

                                Text(
                                    text = product.title,
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(
                                    modifier = Modifier.height(8.dp)
                                )

                                Text(
                                    text = product.unit,
                                    color =
                                        MaterialTheme.colorScheme
                                            .onSurfaceVariant,

                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }

                            Column(
                                horizontalAlignment =
                                    Alignment.End
                            ) {

                                Card(
                                    colors = CardDefaults.cardColors(
                                        containerColor =
                                            MaterialTheme.colorScheme.primary
                                    )
                                ) {

                                    Text(
                                        text = "20% OFF",
                                        color = Color.White,
                                        modifier = Modifier.padding(
                                            horizontal = 10.dp,
                                            vertical = 6.dp
                                        ),

                                        style =
                                            MaterialTheme.typography.labelMedium
                                    )
                                }

                                Spacer(
                                    modifier = Modifier.height(8.dp)
                                )

                                Text(
                                    text = "₹${product.price}",
                                    style = MaterialTheme.typography.titleLarge,
                                    color =
                                        MaterialTheme.colorScheme.primary,

                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Spacer(
                            modifier = Modifier.height(18.dp)
                        )

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Icon(
                                Icons.Default.Star,
                                null,
                                tint = Color(0xFFFFB800)
                            )

                            Spacer(
                                modifier = Modifier.width(4.dp)
                            )

                            Text(
                                text = "4.8",
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(
                                modifier = Modifier.width(8.dp)
                            )

                            Text(
                                text = "(124 reviews)",
                                color =
                                    MaterialTheme.colorScheme
                                        .onSurfaceVariant,

                                style =
                                    MaterialTheme.typography.bodySmall
                            )
                        }

                        Spacer(
                            modifier = Modifier.height(22.dp)
                        )

                        AppCard(
                            modifier = Modifier.fillMaxWidth()
                        ) {

                            Row(
                                modifier = Modifier.padding(18.dp),
                                verticalAlignment =
                                    Alignment.CenterVertically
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

                                    Text(
                                        text = "⚡"
                                    )
                                }

                                Spacer(
                                    modifier = Modifier.width(14.dp)
                                )

                                Column {

                                    Text(
                                        text =
                                            "Priority Express Delivery",

                                        style =
                                            MaterialTheme.typography
                                                .titleSmall,

                                        fontWeight = FontWeight.SemiBold
                                    )

                                    Spacer(
                                        modifier = Modifier.height(4.dp)
                                    )

                                    Text(
                                        text =
                                            "Arriving in 15-20 mins",

                                        color =
                                            MaterialTheme.colorScheme
                                                .onSurfaceVariant,

                                        style =
                                            MaterialTheme.typography.bodySmall
                                    )
                                }
                            }
                        }

                        Spacer(
                            modifier = Modifier.height(24.dp)
                        )

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(
                                containerColor =
                                    MaterialTheme.colorScheme.surface
                            )
                        ) {

                            Column(
                                modifier = Modifier.padding(18.dp)
                            ) {

                                Row(
                                    modifier = Modifier.fillMaxWidth(),

                                    horizontalArrangement =
                                        Arrangement.SpaceBetween,

                                    verticalAlignment =
                                        Alignment.CenterVertically
                                ) {

                                    Text(
                                        text = "Product Story",
                                        style =
                                            MaterialTheme.typography
                                                .titleMedium,

                                        fontWeight = FontWeight.Bold
                                    )

                                    TextButton(
                                        onClick = {
                                            showDescription =
                                                !showDescription
                                        }
                                    ) {

                                        Text(
                                            if (showDescription)
                                                "Hide"
                                            else
                                                "Show"
                                        )
                                    }
                                }

                                AnimatedVisibility(
                                    visible = showDescription
                                ) {

                                    Text(
                                        text =
                                            "Fresh premium quality ${product.title} sourced directly from trusted farms. Carefully packed for freshness and instant delivery.",

                                        color =
                                            MaterialTheme.colorScheme
                                                .onSurfaceVariant,

                                        style =
                                            MaterialTheme.typography.bodyMedium
                                    )
                                }
                            }
                        }

                        Spacer(
                            modifier = Modifier.height(16.dp)
                        )

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(
                                containerColor =
                                    MaterialTheme.colorScheme.surface
                            )
                        ) {

                            Column(
                                modifier = Modifier.padding(18.dp)
                            ) {

                                Row(
                                    modifier = Modifier.fillMaxWidth(),

                                    horizontalArrangement =
                                        Arrangement.SpaceBetween,

                                    verticalAlignment =
                                        Alignment.CenterVertically
                                ) {

                                    Text(
                                        text = "Nutrition",
                                        style =
                                            MaterialTheme.typography
                                                .titleMedium,

                                        fontWeight = FontWeight.Bold
                                    )

                                    TextButton(
                                        onClick = {
                                            showNutrition =
                                                !showNutrition
                                        }
                                    ) {

                                        Text(
                                            if (showNutrition)
                                                "Hide"
                                            else
                                                "Show"
                                        )
                                    }
                                }

                                AnimatedVisibility(
                                    visible = showNutrition
                                ) {

                                    Column {

                                        Spacer(
                                            modifier = Modifier.height(12.dp)
                                        )

                                        Row(
                                            horizontalArrangement =
                                                Arrangement.spacedBy(
                                                    12.dp
                                                )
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

                                        Spacer(
                                            modifier = Modifier.height(12.dp)
                                        )

                                        Row(
                                            horizontalArrangement =
                                                Arrangement.spacedBy(
                                                    12.dp
                                                )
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

                        Spacer(
                            modifier = Modifier.height(28.dp)
                        )

                        Text(
                            text = "You may also like",
                            style =
                                MaterialTheme.typography.titleLarge,

                            fontWeight = FontWeight.Bold
                        )

                        Spacer(
                            modifier = Modifier.height(16.dp)
                        )
                    }
                }

                item {

                    LazyRow(
                        horizontalArrangement =
                            Arrangement.spacedBy(12.dp),

                        contentPadding = PaddingValues(
                            horizontal = 20.dp
                        )
                    ) {

                        items(4) {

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
                color =
                    MaterialTheme.colorScheme
                        .onSurfaceVariant,

                style =
                    MaterialTheme.typography.bodySmall
            )

            Spacer(
                modifier = Modifier.height(6.dp)
            )

            Text(
                text = value,
                style =
                    MaterialTheme.typography.titleMedium,

                fontWeight = FontWeight.Bold
            )
        }
    }
}