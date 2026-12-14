package com.example.coffeeapp.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

private const val KEY = "favorites"

class FavoritesViewModel(private val handle: SavedStateHandle) : ViewModel() {
    private val _ids = MutableStateFlow(
        handle.get<String>(KEY).orEmpty().split(",").mapNotNull { it.toIntOrNull() }.toSet()
    )
    val ids: StateFlow<Set<Int>> = _ids.asStateFlow()

    fun toggle(productId: Int) {
        _ids.value = _ids.value.let { if (productId in it) it - productId else it + productId }
        handle[KEY] = _ids.value.joinToString(",")
    }
}
