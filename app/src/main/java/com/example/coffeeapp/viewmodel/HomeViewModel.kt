package com.example.coffeeapp.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

const val ALL_CATEGORY = "All"

class HomeViewModel(private val handle: SavedStateHandle) : ViewModel() {
    private val _category = MutableStateFlow(handle["category"] ?: ALL_CATEGORY)
    val category: StateFlow<String> = _category.asStateFlow()

    private val _query = MutableStateFlow(handle["query"] ?: "")
    val query: StateFlow<String> = _query.asStateFlow()

    fun selectCategory(category: String) {
        _category.value = category
        handle["category"] = category
    }

    fun setQuery(query: String) {
        _query.value = query
        handle["query"] = query
    }
}
