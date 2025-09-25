package com.example.codingchallenge.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.codingchallenge.model.FilterType
import com.example.codingchallenge.viewmodel.ProductViewModel

@Composable
fun FilterButtonRow(
    hasError: Boolean,
    filter: FilterType,
    viewModel: ProductViewModel,
    selectedColor: Color,
    unselectedColor: Color)
{
    val FILTER_OPTIONS = listOf(
        "All" to FilterType.ALL,
        "AVAILABLE" to FilterType.AVAILABLE,
        "FAVORITES" to FilterType.FAVORITES
    )
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.LightGray)
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        FILTER_OPTIONS.forEach { (label, filterType) ->
            val isSelected = filter == filterType

            if (!hasError) {
                Text(
                    text = label,
                    color = if (isSelected) selectedColor else unselectedColor,
                    modifier = Modifier
                        .clickable { viewModel.setFilter(filterType) }
                        .padding(8.dp)
                )
            } else {
                Text(
                    text = label,
                    color = unselectedColor,
                    modifier = Modifier.padding(8.dp)
                )

            }
        }
    }
}