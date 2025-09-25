package com.example.codingchallenge.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color

@Composable
fun RatingStars(rating: Double) {
    val roundedRating = (rating * 2).toInt() / 2f
    val fullStars = roundedRating.toInt()
    val hasHalfStar = roundedRating % 1 == 0.5f
    val emptyStars = 5 - fullStars - if (hasHalfStar) 1 else 0

    Row {
        repeat(fullStars) {
            Icon(
                imageVector = Icons.Filled.Star,
                contentDescription = null,
                tint = Color(0xFFFFC107)
            )
        }
        if (hasHalfStar) {
            Box {
                Icon(
                    imageVector = Icons.Filled.Star,
                    contentDescription = null,
                    tint = Color(0x33FFC107)
                )
                // Vordergrund: halb gelber Stern (links)
                Icon(
                    imageVector = Icons.Filled.Star,
                    contentDescription = null,
                    tint = Color(0xFFFFC107),
                    modifier = Modifier
                        .matchParentSize()
                        .clip(GenericShape { size, _ ->
                            moveTo(0f, 0f)
                            lineTo(size.width / 2, 0f)
                            lineTo(size.width / 2, size.height)
                            lineTo(0f, size.height)
                            close()
                        })
                )
            }
        }
        repeat(emptyStars) {
            Icon(
                imageVector = Icons.Outlined.Star,
                contentDescription = null,
                tint = Color(0x33FFC107)
            )
        }
    }
}