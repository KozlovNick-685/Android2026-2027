package com.example.hw1.ui.onboarding

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.example.hw1.R

@Composable
fun OnboardingBottomSheet(onFinish: () -> Unit) {
    var page by remember { mutableIntStateOf(0) }
    val totalPages = 5
    var forward by remember { mutableStateOf(true) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.5f))
            .pointerInput(Unit) {
                detectTapGestures { }
            }
    ) {
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(
                    color = Color.White,
                    shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
                )
                .pointerInput(Unit) {
                    detectTapGestures { }
                }
                .navigationBarsPadding()
                .padding(horizontal = 16.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AnimatedContent(
                targetState = page,
                transitionSpec = {
                    if (forward) {
                        slideInHorizontally { it } togetherWith slideOutHorizontally { -it }
                    } else {
                        slideInHorizontally { -it } togetherWith slideOutHorizontally { it }
                    }
                },
                label = "onboarding_image"
            ) { targetPage ->
                OnboardingPage(imageRes = onboardingImage(targetPage))
            }

            Spacer(Modifier.height(24.dp))

            DotsIndicator(
                total = totalPages,
                selected = page,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        forward = false
                        page = (page - 1).coerceAtLeast(0)
                    },
                    enabled = page > 0,
                    modifier = Modifier.weight(1f)
                ) { Text("Назад") }

                Button(
                    onClick = {
                        if (page == totalPages - 1) onFinish()
                        else {
                            forward = true
                            page += 1
                        }
                    },
                    modifier = Modifier.weight(1f)
                ) { Text(if (page == totalPages - 1) "Завершить" else "Вперёд") }
            }
        }
    }
}

private fun onboardingImage(index: Int): Int = when (index) {
    0 -> R.drawable.onboarding_1
    1 -> R.drawable.onboarding_2
    2 -> R.drawable.onboarding_3
    3 -> R.drawable.onboarding_4
    else -> R.drawable.onboarding_5
}