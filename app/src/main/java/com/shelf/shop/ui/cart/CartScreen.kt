package com.shelf.shop.ui.cart

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.shelf.shop.R
import com.shelf.shop.common.Money

@Composable
fun CartScreen(viewModel: CartViewModel, modifier: Modifier = Modifier) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Column(modifier = modifier.padding(16.dp)) {
        Text(text = stringResource(R.string.cart_title))

        when (val current = state) {
            is CartState.Loading -> Text(text = stringResource(R.string.catalog_state_loading))

            is CartState.Error -> Text(text = stringResource(R.string.catalog_state_error_title))

            is CartState.Ready -> if (current.cart.items.isEmpty()) {
                Text(text = stringResource(R.string.cart_state_empty_title))
            } else {
                LazyColumn {
                    items(current.cart.items, key = { it.productId }) { item ->
                        Text(text = "${item.title} × ${item.quantity}")
                    }
                }

                Text(
                    text = stringResource(R.string.cart_summary_total) +
                        ": " + Money.formatCents(current.cart.totalMinor),
                )
            }
        }
    }
}
