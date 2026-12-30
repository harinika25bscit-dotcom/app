package com.learnova.heritage.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "learnova_progress")

/**
 * Persists user bookmarks, completed heritage lessons, and best quiz score using DataStore.
 */
class UserProgressStore(private val context: Context) {

    private object Keys {
        val BOOKMARKED_IDS = stringSetPreferencesKey("bookmarked_ids")
        val LEARNED_IDS = stringSetPreferencesKey("learned_ids")
        val BEST_QUIZ_SCORE = intPreferencesKey("best_quiz_score")
        val HAS_SEEN_WELCOME = booleanPreferencesKey("has_seen_welcome")
        val IS_REGISTERED = booleanPreferencesKey("is_registered")
        val USER_NAME = stringPreferencesKey("user_name")
        val USER_EMAIL = stringPreferencesKey("user_email")
    }

    val bookmarkedIds: Flow<Set<String>> = context.dataStore.data.map { prefs ->
        prefs[Keys.BOOKMARKED_IDS] ?: emptySet()
    }

    val learnedIds: Flow<Set<String>> = context.dataStore.data.map { prefs ->
        prefs[Keys.LEARNED_IDS] ?: emptySet()
    }

    val bestQuizScore: Flow<Int> = context.dataStore.data.map { prefs ->
        prefs[Keys.BEST_QUIZ_SCORE] ?: 0
    }

    val hasSeenWelcome: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[Keys.HAS_SEEN_WELCOME] ?: false
    }

    val isRegistered: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[Keys.IS_REGISTERED] ?: false
    }

    val userName: Flow<String> = context.dataStore.data.map { prefs ->
        prefs[Keys.USER_NAME] ?: ""
    }

    suspend fun toggleBookmark(id: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.BOOKMARKED_IDS] ?: emptySet()
            prefs[Keys.BOOKMARKED_IDS] = if (id in current) current - id else current + id
        }
    }

    suspend fun toggleLearned(id: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.LEARNED_IDS] ?: emptySet()
            prefs[Keys.LEARNED_IDS] = if (id in current) current - id else current + id
        }
    }

    suspend fun updateBestQuizScore(score: Int) {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.BEST_QUIZ_SCORE] ?: 0
            if (score > current) {
                prefs[Keys.BEST_QUIZ_SCORE] = score
            }
        }
    }

    suspend fun setWelcomeSeen() {
        context.dataStore.edit { prefs ->
            prefs[Keys.HAS_SEEN_WELCOME] = true
        }
    }

    suspend fun registerUser(name: String, email: String) {
        context.dataStore.edit { prefs ->
            prefs[Keys.USER_NAME] = name
            prefs[Keys.USER_EMAIL] = email
            prefs[Keys.IS_REGISTERED] = true
        }
    }
}
