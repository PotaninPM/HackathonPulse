package com.khorosho.common.auth.data.source.local.prefs

import android.content.SharedPreferences
import com.khorosho.core.preferences.data.delegates.StringPreference
import javax.inject.Inject

internal class AuthPreferences @Inject constructor(prefs: SharedPreferences) {

    var jwtToken: String? by StringPreference(prefs, KEY_JWT_TOKEN)

    fun isAuthorized(): Boolean = !jwtToken.isNullOrBlank()

    fun clear() {
        jwtToken = null
    }

    companion object {
        private const val KEY_JWT_TOKEN = "jwt_token"
    }
}
