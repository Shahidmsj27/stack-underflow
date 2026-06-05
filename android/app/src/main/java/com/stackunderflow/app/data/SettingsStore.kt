package com.stackunderflow.app.data

import android.content.Context
import android.content.SharedPreferences

class SettingsStore(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("stackunderflow_prefs", Context.MODE_PRIVATE)

    var geminiApiKey: String
        get() = prefs.getString(KEY_API_KEY, "") ?: ""
        set(value) = prefs.edit().putString(KEY_API_KEY, value).apply()

    var oauthToken: String
        get() = prefs.getString(KEY_OAUTH, "") ?: ""
        set(value) = prefs.edit().putString(KEY_OAUTH, value).apply()

    var oauthEmail: String
        get() = prefs.getString(KEY_OAUTH_EMAIL, "") ?: ""
        set(value) = prefs.edit().putString(KEY_OAUTH_EMAIL, value).apply()

    val activeAuthToken: String
        get() = if (oauthToken.isNotBlank()) oauthToken else geminiApiKey

    val isConnected: Boolean
        get() = activeAuthToken.isNotBlank()

    fun clearAuth() {
        prefs.edit()
            .putString(KEY_OAUTH, "")
            .putString(KEY_OAUTH_EMAIL, "")
            .putString(KEY_API_KEY, "")
            .apply()
    }

    fun getBookmarkedIds(): Set<String> =
        prefs.getStringSet(KEY_BOOKMARKS, emptySet()) ?: emptySet()

    fun toggleBookmark(id: String) {
        val ids = getBookmarkedIds().toMutableSet()
        if (!ids.remove(id)) ids.add(id)
        prefs.edit().putStringSet(KEY_BOOKMARKS, ids).apply()
    }

    val deviceUuid: String
        get() {
            val uuid = prefs.getString(KEY_DEVICE_UUID, "")
            if (uuid.isNullOrBlank()) {
                val newUuid = java.util.UUID.randomUUID().toString()
                prefs.edit().putString(KEY_DEVICE_UUID, newUuid).apply()
                return newUuid
            }
            return uuid
        }

    companion object {
        private const val KEY_API_KEY = "gemini_api_key"
        private const val KEY_OAUTH = "oauth_token"
        private const val KEY_OAUTH_EMAIL = "oauth_email"
        private const val KEY_BOOKMARKS = "bookmarked_ids"
        private const val KEY_DEVICE_UUID = "device_uuid"
    }
}
