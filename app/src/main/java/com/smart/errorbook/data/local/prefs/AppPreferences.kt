package com.smart.errorbook.data.local.prefs

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class AppPreferences(private val dataStore: DataStore<Preferences>) {

    private val THEME_KEY = stringPreferencesKey("theme")
    private val DAILY_REVIEW_COUNT_KEY = intPreferencesKey("daily_review_count")
    private val AUTO_OCR_KEY = booleanPreferencesKey("auto_ocr")
    private val LLM_API_KEY_KEY = stringPreferencesKey("llm_api_key")

    val theme: Flow<String> = dataStore.data.map { it[THEME_KEY] ?: "system" }
    val dailyReviewCount: Flow<Int> = dataStore.data.map { it[DAILY_REVIEW_COUNT_KEY] ?: 10 }
    val autoOCR: Flow<Boolean> = dataStore.data.map { it[AUTO_OCR_KEY] ?: true }
    val llmApiKey: Flow<String?> = dataStore.data.map { it[LLM_API_KEY_KEY] }

    suspend fun setTheme(theme: String) {
        dataStore.edit { it[THEME_KEY] = theme }
    }

    suspend fun setDailyReviewCount(count: Int) {
        dataStore.edit { it[DAILY_REVIEW_COUNT_KEY] = count }
    }

    suspend fun setAutoOCR(enabled: Boolean) {
        dataStore.edit { it[AUTO_OCR_KEY] = enabled }
    }

    suspend fun setLLMApiKey(apiKey: String) {
        dataStore.edit { it[LLM_API_KEY_KEY] = apiKey }
    }
}