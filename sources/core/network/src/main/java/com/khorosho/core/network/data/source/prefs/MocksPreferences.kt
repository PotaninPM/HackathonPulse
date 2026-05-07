package com.khorosho.core.network.data.source.prefs

import android.content.SharedPreferences
import com.khorosho.core.preferences.data.delegates.BooleanPreference
import javax.inject.Inject

class MocksPreferences @Inject constructor(prefs: SharedPreferences) {

    companion object {
        private const val KEY_MOCKING_ENABLED = "mocking_enabled"
    }

    var mockingEnabled: Boolean? by BooleanPreference(prefs, KEY_MOCKING_ENABLED)
}