package com.example.coffeeapp.screen.detailscreen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.coffeeapp.screen.ui_components.AddToCartAlert
import com.example.coffeeapp.screen.ui_components.PrimaryButton
import com.example.coffeeapp.screen.ui_components.safeInsets
import com.example.coffeeapp.ui.theme.AppDims
import com.example.coffeeapp.ui.theme.AppTheme

@Composable
fun DetailScreenBottomBar(price: Double, onAddToCart: () -> Unit) {
    val colors = AppTheme.colors
    var showMessage by rememberSaveable { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(colors.surface)
            .border(1.dp, colors.outline)
            .windowInsetsPadding(safeInsets().only(WindowInsetsSides.Horizontal + WindowInsetsSides.Bottom))
            .padding(horizontal = AppDims.ScreenPadding, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Column {
            Text(
                text = "Price",
                fontWeight = FontWeight.Medium,
                fontSize = 13.sp,
                color = colors.mutedText
            )
            Text(
                text = "₹ $price",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = colors.primary
            )
        }
        PrimaryButton(
            text = "Add To Cart",
            onClick = {
                onAddToCart()
                showMessage = true
            },
            modifier = Modifier.weight(1f)
        )
    }
    AddToCartAlert(
        show = showMessage,
        title = "Added to Cart",
        text = "Item is added to your cart",
        onDismiss = { showMessage = false }
    )
}
