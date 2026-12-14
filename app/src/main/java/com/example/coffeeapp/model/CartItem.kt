package com.example.coffeeapp.model

val coffeeSizes = listOf("S", "M", "L")

// Extra charge on top of the product price: S +0, M +50, L +100
fun sizeSurcharge(size: String): Double = when (size) {
    "M" -> 50.0
    "L" -> 100.0
    else -> 0.0
}

data class CartItem(val product: Product, val size: String, val quantity: Int) {
    val unitPrice: Double get() = product.price + sizeSurcharge(size)
    val lineTotal: Double get() = unitPrice * quantity
}
