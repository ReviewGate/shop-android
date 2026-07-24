package com.shelf.shop.ui.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shelf.shop.data.CartRepository
import com.shelf.shop.data.model.Cart
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface CartState {
    data object Loading : CartState
    data object Error : CartState
    data class Ready(val cart: Cart) : CartState
}

/**
 * The cart ViewModel: the state is shared by the header badge and the cart screen.
 * Coroutines live in viewModelScope: they are cancelled together with their owner (ADR-002).
 */
class CartViewModel(private val repository: CartRepository) : ViewModel() {

    private val _state = MutableStateFlow<CartState>(CartState.Loading)
    val state: StateFlow<CartState> = _state.asStateFlow()

    init {
        reload()
    }

    fun reload() {
        viewModelScope.launch {
            _state.value = load { repository.fetchCart() }
        }
    }

    fun addItem(productId: String) {
        viewModelScope.launch {
            _state.value = load { repository.addItem(productId) }
        }
    }

    private suspend fun load(block: suspend () -> Cart): CartState =
        runCatching { block() }.fold(
            onSuccess = { CartState.Ready(it) },
            onFailure = { CartState.Error },
        )
}
