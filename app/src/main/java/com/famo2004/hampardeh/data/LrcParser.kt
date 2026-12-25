package com.famo2004.hampardeh.data

data class LrcLine(val timeMs: Long, val text: String)

/** Parses standard LRC lyrics: [mm:ss.xx], [mm:ss:xx] and multiple tags on one line. */
object LrcParser {
    private val tagRegex = Regex("\\[(\\d{1,3}):(\\d{1,2})(?:[.:](\\d{1,3}))?]")

    fun parse(raw: String?): List<LrcLine> {
        if (raw.isNullOrBlank()) return emptyList()
        val result = ArrayList<LrcLine>()
        val rows = raw.replace("\r\n", "\n").replace('\r', '\n').split('\n')
        for (line in rows) {
            val matches = tagRegex.findAll(line).toList()
            if (matches.isEmpty()) continue
            val text = tagRegex.replace(line, "").trim()
            for (m in matches) {
                val min = m.groupValues[1].toLongOrNull() ?: continue
                val sec = m.groupValues[2].toLongOrNull() ?: continue
                val frac = m.groupValues[3]
                val fracMs = when (frac.length) {
                    0 -> 0L
                    1 -> (frac.toLongOrNull() ?: 0L) * 100L
                    2 -> (frac.toLongOrNull() ?: 0L) * 10L
                    else -> frac.take(3).toLongOrNull() ?: 0L
                }
                result.add(LrcLine(min * 60_000L + sec * 1_000L + fracMs, text))
            }
        }
        return result.sortedBy { it.timeMs }
    }

    fun activeIndex(lines: List<LrcLine>, positionMs: Long): Int {
        if (lines.isEmpty()) return -1
        var found = -1
        for (i in lines.indices) {
            if (lines[i].timeMs <= positionMs) found = i else break
        }
        return found
    }
}
