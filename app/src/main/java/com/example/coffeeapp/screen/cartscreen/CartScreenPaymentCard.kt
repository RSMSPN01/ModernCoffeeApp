package com.example.coffeeapp.screen.cartscreen

import com.example.coffeeapp.R
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import com.example.coffeeapp.screen.ui_components.PrimaryButton
import com.example.coffeeapp.ui.theme.AppTheme
import com.example.coffeeapp.ui.theme.appCard

@Composable
fun CartScreenPaymentCard(
    total: Double,
    canOrder: Boolean,
    onPlaceOrder: () -> Unit,
    onPaymentModeChange: (String) -> Unit,
    paymentMode: String
) {
    val colors = AppTheme.colors
    var expanded by rememberSaveable { mutableStateOf(false) }
    val paymentIcon = if (paymentMode == "Cash on Delivery") R.drawable.ic_cash else R.drawable.ic_card

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .appCard()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(paymentIcon),
                contentDescription = "Payment method",
                tint = colors.primary,
                modifier = Modifier.size(28.dp)
            )

            Spacer(Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = paymentMode,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.text
                )
                Text(
                    text = "₹$total",
                    fontSize = 13.sp,
                    color = colors.mutedText
                )
            }

            Box {
                IconButton(onClick = { expanded = true }) {
                    Icon(
                        painter = painterResource(R.drawable.ic_chevron_down),
                        contentDescription = "Select payment method",
                        tint = colors.primary
                    )
                }

                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false },
                    containerColor = colors.surface
                ) {
                    DropdownMenuItem(
                        text = { Text("Online Payment", color = colors.text) },
                        leadingIcon = {
                            Icon(painterResource(R.drawable.ic_card), contentDescription = null, tint = colors.primary)
                        },
                        onClick = {
                            expanded = false
                            onPaymentModeChange("Online Payment")
                        }
                    )
                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 12.dp),
                        color = colors.outline
                    )
                    DropdownMenuItem(
                        text = { Text("Cash on Delivery", color = colors.text) },
                        leadingIcon = {
                            Icon(painterResource(R.drawable.ic_cash), contentDescription = null, tint = colors.primary)
                        },
                        onClick = {
                            expanded = false
                            onPaymentModeChange("Cash on Delivery")
                        }
                    )
                }
            }
        }

        PrimaryButton(
            text = "Place Order",
            onClick = onPlaceOrder,
            enabled = canOrder,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
