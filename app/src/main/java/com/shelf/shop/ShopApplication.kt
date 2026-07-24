package com.shelf.shop

import android.app.Application
import com.shelf.shop.data.CartRepository
import com.shelf.shop.data.CatalogRepository
import com.shelf.shop.data.api.ShopApi
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

/** The simplest dependency container: a DI framework is not worth it at this size. */
class ShopApplication : Application() {

    lateinit var catalogRepository: CatalogRepository
        private set

    lateinit var cartRepository: CartRepository
        private set

    override fun onCreate() {
        super.onCreate()

        val json = Json { ignoreUnknownKeys = true }
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()

        val api = retrofit.create(ShopApi::class.java)

        catalogRepository = CatalogRepository(api)
        cartRepository = CartRepository(api)
    }

    private companion object {
        const val BASE_URL = "https://api.shelf.example/api/"
    }
}
