package id.my.rwa.nekofinance

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import id.my.rwa.nekofinance.data.UserPreferences
import id.my.rwa.nekofinance.ui.login.LoginScreen
import id.my.rwa.nekofinance.ui.onboarding.OnboardingScreen
import id.my.rwa.nekofinance.ui.theme.NekoFinanceTheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NekoFinanceTheme {
                val navController = rememberNavController()
                val context = LocalContext.current
                val prefs = remember(context) { UserPreferences(context.applicationContext) }
                val onboardingDone by prefs.onboardingDoneFlow.collectAsState(initial = null)
                val startDestination = if (onboardingDone == true) "login" else "onboarding"

                NavHost(
                    navController = navController,
                    startDestination = startDestination,
                ) {
                    composable("onboarding") { OnboardingScreen(navController) }
                    composable("login") { LoginScreen() }
                }
            }
        }
    }
}