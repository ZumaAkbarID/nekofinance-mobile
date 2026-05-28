package id.my.rwa.nekofinance.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.rotate
import id.my.rwa.nekofinance.ui.theme.Primary

@Composable
fun SparkleDecor(modifier: Modifier = Modifier) {
    val infiniteTransition = rememberInfiniteTransition()
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(3000, easing = LinearEasing)),
    )

    Canvas(modifier = modifier) {
        val starColor = Primary.copy(alpha = 0.25f)
        val baseSize = size.minDimension * 0.06f
        drawStar(Offset(size.width * 0.2f, size.height * 0.3f), baseSize, starColor, rotation)
        drawStar(Offset(size.width * 0.8f, size.height * 0.2f), baseSize * 0.7f, starColor, -rotation)
        drawStar(Offset(size.width * 0.7f, size.height * 0.75f), baseSize * 0.9f, starColor, rotation)
        drawStar(Offset(size.width * 0.3f, size.height * 0.8f), baseSize * 0.5f, starColor, -rotation)
    }
}

private fun DrawScope.drawStar(center: Offset, radius: Float, color: Color, rotation: Float) {
    val path = Path().apply {
        moveTo(center.x, center.y - radius)
        lineTo(center.x + radius, center.y)
        lineTo(center.x, center.y + radius)
        lineTo(center.x - radius, center.y)
        close()
    }
    rotate(rotation, center) { drawPath(path, color) }
}
