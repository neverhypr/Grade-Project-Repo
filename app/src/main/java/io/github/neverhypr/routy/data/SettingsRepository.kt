package io.github.neverhypr.routy.data

import android.content.Context
import io.github.neverhypr.routy.model.ThemeMode

data class StoredSettings(
    val name: String?,
    val themeMode: ThemeMode?,
    val alerts: Boolean?,
    val isConfigured: Boolean?
)

class SettingsRepository(context: Context) {

    private val preferences =
        context.applicationContext.getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE)

    fun load(): StoredSettings = StoredSettings(
        name = preferences.getString(KEY_NAME, null),
        themeMode = preferences.getString(KEY_THEME_MODE, null)?.let { value ->
            ThemeMode.entries.firstOrNull { it.value == value }
        },
        alerts = if (preferences.contains(KEY_ALERTS)) preferences.getBoolean(KEY_ALERTS, false) else null,
        isConfigured = if (preferences.contains(KEY_IS_CONFIGURED)) {
            preferences.getBoolean(KEY_IS_CONFIGURED, false)
        } else {
            null
        }
    )

    fun save(
        name: String,
        themeMode: ThemeMode,
        alerts: Boolean,
        isConfigured: Boolean
    ) {
        preferences.edit()
            .putString(KEY_NAME, name)
            .putString(KEY_THEME_MODE, themeMode.value)
            .putBoolean(KEY_ALERTS, alerts)
            .putBoolean(KEY_IS_CONFIGURED, isConfigured)
            .apply()
    }

    private companion object {
        const val PREFERENCES_NAME = "routy_settings"
        const val KEY_NAME = "name"
        const val KEY_THEME_MODE = "theme_mode"
        const val KEY_ALERTS = "alerts"
        const val KEY_IS_CONFIGURED = "is_configured"
    }
}
