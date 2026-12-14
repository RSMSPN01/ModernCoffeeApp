package com.example.coffeeapp.screen.homescreen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.coffeeapp.ui.theme.AppDims
import com.example.coffeeapp.ui.theme.AppShapes
import com.example.coffeeapp.ui.theme.AppTheme

@Composable
fun CategoryUI(category1: String, onClick: () -> Unit, currentSelected: String) {
    val colors = AppTheme.colors
    val isSelected = category1 == currentSelected
    Box(
        modifier = Modifier
            .heightIn(min = AppDims.MinTouch)
            .clip(AppShapes.Pill)
            .background(if (isSelected) colors.primary else colors.surface)
            .border(1.dp, if (isSelected) colors.primary else colors.outline, AppShapes.Pill)
            .clickable(role = Role.Tab) { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = category1,
            color = if (isSelected) colors.onPrimary else colors.mutedText,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            fontWeight = FontWeight.SemiBold
        )
    }
}
