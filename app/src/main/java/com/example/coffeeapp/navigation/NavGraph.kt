package com.example.coffeeapp.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.coffeeapp.model.coffeeProducts
import com.example.coffeeapp.screen.cartscreen.CartScreen
import com.example.coffeeapp.screen.detailscreen.DetailScreenUi
import com.example.coffeeapp.screen.favoritescreen.FavoriteScreen
import com.example.coffeeapp.screen.homescreen.HomeScreen
import com.example.coffeeapp.screen.profilescreen.ProfileScreen
import com.example.coffeeapp.screen.welcomescreen.WelcomeScreen
import com.example.coffeeapp.viewmodel.CartViewModel
import com.example.coffeeapp.viewmodel.FavoritesViewModel
import com.example.coffeeapp.viewmodel.HomeViewModel
import com.example.coffeeapp.viewmodel.ProfileViewModel
import com.example.coffeeapp.viewmodel.ThemeViewModel

@Composable
fun NavGraph(themeViewModel: ThemeViewModel) {
    val navController = rememberNavController()
    // Created here, outside the NavHost, so they belong to the Activity and are shared by every screen
    val cartViewModel: CartViewModel = viewModel()
    val favoritesViewModel: FavoritesViewModel = viewModel()
    val profileViewModel: ProfileViewModel = viewModel()
    val homeViewModel: HomeViewModel = viewModel()
    NavHost(
        navController = navController,
        startDestination = NavRoutes.WelcomeScreen
    ) {
        composable <NavRoutes.WelcomeScreen>{
            WelcomeScreen(navController)
        }
        composable <NavRoutes.HomeScreen>{
            HomeScreen(navController, cartViewModel, favoritesViewModel, homeViewModel)
        }
        composable <NavRoutes.DetailScreen>{ backStackEntry ->
            val route =
                backStackEntry.toRoute<NavRoutes.DetailScreen>()

            val product = coffeeProducts.find {
                it.id == route.productId
            }

            if (product != null) {
                DetailScreenUi(
                    product = product,
                    navController = navController,
                    cartViewModel = cartViewModel,
                    favoritesViewModel = favoritesViewModel
                )
            } else {
                Text("Coffee not found")
            }
        }
        composable < NavRoutes.CartScreen>{
            CartScreen(navController, cartViewModel)
        }
        composable < NavRoutes.FavoriteScreen>{
            FavoriteScreen(navController, favoritesViewModel)
        }
        composable < NavRoutes.ProfileScreen>{
            ProfileScreen(navController, profileViewModel, themeViewModel)
        }
        }
    }