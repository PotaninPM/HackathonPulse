package com.khorosho.core.preferences.data.delegates.api

import android.content.SharedPreferences
import androidx.core.content.edit
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

/** Корневой интерфейс для всех делегатов настроек. */
abstract class TypedPreference<T>(
    private val preferences: SharedPreferences
) : ReadWriteProperty<Any?, T> {
    abstract fun getPreference(): T
    abstract fun setPreference(value: T)

    override operator fun getValue(thisRef: Any?, property: KProperty<*>): T = getPreference()
    override operator fun setValue(thisRef: Any?, property: KProperty<*>, value: T) {
        preferences.edit { setPreference(value) }
    }
}
