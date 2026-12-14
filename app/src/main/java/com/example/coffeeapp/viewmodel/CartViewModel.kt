package com.example.coffeeapp.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.coffeeapp.model.CartItem
import com.example.coffeeapp.model.Product
import com.example.coffeeapp.model.coffeeProducts
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

private const val KEY = "cart"

// Saved as "productId:size:quantity,..." so it survives process death
private fun encode(items: List<CartItem>) =
    items.joinToString(",") { "${it.product.id}:${it.size}:${it.quantity}" }

private fun decode(text: String?): List<CartItem> =
    text.orEmpty().split(",").mapNotNull { part ->
        val f = part.split(":")
        val product = f.getOrNull(0)?.toIntOrNull()?.let { id -> coffeeProducts.find { it.id == id } }
        val quantity = f.getOrNull(2)?.toIntOrNull()
        if (product == null || f.size != 3 || quantity == null || quantity < 1) null
        else CartItem(product, f[1], quantity)
    }

class CartViewModel(private val handle: SavedStateHandle) : ViewModel() {
    private val _items = MutableStateFlow(decode(handle[KEY]))
    val items: StateFlow<List<CartItem>> = _items.asStateFlow()

    private fun change(transform: (List<CartItem>) -> List<CartItem>) {
        _items.update(transform)
        handle[KEY] = encode(_items.value)
    }

    fun add(product: Product, size: String = "S") = change { list ->
        if (list.any { it.product.id == product.id && it.size == size }) {
            list.map {
                if (it.product.id == product.id && it.size == size) it.copy(quantity = it.quantity + 1) else it
            }
        } else {
            list + CartItem(product, size, 1)
        }
    }

    // A quantity that drops to 0 removes the item
    fun changeQuantity(item: CartItem, delta: Int) = change { list ->
        list.mapNotNull {
            if (it.product.id == item.product.id && it.size == item.size) {
                it.copy(quantity = it.quantity + delta).takeIf { c -> c.quantity > 0 }
            } else it
        }
    }

    fun clear() = change { emptyList() }
}
