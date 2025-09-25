package com.example.codingchallenge

import android.os.Bundle

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import androidx.compose.material3.*

import androidx.lifecycle.viewmodel.compose.viewModel

import com.example.codingchallenge.ui.theme.CodingChallengeTheme

import com.example.codingchallenge.ui.screens.MainScreen
import com.example.codingchallenge.viewmodel.ProductViewModel

class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val viewModel: ProductViewModel = viewModel()

            CodingChallengeTheme {
                MainScreen(viewModel)

            }
        }
    }






}

