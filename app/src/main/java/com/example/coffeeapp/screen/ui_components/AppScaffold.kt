package com.example.coffeeapp.screen.ui_components

import com.example.coffeeapp.R
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.union
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.annotation.DrawableRes
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.coffeeapp.navigation.NavRoutes
import com.example.coffeeapp.ui.theme.AppTheme

private class NavItem(val title: String, @DrawableRes val icon: Int, val route: NavRoutes)

private val navItems = listOf(
    NavItem("Home", R.drawable.ic_home, NavRoutes.HomeScreen),
    NavItem("Cart", R.drawable.ic_cart, NavRoutes.CartScreen),
    NavItem("Liked", R.drawable.ic_heart_filled, NavRoutes.FavoriteScreen),
    NavItem("Profile", R.drawable.ic_profile, NavRoutes.ProfileScreen),
)

private fun NavHostController.goTo(route: NavRoutes) {
    navigate(route) {
        popUpTo(NavRoutes.HomeScreen) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}

const val WIDE_SCREEN_DP = 600

@Composable
fun isWideScreen(): Boolean = LocalConfiguration.current.screenWidthDp >= WIDE_SCREEN_DP

@Composable
fun safeInsets(): WindowInsets = WindowInsets.systemBars.union(WindowInsets.displayCutout)

// Bottom bar below 600dp width, navigation rail at 600dp and above
@Composable
fun AppScaffold(
    navController: NavHostController,
    page: String,
    topBar: @Composable () -> Unit = {},
    snackbarHost: @Composable () -> Unit = {},
    content: @Composable (PaddingValues) -> Unit
) {
    val colors = AppTheme.colors
    val insets = safeInsets()

    if (isWideScreen()) {
        Row(Modifier.fillMaxSize().background(colors.background)) {
            NavigationRail(
                containerColor = colors.surface,
                windowInsets = insets.only(WindowInsetsSides.Start + WindowInsetsSides.Vertical)
            ) {
                Spacer(Modifier.weight(1f))
                navItems.forEach { item ->
                    NavigationRailItem(
                        selected = page == item.title,
                        onClick = { navController.goTo(item.route) },
                        icon = { Icon(painterResource(item.icon), contentDescription = item.title) },
                        label = { Text(item.title) },
                        colors = NavigationRailItemDefaults.colors(
                            indicatorColor = colors.softFill,
                            selectedIconColor = colors.primary,
                            selectedTextColor = colors.primary,
                            unselectedIconColor = colors.mutedText,
                            unselectedTextColor = colors.mutedText
                        )
                    )
                }
                Spacer(Modifier.weight(1f))
            }
            Scaffold(
                modifier = Modifier.weight(1f),
                containerColor = colors.background,
                topBar = topBar,
                snackbarHost = snackbarHost,
                contentWindowInsets = insets.only(WindowInsetsSides.End + WindowInsetsSides.Vertical),
                content = content
            )
        }
    } else {
        Scaffold(
            containerColor = colors.background,
            topBar = topBar,
            snackbarHost = snackbarHost,
            contentWindowInsets = insets,
            bottomBar = {
                NavigationBar(
                    containerColor = colors.surface,
                    tonalElevation = 0.dp,
                    windowInsets = insets.only(WindowInsetsSides.Horizontal + WindowInsetsSides.Bottom)
                ) {
                    navItems.forEach { item ->
                        NavigationBarItem(
                            selected = page == item.title,
                            onClick = { navController.goTo(item.route) },
                            icon = { Icon(painterResource(item.icon), contentDescription = item.title) },
                            label = { Text(item.title) },
                            colors = NavigationBarItemDefaults.colors(
                                indicatorColor = colors.softFill,
                                selectedIconColor = colors.primary,
                                selectedTextColor = colors.primary,
                                unselectedIconColor = colors.mutedText,
                                unselectedTextColor = colors.mutedText
                            )
                        )
                    }
                }
            },
            content = content
        )
    }
}
