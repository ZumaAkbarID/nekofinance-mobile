package id.my.rwa.nekofinance.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.userPreferencesDataStore by preferencesDataStore(name = "user_prefs")

class UserPreferences(private val context: Context) {
    private val dataStore = context.userPreferencesDataStore

    val onboardingDoneFlow: Flow<Boolean?> = dataStore.data.map { preferences ->
        preferences[ONBOARDING_DONE]
    }

    suspend fun setOnboardingDone(done: Boolean) {
        dataStore.edit { preferences ->
            preferences[ONBOARDING_DONE] = done
        }
    }

    companion object {
        val ONBOARDING_DONE = booleanPreferencesKey("onboarding_completed")
    }
}
