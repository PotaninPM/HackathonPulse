package com.khorosho.core.preferences.data.delegates

import android.content.SharedPreferences
import androidx.core.content.edit
import com.khorosho.core.preferences.data.delegates.api.TypedPreference

/** Базовый делегат для всех целочисленных настроек. */
private open class IntPreference(
    private val preferences: SharedPreferences,
    private val key: String
) : TypedPreference<Int?>(preferences) {

    override fun getPreference(): Int? =
        preferences.getInt(key, 0).takeIf { preferences.contains(key) }

    override fun setPreference(value: Int?) {
        value?.let { preferences.edit { putInt(key, it) } }
    }
}
