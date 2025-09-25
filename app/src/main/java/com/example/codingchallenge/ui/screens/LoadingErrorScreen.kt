package com.example.codingchallenge.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.codingchallenge.constants.Constants
import com.example.codingchallenge.ui.components.WebViewTextBox
import com.example.codingchallenge.viewmodel.ProductViewModel

@Composable
fun LoadingErrorScreen(
    viewModel: ProductViewModel,
    hasError: Boolean,
    innerPadding: PaddingValues
) {
    if (hasError) {
        Column {
            Card(
                modifier = Modifier
                    .padding(horizontal = 5.dp, vertical = 5.dp)
                    .fillMaxWidth()
                    .padding(innerPadding)

            ) {
                Row(
                    modifier = Modifier
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    ErrorImage()
                    Spacer(modifier = Modifier.width(8.dp))
                    ErrorDetails(viewModel)

                }
            }
            WebViewTextBox(
                context = LocalContext.current
            )
        }


    }
}
@Composable
fun ErrorImage() {
    Icon(
        imageVector = Icons.Filled.Info,
        contentDescription = "Fehler",
        tint = Color.Red,
        modifier = Modifier.size(70.dp)
    )
}
@Composable
fun ErrorDetails(viewModel: ProductViewModel){
    Column {
        Text(Constants.Problem, style = MaterialTheme.typography.headlineSmall)
        Text(Constants.LoadingErrorDescription)
        Button(onClick = { viewModel.fetchProducts() },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(5.dp)) {
            Text(Constants.Reload,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center)
        }

    }
}