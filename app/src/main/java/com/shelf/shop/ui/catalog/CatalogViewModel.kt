package com.shelf.shop.ui.catalog

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.shelf.shop.data.CatalogRepository
import com.shelf.shop.data.model.Product
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/** The brand list state: the filter no longer fetches anything itself (ADR-001). */
sealed interface BrandsState {
    data object Loading : BrandsState
    data object Error : BrandsState
    data class Ready(val brands: List<String>) : BrandsState
}

/** The catalogue screen state: three branches — loading, error, ready (ADR-003). */
sealed interface CatalogState {
    data object Loading : CatalogState
    data object Error : CatalogState
    data class Ready(val products: List<Product>) : CatalogState
}

/** At 200 ms extra requests still went out, at 500 ms the lag was already noticeable. */
private const val SEARCH_DEBOUNCE_MS = 300L

/**
 * The catalogue ViewModel — the single source of screen state: the Composable takes its data
 * and actions from here rather than from the repository (ADR-001). No Context/View is held (ADR-002).
 */
class CatalogViewModel(private val repository: CatalogRepository) : ViewModel() {

    private val _state = MutableStateFlow<CatalogState>(CatalogState.Loading)
    val state: StateFlow<CatalogState> = _state.asStateFlow()

    private val _brands = MutableStateFlow<BrandsState>(BrandsState.Loading)
    val brands: StateFlow<BrandsState> = _brands.asStateFlow()

    private var searchJob: Job? = null

    private var query: String = ""
    private var brand: String? = null

    private var _activeBrand = MutableStateFlow<String?>(null)
    val activeBrand: StateFlow<String?> = _activeBrand.asStateFlow()

    init {
        reload()
        loadBrands()
    }

    private fun loadBrands() {
        viewModelScope.launch {
            _brands.value = runCatching { repository.fetchBrands() }
                .fold(
                    onSuccess = { BrandsState.Ready(it) },
                    onFailure = { BrandsState.Error },
                )
        }
    }

    fun search(value: String) {
        query = value
        reload()
    }

    fun filterByBrand(value: String?) {
        brand = if (brand == value) null else value
        _activeBrand.value = brand
        reload()
    }

    private fun reload() {
        // The previous request is cancelled: only the result of the latest input matters.
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(SEARCH_DEBOUNCE_MS)
            _state.value = CatalogState.Loading
            _state.value = runCatching { repository.searchProducts(query, brand) }
                .fold(
                    onSuccess = { CatalogState.Ready(it) },
                    onFailure = { CatalogState.Error },
                )
        }
    }
}
