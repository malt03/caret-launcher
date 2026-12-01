package com.malt03.caretlauncher.search

import java.text.Normalizer as JavaNormalizer

/**
 * A string to search or to search with, and how a query matches it (docs/spec.md 2.2, 2.3;
 * research/search-equivalents).
 *
 * The text is normalized ([Normalizer]), and then:
 * - zero-width characters, direction marks and the tatweel are removed, hyphens become "-" and
 *   every script's decimal digits become ASCII digits;
 * - per-language tables fold forms of one letter into one ([FOLDS], [SEQUENCE_FOLDS]);
 * - the text is split into letters ([Letter]): a letter keeps the marks that may be left out of the
 *   query ([isLooseMark]); a precomposed letter is split into its letter and such marks only when
 *   canonical decomposition starts with a letter, so that vowel signs that split into two vowel
 *   signs (Bengali ো, Kannada ೋ) stay whole;
 * - a few letters that do not decompose are their base letter with a mark of their own
 *   ([ONE_WAY_LETTERS]: "l" finds "ł", "や" finds "ゃ");
 * - Hangul is split into the keys that type it (2-beolsik), so that a syllable being typed is a
 *   prefix of the name.
 *
 * A query's letter matches a letter with the same base whose marks include the query's; the
 * name's apostrophes and hyphens may be left out of the query. A match is exact only when nothing
 * was left out; it starts at a letter (for Hangul, at a syllable).
 */
class SearchText private constructor(private val letters: List<Letter>) {
    enum class Match { EXACT, PREFIX, PARTIAL }

    /** A letter, its marks that may be left out of the query, and where a match may start. */
    private data class Letter(
        val base: Int,
        val marks: Set<Int> = emptySet(),
        /** An apostrophe or a hyphen, which the query may leave out. */
        val optional: Boolean = false,
        /** A match may start here: false within a Hangul syllable. */
        val start: Boolean = true,
    )

    val isEmpty: Boolean get() = letters.isEmpty()

    /** How [query] matches this text, or null when it does not. */
    fun match(query: SearchText): Match? {
        if (query.letters.isEmpty()) return null
        var best: Match? = null
        for (start in letters.indices) {
            if (!letters[start].start) continue
            val exact = matchAt(query.letters, start) ?: continue
            val match = when {
                start > 0 -> Match.PARTIAL
                exact -> Match.EXACT
                else -> Match.PREFIX
            }
            if (match == Match.EXACT) return match
            if (best == null || match.ordinal < best.ordinal) best = match
        }
        return best
    }

    /**
     * Whether [query] matches from [start], skipping the name's apostrophes and hyphens: null when
     * not, true when it covers the whole text with nothing left out.
     */
    private fun matchAt(query: List<Letter>, start: Int): Boolean? {
        var i = 0
        var j = start
        var leftOut = false
        while (i < query.size) {
            if (j >= letters.size) return null
            val q = query[i]
            val t = letters[j]
            if (q.base == t.base && t.marks.containsAll(q.marks)) {
                if (t.marks.size != q.marks.size) leftOut = true
                i++
                j++
            } else if (t.optional) {
                leftOut = true
                j++
            } else {
                return null
            }
        }
        return !leftOut && start == 0 && j == letters.size
    }

