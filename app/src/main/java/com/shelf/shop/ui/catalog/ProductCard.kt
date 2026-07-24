package com.shelf.shop.ui.catalog

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.shelf.shop.R
import com.shelf.shop.common.Money
import com.shelf.shop.data.model.Product

@Composable
fun ProductCard(
    product: Product,
    onAddToCart: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(modifier = modifier) {
        Column(modifier = Modifier.padding(12.dp)) {
            AsyncImage(
                model = product.imageUrl,
                contentDescription = product.title,
                modifier = Modifier.padding(bottom = 8.dp),
            )

            Text(text = product.brand)
            Text(text = product.title)
            Text(text = Money.formatCents(product.priceMinor))

            product.oldPriceMinor?.let { oldPrice ->
                Text(
                    text = Money.formatCents(oldPrice),
                    textDecoration = TextDecoration.LineThrough,
                )
            }

            if (product.isAvailable) {
                Button(onClick = { onAddToCart(product.id) }) {
                    Text(text = stringResource(R.string.catalog_card_add))
                }
            } else {
                Text(text = stringResource(R.string.catalog_card_unavailable))
            }
        }
    }
}
