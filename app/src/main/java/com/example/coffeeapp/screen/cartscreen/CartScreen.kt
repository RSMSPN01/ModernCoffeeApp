package com.example.coffeeapp.screen.cartscreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.coffeeapp.screen.ui_components.AddToCartAlert
import com.example.coffeeapp.screen.ui_components.AppScaffold
import com.example.coffeeapp.ui.theme.AppDims
import com.example.coffeeapp.ui.theme.AppTheme
import com.example.coffeeapp.viewmodel.CartViewModel

@Composable
private fun SummaryRow(label: String, value: String) {
    val colors = AppTheme.colors
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = colors.mutedText)
        Text(text = value, fontWeight = FontWeight.SemiBold, fontSize = 13.sp, color = colors.text)
    }
}

@Composable
fun CartScreen(navController: NavHostController, cartViewModel: CartViewModel) {
    val colors = AppTheme.colors
    val cartItems by cartViewModel.items.collectAsState()
    var orderPlaced by rememberSaveable { mutableStateOf(false) }
    var paymentMode by rememberSaveable { mutableStateOf("Online Payment") }

    AppScaffold(
        navController = navController,
        page = "Cart",
        topBar = { CartScreenTopBar() }
    ) { innerpadding ->
        val subtotal = cartItems.sumOf { it.lineTotal }
        val deliveryCharges =
            if (paymentMode == "Cash on Delivery" && cartItems.isNotEmpty()) 40.0 else 0.0

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerpadding)
                .consumeWindowInsets(innerpadding),
            contentAlignment = Alignment.TopCenter
        ) {
            // The whole screen is one list so it scrolls on small screens and with large fonts
            LazyColumn(
                modifier = Modifier
                    .fillMaxHeight()
                    .widthIn(max = AppDims.MaxContentWidth),
                contentPadding = PaddingValues(AppDims.ScreenPadding),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Text(
                        text = "Deliver",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = colors.text
                    )
                }
                if (cartItems.isEmpty()) {
                    item { Text("Your cart is empty", color = colors.mutedText) }
                }
                items(cartItems, key = { "${it.product.id}-${it.size}" }) { item ->
                    CartScreenCard(item) { delta -> cartViewModel.changeQuantity(item, delta) }
                }
                item {
                    Text(
                        text = "Payment Summary",
                        fontWeight = FontWeight.Bold,
                        color = colors.text
                    )
                }
                item { SummaryRow("Price", "₹ $subtotal") }
                item { SummaryRow("Delivery Fee", "₹ $deliveryCharges") }
                item {
                    CartScreenPaymentCard(
                        total = subtotal + deliveryCharges,
                        canOrder = cartItems.isNotEmpty(),
                        onPlaceOrder = {
                            cartViewModel.clear()
                            orderPlaced = true
                        },
                        onPaymentModeChange = { newMode -> paymentMode = newMode },
                        paymentMode = paymentMode
                    )
                }
            }
        }
        AddToCartAlert(
            show = orderPlaced,
            title = "Order Placed",
            text = "Your order has been placed successfully",
            onDismiss = { orderPlaced = false }
        )
    }
}
