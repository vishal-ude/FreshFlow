package com.example.freshflow.features.checkout.presentation

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.StickyNote2
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.freshflow.core.components.AppCard
import com.example.freshflow.core.navigation.Routes
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.freshflow.features.cart.presentation.CartRepository
import com.example.freshflow.features.orders.presentation.OrderRepository
import com.example.freshflow.features.orders.presentation.OrderSuccessUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutScreen(
    navController: NavController,
    viewModel: CheckoutViewModel = hiltViewModel()
) {


    val state by viewModel.uiState.collectAsState()

    val order by OrderRepository.lastOrder.collectAsState()

    val context = LocalContext.current


    val subtotal =
        state.cartItems.sumOf {
            it.product.price * it.quantity
        }

    val tax =
        (subtotal * 0.05).toInt()

    val total =
        subtotal +
                tax -
                state.discount



    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                navigationIcon = {
                    IconButton(
                        onClick = { navController.popBackStack() }
                    ) {
                        Icon(Icons.Default.ArrowBack, null)
                    }
                },
                title = {
                    Text("Checkout")
                },
                actions = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.Shield,
                            null,
                            tint = MaterialTheme.colorScheme.primary
                        )

                        Spacer(modifier = Modifier.width(4.dp))

                        Text(
                            "Secure",
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(modifier = Modifier.width(12.dp))
                    }
                }
            )
        },

        bottomBar = {
            Surface(
                shadowElevation = 12.dp
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.Lock,
                            null,
                            modifier = Modifier.size(16.dp)
                        )

                        Spacer(modifier = Modifier.width(6.dp))

                        Text(
                            "SSL Encrypted Secure Payment",
                            style = MaterialTheme.typography.labelSmall
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))


                    Button(

                        onClick = {

                                when {

                                    state.address.isBlank() -> {
                                        Toast.makeText(
                                            context,
                                            "Please select delivery address",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }

                                    state.selectedPayment == "CARD" &&
                                            state.cardNumber.isBlank() -> {

                                        Toast.makeText(
                                            context,
                                            "Enter card number",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }

                                    state.selectedPayment == "CARD" &&
                                            state.expiryDate.isBlank() -> {

                                        Toast.makeText(
                                            context,
                                            "Enter expiry date",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }

                                    state.selectedPayment == "CARD" &&
                                            state.cvv.isBlank() -> {

                                        Toast.makeText(
                                            context,
                                            "Enter CVV",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }

                                    else -> {

                                        val orderId = "FF-${System.currentTimeMillis()}"

                                        viewModel.placeOrder(
                                            orderId,
                                            total.toDouble()
                                        )
                                        Toast.makeText(
                                            context,
                                            "Order Placed Successfully",
                                            Toast.LENGTH_SHORT
                                        ).show()

                                        OrderRepository.saveOrder(
                                            OrderSuccessUiState(
                                                orderId = orderId,
                                                address = state.address,
                                                totalAmount = total.toInt(),
                                                items = state.cartItems
                                            )
                                        )

                                        CartRepository.clearCart()

                                        navController.navigate(Routes.ORDER_SUCCESS) {
                                            popUpTo(Routes.CART) {
                                                inclusive = true
                                            }
                                        }
                                    }
                                }

                        },
                        enabled = state.cartItems.isNotEmpty(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(58.dp),
                        shape = RoundedCornerShape(18.dp)
                    ) {
                        Icon(Icons.Default.Lock, null)

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(
                            "Place Order • ₹$total"
                        )
                    }
                }
            }
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .fillMaxSize()
                .padding(16.dp)
        ) {

            Text(
                "Delivery Address",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(10.dp))

            AppCard {
                Row(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Icon(
                        Icons.Default.LocationOn,
                        null,
                        tint = MaterialTheme.colorScheme.primary
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Home")

                        Text(
                            if (state.address.isBlank())
                                "No address selected"
                            else
                                state.address,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    TextButton(
                        onClick = {
                            navController.navigate(
                                Routes.ADDRESSES
                            )
                        }
                    ) {
                        Text("Change")
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                "Delivery Note",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = state.deliveryNote,
                onValueChange = viewModel::updateNote,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),
                placeholder = {
                    Text("Leave at the door...")
                }
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                "Payment Method",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(10.dp))

            PaymentOption(
                title = "UPI",
                icon = Icons.Default.Payments,
                selected = state.selectedPayment == "UPI"
            ) {
                viewModel.selectPayment("UPI")
            }

            if (state.selectedPayment == "UPI") {

                AppCard {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            "Select UPI App",
                            style = MaterialTheme.typography.titleMedium
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        UpiOption(
                            title = "Google Pay",
                            selected =
                                state.selectedUpiApp == "Google Pay"
                        ) {
                            viewModel.selectUpiApp("Google Pay")
                        }

                        UpiOption(
                            title = "PhonePe",
                            selected =
                                state.selectedUpiApp == "PhonePe"
                        ) {
                            viewModel.selectUpiApp("PhonePe")
                        }

                        UpiOption(
                            title = "Paytm",
                            selected =
                                state.selectedUpiApp == "Paytm"
                        ) {
                            viewModel.selectUpiApp("Paytm")
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }

            PaymentOption(
                title = "Credit / Debit Card",
                icon = Icons.Default.CreditCard,
                selected = state.selectedPayment == "CARD"
            ) {
                viewModel.selectPayment("CARD")

            }

            if (state.selectedPayment == "CARD") {

                AppCard {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            "Card Details",
                            style = MaterialTheme.typography.titleMedium
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        OutlinedTextField(
                            value = state.cardNumber,
                            onValueChange = {
                                viewModel.updateCardNumber(it)
                            },
                            modifier = Modifier.fillMaxWidth(),
                            label = {
                                Text("Card Number")
                            }
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = state.expiryDate,
                            onValueChange = {
                                viewModel.updateExpiry(it)
                            },
                            modifier = Modifier.fillMaxWidth(),
                            label = {
                                Text("MM/YY")
                            }
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = state.cvv,
                            onValueChange = {
                                viewModel.updateCvv(it)
                            },
                            modifier = Modifier.fillMaxWidth(),
                            label = {
                                Text("CVV")
                            }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }

            PaymentOption(
                title = "Cash on Delivery",
                icon = Icons.Default.Payments,
                selected = state.selectedPayment == "COD"
            ) {
                viewModel.selectPayment("COD")
            }

            Spacer(modifier = Modifier.height(20.dp))

            AppCard {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        "Order Items",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    state.cartItems.forEach { item ->

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("${item.product.title} x${item.quantity}")

                            Text(
                                "₹${item.product.price * item.quantity}"
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))
                    }

                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 12.dp)
                    )

                    Spacer(modifier = Modifier.height(10.dp))


                    Text(
                        "Order Summary",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    SummaryRow(
                        "Subtotal",
                        "₹$subtotal"
                    )


                    SummaryRow(
                        "Delivery Fee",
                        "FREE"
                    )

                    SummaryRow(
                        "Coupon Discount",
                        "-₹${state.discount}"
                    )


                    SummaryRow(
                        "Taxes",
                        "₹$tax"
                    )


                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 12.dp)
                    )

                    SummaryRow(
                        "Total",
                        "₹$total"
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    if (state.discount > 0) {

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    MaterialTheme.colorScheme.primaryContainer,
                                    RoundedCornerShape(14.dp)
                                )
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Default.StickyNote2,
                                null,
                                tint = MaterialTheme.colorScheme.primary
                            )

                            Spacer(modifier = Modifier.width(8.dp))

                            Text(
                                "You saved ₹${state.discount} 🎉"
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(120.dp))
        }
    }
}

@Composable
fun PaymentOption(
    title: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit
) {

    Card(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor =
                if (selected)
                    MaterialTheme.colorScheme.primaryContainer
                else
                    MaterialTheme.colorScheme.surface
        ),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, null)

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                title,
                modifier = Modifier.weight(1f)
            )

            RadioButton(
                selected = selected,
                onClick = onClick
            )
        }
    }

}

@Composable
fun UpiOption(
    title: String,
    selected: Boolean,
    onClick: () -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        RadioButton(
            selected = selected,
            onClick = onClick
        )

        Text(text = title)
    }
}



@Composable
fun SummaryRow(
    title: String,
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(title)
        Text(value)
    }
}