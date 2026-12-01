package com.malt03.caretlauncher.search

import java.text.Normalizer as JavaNormalizer
import java.util.Locale

/**
 * Normalizes query strings and match targets (docs/spec.md 2.2): the key the learning records are
 * kept by. [SearchText] goes on from here to compare them.
 *
 * 1. Apostrophe variants become "'" (before NFKC, which would split "´" into a space and an accent)
 * 2. NFKC (full-width ASCII -> half-width, half-width kana -> full-width)
 * 3. Lower case
 * 4. Katakana (U+30A1..U+30F6) -> Hiragana
 */
object Normalizer {
    private const val KATAKANA_START = 0x30A1
    private const val KATAKANA_END = 0x30F6
    private const val KATAKANA_TO_HIRAGANA = 0x60

    /**
     * Characters typed for an apostrophe: ’ ‘ ʼ ʻ ` ´ and the Hebrew geresh (research/search-equivalents:
     * en, fr, uz, iw and others).
     */
    private const val APOSTROPHES = "’‘ʼʻ`´׳"

    fun normalize(text: String): String {
        val apostrophes = buildString(text.length) {
            for (ch in text) append(if (ch in APOSTROPHES) '\'' else ch)
        }
        val nfkc = JavaNormalizer.normalize(apostrophes, JavaNormalizer.Form.NFKC).lowercase(Locale.ROOT)
        val builder = StringBuilder(nfkc.length)
        for (ch in nfkc) builder.append(toHiragana(ch.code).toChar())
        return builder.toString()
    }

    /** A katakana letter's hiragana; any other code point as it is. */
    fun toHiragana(code: Int): Int =
        if (code in KATAKANA_START..KATAKANA_END) code - KATAKANA_TO_HIRAGANA else code
}
