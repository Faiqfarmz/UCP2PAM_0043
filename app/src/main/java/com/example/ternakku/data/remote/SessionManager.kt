
package com.example.ternakku.data.remote

import android.content.Context

class SessionManager(context: Context) {

    private val preferences = context.getSharedPreferences(
        "ternakku_session",
        Context.MODE_PRIVATE
    )

    fun saveToken(token: String) {
        preferences.edit()
            .putString("jwt_token", token)
            .apply()
    }

    fun getToken(): String? {
        return preferences.getString("jwt_token", null)
    }

    fun clearSession() {
        preferences.edit()
            .remove("jwt_token")
            .apply()
    }
}
