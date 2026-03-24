package com.maksimenko

import android.content.Context
import android.content.SharedPreferences

object SharedPreference {
    private lateinit var sharedPreferences: SharedPreferences

    fun init(context: Context) {
        sharedPreferences = context.applicationContext.getSharedPreferences("settings", Context.MODE_PRIVATE)
    }

    private const val KEY_EMAIL_PHONE = "email_phone"
    private const val KEY_PASSWORD = "password"
    private const val KEY_AUTO_LOGIN = "auto_login"

    fun saveUserData(emailPhone: String, password: String) {
        sharedPreferences.edit()
            .putString(KEY_EMAIL_PHONE, emailPhone)
            .putString(KEY_PASSWORD, password)
            .apply()
    }

    fun setAutoLogin(autoLogin: Boolean) {
        sharedPreferences.edit()
            .putBoolean(KEY_AUTO_LOGIN, autoLogin)
            .apply()
    }

    fun getUserEmailPhone(): String? {
        return sharedPreferences.getString(KEY_EMAIL_PHONE, null)
    }

    fun getUserPassword(): String? {
        return sharedPreferences.getString(KEY_PASSWORD, null)
    }

    fun isAutoLoginEnabled(): Boolean {
        return sharedPreferences.getBoolean(KEY_AUTO_LOGIN, false)
    }

    fun hasUserData(): Boolean {
        return getUserEmailPhone() != null && getUserPassword() != null
    }

    fun clearAllData() {
        sharedPreferences.edit()
            .clear()
            .apply()
    }
}