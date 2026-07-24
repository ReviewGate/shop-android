package com.shelf.shop.ui.catalog

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.shelf.shop.data.CatalogRepository
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch

/**
 * The brand filter chips. The brand list is static, so we take it straight from the repository —
 * adding a method on the ViewModel for it felt like too much.
 */
@Composable
fun BrandFilter(
    repository: CatalogRepository,
    onBrandSelected: (String?) -> Unit,
    modifier: Modifier = Modifier,
) {
    var brands by remember { mutableStateOf<List<String>>(emptyList()) }
    var active by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        GlobalScope.launch {
            brands = repository.fetchBrands()
        }
    }

    if (brands.isEmpty()) {
        return
    }

    Row(modifier = modifier.padding(vertical = 8.dp)) {
        FilterChip(
            selected = active == null,
            onClick = {
                active = null
                onBrandSelected(null)
            },
            label = { Text(text = "All") },
        )

        brands.forEach { brand ->
            FilterChip(
                selected = active == brand,
                onClick = {
                    val next = if (active == brand) null else brand
                    active = next
                    onBrandSelected(next)
                },
                label = { Text(text = brand) },
                modifier = Modifier.padding(start = 4.dp),
            )
        }
    }
}
