package com.famo2004.hampardeh.data

import android.content.Context
import org.json.JSONArray

data class MusicAudioSettings(
    val eqEnabled: Boolean = true,
    val presetId: String = "flat",
    val bandLevels: List<Int> = emptyList(),
    val bassStrength: Int = 0,
    val speed: Float = 1.0f
)

/** Persists equalizer, bass boost and playback speed across sessions. */
object MusicAudioStore {
    private const val PREFS = "hampardeh_prefs"
    private const val KEY_EQ_ENABLED = "music_eq_enabled"
    private const val KEY_EQ_PRESET = "music_eq_preset"
    private const val KEY_EQ_BANDS = "music_eq_bands"
    private const val KEY_BASS = "music_bass_strength"
    private const val KEY_SPEED = "music_speed"

    private fun prefs(context: Context) =
        context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    fun load(context: Context): MusicAudioSettings {
        val p = prefs(context)
        val bands = runCatching {
            val arr = JSONArray(p.getString(KEY_EQ_BANDS, "[]") ?: "[]")
            (0 until arr.length()).map { arr.optInt(it, 0) }
        }.getOrDefault(emptyList())
        return MusicAudioSettings(
            eqEnabled = p.getBoolean(KEY_EQ_ENABLED, true),
            presetId = p.getString(KEY_EQ_PRESET, "flat") ?: "flat",
            bandLevels = bands,
            bassStrength = p.getInt(KEY_BASS, 0).coerceIn(0, 1000),
            speed = p.getFloat(KEY_SPEED, 1.0f).coerceIn(0.5f, 2.0f)
        )
    }

    fun save(context: Context, settings: MusicAudioSettings) {
        prefs(context).edit()
            .putBoolean(KEY_EQ_ENABLED, settings.eqEnabled)
            .putString(KEY_EQ_PRESET, settings.presetId)
            .putString(KEY_EQ_BANDS, JSONArray(settings.bandLevels).toString())
            .putInt(KEY_BASS, settings.bassStrength.coerceIn(0, 1000))
            .putFloat(KEY_SPEED, settings.speed.coerceIn(0.5f, 2.0f))
            .apply()
    }
}
