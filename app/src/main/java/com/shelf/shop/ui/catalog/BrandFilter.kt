package com.shelf.shop.ui.catalog

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.shelf.shop.R

/**
 * The brand filter chips. A presentational composable: the list and the current choice come
 * from the ViewModel, so the filter survives a rotation and never touches the data layer.
 */
@Composable
fun BrandFilter(
    brands: BrandsState,
    active: String?,
    onBrandSelected: (String?) -> Unit,
    modifier: Modifier = Modifier,
) {
    val list = when (brands) {
        is BrandsState.Loading -> return
        is BrandsState.Error -> {
            Text(text = stringResource(R.string.catalog_filter_brand_error), modifier = modifier)
            return
        }

        is BrandsState.Ready -> brands.brands
    }

    if (list.isEmpty()) {
        return
    }

    Row(modifier = modifier.padding(vertical = 8.dp)) {
        FilterChip(
            selected = active == null,
            onClick = { onBrandSelected(null) },
            label = { Text(text = stringResource(R.string.catalog_filter_brand_all)) },
        )

        list.forEach { brand ->
            FilterChip(
                selected = active == brand,
                onClick = { onBrandSelected(brand) },
                label = { Text(text = brand) },
                modifier = Modifier.padding(start = 4.dp),
            )
        }
    }
}
