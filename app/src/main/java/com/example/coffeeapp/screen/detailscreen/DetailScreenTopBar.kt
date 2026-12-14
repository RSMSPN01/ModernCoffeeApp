package com.example.coffeeapp.screen.detailscreen

import com.example.coffeeapp.R
import androidx.compose.ui.res.painterResource
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.example.coffeeapp.screen.ui_components.AppTopBar

@Composable
fun DetailScreenTopBar(
    navController: NavHostController,
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit
) {
    AppTopBar(
        title = "Details",
        navigationIcon = {
            IconButton(onClick = { navController.navigateUp() }) {
                Icon(
                    painter = painterResource(R.drawable.ic_back),
                    contentDescription = "Go Back"
                )
            }
        },
        actions = {
            IconButton(onClick = onToggleFavorite) {
                Icon(
                    painter = painterResource(if (isFavorite) R.drawable.ic_heart_filled else R.drawable.ic_heart),
                    contentDescription = "Add To Favorites"
                )
            }
        }
    )
}
