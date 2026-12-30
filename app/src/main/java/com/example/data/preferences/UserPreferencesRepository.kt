package com.example.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.RevisionMode
import com.example.ui.theme.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

private val Context.pcmDataStore: DataStore<Preferences> by preferencesDataStore(name = "pcm_settings")

data class UserPreferences(
    val themeMode: ThemeMode = ThemeMode.DARK,
    val fontScale: Float = 1.0f,
    val animationsEnabled: Boolean = true,
    val soundEnabled: Boolean = true,
    val speechSpeed: Float = 1.0f,
    val defaultRevisionMode: RevisionMode = RevisionMode.DETAILED,
    val lastSubjectId: String = "",
    val lastChapterId: String = "",
    val lastFormulaIndex: Int = 0,
)

class UserPreferencesRepository(private val context: Context) {
    private object Keys {
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val FONT_SCALE = floatPreferencesKey("font_scale")
        val ANIMATIONS = booleanPreferencesKey("animations_enabled")
        val SOUND = booleanPreferencesKey("sound_enabled")
        val SPEECH_SPEED = floatPreferencesKey("speech_speed")
        val DEFAULT_REVISION_MODE = stringPreferencesKey("default_revision_mode")
        val LAST_SUBJECT_ID = stringPreferencesKey("last_subject_id")
        val LAST_CHAPTER_ID = stringPreferencesKey("last_chapter_id")
        val LAST_FORMULA_INDEX = intPreferencesKey("last_formula_index")
    }

    val preferences: Flow<UserPreferences> = context.pcmDataStore.data
        .catch { e ->
            if (e is IOException) emit(androidx.datastore.preferences.core.emptyPreferences())
            else throw e
        }
        .map { prefs ->
            UserPreferences(
                themeMode = runCatching {
                    ThemeMode.valueOf(prefs[Keys.THEME_MODE] ?: ThemeMode.DARK.name)
                }.getOrDefault(ThemeMode.DARK),
                fontScale = (prefs[Keys.FONT_SCALE] ?: 1.0f).coerceIn(0.85f, 1.3f),
                animationsEnabled = prefs[Keys.ANIMATIONS] ?: true,
                soundEnabled = prefs[Keys.SOUND] ?: true,
                speechSpeed = (prefs[Keys.SPEECH_SPEED] ?: 1.0f).coerceIn(0.6f, 1.8f),
                defaultRevisionMode = runCatching {
                    RevisionMode.valueOf(prefs[Keys.DEFAULT_REVISION_MODE] ?: RevisionMode.DETAILED.name)
                }.getOrDefault(RevisionMode.DETAILED),
                lastSubjectId = prefs[Keys.LAST_SUBJECT_ID] ?: "",
                lastChapterId = prefs[Keys.LAST_CHAPTER_ID] ?: "",
                lastFormulaIndex = prefs[Keys.LAST_FORMULA_INDEX] ?: 0,
            )
        }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.pcmDataStore.edit { it[Keys.THEME_MODE] = mode.name }
    }

    suspend fun setFontScale(scale: Float) {
        context.pcmDataStore.edit { it[Keys.FONT_SCALE] = scale.coerceIn(0.85f, 1.3f) }
    }

    suspend fun setAnimationsEnabled(enabled: Boolean) {
        context.pcmDataStore.edit { it[Keys.ANIMATIONS] = enabled }
    }

    suspend fun setSoundEnabled(enabled: Boolean) {
        context.pcmDataStore.edit { it[Keys.SOUND] = enabled }
    }

    suspend fun setSpeechSpeed(speed: Float) {
        context.pcmDataStore.edit { it[Keys.SPEECH_SPEED] = speed.coerceIn(0.6f, 1.8f) }
    }

    suspend fun setDefaultRevisionMode(mode: RevisionMode) {
        context.pcmDataStore.edit { it[Keys.DEFAULT_REVISION_MODE] = mode.name }
    }

    suspend fun saveLastPosition(subjectId: String, chapterId: String, formulaIndex: Int) {
        context.pcmDataStore.edit {
            it[Keys.LAST_SUBJECT_ID] = subjectId
            it[Keys.LAST_CHAPTER_ID] = chapterId
            it[Keys.LAST_FORMULA_INDEX] = formulaIndex
        }
    }

    suspend fun clearLastPosition() {
        context.pcmDataStore.edit {
            it[Keys.LAST_SUBJECT_ID] = ""
            it[Keys.LAST_CHAPTER_ID] = ""
            it[Keys.LAST_FORMULA_INDEX] = 0
        }
    }
}
