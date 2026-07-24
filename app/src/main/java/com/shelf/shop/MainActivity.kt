package com.shelf.shop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.shelf.shop.data.CartRepository
import com.shelf.shop.data.CatalogRepository
import com.shelf.shop.ui.cart.CartBadge
import com.shelf.shop.ui.cart.CartScreen
import com.shelf.shop.ui.cart.CartViewModel
import com.shelf.shop.ui.catalog.CatalogScreen
import com.shelf.shop.ui.catalog.CatalogViewModel
import com.shelf.shop.ui.navigation.Routes

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val app = application as ShopApplication
        val factory = ShopViewModelFactory(app.catalogRepository, app.cartRepository)

        setContent {
            MaterialTheme {
                Surface {
                    val navController = rememberNavController()
                    val cartViewModel: CartViewModel = viewModel(factory = factory)

                    Column {
                        CartBadge(
                            viewModel = cartViewModel,
                            onClick = { navController.navigate(Routes.CART) },
                        )

                        NavHost(navController = navController, startDestination = Routes.CATALOG) {
                            composable(Routes.CATALOG) {
                                val catalogViewModel: CatalogViewModel = viewModel(factory = factory)

                                CatalogScreen(
                                    viewModel = catalogViewModel,
                                    repository = app.catalogRepository,
                                    onAddToCart = cartViewModel::addItem,
                                )
                            }

                            composable(Routes.CART) {
                                CartScreen(viewModel = cartViewModel)
                            }
                        }
                    }
                }
            }
        }
    }
}

/** ViewModels take their repositories from the application container and hold no Context (ADR-002). */
class ShopViewModelFactory(
    private val catalogRepository: CatalogRepository,
    private val cartRepository: CartRepository,
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T = when {
        modelClass.isAssignableFrom(CatalogViewModel::class.java) ->
            CatalogViewModel(catalogRepository) as T

        modelClass.isAssignableFrom(CartViewModel::class.java) ->
            CartViewModel(cartRepository) as T

        else -> throw IllegalArgumentException("Unknown ViewModel: ${modelClass.name}")
    }
}
