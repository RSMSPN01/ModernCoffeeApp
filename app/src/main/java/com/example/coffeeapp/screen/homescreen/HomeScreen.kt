package com.example.coffeeapp.screen.homescreen

import com.example.coffeeapp.ui.theme.AppTheme
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.coffeeapp.R
import com.example.coffeeapp.screen.ui_components.AppScaffold
import com.example.coffeeapp.ui.theme.AppShapes
import com.example.coffeeapp.viewmodel.CartViewModel
import com.example.coffeeapp.model.coffeeProducts
import com.example.coffeeapp.viewmodel.ALL_CATEGORY
import com.example.coffeeapp.viewmodel.FavoritesViewModel
import com.example.coffeeapp.viewmodel.HomeViewModel
import kotlinx.coroutines.launch


@Composable
fun HomeScreen(
    navController: NavHostController,
    cartViewModel: CartViewModel,
    favoritesViewModel: FavoritesViewModel,
    homeViewModel: HomeViewModel
) {
    val category by homeViewModel.category.collectAsState()
    val query by homeViewModel.query.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val products = coffeeProducts.filter {
        (category == ALL_CATEGORY || it.category.equals(category, ignoreCase = true)) &&
            it.name.contains(query.trim(), ignoreCase = true)
    }
    val colors = AppTheme.colors
    AppScaffold(
        navController = navController,
        page = "Home",
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerpadding ->
        val location = "Solan, Himachal Pradesh"

        CoffeeCardGrid(
            innerpadding, navController, products, cartViewModel,
            favoritesViewModel = favoritesViewModel,
            onAdded = { product ->
                scope.launch {
                    snackbarHostState.currentSnackbarData?.dismiss()
                    snackbarHostState.showSnackbar("${product.name} added to cart")
                }
            }
        ) {
            // everything above the grid items scrolls with them
            Column {
                Text(
                    text = "Location",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = colors.mutedText
                )
                Spacer(Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = location,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = colors.text
                    )
                    Icon(
                        painter = painterResource(R.drawable.ic_chevron_down),
                        contentDescription = "Change Location",
                        tint = colors.text
                    )
                }

                Spacer(Modifier.height(20.dp))
                SearchBar(query, homeViewModel::setQuery)

                Spacer(Modifier.height(20.dp))
                Image(
                    painter = painterResource(R.drawable.promo_image),
                    contentDescription = "Promotional Image",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp)
                        .clip(AppShapes.Card)
                        .background(colors.imageBg),
                    contentScale = ContentScale.Crop,
                )

                Spacer(Modifier.height(16.dp))
                HomeScreenCategory(category, homeViewModel::selectCategory)
                Spacer(Modifier.height(4.dp))
            }
        }
    }
}
