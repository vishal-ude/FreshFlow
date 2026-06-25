package com.example.freshflow.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.freshflow.features.payment.presentation.PaymentScreen
import androidx.navigation.compose.rememberNavController
import com.example.freshflow.features.language.presentation.LanguageScreen
import com.example.freshflow.ui.theme.ThemeViewModel
import com.example.freshflow.features.ai_assistant.presentation.AiAssistantScreen
import com.example.freshflow.features.auth.presentation.login.LoginScreen
import com.example.freshflow.features.auth.presentation.otp.OtpScreen
import com.example.freshflow.features.cart.presentation.CartScreen
import com.example.freshflow.features.category.presentation.CategoriesScreen
import com.example.freshflow.features.home.presentation.HomeScreen
import com.example.freshflow.features.ordersuccess.presentation.OrderSuccessScreen
import com.example.freshflow.features.checkout.presentation.CheckoutScreen
import com.example.freshflow.features.orders.presentation.OrderHistoryScreen
import com.example.freshflow.features.profile.presentation.ProfileScreen
import com.example.freshflow.features.splash.presentation.SplashScreen
import com.example.freshflow.features.search.presentation.SearchScreen
import com.example.freshflow.features.address.presentation.AddressScreen
import com.example.freshflow.features.freshbot.presentation.FreshBotPreferencesScreen
import com.example.freshflow.features.location.presentation.LocationScreen
import com.example.freshflow.features.support.presentation.HelpSupportScreen
import com.example.freshflow.features.privacy.presentation.PrivacyScreen
import com.example.freshflow.features.productdetail.presentation.ProductDetailScreen
import com.example.freshflow.features.tracking.presentation.OrderTrackingScreen
import com.example.freshflow.features.wishlist.presentation.WishlistScreen
import com.example.freshflow.features.wishlist.presentation.components.WishlistRepository
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.freshflow.features.location.presentation.LocationViewModel
import com.example.freshflow.features.product.data.Product
import com.example.freshflow.features.home.presentation.HomeViewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

@Composable
fun FreshFlowNavGraph(themeViewModel: ThemeViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.SPLASH) {

        composable(Routes.SPLASH) { SplashScreen(navController) }
        composable(Routes.LOGIN) { LoginScreen(navController) }
        composable(Routes.OTP) { backStackEntry ->
            val phone = backStackEntry.arguments?.getString("phone") ?: ""
            OtpScreen(navController = navController, phone = phone)
        }
        composable(Routes.HOME) { HomeScreen(navController) }
        composable(Routes.CATEGORIES) { CategoriesScreen(navController) }
        composable(Routes.AI_ASSISTANT) { AiAssistantScreen() }
        composable(Routes.CHECKOUT) { CheckoutScreen(navController) }
        composable(Routes.ORDER_SUCCESS) { OrderSuccessScreen(navController) }

        composable(Routes.ORDERS) {
            OrderHistoryScreen(navController)
        }

        composable(Routes.ORDER_TRACKING) {
            OrderTrackingScreen(navController)
        }
        composable(Routes.PROFILE) {
            ProfileScreen(navController = navController, themeViewModel = themeViewModel)
        }
        composable(Routes.PRODUCT_DETAIL) {
            val product =
                navController.previousBackStackEntry
                    ?.savedStateHandle
                    ?.get<Product>("product")

            product?.let {
                ProductDetailScreen(
                    navController = navController,
                    product = it,
                    onFavoriteClick = { product ->
                        WishlistRepository.toggle(product)
                    }
                )
            }
        }


        composable(Routes.WISHLIST) {
            WishlistScreen(navController)
        }

        composable(Routes.LOCATION) {
            val viewModel: LocationViewModel = hiltViewModel()
            LocationScreen(
                navController = navController,
                viewModel = viewModel
            )
        }

        composable(Routes.CART) {
            val homeEntry = remember(it) {
                navController.getBackStackEntry(Routes.HOME)
            }
            val homeViewModel: HomeViewModel = hiltViewModel(homeEntry)
            val state by homeViewModel.uiState.collectAsState()

            CartScreen(
                navController = navController,
                products = state.products
            )
        }

        composable(Routes.ADDRESSES) {
            AddressScreen(navController)
        }

        composable(Routes.PAYMENTS) {
            PaymentScreen(navController)
        }

        composable(Routes.LANGUAGE) {
            LanguageScreen(navController)
        }

        composable(Routes.PRIVACY_POLICY) {
            PrivacyScreen(navController)
        }

        composable(Routes.HELP_SUPPORT) {
            HelpSupportScreen(navController)
        }

        composable(Routes.FRESHBOT) {
            FreshBotPreferencesScreen(navController)
        }

        composable(Routes.SEARCH) {
            SearchScreen(navController)
        }
    }

}