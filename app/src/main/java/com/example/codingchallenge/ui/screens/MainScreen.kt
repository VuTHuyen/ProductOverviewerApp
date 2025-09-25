package com.example.codingchallenge.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.codingchallenge.constants.Constants
import com.example.codingchallenge.model.Header
import com.example.codingchallenge.ui.components.FilterButtonRow
import com.example.codingchallenge.ui.components.ProductListContainer
import com.example.codingchallenge.ui.components.TitelText
import com.example.codingchallenge.viewmodel.ProductViewModel

@Composable
fun MainScreen(viewModel: ProductViewModel = viewModel()) {
    val apiResponse by viewModel.apiResponse
    val products = apiResponse?.products ?: emptyList()
    val header = apiResponse?.header ?: Header("", "")
    val filter by viewModel.filter
    val hasError by viewModel.hasError
    val selectedFilterColor = MaterialTheme.colorScheme.primary
    val unselectedFilterColor = MaterialTheme.colorScheme.onSurface
    Scaffold(
        topBar = {
            Column {
                // App title above filter buttons
                TitelText(text = Constants.APP_TITLE)
                // Filter buttons
                FilterButtonRow(
                    hasError = hasError,
                    filter = filter,
                    viewModel = viewModel,
                    selectedColor = selectedFilterColor,unselectedFilterColor)



            }
        }

    ) { innerPadding ->
        ProductListContainer(
            viewModel = viewModel,
            products = products,
            header = header,
            filter = filter,
            innerPadding = innerPadding,
            apiResponse = apiResponse,
            hasError = hasError
        )
    }
}
