package com.shelf.shop.data.model

/** A storefront product. Amounts are whole cents (see common/Money). */
data class Product(
    val id: String,
    val title: String,
    val brand: String,
    val priceMinor: Long,
    /** The old price for a strike-through; null means there is no discount. */
    val oldPriceMinor: Long?,
    val imageUrl: String,
    val isAvailable: Boolean,
)
