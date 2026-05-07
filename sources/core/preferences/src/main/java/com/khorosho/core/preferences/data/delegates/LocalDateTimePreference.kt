package com.khorosho.core.preferences.data.delegates

import android.content.SharedPreferences
import androidx.core.content.edit
import com.khorosho.core.preferences.data.delegates.api.TypedPreference
import com.khorosho.core.utils.localdatetime.epochSecondsToLocalDateTime
import com.khorosho.core.utils.localdatetime.localDateTimeToEpochSeconds
import java.time.LocalDateTime

/** Базовый делегат для всех настроек типа [LocalDateTime]. */
private open class LocalDateTimePreference(
    private val preferences: SharedPreferences,
    private val key: String,
    private val defaultValue: LocalDateTime = LocalDateTime.now()
) : TypedPreference<LocalDateTime?>(preferences) {

    override fun getPreference(): LocalDateTime? {
        val defaultTimeEpochSeconds = defaultValue.localDateTimeToEpochSeconds()
        val valueEpochSeconds = preferences.getLong(key, defaultTimeEpochSeconds)
        return valueEpochSeconds.epochSecondsToLocalDateTime().takeIf { preferences.contains(key) }
    }

    override fun setPreference(value: LocalDateTime?) {
        preferences.edit {
            value?.let { putLong(key, it.localDateTimeToEpochSeconds()) } ?: remove(key)
        }
    }
}
