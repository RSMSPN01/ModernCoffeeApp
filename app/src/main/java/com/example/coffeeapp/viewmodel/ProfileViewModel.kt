package com.example.coffeeapp.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class UserProfile(val name: String, val email: String)

private val EMAIL_REGEX = Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z]{2,}$")

fun nameError(name: String): String? = if (name.isBlank()) "Name can't be empty" else null

fun emailError(email: String): String? =
    if (EMAIL_REGEX.matches(email.trim())) null else "Enter a valid email address"

class ProfileViewModel(private val handle: SavedStateHandle) : ViewModel() {
    private val _profile = MutableStateFlow(
        UserProfile(
            handle["name"] ?: "Praveen Kumar",
            handle["email"] ?: "praveenkumar.rsmspn@gmail.com"
        )
    )
    val profile: StateFlow<UserProfile> = _profile.asStateFlow()

    // Returns false and changes nothing if either value is invalid
    fun save(name: String, email: String): Boolean {
        if (nameError(name) != null || emailError(email) != null) return false
        _profile.value = UserProfile(name.trim(), email.trim())
        handle["name"] = name.trim()
        handle["email"] = email.trim()
        return true
    }
}
