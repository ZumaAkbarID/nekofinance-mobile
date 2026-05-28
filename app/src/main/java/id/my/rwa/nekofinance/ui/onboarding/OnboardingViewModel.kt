package id.my.rwa.nekofinance.ui.onboarding

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import id.my.rwa.nekofinance.data.UserPreferences

class OnboardingViewModel(private val prefs: UserPreferences) : ViewModel() {
    suspend fun markOnboardingDone() {
        prefs.setOnboardingDone(true)
    }
}

class OnboardingViewModelFactory(private val appContext: Context) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(OnboardingViewModel::class.java)) {
            return OnboardingViewModel(UserPreferences(appContext)) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
