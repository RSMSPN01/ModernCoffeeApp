package com.example.coffeeapp.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import com.example.coffeeapp.R

// One variable font file, one entry per weight used in the app
@OptIn(ExperimentalTextApi::class)
val PlusJakartaSans = FontFamily(
    listOf(
        FontWeight.Normal to 400,
        FontWeight.Medium to 500,
        FontWeight.SemiBold to 600,
        FontWeight.Bold to 700
    ).map { (weight, value) ->
        Font(
            R.font.plus_jakarta_sans,
            weight,
            variationSettings = FontVariation.Settings(FontVariation.weight(value))
        )
    }
)

private val base = Typography()

val Typography = Typography(
    displayLarge = base.displayLarge.copy(fontFamily = PlusJakartaSans),
    displayMedium = base.displayMedium.copy(fontFamily = PlusJakartaSans),
    displaySmall = base.displaySmall.copy(fontFamily = PlusJakartaSans),
    headlineLarge = base.headlineLarge.copy(fontFamily = PlusJakartaSans),
    headlineMedium = base.headlineMedium.copy(fontFamily = PlusJakartaSans),
    headlineSmall = base.headlineSmall.copy(fontFamily = PlusJakartaSans),
    titleLarge = base.titleLarge.copy(fontFamily = PlusJakartaSans),
    titleMedium = base.titleMedium.copy(fontFamily = PlusJakartaSans),
    titleSmall = base.titleSmall.copy(fontFamily = PlusJakartaSans),
    bodyLarge = base.bodyLarge.copy(fontFamily = PlusJakartaSans),
    bodyMedium = base.bodyMedium.copy(fontFamily = PlusJakartaSans),
    bodySmall = base.bodySmall.copy(fontFamily = PlusJakartaSans),
    labelLarge = base.labelLarge.copy(fontFamily = PlusJakartaSans),
    labelMedium = base.labelMedium.copy(fontFamily = PlusJakartaSans),
    labelSmall = base.labelSmall.copy(fontFamily = PlusJakartaSans)
)
