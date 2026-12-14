package com.example.coffeeapp.model

data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val description: String,
    val category: String,
    val image: Int,
    val thumbnail: Int
)
