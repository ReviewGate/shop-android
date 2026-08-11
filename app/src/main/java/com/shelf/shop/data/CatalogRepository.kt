package com.shelf.shop.data

import com.shelf.shop.data.api.ProductDto
import com.shelf.shop.data.api.ShopApi
import com.shelf.shop.data.model.Product
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/** The catalogue repository: mapping DTO → domain model, I/O on Dispatchers.IO (ADR-004). */
class CatalogRepository(private val api: ShopApi) {

    suspend fun searchProducts(query: String, brand: String? = null): List<Product> =
        withContext(Dispatchers.IO) {
            api.searchProducts(query, brand).items.map { it.toProduct() }
        }

    suspend fun fetchBrands(): List<String> = withContext(Dispatchers.IO) {
        api.fetchBrands().brands
    }
}

private fun ProductDto.toProduct(): Product = Product(
    id = id,
    title = title,
    brand = brand,
    priceMinor = priceMinor,
    oldPriceMinor = toOldPrice(),
    imageUrl = imageUrl,
    isAvailable = isAvailable,
)

// After a promo recalculation the backend sends an old price equal to or below the current one — we hide those.
private fun ProductDto.toOldPrice(): Long? {
    val old = oldPriceMinor ?: return null

    return if (old <= priceMinor) null else old
}
