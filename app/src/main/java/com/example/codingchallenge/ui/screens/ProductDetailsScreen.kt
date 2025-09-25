package com.example.codingchallenge.ui.screens

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.codingchallenge.constants.Constants
import com.example.codingchallenge.model.ProductData
import com.example.codingchallenge.ui.components.ProductImageBox
import com.example.codingchallenge.ui.components.RatingStars
import com.example.codingchallenge.ui.components.TitelText
import com.example.codingchallenge.ui.components.WebViewTextBox
import com.example.codingchallenge.ui.theme.CodingChallengeTheme
import com.example.codingchallenge.viewmodel.FavoritesManager


class ProductDetailActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val productData = extractProductData(intent)

        setContent {
            CodingChallengeTheme {
                Scaffold(
                    topBar = {
                        Column {
                            TitelText(Constants.APP_TITLE)
                        }
                    }
                ) { paddingValues ->
                    ProductDetailScreen(
                        id = productData.id,
                        name = productData.name,
                        description = productData.description,
                        price = productData.price,
                        rating = productData.rating,
                        longDescription = productData.longDescription,
                        modifier = Modifier.padding(paddingValues)
                    )
                }
            }
        }
    }

    private fun extractProductData(intent: Intent): ProductData {
        val id = intent.getStringExtra("id") ?: "No ID"
        val name = intent.getStringExtra("name") ?: "No Name"
        val description = intent.getStringExtra("description") ?: "No Description"
        val price = intent.getStringExtra("price") ?: "N/A"
        val rating = intent.getDoubleExtra("rating", 0.0)
        val longDescription = intent.getStringExtra("longDescription") ?: "No detailed description available."
        return ProductData(id, name, description, price, rating, longDescription)
    }
}



@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun ProductDetailScreen(id: String, name: String, description: String, price: String, rating: Double, longDescription: String, modifier: Modifier) {
    val context = LocalContext.current
    var isFavorite by remember { mutableStateOf(FavoritesManager.isFavorite(id))}
    val scrollState = rememberScrollState()

    Scaffold {
        Column(modifier = modifier
            .fillMaxWidth()
            .verticalScroll(scrollState)
            .padding(16.dp)) {
            Row(
                modifier = Modifier.padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ProductImageBox()
                Spacer(modifier = Modifier.width(16.dp))
                Column {

                    Text(
                        text = name,
                        style = MaterialTheme.typography.headlineSmall,
                        color = if (isFavorite) Color.Blue else Color.Black)
                    Text(
                        buildAnnotatedString {
                            append("Preis: ")
                            addStyle(
                                style = SpanStyle(fontWeight = FontWeight.Bold),
                                start = 0,
                                end = 6
                            )
                            append(price)
                        },
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Row(
                        Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        RatingStars(rating)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(Constants.ProductDate, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }

            Text(description, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(vertical = 8.dp))

            Button(
                onClick = {
                    val newStatus = !FavoritesManager.isFavorite(id)
                    if (newStatus) {
                        FavoritesManager.addFavorite(context, id)
                    } else {
                        FavoritesManager.removeFavorite(context, id)
                    }
                    isFavorite = newStatus
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(5.dp)
            ) {
                Text(if (isFavorite) Constants.Forgot else Constants.Favorite,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center)
            }

            Text(Constants.Description, style = MaterialTheme.typography.titleMedium)
            Text(longDescription, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 16.dp))

            WebViewTextBox(context)
        }
    }
}
