package com.example.codingchallenge.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.codingchallenge.model.Product

@Composable
fun ProductCard(product: Product, isFavorite: Boolean, onClick: (Product) -> Unit) {

    val backgroundColor = if (isFavorite) Color(0xFFD1C4E9) else MaterialTheme.colorScheme.onPrimary

    Card(
        modifier = Modifier
            .padding(horizontal = 5.dp, vertical = 5.dp)
            .fillMaxWidth()
            .clickable { onClick(product) },
        colors = CardDefaults.cardColors(containerColor = backgroundColor)

    ) {
        Row(modifier = Modifier
            .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            if (product.available) {
                ProductImageBox()
                Spacer(modifier = Modifier.width(8.dp))
                ProductDetails(product, modifier = Modifier.weight(1f))
            } else {
                ProductDetails(product, modifier = Modifier.weight(1f))
                Spacer(modifier = Modifier.width(8.dp))
                ProductImageBox()
            }
        }
    }
}