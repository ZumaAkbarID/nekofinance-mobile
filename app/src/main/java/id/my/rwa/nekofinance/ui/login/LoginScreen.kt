package id.my.rwa.nekofinance.ui.login

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import id.my.rwa.nekofinance.ui.theme.BgScreen

@Composable
fun LoginScreen() {
    Scaffold(containerColor = BgScreen) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.Center,
        ) {
            Text("Login", style = MaterialTheme.typography.headlineLarge)
        }
    }
}
