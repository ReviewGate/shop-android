package com.shelf.shop.data.api

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

/** The network lives only in the data layer: a ViewModel or a Composable never reaches for Retrofit (ADR-001). */
interface ShopApi {

    @GET("catalog/products")
    suspend fun searchProducts(
        @Query("q") query: String,
        @Query("brand") brand: String? = null,
        @Query("limit") limit: Int = PAGE_SIZE,
    ): ProductListDto

    @GET("catalog/brands")
    suspend fun fetchBrands(): BrandListDto

    @GET("cart")
    suspend fun fetchCart(): CartDto

    @POST("cart/items")
    suspend fun addItem(@Body body: Map<String, String>): CartDto

    companion object {
        /** How many products fit on the first page of results. */
        const val PAGE_SIZE = 24
    }
}
