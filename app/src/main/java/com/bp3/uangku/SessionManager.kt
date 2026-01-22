package com.bp3.uangku

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("user_session", Context.MODE_PRIVATE)
    private val editor: SharedPreferences.Editor = prefs.edit()

    companion object {
        const val KEY_IS_LOGIN = "is_login"
        const val KEY_NAME = "user_name"
        const val KEY_EMAIL = "user_email"
    }

    fun createLoginSession(name: String, email: String) {
        editor.putBoolean(KEY_IS_LOGIN, true)
        editor.putString(KEY_NAME, name)
        editor.putString(KEY_EMAIL, email)
        editor.apply()
    }

    fun getUserName(): String {
        return prefs.getString(KEY_NAME, "User") ?: "User"
    }

    fun getUserEmail(): String {
        return prefs.getString(KEY_EMAIL, "user@mail.com") ?: "user@mail.com"
    }

    fun isLogin(): Boolean {
        return prefs.getBoolean(KEY_IS_LOGIN, false)
    }

    fun logout() {
        editor.clear()
        editor.commit()
    }
}