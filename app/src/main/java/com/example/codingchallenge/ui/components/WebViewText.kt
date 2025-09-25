package com.example.codingchallenge.ui.components

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.codingchallenge.constants.Constants
import com.example.codingchallenge.ui.screens.WebViewActivity

@Composable

fun WebViewText(context: Context, modifier: Modifier){
    Text(
        text = Constants.FooterText,
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier
            .padding(top = 16.dp)
            .clickable {
                val intent = Intent(context, WebViewActivity::class.java)
                intent.putExtra("url", Constants.WebviewUrl)
                context.startActivity(intent)
            }
    )
}

@Composable
fun WebViewTextBox(context: Context){
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        WebViewText(context, modifier = Modifier.align(Alignment.Center))
    }
}