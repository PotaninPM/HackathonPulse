package com.khorosho.core.preferences.data.delegates

import android.content.SharedPreferences
import androidx.core.content.edit
import com.khorosho.core.preferences.data.delegates.api.TypedPreference

/** Базовый делегат для всех настроек типа Long. */
private open class LongPreference(
    private val preferences: SharedPreferences,
    private val key: String,
    private val defaultValue: Long = 0L
) : TypedPreference<Long?>(preferences) {

    override fun getPreference(): Long? =
        preferences.getLong(key, defaultValue).takeIf { preferences.contains(key) }

    override fun setPreference(value: Long?) {
        value?.let { preferences.edit { putLong(key, it) } }
    }
}
