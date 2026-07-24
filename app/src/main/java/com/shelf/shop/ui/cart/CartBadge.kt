package com.shelf.shop.ui.cart

import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.shelf.shop.R

/** The cart badge in the header: the count comes from the ViewModel, which also follows the changes. */
@Composable
fun CartBadge(
    viewModel: CartViewModel,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val count = (state as? CartState.Ready)?.cart?.itemCount ?: 0
    val label = stringResource(R.string.cart_badge_label, count)

    TextButton(
        onClick = onClick,
        modifier = modifier.semantics { contentDescription = label },
    ) {
        Text(text = "🛒 $count")
    }
}
