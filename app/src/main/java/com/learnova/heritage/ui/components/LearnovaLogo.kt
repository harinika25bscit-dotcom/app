package com.learnova.heritage.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.learnova.heritage.R

/**
 * Unique Learnova brand emblem (heritage archway + rising sandstone-gold sun)
 * paired with the app wordmark and tagline.
 */
@Composable
fun LearnovaLogo(
    modifier: Modifier = Modifier,
    iconSize: Dp = 44.dp
) {
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val tertiary = MaterialTheme.colorScheme.tertiary

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Canvas(modifier = Modifier.size(iconSize)) {
            val w = size.width
            val h = size.height

            // Deep Indigo circular badge
            drawCircle(
                color = secondary,
                radius = w * 0.48f,
                center = Offset(w * 0.5f, h * 0.5f)
            )

            // Sandstone Gold sun
            drawCircle(
                color = tertiary,
                radius = w * 0.16f,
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
            drawPath(path = innerPath, color = primary)

            // Sandstone Gold plinth
            drawRect(
                color = tertiary,
                topLeft = Offset(w * 0.20f, h * 0.76f),
                size = Size(w * 0.60f, h * 0.06f)
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column {
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = stringResource(R.string.app_tagline),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
