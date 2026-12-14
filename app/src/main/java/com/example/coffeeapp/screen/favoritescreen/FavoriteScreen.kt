package com.example.coffeeapp.screen.favoritescreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.coffeeapp.model.coffeeProducts
import com.example.coffeeapp.screen.ui_components.AppScaffold
import com.example.coffeeapp.ui.theme.AppDims
import com.example.coffeeapp.ui.theme.AppTheme
import com.example.coffeeapp.viewmodel.FavoritesViewModel


@Composable
fun FavoriteScreen(navController: NavHostController, favoritesViewModel: FavoritesViewModel) {
    val favoriteIds by favoritesViewModel.ids.collectAsState()
    val favorites = coffeeProducts.filter { it.id in favoriteIds }
    AppScaffold(
        navController = navController,
        page = "Liked",
        topBar = { FavoriteScreenTopBar() }
    ) { innerpadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerpadding)
                .consumeWindowInsets(innerpadding),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxHeight()
                    .widthIn(max = AppDims.MaxContentWidth),
                contentPadding = PaddingValues(AppDims.ScreenPadding),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (favorites.isEmpty()) {
                    item { Text("No favorites yet", color = AppTheme.colors.mutedText) }
                }
                items(favorites, key = { it.id }) { product ->
                    FavoriteScreenCard(
                        product.thumbnail,
                        product.name,
                        product.description,
                        { favoritesViewModel.toggle(product.id) })
                }
            }
        }
    }
}
