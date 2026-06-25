package com.example.a24kinteriorapp

import android.content.Context

class PrefManager(context: Context) {
    private val pref = context.getSharedPreferences("LOGIN_PREF", Context.MODE_PRIVATE)
    fun saveUser(id: String, name: String) {
        pref.edit()
            .putString("USER_ID", id)
            .putString("USER_NAME", name)
            .putBoolean("IS_LOGIN", true)
            .apply()
    }
    fun isLoggedIn(): Boolean {
        return pref.getBoolean("IS_LOGIN", false)
    }
    fun logout() {
        pref.edit().clear().apply()
    }
}