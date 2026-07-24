package com.shelf.shop.data.model

data class CartItem(
    val productId: String,
    val title: String,
    val priceMinor: Long,
    val quantity: Int,
    val imageUrl: String,
)

data class Cart(val items: List<CartItem>) {

    val itemCount: Int
        get() = items.sumOf { it.quantity }

    val totalMinor: Long
        get() = items.sumOf { it.priceMinor * it.quantity }
}
