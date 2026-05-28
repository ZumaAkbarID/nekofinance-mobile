package id.my.rwa.nekofinance.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

@Composable
fun NekoFinanceTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Primary,
            onPrimary = TextPrimary,
            background = BgScreen,
            onBackground = TextPrimary,
            surface = Surface,
            onSurface = TextPrimary,
            error = Negative,
        ),
        typography = NekoTypography,
        shapes = NekoShapes,
        content = content,
    )
}