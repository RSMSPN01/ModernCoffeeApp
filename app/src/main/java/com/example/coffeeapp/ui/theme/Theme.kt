package com.example.coffeeapp.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp

object AppShapes {
    val Card = RoundedCornerShape(22.dp)
    val Small = RoundedCornerShape(16.dp)
    val Control = RoundedCornerShape(14.dp)
    val Button = RoundedCornerShape(18.dp)
    val Pill = RoundedCornerShape(percent = 50)
}

object AppDims {
    val ScreenPadding = 20.dp
    val ButtonHeight = 56.dp
    val MinTouch = 44.dp
    val MaxContentWidth = 640.dp
}

private val LocalAppColors = staticCompositionLocalOf { LightAppColors }

object AppTheme {
    val colors: AppColors
        @Composable
        @ReadOnlyComposable
        get() = LocalAppColors.current
}

// Card look: surface fill, 22dp corners, 1dp outline
@Composable
fun Modifier.appCard(): Modifier {
    val c = AppTheme.colors
    return this
        .clip(AppShapes.Card)
        .background(c.surface)
        .border(1.dp, c.outline, AppShapes.Card)
}

private fun AppColors.toScheme(dark: Boolean): ColorScheme =
    (if (dark) darkColorScheme() else lightColorScheme()).copy(
        primary = primary,
        onPrimary = onPrimary,
        primaryContainer = softFill,
        onPrimaryContainer = primary,
        secondary = primary,
        onSecondary = onPrimary,
        secondaryContainer = softFill,
        onSecondaryContainer = primary,
        tertiary = primary,
        onTertiary = onPrimary,
        background = background,
        onBackground = text,
        surface = surface,
        onSurface = text,
        surfaceVariant = softFill,
        onSurfaceVariant = mutedText,
        inverseSurface = text,
        inverseOnSurface = background,
        outline = outline,
        outlineVariant = outline,
        error = danger,
        surfaceContainerLowest = surface,
        surfaceContainerLow = surface,
        surfaceContainer = surface,
        surfaceContainerHigh = surface,
        surfaceContainerHighest = surface
    )

@Composable
fun CoffeeAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkAppColors else LightAppColors
    CompositionLocalProvider(LocalAppColors provides colors) {
        MaterialTheme(
            colorScheme = colors.toScheme(darkTheme),
            typography = Typography,
            content = content
        )
    }
}
