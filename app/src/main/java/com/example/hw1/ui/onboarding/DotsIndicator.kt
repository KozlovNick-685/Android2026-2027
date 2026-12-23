package com.example.hw1.ui.onboarding

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun DotsIndicator(
    total: Int,
    selected: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(total) { index ->
            val isSelected = index == selected
            val color by animateColorAsState(
                targetValue = if (isSelected) Color(0xFF4CAF50) else Color.Transparent,
                label = "dot_color"
            )
            Box(
                modifier = Modifier
                    .size(12.dp)
                    .background(color = color, shape = CircleShape)
                    .border(
                        width = 1.5.dp,
                        color = if (isSelected) Color(0xFF4CAF50) else Color(0xFFBDBDBD),
                        shape = CircleShape
                    )
            )
            if (index < total - 1) {
                Box(modifier = Modifier.size(8.dp))
            }
        }
    }
}