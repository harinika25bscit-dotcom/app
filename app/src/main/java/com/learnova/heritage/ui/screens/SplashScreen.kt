package com.learnova.heritage.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.learnova.heritage.R
import kotlinx.coroutines.delay

/**
 * Animated heritage-themed splash screen displaying the Learnova emblem, app name, and tagline.
 */
@Composable
fun SplashScreen(onFinished: () -> Unit) {
    val scale = remember { Animatable(0.75f) }
    val alpha = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        alpha.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 650, easing = FastOutSlowInEasing)
        )
        scale.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 700, easing = FastOutSlowInEasing)
        )
        delay(1100)
        onFinished()
    }

    val gradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF1E3A5F), // Deep Indigo
            Color(0xFF2B4C75),
            Color(0xFF5A332A)  // Warm Heritage Undertone
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient)
            .padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .scale(scale.value)
                .alpha(alpha.value)
        ) {
            Canvas(modifier = Modifier.size(112.dp)) {
                val w = size.width
                val h = size.height

                // Sandstone Gold outer halo
                drawCircle(
                    color = Color(0xFFD99B26).copy(alpha = 0.22f),
                    radius = w * 0.50f,
                    center = Offset(w * 0.5f, h * 0.5f)
                )
                // Deep Indigo badge
                drawCircle(
                    color = Color(0xFF1E3A5F),
                    radius = w * 0.44f,
                    center = Offset(w * 0.5f, h * 0.5f)
                )
                // Sandstone Gold sun
                drawCircle(
                    color = Color(0xFFD99B26),
                    radius = w * 0.15f,
                    center = Offset(w * 0.5f, h * 0.34f)
                )
                // Ivory heritage archway
                val archPath = Path().apply {
                    moveTo(w * 0.24f, h * 0.76f)
                    lineTo(w * 0.24f, h * 0.50f)
                    quadraticTo(w * 0.24f, h * 0.34f, w * 0.50f, h * 0.34f)
                    quadraticTo(w * 0.76f, h * 0.34f, w * 0.76f, h * 0.50f)
                    lineTo(w * 0.76f, h * 0.76f)
                    lineTo(w * 0.65f, h * 0.76f)
                    lineTo(w * 0.65f, h * 0.52f)
                    quadraticTo(w * 0.65f, h * 0.43f, w * 0.50f, h * 0.43f)
                    quadraticTo(w * 0.35f, h * 0.43f, w * 0.35f, h * 0.52f)
                    lineTo(w * 0.35f, h * 0.76f)
                    close()
                }
                drawPath(path = archPath, color = Color(0xFFFAF6F0))

                // Terracotta inner keystone
                val innerPath = Path().apply {
                    moveTo(w * 0.43f, h * 0.76f)
                    lineTo(w * 0.43f, h * 0.57f)
                    quadraticTo(w * 0.43f, h * 0.50f, w * 0.50f, h * 0.50f)
                    quadraticTo(w * 0.57f, h * 0.50f, w * 0.57f, h * 0.57f)
                    lineTo(w * 0.57f, h * 0.76f)
                    close()
                }
                drawPath(path = innerPath, color = Color(0xFFB84A27))

                // Sandstone Gold plinth
                drawRect(
                    color = Color(0xFFD99B26),
                    topLeft = Offset(w * 0.20f, h * 0.76f),
                    size = Size(w * 0.60f, h * 0.06f)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.displaySmall,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFFAF6F0)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = stringResource(R.string.app_tagline),
                style = MaterialTheme.typography.bodyLarge,
                color = Color(0xFFD99B26),
                textAlign = TextAlign.Center
            )
        }
    }
}
