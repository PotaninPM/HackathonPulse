package com.khorosho.core.preferences.data.delegates

import android.content.SharedPreferences
import androidx.core.content.edit
import com.khorosho.core.preferences.data.delegates.api.TypedPreference

/** Базовый делегат для всех строковых настроек. */
open class StringPreference(
    private val preferences: SharedPreferences,
    private val key: String,
    private val defaultValue: String? = null
) : TypedPreference<String?>(preferences) {

    override fun getPreference(): String? =
        preferences.getString(key, defaultValue)?.takeIf { preferences.contains(key) }

    override fun setPreference(value: String?) {
        preferences.edit { putString(key, value) }
    }
}