    companion object {
        fun of(text: String): SearchText = SearchText(letters(prepare(Normalizer.normalize(text))))

        private const val APOSTROPHE = '\''.code
        private const val HYPHEN = '-'.code

        /** Removed on both sides: zero-width characters, direction marks and the Arabic tatweel. */
        private val REMOVED = setOf(
            0x200B, 0x200C, 0x200D, 0x2060, 0xFEFF, 0x200E, 0x200F, 0x061C,
            0x202A, 0x202B, 0x202C, 0x202D, 0x202E, 0x2066, 0x2067, 0x2068, 0x2069, 0x0640,
        )

        /** Hyphens (NFKC already makes U+2011 U+2010) and the Hebrew maqaf. */
        private val HYPHENS = setOf(0x2010, 0x2011, 0x05BE)

        /** Code point sequences folded on both sides. */
        private val SEQUENCE_FOLDS = listOf(
            "်္" to "်", // my: kinzi
            "္" to "်", // my: a stacked consonant is the consonant with an asat
            "եւ" to "եվ", // hy: եւ is եվ
        )

        /** Code points folded into others on both sides. */
        private val FOLDS: Map<Int, String> = buildMap {
            fun put(from: Int, to: Int) = put(from, String(Character.toChars(to)))
            put(0x03C2, 0x03C3) // el: final sigma
            for ((f, r) in listOf(0x05DA to 0x05DB, 0x05DD to 0x05DE, 0x05DF to 0x05E0, 0x05E3 to 0x05E4, 0x05E5 to 0x05E6)) {
                put(f, r) // iw: final forms
            }
            put(0x015F, 0x0219) // ro: s, t with a cedilla are with a comma below
            put(0x0163, 0x021B)
            put(0x00DF, "ss") // de
            put(0x0153, "oe") // fr: œ
            put(0x0451, 0x0435) // ru, be: ё is е
            for (alef in listOf(0x0623, 0x0625, 0x0622, 0x0671)) put(alef, 0x0627) // ar: alef forms
            put(0x0649, 0x06CC) // ar, fa, ur: yeh forms
            put(0x064A, 0x06CC)
            put(0x0643, 0x06A9) // kaf
            for (heh in listOf(0x0629, 0x06C3, 0x06C1, 0x06D5)) put(heh, 0x0647) // teh marbuta, heh goal, ae
            put(0x09F0, 0x09B0) // as: ৰ is র
            put(0x09CE, "ত্") // bn: khanda ta
            put(0x0A8D, 0x0A8F) // gu: candra vowels
            put(0x0AC5, 0x0AC7)
            put(0x0A91, 0x0A93)
            put(0x0AC9, 0x0ACB)
            put(0x0972, "अॅ") // mr: ॲ
            for ((letter, parts) in listOf( // pa: vowel letters are a carrier with a vowel sign
                0x0A06 to "ਅਾ", 0x0A07 to "ੲਿ", 0x0A08 to "ੲੀ",
                0x0A09 to "ੳੁ", 0x0A0A to "ੳੂ", 0x0A0F to "ੲੇ",
                0x0A10 to "ਅੈ", 0x0A13 to "ੳੋ", 0x0A14 to "ਅੌ",
            )) put(letter, parts)
            for ((chillu, consonant) in listOf( // ml: atomic chillus
                0x0D7A to 0x0D23, 0x0D7B to 0x0D28, 0x0D7C to 0x0D30, 0x0D7D to 0x0D32, 0x0D7E to 0x0D33, 0x0D7F to 0x0D15,
            )) put(chillu, String(intArrayOf(consonant, 0x0D4D), 0, 2))
            put(0x0D4C, 0x0D57) // ml: au
            put(0x0BCC, "ெள") // ta: ௌ, ஔ and ௗ are written with ள
            put(0x0B94, "ஒள")
            put(0x0BD7, 0x0BB3)
            put(0x0BB6, 0x0BB8) // ta: ஶ is ஸ
            put(0x0EBC, 0x0EA5) // lo: subscript lo
            put(0x81FA, 0x53F0) // zh-rTW: 臺 is 台
            // am: letters of the same sound; in the ሀ and አ families the 4th order is the 1st.
            for (order in 0..6) {
                put(0x1210 + order, 0x1200 + order)
                put(0x1280 + order, 0x1200 + order)
                put(0x1220 + order, 0x1230 + order)
                put(0x12D0 + order, 0x12A0 + order)
                put(0x1340 + order, 0x1338 + order)
            }
            put(0x1203, 0x1200)
            put(0x1213, 0x1200)
            put(0x1283, 0x1200)
            put(0x12A3, 0x12A0)
            put(0x12D3, 0x12A0)
        }

        /** Letters found from the letter typed in their place, one way: the letter and its own mark. */
        private val ONE_WAY_LETTERS: Map<Int, Int> = mapOf(
            0x0142 to 'l'.code, // pl: ł
            0x0111 to 'd'.code, // hr, bs, sr, vi: đ
            0x00F0 to 'd'.code, // is: ð
            0x0131 to 'i'.code, // tr, az: ı
            0x0259 to 'e'.code, // az: ə
            0x00F8 to 'o'.code, // da, nb: ø
            0x06A4 to 0x0641, // ar: ڤ from ف
            0x0491 to 0x0433, // uk: ґ from г
            0x04D9 to 0x0430, // kk: ә
            0x0493 to 0x0433, // kk: ғ
            0x049B to 0x043A, // kk: қ
            0x04A3 to 0x043D, // kk, ky: ң
            0x04E9 to 0x043E, // kk, ky, mn: ө
            0x04B1 to 0x0443, // kk: ұ
            0x04AF to 0x0443, // kk, ky, mn: ү
            0x04BB to 0x0445, // kk: һ
            // ja: small kana from full-size ones
            0x3041 to 0x3042, 0x3043 to 0x3044, 0x3045 to 0x3046, 0x3047 to 0x3048, 0x3049 to 0x304A,
            0x3063 to 0x3064, 0x3083 to 0x3084, 0x3085 to 0x3086, 0x3087 to 0x3088, 0x308E to 0x308F,
            0x3095 to 0x304B, 0x3096 to 0x3051,
        )

        /**
         * The marks that some letter's canonical decomposition splits off it (Unicode 16; checked
         * by SearchTextTest): accents, the voiced kana marks, the nukta, some Hebrew points.
         */
        internal val DECOMPOSITION_MARKS = setOf(
            0x0300, 0x0301, 0x0302, 0x0303, 0x0304, 0x0306, 0x0307, 0x0308, 0x0309, 0x030A, 0x030B,
            0x030C, 0x030F, 0x0311, 0x0313, 0x0314, 0x031B, 0x0323, 0x0324, 0x0325, 0x0326, 0x0327,
            0x0328, 0x032D, 0x032E, 0x0330, 0x0331, 0x0342, 0x0345, 0x05B4, 0x05B7, 0x05B8, 0x05B9,
            0x05BC, 0x05BF, 0x05C1, 0x05C2, 0x0653, 0x0654, 0x0655, 0x093C, 0x09BC, 0x0A3C, 0x0B3C,
            0x0BD7, 0x0FB5, 0x0FB7, 0x102E, 0x1B35, 0x3099, 0x309A, 0x110BA, 0x113BB, 0x113C2, 0x113C9,
        )

        /** The nukta of the Indic scripts that no letter decomposes into (gu, te, kn). */
        private val NUKTAS = setOf(0x0ABC, 0x0C3C, 0x0CBC)

        /** A mark the query may leave out, when it follows a letter. */
        private fun isLooseMark(code: Int): Boolean =
            code in DECOMPOSITION_MARKS || code in NUKTAS ||
                code in 0x064B..0x065F || code == 0x0670 || // ar: harakat
                (code in 0x0591..0x05C7 && Character.getType(code) == Character.NON_SPACING_MARK.toInt()) // iw

        private fun isGreek(code: Int) = code in 0x0370..0x03FF || code in 0x1F00..0x1FFF

        /** The steps on the normalized text before it is split into letters. */
        private fun prepare(normalized: String): String {
            val out = StringBuilder(normalized.length)
            var i = 0
            while (i < normalized.length) {
                val code = normalized.codePointAt(i)
                i += Character.charCount(code)
                when {
                    code in REMOVED -> Unit
                    code in HYPHENS -> out.append('-')
                    Character.getType(code) == Character.DECIMAL_DIGIT_NUMBER.toInt() ->
                        out.append('0' + Character.digit(code, 10))
                    else -> {
                        val fold = FOLDS[code]
                        if (fold != null) out.append(fold) else out.appendCodePoint(code)
                    }
                }
            }
            var text = out.toString()
            for ((from, to) in SEQUENCE_FOLDS) text = text.replace(from, to)
            // ml: a chillu before a virama (ൻ്റ) leaves two viramas.
            return text.replace("്്", "്")
        }

        private fun letters(text: String): List<Letter> {
            val letters = ArrayList<Letter>(text.length)
            var i = 0
            while (i < text.length) {
                val code = text.codePointAt(i)
                i += Character.charCount(code)
                if (Hangul.addKeys(code, letters)) continue
                val parts = JavaNormalizer.normalize(String(Character.toChars(code)), JavaNormalizer.Form.NFD)
                    .codePoints().toArray()
                if (parts.size > 1 && Character.isLetter(parts[0])) {
                    letters += letter(parts[0], parts.drop(1).toSet())
                } else if (parts.size == 1 && isLooseMark(code) && letters.isNotEmpty() &&
                    Character.isLetter(letters.last().base) && letters.last().start
                ) {
                    val last = letters.removeAt(letters.size - 1)
                    letters += letter(last.base, last.marks + code)
                } else if (code == APOSTROPHE || code == HYPHEN) {
                    letters += Letter(code, optional = true)
                } else {
                    letters += letter(code, emptySet())
                }
            }
            return letters
        }

        /** A letter with its marks, after the folds that apply to a decomposed letter. */
        private fun letter(decomposedBase: Int, decomposedMarks: Set<Int>): Letter {
            var base = Normalizer.toHiragana(decomposedBase) // ja: ヷ..ヺ decompose into katakana
            FOLDS[base]?.let { if (it.codePointCount(0, it.length) == 1) base = it.codePointAt(0) }
            var marks = decomposedMarks
            if (isGreek(base)) marks = marks - 0x0301 // el: the tonos is left out on both sides
            if (base == 'i'.code) marks = marks - 0x0307 // tr, az: İ lowercases to i with a dot above
            ONE_WAY_LETTERS[base]?.let {
                marks = marks + (-base)
                base = it
            }
            return Letter(base, marks)
        }
    }

