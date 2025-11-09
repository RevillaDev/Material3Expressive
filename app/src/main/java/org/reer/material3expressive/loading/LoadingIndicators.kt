@file:OptIn(ExperimentalMaterial3ExpressiveApi::class)

package org.reer.material3expressive.loading

import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.CircularWavyProgressIndicator
import androidx.compose.material3.ContainedLoadingIndicator
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.LinearWavyProgressIndicator
import androidx.compose.material3.LoadingIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier

@Composable
fun LoadingIndicators(modifier: Modifier = Modifier) {
    // Infinite indicators
    CircularProgressIndicator()
    LoadingIndicator()
    ContainedLoadingIndicator()

    // Progress indicators
    val transition = rememberInfiniteTransition()
    val progress by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 5000),
        ),
        label = "Progress"
    )


    LinearProgressIndicator(
        progress = { progress }
    )
    LinearWavyProgressIndicator(
        progress = { progress }
    )
    CircularProgressIndicator(
        progress = { progress }
    )
    CircularWavyProgressIndicator(
        progress = { progress }
    )
}