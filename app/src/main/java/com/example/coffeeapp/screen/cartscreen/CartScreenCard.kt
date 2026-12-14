package com.example.coffeeapp.screen.cartscreen

import com.example.coffeeapp.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.coffeeapp.model.CartItem
import com.example.coffeeapp.ui.theme.AppShapes
import com.example.coffeeapp.ui.theme.AppTheme
import com.example.coffeeapp.ui.theme.appCard

@Composable
fun CartScreenCard(item: CartItem, onQuantityChange: (Int) -> Unit) {
    val colors = AppTheme.colors
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .appCard()
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Image(
            painter = painterResource(item.product.thumbnail),
            contentDescription = item.product.name,
            modifier = Modifier
                .size(64.dp)
                .clip(AppShapes.Small)
                .background(colors.imageBg),
            contentScale = ContentScale.Crop
        )

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "${item.product.name} (${item.size})",
                fontWeight = FontWeight.SemiBold,
                color = colors.text,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = item.product.description,
                fontSize = 12.sp,
                color = colors.mutedText,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { onQuantityChange(-1) }) {
                Icon(
                    painter = painterResource(R.drawable.ic_minus),
                    contentDescription = "Decrease quantity",
                    tint = colors.primary
                )
            }
            Text(
                text = "${item.quantity}",
                fontWeight = FontWeight.SemiBold,
                color = colors.text,
                modifier = Modifier.widthIn(min = 20.dp),
                textAlign = TextAlign.Center
            )
            IconButton(onClick = { onQuantityChange(1) }) {
                Icon(
                    painter = painterResource(R.drawable.ic_plus),
                    contentDescription = "Increase quantity",
                    tint = colors.primary
                )
            }
        }
    }
}