    /** Hangul as the 2-beolsik keys that type it: initial consonants and simple vowels. */
    private object Hangul {
        private const val SYLLABLE_START = 0xAC00
        private const val SYLLABLE_END = 0xD7A3
        private const val INITIAL = 0x1100
        private const val VOWEL = 0x1161
        private const val FINAL = 0x11A7

        /** The vowels typed with two keys (by index from U+1161). */
        private val COMPOUND_VOWELS = mapOf(
            9 to intArrayOf(8, 0), 10 to intArrayOf(8, 1), 11 to intArrayOf(8, 20), 14 to intArrayOf(13, 4),
            15 to intArrayOf(13, 5), 16 to intArrayOf(13, 20), 19 to intArrayOf(18, 20),
        )

        /** Each final consonant (by index from U+11A7) as the initial consonants of its keys. */
        private val FINAL_KEYS = arrayOf(
            intArrayOf(), intArrayOf(0), intArrayOf(1), intArrayOf(0, 9), intArrayOf(2), intArrayOf(2, 12),
            intArrayOf(2, 18), intArrayOf(3), intArrayOf(5), intArrayOf(5, 0), intArrayOf(5, 6), intArrayOf(5, 7),
            intArrayOf(5, 9), intArrayOf(5, 16), intArrayOf(5, 17), intArrayOf(5, 18), intArrayOf(6), intArrayOf(7),
            intArrayOf(7, 9), intArrayOf(9), intArrayOf(10), intArrayOf(11), intArrayOf(12), intArrayOf(14),
            intArrayOf(15), intArrayOf(16), intArrayOf(17), intArrayOf(18),
        )

        /** Adds the keys of [code] if it is Hangul; false if it is not. */
        fun addKeys(code: Int, out: MutableList<Letter>): Boolean {
            val keys = ArrayList<Int>(6)
            when (code) {
                in SYLLABLE_START..SYLLABLE_END -> {
                    val index = code - SYLLABLE_START
                    keys += INITIAL + index / (21 * 28)
                    addVowel(index % (21 * 28) / 28, keys)
                    addFinal(index % 28, keys)
                }
                in INITIAL..INITIAL + 18 -> keys += code
                in VOWEL..VOWEL + 20 -> addVowel(code - VOWEL, keys)
                in FINAL + 1..FINAL + 27 -> addFinal(code - FINAL, keys)
                else -> return false
            }
            keys.forEachIndexed { i, key -> out += Letter(key, start = i == 0) }
            return true
        }

        private fun addVowel(index: Int, keys: MutableList<Int>) {
            val parts = COMPOUND_VOWELS[index]
            if (parts == null) keys += VOWEL + index else parts.forEach { keys += VOWEL + it }
        }

        private fun addFinal(index: Int, keys: MutableList<Int>) = FINAL_KEYS[index].forEach { keys += INITIAL + it }
    }
}
