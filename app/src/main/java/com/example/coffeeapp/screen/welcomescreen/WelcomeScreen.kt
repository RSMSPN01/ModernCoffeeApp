package com.example.coffeeapp.screen.welcomescreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.coffeeapp.R
import com.example.coffeeapp.navigation.NavRoutes
import com.example.coffeeapp.screen.ui_components.PrimaryButton
import com.example.coffeeapp.screen.ui_components.safeInsets
import com.example.coffeeapp.ui.theme.AppDims
import com.example.coffeeapp.ui.theme.AppTheme


@Composable
fun WelcomeScreen(navController: NavController) {
    val colors = AppTheme.colors
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
            .windowInsetsPadding(safeInsets())
    ) {
        val minHeight = maxHeight
        // Centered when there is room, scrolls when there is not (landscape, large fonts)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .heightIn(min = minHeight)
                .padding(AppDims.ScreenPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(R.drawable.ic_launcher_foreground),
                contentDescription = "Coffee cup logo",
                modifier = Modifier
                    .size(144.dp)
                    .clip(androidx.compose.foundation.shape.RoundedCornerShape(36.dp))
                    .background(colors.logoBackground)
            )
            Spacer(Modifier.height(32.dp))
            Text(
                text = "Welcome!",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = colors.text
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "Your perfect cup is just a tap away.",
                fontSize = 18.sp,
                color = colors.mutedText,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(32.dp))
            PrimaryButton(
                text = "Get Started",
                onClick = { navController.navigate(NavRoutes.HomeScreen) },
                modifier = Modifier
                    .widthIn(max = 420.dp)
                    .fillMaxWidth()
            )
        }
    }
}
