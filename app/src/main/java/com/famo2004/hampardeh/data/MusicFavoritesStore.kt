package com.famo2004.hampardeh.data

import android.content.Context
import org.json.JSONArray

/** Persistent favorites and recently played list for the local music library. */
object MusicFavoritesStore {
    private const val PREFS = "hampardeh_prefs"
    private const val KEY_FAVORITES = "music_favorites"
    private const val KEY_RECENT = "music_recent"

    private fun prefs(context: Context) =
        context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    fun load(context: Context): Set<String> =
        prefs(context).getStringSet(KEY_FAVORITES, emptySet())?.toSet() ?: emptySet()

    fun toggle(context: Context, uri: String): Set<String> {
        val current = load(context)
        val next = if (uri in current) current - uri else current + uri
        prefs(context).edit().putStringSet(KEY_FAVORITES, next).apply()
        return next
    }

    fun loadRecent(context: Context): List<String> = runCatching {
        val arr = JSONArray(prefs(context).getString(KEY_RECENT, "[]") ?: "[]")
        (0 until arr.length()).map { arr.optString(it) }.filter { it.isNotBlank() }
    }.getOrDefault(emptyList())

    fun pushRecent(context: Context, uri: String): List<String> {
        val next = (listOf(uri) + loadRecent(context).filterNot { it == uri }).take(50)
        prefs(context).edit().putString(KEY_RECENT, JSONArray(next).toString()).apply()
        return next
    }
}
