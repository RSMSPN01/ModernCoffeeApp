package com.example.coffeeapp.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class ThemeMode(val label: String) { System("System"), Light("Light"), Dark("Dark") }

class ThemeViewModel(private val handle: SavedStateHandle) : ViewModel() {
    private val _mode = MutableStateFlow(
        ThemeMode.entries.find { it.name == handle.get<String>("theme") } ?: ThemeMode.System
    )
    val mode: StateFlow<ThemeMode> = _mode.asStateFlow()

    fun setMode(mode: ThemeMode) {
        _mode.value = mode
        handle["theme"] = mode.name
    }
}
