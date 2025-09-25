package com.example.codingchallenge.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ProductImageBox() {
    Box(
        modifier = Modifier
            .size(64.dp)
            .background(Color.Blue),
        contentAlignment = Alignment.Center
    ) {
        Text("Bild", color = Color.White)
    }
}
