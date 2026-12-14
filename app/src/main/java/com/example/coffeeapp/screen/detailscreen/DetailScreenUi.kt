package com.example.coffeeapp.screen.detailscreen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.coffeeapp.model.Product
import com.example.coffeeapp.model.coffeeSizes
import com.example.coffeeapp.model.sizeSurcharge
import com.example.coffeeapp.screen.ui_components.isWideScreen
import com.example.coffeeapp.screen.ui_components.safeInsets
import com.example.coffeeapp.ui.theme.AppDims
import com.example.coffeeapp.ui.theme.AppShapes
import com.example.coffeeapp.ui.theme.AppTheme
import com.example.coffeeapp.viewmodel.CartViewModel
import com.example.coffeeapp.viewmodel.FavoritesViewModel

@Composable
fun DetailScreenUi(
    product: Product,
    navController: NavHostController,
    cartViewModel: CartViewModel,
    favoritesViewModel: FavoritesViewModel
) {
    val colors = AppTheme.colors
    val favoriteIds by favoritesViewModel.ids.collectAsState()
    var coffeeType by rememberSaveable { mutableStateOf("S") }

    val image: @Composable () -> Unit = {
        Image(
            painter = painterResource(product.image),
            contentDescription = product.name,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .clip(AppShapes.Card)
                .background(colors.imageBg),
            contentScale = ContentScale.Crop
        )
    }

    val info: @Composable () -> Unit = {
        Column {
            Text(
                text = product.name,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
                color = colors.text
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "Ice / Hot",
                fontWeight = FontWeight.SemiBold,
                color = colors.primary
            )
            Spacer(Modifier.height(16.dp))
            HorizontalDivider(color = colors.outline)
            Spacer(Modifier.height(16.dp))
            Text(
                text = "Description",
                fontWeight = FontWeight.Bold,
                color = colors.text
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = product.description,
                fontSize = 14.sp,
                color = colors.mutedText
            )
            Spacer(Modifier.height(16.dp))
            Text(
                text = "Size",
                fontWeight = FontWeight.Bold,
                color = colors.text
            )
            Spacer(Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                coffeeSizes.forEach { size ->
                    val isSelected = coffeeType == size
                    Button(
                        onClick = { coffeeType = size },
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp),
                        shape = AppShapes.Control,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isSelected) colors.primary else colors.surface,
                            contentColor = if (isSelected) colors.onPrimary else colors.text
                        ),
                        border = if (isSelected) null else BorderStroke(1.dp, colors.outline)
                    ) {
                        Text(text = size, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }

    Scaffold(
        containerColor = colors.background,
        contentWindowInsets = safeInsets(),
        topBar = {
            DetailScreenTopBar(
                navController,
                isFavorite = product.id in favoriteIds,
                onToggleFavorite = { favoritesViewModel.toggle(product.id) }
            )
        },
        bottomBar = {
            DetailScreenBottomBar(
                price = product.price + sizeSurcharge(coffeeType),
                onAddToCart = { cartViewModel.add(product, coffeeType) }
            )
        }
    ) { innerPadding ->
        if (isWideScreen()) {
            // Image and info side by side, each scrolls on its own
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .consumeWindowInsets(innerPadding)
                    .padding(AppDims.ScreenPadding),
                horizontalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                ) { image() }
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                ) { info() }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .consumeWindowInsets(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(AppDims.ScreenPadding)
            ) {
                image()
                Spacer(Modifier.height(20.dp))
                info()
            }
        }
    }
}
