package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AppLanguage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.studioDataStore: DataStore<Preferences> by preferencesDataStore(name = "keviv_studio_prefs")

class AppPreferencesRepository(private val context: Context) {

    private object Keys {
        val LANGUAGE = stringPreferencesKey("app_language")
        val BOOKMARKED_RESOURCES = stringSetPreferencesKey("bookmarked_resources")
    }

    val languageFlow: Flow<AppLanguage> = context.studioDataStore.data.map { prefs ->
        when (prefs[Keys.LANGUAGE]) {
            AppLanguage.HI.code -> AppLanguage.HI
            else -> AppLanguage.EN
        }
    }

    val bookmarkedIdsFlow: Flow<Set<String>> = context.studioDataStore.data.map { prefs ->
        prefs[Keys.BOOKMARKED_RESOURCES] ?: emptySet()
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.studioDataStore.edit { prefs ->
            prefs[Keys.LANGUAGE] = language.code
        }
    }

    suspend fun toggleBookmark(resourceId: String) {
        context.studioDataStore.edit { prefs ->
            val current = prefs[Keys.BOOKMARKED_RESOURCES] ?: emptySet()
            prefs[Keys.BOOKMARKED_RESOURCES] = if (resourceId in current) {
                current - resourceId
            } else {
                current + resourceId
            }
        }
    }
}
