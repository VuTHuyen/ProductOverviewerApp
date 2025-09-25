package com.example.codingchallenge.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import com.example.codingchallenge.model.Product

@Composable
fun ProductDetails(product: Product, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(product.name, fontWeight = FontWeight.Bold)
            if (product.available) {

                Text("31.12.2015", style = MaterialTheme.typography.bodyMedium)
            }
        }
        Text(
            text = product.description,
            maxLines = 3,
        )
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            if (product.available) {
                Text(
                    buildAnnotatedString {
                        append("Preis: ")
                        addStyle(style = SpanStyle(fontWeight = FontWeight.Bold), start = 0, end = 6)
                        append("${product.price.value} ${product.price.currency}")
                    },
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            RatingStars(product.rating)
        }
    }
}