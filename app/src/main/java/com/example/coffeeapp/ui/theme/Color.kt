package com.example.coffeeapp.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
data class AppColors(
    val background: Color,
    val surface: Color,
    val primary: Color,
    val onPrimary: Color,
    val text: Color,
    val mutedText: Color,
    val softFill: Color,
    val outline: Color,
    val imageBg: Color,
    val danger: Color,
    // brand green behind the cup logo, same in both themes
    val logoBackground: Color
)

val LightAppColors = AppColors(
    background = Color(0xFFF6F4EE),
    surface = Color(0xFFFFFFFF),
    primary = Color(0xFF47745F),
    onPrimary = Color(0xFFFFFFFF),
    text = Color(0xFF1F2E25),
    mutedText = Color(0xFF55665C),
    softFill = Color(0xFFE4EDE7),
    outline = Color(0xFFE2E0D8),
    imageBg = Color(0xFFE9EFE9),
    danger = Color(0xFFB3261E),
    logoBackground = Color(0xFF47745F)
)

val DarkAppColors = AppColors(
    background = Color(0xFF0A0E0C),
    surface = Color(0xFF141B17),
    primary = Color(0xFF7DBB9A),
    onPrimary = Color(0xFF07140D),
    text = Color(0xFFEDF3EF),
    mutedText = Color(0xFF9FB1A6),
    softFill = Color(0xFF1D2A23),
    outline = Color(0xFF243029),
    imageBg = Color(0xFF1B2620),
    danger = Color(0xFFFF8A80),
    logoBackground = Color(0xFF47745F)
)
