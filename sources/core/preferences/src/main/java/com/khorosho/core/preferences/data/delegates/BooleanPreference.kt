package com.khorosho.core.preferences.data.delegates

import android.content.SharedPreferences
import androidx.core.content.edit
import com.khorosho.core.preferences.data.delegates.api.TypedPreference

/** Базовый делегат для всех логических настроек. */
open class BooleanPreference(
    private val preferences: SharedPreferences,
    private val key: String,
    private val defaultValue: Boolean = false
) : TypedPreference<Boolean?>(preferences) {

    override fun getPreference(): Boolean? =
        preferences.getBoolean(key, defaultValue).takeIf { preferences.contains(key) }

    override fun setPreference(value: Boolean?) {
        value?.let { preferences.edit { putBoolean(key, it) } }
    }
}
