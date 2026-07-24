package com.shelf.shop.ui.catalog

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.shelf.shop.R
import com.shelf.shop.data.CatalogRepository

@Composable
fun CatalogScreen(
    viewModel: CatalogViewModel,
    repository: CatalogRepository,
    onAddToCart: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    var query by rememberSaveable { mutableStateOf("") }

    Column(modifier = modifier.padding(16.dp)) {
        Text(text = stringResource(R.string.catalog_title))

        OutlinedTextField(
            value = query,
            onValueChange = {
                query = it
                viewModel.search(it)
            },
            placeholder = { Text(text = stringResource(R.string.catalog_search_hint)) },
            modifier = Modifier.fillMaxWidth(),
        )

        BrandFilter(
            repository = repository,
            onBrandSelected = viewModel::filterByBrand,
        )

        when (val current = state) {
            is CatalogState.Loading -> Text(text = stringResource(R.string.catalog_state_loading))

            is CatalogState.Error -> Column {
                Text(text = stringResource(R.string.catalog_state_error_title))
                Button(onClick = { viewModel.search(query) }) {
                    Text(text = stringResource(R.string.catalog_state_error_retry))
                }
            }

            is CatalogState.Ready -> if (current.products.isEmpty()) {
                Text(text = stringResource(R.string.catalog_state_empty_title))
            } else {
                val countLabel = remember(current.products.size) { current.products.size }

                Text(text = stringResource(R.string.catalog_results_count, countLabel))

                LazyColumn {
                    items(current.products) { product ->
                        ProductCard(product = product, onAddToCart = onAddToCart)
                    }
                }
            }
        }
    }
}
