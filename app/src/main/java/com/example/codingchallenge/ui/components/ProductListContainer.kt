package com.example.codingchallenge.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable

import androidx.compose.ui.Alignment

import androidx.compose.ui.Modifier

import com.example.codingchallenge.model.ApiResponse
import com.example.codingchallenge.model.Header
import com.example.codingchallenge.model.Product

import com.example.codingchallenge.ui.screens.LoadingErrorScreen
import com.example.codingchallenge.ui.screens.ProductListScreen
import com.example.codingchallenge.model.FilterType

import com.example.codingchallenge.viewmodel.ProductViewModel


@Composable
fun ProductListContainer(
    viewModel: ProductViewModel,
    products: List<Product>,
    header: Header,
    filter: FilterType,
    innerPadding: PaddingValues,
    apiResponse: ApiResponse?,
    hasError: Boolean
) {
    if (!hasError) {
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (apiResponse == null) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    LoadingAnimation()
                }
            } else {
                ProductListScreen(
                    viewModel = viewModel,
                    products = products,
                    header = header,
                    filter = filter
                )
            }

        }
    }
    else {
        LoadingErrorScreen(viewModel, hasError, innerPadding)
    }
}