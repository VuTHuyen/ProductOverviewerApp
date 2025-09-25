package com.example.codingchallenge.ui.screens

import android.content.Intent
import android.util.Log
import androidx.compose.foundation.layout.Column

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.codingchallenge.model.Header
import com.example.codingchallenge.model.Product
import com.example.codingchallenge.viewmodel.ProductViewModel

import androidx.compose.ui.platform.LocalContext
import com.example.codingchallenge.viewmodel.FavoritesManager
import com.example.codingchallenge.model.FilterType
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.codingchallenge.ui.components.ProductCard
import com.example.codingchallenge.ui.components.WebViewTextBox
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState
import kotlinx.coroutines.delay


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductListScreen(
    viewModel: ProductViewModel,
    modifier: Modifier = Modifier,
    products: List<Product>,
    header: Header,
    filter: FilterType) {
    val favoriteIds by FavoritesManager.favorites.collectAsState()

    val filteredProducts = when (filter) {
        FilterType.ALL -> products
        FilterType.AVAILABLE -> products.filter { it.available }
        FilterType.FAVORITES -> products.filter { favoriteIds.contains(it.id.toString()) }
    }
    val ctx = LocalContext.current

    var refreshState by remember { mutableStateOf(false) }
    Log.d("ProductListScreen", "Anzahl Produkte: ${filteredProducts.size}")
    LaunchedEffect(refreshState) {
        if (refreshState){
            delay(100)
            refreshState = false

        }
    }
    LaunchedEffect(Unit) {
        FavoritesManager.loadFavorites(ctx)
    }
    SwipeRefresh(
        state = rememberSwipeRefreshState(isRefreshing = refreshState),
        onRefresh = {
            refreshState = true
            viewModel.fetchProducts()}

    ) { LazyColumn(horizontalAlignment = Alignment.CenterHorizontally) {
        item {
            Column(modifier = Modifier.padding(5.dp)) {
                Text(header.headerTitle, style = MaterialTheme.typography.bodyMedium)
                Text(header.headerDescription, style = MaterialTheme.typography.bodyMedium)
            }
        }


        items(filteredProducts) { product ->

            ProductCard(
                product,
                isFavorite = favoriteIds.contains(product.id.toString())
            ){ selectedProduct ->
                Log.d("ProductListScreen", "Klick auf Produkt: ${selectedProduct.name}")

                // Intent für die Detail-Activity erstellen
                val intent = Intent(ctx, ProductDetailActivity::class.java).apply {
                    putExtra("id", selectedProduct.id.toString())
                    putExtra("name", selectedProduct.name)
                    putExtra("description", selectedProduct.description)
                    putExtra("longDescription", selectedProduct.longDescription)

                    putExtra("price", "${selectedProduct.price.value} ${selectedProduct.price.currency}")
                    putExtra("rating", selectedProduct.rating)
                }
                ctx.startActivity(intent)
            }
        }

        item {
            WebViewTextBox(ctx)
        }
    }

    }
}










