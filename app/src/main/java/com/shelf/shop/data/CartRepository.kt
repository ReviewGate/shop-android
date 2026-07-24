package com.shelf.shop.data

import com.shelf.shop.data.api.CartDto
import com.shelf.shop.data.api.ShopApi
import com.shelf.shop.data.model.Cart
import com.shelf.shop.data.model.CartItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class CartRepository(private val api: ShopApi) {

    suspend fun fetchCart(): Cart = withContext(Dispatchers.IO) {
        api.fetchCart().toCart()
    }

    suspend fun addItem(productId: String): Cart = withContext(Dispatchers.IO) {
        api.addItem(mapOf("product_id" to productId)).toCart()
    }
}

private fun CartDto.toCart(): Cart = Cart(
    items = items.map {
        CartItem(
            productId = it.productId,
            title = it.title,
            priceMinor = it.priceMinor,
            quantity = it.quantity,
            imageUrl = it.imageUrl,
        )
    },
)
