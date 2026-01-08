package com.example.obsidianquickappend

import android.content.Context

internal object WidgetPrefs {
    private const val PREFS_NAME = "com.example.obsidianquickappend.widgetprefs"
    private const val KEY_PREFIX = "appwidget_"

    private const val KEY_VAULT = "vault"
    private const val KEY_FILE = "file"

    fun saveVault(context: Context, appWidgetId: Int, vaultName: String) {
        put(context, appWidgetId, KEY_VAULT, vaultName)
    }

    fun saveFile(context: Context, appWidgetId: Int, filePath: String) {
        put(context, appWidgetId, KEY_FILE, filePath)
    }

    fun loadVault(context: Context, appWidgetId: Int): String? =
        get(context, appWidgetId, KEY_VAULT)

    fun loadFile(context: Context, appWidgetId: Int): String? =
        get(context, appWidgetId, KEY_FILE)

    fun delete(context: Context, appWidgetId: Int) {
        val prefs = context.getSharedPreferences(PREFS_NAME, 0).edit()
        prefs.remove(key(appWidgetId, KEY_VAULT))
        prefs.remove(key(appWidgetId, KEY_FILE))
        prefs.apply()
    }

    private fun put(context: Context, appWidgetId: Int, name: String, value: String) {
        val prefs = context.getSharedPreferences(PREFS_NAME, 0).edit()
        prefs.putString(key(appWidgetId, name), value)
        prefs.apply()
    }

    private fun get(context: Context, appWidgetId: Int, name: String): String? {
        val prefs = context.getSharedPreferences(PREFS_NAME, 0)
        return prefs.getString(key(appWidgetId, name), null)
    }

    private fun key(appWidgetId: Int, name: String): String = "$KEY_PREFIX$appWidgetId--$name"
}

