package id.my.rwa.nekofinance.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CloudOff
import androidx.compose.material.icons.outlined.CloudUpload
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Sync
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import id.my.rwa.nekofinance.ui.theme.ChipBg
import id.my.rwa.nekofinance.ui.theme.Negative
import id.my.rwa.nekofinance.ui.theme.Neutral
import id.my.rwa.nekofinance.ui.theme.Primary
import id.my.rwa.nekofinance.ui.theme.Warning

enum class SyncState { SYNCED, PENDING, CONFLICT }

enum class ConnState { ONLINE, OFFLINE, SYNCING }

private data class BannerStyle(
    val bg: Color,
    val fg: Color,
    val icon: ImageVector,
    val text: String,
)

@Composable
fun SyncStatusBanner(conn: ConnState, pendingCount: Int) {
    val style = when {
        conn == ConnState.OFFLINE -> BannerStyle(
            Neutral.copy(alpha = 0.15f),
            Neutral,
            Icons.Outlined.CloudOff,
            if (pendingCount > 0) {
                "Offline — $pendingCount perubahan menunggu sync"
            } else {
                "Mode offline"
            },
        )
        conn == ConnState.SYNCING -> BannerStyle(
            ChipBg,
            Primary,
            Icons.Outlined.Sync,
            "Menyinkronkan…",
        )
        pendingCount > 0 -> BannerStyle(
            Warning.copy(alpha = 0.15f),
            Warning,
            Icons.Outlined.CloudUpload,
            "$pendingCount perubahan belum ter-sync",
        )
        else -> return
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(style.bg)
            .padding(horizontal = 20.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        val rotation = if (conn == ConnState.SYNCING) {
            val transition = rememberInfiniteTransition()
            val angle by transition.animateFloat(
                initialValue = 0f,
                targetValue = 360f,
                animationSpec = infiniteRepeatable(tween(1000, easing = LinearEasing)),
            )
            angle
        } else {
            0f
        }

        Icon(
            style.icon,
            contentDescription = null,
            tint = style.fg,
            modifier = Modifier
                .size(14.dp)
                .graphicsLayer { rotationZ = rotation },
        )
        Spacer(Modifier.width(8.dp))
        Text(style.text, style = MaterialTheme.typography.labelSmall.copy(color = style.fg))
    }
}

@Composable
fun SyncStateBadge(state: SyncState) {
    when (state) {
        SyncState.SYNCED -> Unit
        SyncState.PENDING -> Icon(
            Icons.Outlined.Schedule,
            contentDescription = "Menunggu sync",
            tint = Warning,
            modifier = Modifier.size(14.dp),
        )
        SyncState.CONFLICT -> Icon(
            Icons.Outlined.ErrorOutline,
            contentDescription = "Konflik sync",
            tint = Negative,
            modifier = Modifier.size(14.dp),
        )
    }
}
