package com.example.coffeeapp.screen.homescreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.coffeeapp.viewmodel.ALL_CATEGORY

val coffeeCategories = listOf(
    ALL_CATEGORY,
    "Espresso",
    "Americano",
    "Ristretto",
    "Latte",
    "Cappuccino",
    "Flat White",
    "Mocha"
)

@Composable
fun HomeScreenCategory(currentSelected: String, onSelect: (String) -> Unit) {
    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(coffeeCategories) { category ->
            CategoryUI(category, { onSelect(category) }, currentSelected)
        }
    }
}
