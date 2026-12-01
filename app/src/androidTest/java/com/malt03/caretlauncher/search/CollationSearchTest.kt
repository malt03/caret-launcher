package com.malt03.caretlauncher.search

import android.icu.text.Collator
import android.icu.text.RuleBasedCollator
import android.icu.text.SearchIterator
import android.icu.text.StringSearch
import android.icu.util.ULocale
import android.os.SystemClock
import android.util.Log
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import java.text.StringCharacterIterator

/**
 * research/collation-search: how ICU's collation search (StringSearch at secondary strength, with
 * the pattern's base weights as wildcards) matches the queries the app search cares about, on the
 * device's own ICU. It prints every result (logcat tag "CollationSearch") and fails on the cases
 * whose result was decided (docs/spec.md 2.2 is not changed yet; this only checks ICU).
 */
@RunWith(AndroidJUnit4::class)
class CollationSearchTest {
    enum class Kind { NONE, SUBSTRING, PREFIX, EXACT }

    private class Case(val query: String, val text: String, val expected: Kind?, val note: String = "")

    private fun collator(locale: ULocale) =
        (Collator.getInstance(locale) as RuleBasedCollator).apply { strength = Collator.SECONDARY }

    private fun search(query: String, text: String, collator: RuleBasedCollator): Kind {
        val search = StringSearch(query, StringCharacterIterator(text), collator).apply {
            elementComparisonType = SearchIterator.ElementComparisonType.PATTERN_BASE_WEIGHT_IS_WILDCARD
        }
        val start = search.first()
        return when {
            start == SearchIterator.DONE -> Kind.NONE
            start > 0 -> Kind.SUBSTRING
            search.matchLength == text.length -> Kind.EXACT
            else -> Kind.PREFIX
        }
    }

    private val cases = listOf(
        // Voiced marks: one way, at any position.
        Case("は", "ばあ", Kind.PREFIX),
        Case("はあ", "ばあ", Kind.EXACT, "an equal-length match with the mark ignored"),
        Case("ば", "はあ", Kind.NONE),
        Case("ば", "ばあ", Kind.PREFIX),
        Case("は", "ぱ", Kind.EXACT, "an equal-length match with the mark ignored"),
        Case("ぱ", "ば", Kind.NONE),
        Case("ば", "ばあ", Kind.PREFIX, "decomposed query"),
        Case("ば", "ばあ", Kind.PREFIX, "decomposed text"),
        Case("ほ", "ぽけもん", Kind.PREFIX),
        // Hiragana, katakana and their widths: both ways.
        Case("あ", "アプリ", Kind.PREFIX),
        Case("ア", "あぷり", Kind.PREFIX),
        Case("ｱ", "アプリ", Kind.PREFIX, "half-width query"),
        Case("ｶﾞ", "ガイド", Kind.PREFIX, "half-width voiced"),
        Case("か", "ｶﾞｲﾄﾞ", Kind.PREFIX, "half-width voiced text"),
        Case("ぷ", "アプリ", Kind.SUBSTRING),
        Case("や", "ゃ", null, "small kana"),
        Case("ゃ", "や", null, "small kana"),
        // Long vowel and iteration marks, whose weights depend on the character before them.
        Case("らーめん", "ラーメン", Kind.EXACT),
        Case("らあめん", "ラーメン", null, "ー as the vowel it lengthens"),
        Case("らー", "らあめん", null),
        Case("いすず", "いすゞ", null, "iteration mark"),
        Case("こゝろ", "こころ", null),
        // Latin letters: accents one way, case both ways.
        Case("e", "è", Kind.EXACT),
        Case("é", "e", Kind.NONE),
        Case("resu", "Résumé", Kind.PREFIX),
        Case("cafe", "Café", Kind.EXACT),
        Case("café", "Cafe", Kind.NONE),
        Case("MAP", "Maps", Kind.PREFIX),
        Case("ｇｍａｉｌ", "Gmail", Kind.EXACT, "full-width query"),
        Case("a", "ä", null, "a letter of its own in Swedish"),
        Case("o", "ø", null, "a letter of its own in Danish"),
        Case("o", "ö", null),
        Case("ss", "ß", null),
        Case("l", "ł", null),
        Case("googlemaps", "Google Maps", null, "spaces"),
        Case("google maps", "Google Maps", Kind.EXACT),
        Case("gle ma", "Google Maps", Kind.SUBSTRING),
        // Other scripts.
        Case("가", "각", null, "a Hangul syllable being typed"),
        Case("ㄱ", "가", null, "a Hangul initial"),
        Case("कि", "किताब", Kind.PREFIX),
        Case("क", "किताब", null, "Devanagari without its vowel sign"),
        Case("ه", "هٰ", null),
        Case("ไ", "ไทย", null, "a Thai vowel written before its consonant"),
        Case("ไท", "ไทย", null),
        Case("вес", "весёлый", Kind.PREFIX),
        Case("ве", "вё", null),
        Case("и", "й", null, "a letter of its own in Russian"),
        Case("ang", "ẳng", null, "Vietnamese"),
    )

