package com.example.coffeeapp.screen.homescreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.coffeeapp.model.Product
import com.example.coffeeapp.ui.theme.AppDims
import com.example.coffeeapp.ui.theme.AppTheme
import com.example.coffeeapp.viewmodel.CartViewModel
import com.example.coffeeapp.viewmodel.FavoritesViewModel


@Composable
fun CoffeeCardGrid(
    innerpadding: PaddingValues,
    navController: NavController,
    products: List<Product>,
    cartViewModel: CartViewModel,
    onAdded: (Product) -> Unit,
    favoritesViewModel: FavoritesViewModel,
    topContent: @Composable () -> Unit
) {
    val favoriteIds by favoritesViewModel.ids.collectAsState()

    LazyVerticalGrid(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerpadding)
            .consumeWindowInsets(innerpadding)
            .imePadding(),
        columns = GridCells.Adaptive(160.dp),
        contentPadding = PaddingValues(horizontal = AppDims.ScreenPadding, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            topContent()
        }
        if (products.isEmpty()) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Text("No coffees found", color = AppTheme.colors.mutedText)
            }
        }
        items(products, key = { it.id }) { product ->
            CoffeeCardUI(
                product = product,
                navController = navController,
                isFavorite = product.id in favoriteIds,
                onToggleFavorite = { favoritesViewModel.toggle(product.id) },
                onAddToCart = {
                    cartViewModel.add(product)
                    onAdded(product)
                }
            )
        }
    }
}
