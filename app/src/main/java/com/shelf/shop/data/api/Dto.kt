package com.shelf.shop.data.api

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ProductDto(
    val id: String,
    val title: String,
    val brand: String,
    @SerialName("price_minor") val priceMinor: Long,
    @SerialName("old_price_minor") val oldPriceMinor: Long? = null,
    @SerialName("image_url") val imageUrl: String,
    @SerialName("is_available") val isAvailable: Boolean,
)

@Serializable
data class ProductListDto(val items: List<ProductDto>)

@Serializable
data class BrandListDto(val brands: List<String>)

@Serializable
data class CartItemDto(
    @SerialName("product_id") val productId: String,
    val title: String,
    @SerialName("price_minor") val priceMinor: Long,
    val quantity: Int,
    @SerialName("image_url") val imageUrl: String,
)

@Serializable
data class CartDto(val items: List<CartItemDto>)