    /** The locales compared; the cases with an expected result must give it in the first two. */
    private val locales = listOf(ULocale.ROOT, ULocale.JAPANESE, ULocale.ENGLISH, ULocale("sv"),
        ULocale("da"), ULocale("de"), ULocale("ru"), ULocale("vi"), ULocale("ko"))

    @Test
    fun matches() {
        val collators = locales.map(::collator)
        val failures = mutableListOf<String>()
        Log.i(TAG, "| query | text | " + locales.joinToString(" | ") { it.toLanguageTag() } + " | expected | note |")
        for (case in cases) {
            val results = collators.map { search(case.query, case.text, it) }
            Log.i(TAG, "| ${case.query} | ${case.text} | ${results.joinToString(" | ")} | " +
                "${case.expected ?: ""} | ${case.note} |")
            if (case.expected != null) {
                results.take(2).forEachIndexed { i, result ->
                    if (result != case.expected) {
                        failures += "${locales[i].toLanguageTag()}: \"${case.query}\" in \"${case.text}\" " +
                            "is $result, not ${case.expected}"
                    }
                }
            }
        }
        failures.forEach { Log.e(TAG, it) }
        assertTrue(failures.joinToString("\n"), failures.isEmpty())
    }

    /** The search of one keystroke: a query against 300 apps' names and 300 search keywords. */
    @Test
    fun speed() {
        val collator = collator(ULocale.JAPANESE)
        val texts = (0 until 600).map { i ->
            listOf("Google マップ", "カメラ", "Résumé Builder", "らーめん", "Calculator", "ぱずる")[i % 6] + i
        }
        for (query in listOf("ま", "ca", "らーめ", "resume")) {
            repeat(2) { round ->
                var t = SystemClock.elapsedRealtimeNanos()
                val hits = texts.count { search(query, it, collator) != Kind.NONE }
                val fresh = SystemClock.elapsedRealtimeNanos() - t

                t = SystemClock.elapsedRealtimeNanos()
                // StringSearch takes no empty target.
                val reused = StringSearch(query, StringCharacterIterator(texts[0]), collator).apply {
                    elementComparisonType = SearchIterator.ElementComparisonType.PATTERN_BASE_WEIGHT_IS_WILDCARD
                }
                var reusedHits = 0
                for (text in texts) {
                    reused.target = StringCharacterIterator(text)
                    if (reused.first() != SearchIterator.DONE) reusedHits++
                }
                val reuse = SystemClock.elapsedRealtimeNanos() - t
                Log.i(TAG, "speed round $round \"$query\": ${texts.size} texts, $hits hits; " +
                    "new StringSearch each ${fresh / 1000} us, setTarget ${reuse / 1000} us ($reusedHits hits)")
            }
        }
    }

    private companion object {
        const val TAG = "CollationSearch"
    }
}
