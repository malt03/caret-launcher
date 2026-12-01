package com.malt03.caretlauncher.search

import com.malt03.caretlauncher.search.SearchText.Match
import com.malt03.caretlauncher.search.SearchText.Match.EXACT
import com.malt03.caretlauncher.search.SearchText.Match.PARTIAL
import com.malt03.caretlauncher.search.SearchText.Match.PREFIX
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * How a query matches a string (docs/spec.md 2.2, 2.3; research/search-equivalents, where each
 * language's subagent asked for and reviewed these rows: the `reviewed` methods are their rows).
 */
class SearchTextTest {
    /** Checks every (query, text, expected match) row and reports all the rows that differ. */
    private fun check(vararg rows: Triple<String, String, Match?>) {
        val failures = rows.mapNotNull { (query, text, expected) ->
            val actual = SearchText.of(text).match(SearchText.of(query))
            if (actual == expected) null else "\"$query\" in \"$text\": $actual, expected $expected"
        }
        assertTrue(failures.joinToString("\n"), failures.isEmpty())
    }

    private infix fun Pair<String, String>.gives(match: Match?) = Triple(first, second, match)

    /** The marks split off a letter are those Unicode's canonical decompositions give. */
    @Test
    fun decompositionMarksAreUnicodes() {
        val missing = (0..0x10FFFF).filter { it !in 0xD800..0xDFFF }.flatMap { code ->
            val parts = java.text.Normalizer.normalize(String(Character.toChars(code)), java.text.Normalizer.Form.NFD)
                .codePoints().toArray()
            if (parts.size > 1 && Character.isLetter(parts[0])) parts.drop(1) else emptyList()
        }.filter { Character.getType(it) == Character.NON_SPACING_MARK.toInt() && it !in SearchText.DECOMPOSITION_MARKS }
        assertTrue(missing.distinct().joinToString { "U+%04X".format(it) }, missing.isEmpty())
    }

    // General rules.

    @Test
    fun plainStrings() = check(
        ("は" to "は") gives EXACT,
        ("google maps" to "Google Maps") gives EXACT,
        ("ma" to "Maps") gives PREFIX,
        ("ma" to "Gmail") gives PARTIAL,
        ("zz" to "Gmail") gives null,
        ("mapsx" to "Maps") gives null,
    )

    @Test
    fun voicedMarksMatchOneWay() = check(
        ("は" to "ばあ") gives PREFIX,
        ("は" to "ぱん") gives PREFIX,
        ("ほ" to "ぽけもん") gives PREFIX,
        ("ば" to "ばあ") gives PREFIX,
        ("ば" to "はあ") gives null,
        ("ぱ" to "ばあ") gives null,
        ("ば" to "ぱあ") gives null,
    )

    @Test
    fun voicedMarksMatchAtAnyPosition() = check(
        ("はあ" to "ばあ") gives PREFIX,
        ("かき" to "がぎごげ") gives PREFIX,
        ("けもん" to "ぽけもん") gives PARTIAL,
        ("へあ" to "すーぱーべあ") gives PARTIAL,
        ("はば" to "ばば") gives PREFIX,
        ("ばは" to "ばば") gives PREFIX,
        ("ばば" to "ばは") gives null,
    )

    /** "は" in "ぱ" is as long as the text but not the same: the query may go on to "ぱ". */
    @Test
    fun aMatchWithSomethingLeftOutIsNotExact() = check(
        ("は" to "ぱ") gives PREFIX,
        ("はす" to "バス") gives PREFIX,
        ("e" to "è") gives PREFIX,
        ("cafe" to "Café") gives PREFIX,
        ("ぱ" to "ぱ") gives EXACT,
        ("café" to "Café") gives EXACT,
        ("mpesa" to "M-PESA") gives PREFIX,
    )

    /** A partial match is looked for at each place the letters are, not only the first one. */
    @Test
    fun aPartialMatchTriesEachPlace() = check(
        ("ば" to "はば") gives PARTIAL,
        ("ばあ" to "はあばあ") gives PARTIAL,
        ("é" to "eé") gives PARTIAL,
    )

    @Test
    fun precomposedAndDecomposedLettersAreTheSame() = check(
        ("ば" to "ばあ") gives PREFIX,
        ("ば" to "ばあ") gives PREFIX,
        ("ばあ" to "ばあ") gives EXACT,
        ("é" to "é") gives EXACT,
        ("é" to "é") gives EXACT,
    )

    /** The katakana-to-hiragana step stays, and works with the marks. */
    @Test
    fun kanaTypeAndWidthMatchBothWays() = check(
        ("あ" to "アプリ") gives PREFIX,
        ("ア" to "あぷり") gives PREFIX,
        ("ｱ" to "アプリ") gives PREFIX,
        ("は" to "バス") gives PREFIX,
        ("ハ" to "ぱん") gives PREFIX,
        ("ﾊﾞ" to "ばす") gives PREFIX,
        ("ば" to "ﾊｽ") gives null,
        ("う" to "ヴァイオリン") gives PREFIX,
        ("ゔ" to "ヴァイオリン") gives PREFIX,
        ("ゔ" to "ウ") gives null,
    )

    @Test
    fun accentsMatchOneWay() = check(
        ("e" to "è") gives PREFIX,
        ("é" to "e") gives null,
        ("é" to "è") gives null,
        ("resu" to "Résumé") gives PREFIX,
        ("resume" to "Résumé") gives PREFIX,
        ("résumé" to "Résumé") gives EXACT,
        ("sume" to "Résumé") gives PARTIAL,
        ("café" to "Cafe") gives null,
        ("RÉSU" to "résumé") gives PREFIX,
    )

    /** A letter with two marks (Vietnamese ệ: e, dot below, circumflex) is found by either one. */
    @Test
    fun aQuerysMarksNeedOnlyBeAmongTheTexts() = check(
        ("e" to "ệ") gives PREFIX,
        ("ê" to "ệ") gives PREFIX,
        ("ẹ" to "ệ") gives PREFIX,
        ("ệ" to "ệ") gives EXACT,
        ("ệ" to "ê") gives null,
        ("tieng" to "Tiếng Việt") gives PREFIX,
        ("viet" to "Tiếng Việt") gives PARTIAL,
    )

    /**
     * Letters that canonical decomposition splits are found without their marks, even where the
     * language counts them as letters of their own.
     */
    @Test
    fun decomposableLettersOfOtherLanguages() = check(
        ("е" to "ёлка") gives PREFIX,
        ("и" to "йогурт") gives PREFIX,
        ("a" to "åka") gives PREFIX,
        ("o" to "öl") gives PREFIX,
        ("ё" to "елка") gives PREFIX,
    )

    /** Letters that neither decompose nor have a table entry stay letters of their own. */
    @Test
    fun otherUndecomposableLettersAreNotChanged() = check(
        ("o" to "ø") gives PREFIX, // da, nb: one way
        ("ae" to "æ") gives null,
        ("oe" to "œ") gives EXACT, // fr: œ is oe
        ("th" to "þ") gives null,
    )

    /**
     * Only a mark that Unicode splits off a *letter* is matched one way. Vowel signs that split
     * into two vowel signs stay whole, so that one vowel does not find another.
     */
    @Test
    fun vowelSignsThatSplitIntoVowelSignsStayWhole() = check(
        ("ফে" to "ফোন") gives null, // bn: e does not find o
        ("ফো" to "ফোন") gives PREFIX,
        ("ଫେ" to "ଫୋନ") gives null, // or
        ("కె" to "కై") gives null, // te
        ("ಫೆ" to "ಫೋನ್") gives null, // kn
        ("ಿ" to "ೀ") gives null, // kn: i does not find ii
        ("കെ" to "കൊ") gives null, // ml
        ("කෙ" to "කො") gives null, // si
        ("கெ" to "கொ") gives null, // ta
        ("ஒ" to "ஔ") gives PREFIX, // ta: the independent vowel splits off a letter
    )

    /** Marks that no letter decomposes into stay plain characters (Thai, Lao, Devanagari). */
    @Test
    fun marksTypedAsCharactersMatchAsBefore() = check(
        ("ไ" to "ไทย") gives PREFIX,
        ("ท" to "ท่า") gives PREFIX,
        ("ท่" to "ทา") gives null,
        ("กน" to "กิน") gives null,
        ("ทา" to "ทำ") gives null,
        ("ຄາ" to "ຄຳ") gives null, // lo
        ("क" to "किताब") gives PREFIX,
        ("कि" to "किताब") gives PREFIX,
        ("कि" to "कताब") gives null,
        ("कष" to "क्ष") gives null,
    )

    /** Zero-width characters are not typed, so they are left out on both sides. */
    @Test
    fun zeroWidthCharactersAreIgnored() = check(
        ("సెట్టింగ్లు" to "సెట్టింగ్\u200Cలు") gives EXACT, // te: ZWNJ
        ("ಸೆಟ್ಟಿಂಗ್ಗಳು" to "ಸೆಟ್ಟಿಂಗ್\u200Cಗಳು") gives EXACT, // kn: ZWNJ
        ("دیجیکالا" to "دیجی\u200Cکالا") gives EXACT, // fa: ZWNJ
        ("ເອົາອອກ" to "ເອົາ\u200Bອອກ") gives EXACT, // lo: zero-width space
        ("ශ්\u200Dරී" to "ශ්රී") gives EXACT, // si: ZWJ
        ("a\uFEFFb" to "ab") gives EXACT,
    )

    @Test
    fun apostrophesAreOneCharacter() = check(
        ("foto's" to "Foto’s") gives EXACT,
        ("foto’s" to "Foto's") gives EXACT,
        ("o'zbekiston" to "Oʻzbekiston") gives EXACT, // uz: U+02BB
        ("ma'lumot" to "Maʼlumot") gives EXACT, // uz: U+02BC
        ("l'equipe" to "L’Équipe") gives PREFIX, // fr
        ("l'équipe" to "L’Équipe") gives EXACT,
    )

    /** The name's apostrophes and hyphens may be left out of the query, not the other way. */
    @Test
    fun apostrophesAndHyphensMayBeLeftOut() = check(
        ("fotos" to "Foto's") gives PREFIX,
        ("mcdonalds" to "McDonald’s") gives PREFIX, // en
        ("quran" to "Al-Qur'an") gives PARTIAL, // in
        ("alquran" to "Al-Qur'an") gives PREFIX,
        ("mpesa" to "M-PESA") gives PREFIX, // sw
        ("m-pesa" to "M‐PESA") gives EXACT, // U+2010
        ("efatura" to "e-Fatura") gives PREFIX,
        ("ozbekiston" to "Oʻzbekiston") gives PREFIX, // uz
        ("foto's" to "Fotos") gives null,
        ("google maps" to "Google-Maps") gives null, // spaces are not hyphens
    )

    @Test
    fun digitsOfEveryScriptAreAscii() = check(
        ("۱۲۳" to "123") gives EXACT, // fa
        ("123" to "١٢٣") gives EXACT, // ar
        ("١٢" to "۱۲۳") gives PREFIX,
        ("१२" to "12") gives EXACT, // hi
        ("๑" to "1") gives EXACT, // th
    )

    // Per language (research/search-equivalents/<language>.md).

    /** ja: a full-size kana finds the small one, as a voiced mark is found without it. */
    @Test
    fun jaSmallKana() = check(
        ("きやんでぃ" to "キャンディ") gives PREFIX,
        ("きゃんでい" to "キャンディ") gives PREFIX,
        ("きゃんでぃ" to "キャンディ") gives EXACT,
        ("ふおと" to "フォト") gives PREFIX,
        ("きつね" to "きっね") gives PREFIX,
        ("か" to "ヵ") gives PREFIX,
        ("きゃの" to "キヤノン") gives null,
    )

    /** ko: Hangul matches by the keys that type it (2-beolsik), so a syllable being typed finds the name. */
    @Test
    fun koSyllablesBeingTyped() = check(
        ("ㅋ" to "카카오톡") gives PREFIX,
        ("카" to "카카오톡") gives PREFIX,
        ("캌" to "카카오톡") gives PREFIX, // the final ㅋ is the next syllable's initial
        ("카카" to "카카오톡") gives PREFIX,
        ("카캉" to "카카오톡") gives PREFIX,
        ("카카오톡" to "카카오톡") gives EXACT,
        ("오" to "와이파이") gives PREFIX, // ㅘ is typed ㅗ, ㅏ
        ("닭" to "달걀") gives PREFIX, // ㄺ is typed ㄹ, ㄱ
        ("앉" to "안주") gives PREFIX, // ㄵ is typed ㄴ, ㅈ
        ("가" to "각") gives PREFIX,
        ("각" to "가게") gives PREFIX,
        ("가나" to "간") gives null,
        ("방" to "가방") gives PARTIAL,
        ("ㅂ" to "가방") gives PARTIAL,
        ("ㅏ" to "가방") gives null, // a match starts at a syllable
        ("ㅇ" to "강") gives null,
    )

    /** pl: "l" finds "ł", which does not decompose. */
    @Test
    fun plStrokeL() = check(
        ("lodz" to "Łódź") gives PREFIX,
        ("tlumacz" to "Tłumacz") gives PREFIX,
        ("tłumacz" to "Tłumacz") gives EXACT,
        ("ł" to "l") gives null,
    )

    /** hr, bs, sr (Latin), vi: "d" finds "đ", which does not decompose. */
    @Test
    fun hrBsSrViStrokeD() = check(
        ("gradani" to "e-Građani") gives PARTIAL,
        ("egradani" to "e-Građani") gives PREFIX,
        ("dakovo" to "Đakovo") gives PREFIX,
        ("đakovo" to "Đakovo") gives EXACT,
        ("đ" to "d") gives null,
        ("dien thoai" to "Điện thoại") gives PREFIX, // vi
        ("diê" to "Điện thoại") gives PREFIX,
    )

    /** tr, az: "i" finds "ı" and "e" finds "ə"; "İ" lowercases to "i" with a dot that is left out. */
    @Test
    fun trAzDotlessIAndSchwa() = check(
        ("hatirlatici" to "Hatırlatıcı") gives PREFIX,
        ("baki" to "Bakı") gives PREFIX, // az
        ("xidmet" to "Xidmət") gives PREFIX, // az
        ("xidmət" to "Xidmət") gives EXACT,
        ("ı" to "i") gives null,
        ("iş" to "İşCep") gives PREFIX,
        ("bim" to "BİM") gives EXACT, // the dot of İ is left out on both sides
        ("artı" to "ARTI") gives null, // capitals lose the dotlessness; not handled
    )

    /** kk, ky, mn: a Russian letter finds the letter of their own that is typed in its place. */
    @Test
    fun kkKyCyrillicLetters() = check(
        ("сагат" to "Сағат") gives PREFIX, // kk ғ
        ("кун" to "Күнтізбе") gives PREFIX, // kk ү
        ("кунтизбе" to "Күнтізбе") gives null, // и does not find і, a Ukrainian and Belarusian letter too
        ("кала" to "Қала") gives PREFIX, // kk қ
        ("ан" to "Әнұран") gives PREFIX, // kk ә
        ("жихаз" to "Жиһаз") gives PREFIX, // kk һ
        ("суроттор" to "Сүрөттөр") gives PREFIX, // ky ө ү
        ("жондоолор" to "Жөндөөлөр") gives PREFIX, // ky
        ("жаны" to "Жаңылыктар") gives PREFIX, // ky ң
        ("ө" to "о") gives null,
    )

    /** ar, fa, ur: forms of one letter are one letter; the harakat are left out of the query. */
    @Test
    fun arFaUrArabicScript() = check(
        ("اذكار" to "أذكار") gives EXACT, // ar: alef with hamza
        ("أذكار" to "اذكار") gives EXACT,
        ("الاسلام" to "الإسلام") gives EXACT,
        ("القران" to "القرآن") gives EXACT, // alef with madda
        ("الساعه" to "الساعة") gives EXACT, // ar: teh marbuta
        ("صحتي" to "صحتى") gives EXACT, // ar: alef maksura
        ("كتاب" to "کتاب") gives EXACT, // fa, ur: kaf
        ("یک" to "يک") gives EXACT, // fa: yeh
        ("ی" to "ئ") gives PREFIX, // yeh with hamza splits into Arabic yeh, which is Farsi yeh
        ("ہ" to "ه") gives EXACT, // ur: heh goal
        ("ه" to "ھ") gives null, // ur: do-chashmi heh stays a letter of its own
        ("محمد" to "مُحَمَّد") gives PREFIX, // harakat
        ("مُحَمَّد" to "محمد") gives null,
    )

    /** el: final sigma is sigma, and the tonos is left out on both sides. */
    @Test
    fun elSigmaAndTonos() = check(
        ("ασ" to "Ας") gives EXACT,
        ("χαρτες" to "ΧΑΡΤΕΣ") gives EXACT,
        ("χαρτεσ" to "Χάρτες") gives EXACT,
        ("καθημερινή" to "ΚΑΘΗΜΕΡΙΝΗ") gives EXACT,
        ("καθημερινη" to "Καθημερινή") gives EXACT,
        ("ι" to "ϊ") gives PREFIX, // the dialytika is matched one way
        ("ϊ" to "ι") gives null,
    )

    /** iw: final forms are the regular letters; the points that letters decompose into are left out. */
    @Test
    fun iwFinalFormsAndPoints() = check(
        ("שעון" to "שעונים") gives PREFIX,
        ("וואטסאפ" to "וואטסאף") gives EXACT,
        ("ך" to "כ") gives EXACT,
        ("ם" to "מ") gives EXACT,
        ("ץ" to "צ") gives EXACT,
        ("שבת" to "שַׁבָּת") gives PREFIX,
    )

    /** ro: s and t with a cedilla are the same letters as with a comma below. */
    @Test
    fun roCommaAndCedilla() = check(
        ("știri" to "Ştiri") gives EXACT,
        ("ştiri" to "Știri") gives EXACT,
        ("țara" to "Ţara") gives EXACT,
        ("stiri" to "Știri") gives PREFIX,
    )

    /** de: "ß" is "ss". */
    @Test
    fun deSharpS() = check(
        ("fussball" to "Fußball") gives EXACT,
        ("fußball" to "FUSSBALL") gives EXACT,
        ("strasse" to "Straße") gives EXACT,
    )

    /** as: the Assamese ra is the Bengali ra. */
    @Test
    fun asRa() = check(
        ("ৰ" to "র") gives EXACT,
        ("ঘৰ" to "ঘর") gives EXACT,
    )

    /** gu: the candra vowels are the plain vowels. */
    @Test
    fun guCandraVowels() = check(
        ("એપ" to "ઍપ") gives EXACT,
        ("કેમેરા" to "કૅમેરા") gives EXACT,
        ("ડોક્ટર" to "ડૉક્ટર") gives EXACT,
        ("ઓફિસ" to "ઑફિસ") gives EXACT,
    )

    /** mr: ॲ is अ with the candra sign, with or without a ZWJ. */
    @Test
    fun mrCandraA() = check(
        ("अॅप" to "ॲप") gives EXACT,
        ("अ\u200Dॅप" to "ॲप") gives EXACT,
        ("ॲप" to "अॅप") gives EXACT,
    )

    /** hi: the nukta is left out of the query, whether the letter is precomposed or not. */
    @Test
    fun hiNukta() = check(
        ("फोन" to "फ़ोन") gives PREFIX,
        ("फोन" to "फ़ोन") gives PREFIX, // precomposed फ़
        ("फ़ोन" to "फोन") gives null,
        ("क़" to "क़") gives EXACT,
    )

    /** pa: a vowel letter is its carrier with the vowel sign. */
    @Test
    fun paVowelLetters() = check(
        ("ਅਾ" to "ਆ") gives EXACT,
        ("ੲਿ" to "ਇ") gives EXACT,
        ("ੳੁ" to "ਉ") gives EXACT,
        ("ਅ" to "ਆਪ") gives PREFIX,
        ("ਸ" to "ਸ਼") gives PREFIX, // the nukta, one way
    )

    /** ml: an atomic chillu is the consonant with a virama (and the ZWJ of the old form). */
    @Test
    fun mlChillus() = check(
        ("ഫോണ്" to "ഫോൺ") gives EXACT,
        ("ഫോണ്\u200D" to "ഫോൺ") gives EXACT,
        ("ഫോൺ" to "ഫോണ്") gives EXACT,
        ("എന്റെ" to "എൻ്റെ") gives EXACT,
    )

    /** lo: subscript lo is lo. */
    @Test
    fun loSubscriptLo() = check(
        ("ດາວໂຫລດ" to "ດາວໂຫຼດ") gives EXACT,
        ("ດາວໂຫຼດ" to "ດາວໂຫລດ") gives EXACT,
    )

    /** my: a stacked consonant is the consonant with an asat. */
    @Test
    fun myStackedConsonants() = check(
        ("ပြက်ခဒိန်" to "ပြက္ခဒိန်") gives EXACT,
        ("မင်ဂလာ" to "မင်္ဂလာ") gives EXACT,
        ("ဥ" to "ဦ") gives PREFIX,
    )

    /** am: letters of the same sound are one letter. */
    @Test
    fun amHomophoneLetters() = check(
        ("ሰአት" to "ሰዓት") gives EXACT,
        ("መጽሐፍ" to "መፅሀፍ") gives EXACT,
        ("ሀበሻ" to "ሐበሻ") gives EXACT,
        ("ሰላም" to "ሠላም") gives EXACT,
        ("ጸሎት" to "ፀሎት") gives EXACT,
        ("ኃይል" to "ሀይል") gives EXACT,
        ("ሰ" to "ሸ") gives null,
    )

    /** zh-rTW: 臺 is 台. */
    @Test
    fun zhTwTai() = check(
        ("台北通" to "臺北通") gives EXACT,
        ("臺灣" to "台灣") gives EXACT,
    )

    // Rows the reviewers added (research/search-equivalents/reviews).

    /** research/search-equivalents/reviews/am.md */
    @Test
    fun reviewedAm() = check(
        ("መልእክቶች" to "መልዕክቶች") gives EXACT,
        ("መልእክ" to "መልዕክቶች") gives PREFIX,
        ("ሃገር" to "ሀገር") gives EXACT,
        ("አለም" to "ዓለም") gives EXACT,
        ("ፀሐይ" to "ጸሀይ") gives EXACT,
        ("ሱ" to "ሡ") gives EXACT,
        ("ሁ" to "ኁ") gives EXACT,
        ("ሁ" to "ሀ") gives null,
        ("ሳ" to "ሰ") gives null,
        ("ጻ" to "ጸ") gives null,
        ("አ" to "ሀ") gives null,
        ("ሀ" to "ኸ") gives null,
        ("መፅሀፍ" to "መጽሐፍ ቅዱስ") gives PREFIX,
    )

    /** research/search-equivalents/reviews/ar.md */
    @Test
    fun reviewedAr() = check(
        ("أعدادات" to "إعدادات") gives EXACT,
        ("الساعة" to "الساعه") gives EXACT,
        ("موسيقي" to "موسيقى") gives EXACT,
        ("مكتبه" to "مكتبة جرير") gives PREFIX,
        ("قاري" to "قارئ") gives PREFIX,
        ("قارى" to "قارئ") gives PREFIX,
        ("مسوول" to "مسؤول") gives PREFIX,
        ("الرحمن" to "الرحمٰن") gives PREFIX,
        ("شكرا" to "شكراً") gives PREFIX,
        ("لا" to "ﻻ") gives EXACT,
        ("انستقرام" to "إنستغرام") gives null,
        ("الرحمن" to "ٱلرحمن") gives EXACT,
        ("واتساب" to "‏واتساب") gives EXACT,
        ("نون" to "نـون") gives EXACT,
        ("فودافون" to "ڤودافون") gives PREFIX,
        ("ڤ" to "ف") gives null,
    )

    /** research/search-equivalents/reviews/as.md */
    @Test
    fun reviewedAs() = check(
        ("কেমেরা" to "কেমেৰা") gives EXACT,
        ("প্রতিদিন" to "প্ৰতিদিন") gives EXACT,
        ("প্ৰতি" to "প্রতিদিন") gives PREFIX,
        ("কে" to "কৌশল") gives null,
        ("কৌ" to "কৌশল") gives PREFIX,
        ("ফা" to "ফোন") gives null,
        ("অসমীযা" to "অসমীয়া") gives PREFIX,
        ("অসমীযা" to "অসমীয়া") gives PREFIX,
        ("অসমীয়া" to "অসমীয়া") gives EXACT,
        ("ঘডী" to "ঘড়ী") gives PREFIX,
        ("অসমীয়া" to "অসমীযা") gives null,
        ("ফন" to "ফ’ন") gives PREFIX,
        ("ফ'ন" to "ফ’ন") gives EXACT,
        ("ম'বাইল" to "ম’বাইল ডেটা") gives PREFIX,
        ("১২৩" to "123") gives EXACT,
        ("ক্ষমা" to "ক্‌ষমা") gives EXACT,
        ("বাই" to "ৱাই-ফাই") gives null,
        ("ৱা" to "বাংলা") gives null,
    )

    /** research/search-equivalents/reviews/az.md */
    @Test
    fun reviewedAz() = check(
        ("İnstagram" to "Instagram") gives EXACT,
        ("İ" to "Instagram") gives PREFIX,
        ("dim" to "DİM") gives EXACT,
        ("İş" to "İşCep") gives PREFIX,
        ("ə" to "e") gives null,
        ("ı" to "i") gives null,
        ("gence" to "Gəncə") gives PREFIX,
        ("sirket" to "Şirkət") gives PREFIX,
        ("əmanət" to "ƏMANƏT") gives EXACT,
        ("qis" to "Qış") gives PREFIX,
        ("banki" to "Xalq Bankı") gives PARTIAL,
        ("baki" to "BAKI KART") gives PREFIX,
        ("bakı" to "BAKI KART") gives null,
    )

    /** research/search-equivalents/reviews/b+sr+Latn.md */
    @Test
    fun reviewedSrLatn() = check(
        ("uredjaj" to "Uređaj") gives null,
        ("pronadji" to "Pronađi uređaj") gives null,
        ("gradjani" to "e-Građani") gives null,
        ("egradjani" to "e-Građani") gives null,
        ("djakovo" to "Đakovo") gives null,
        ("dj" to "Đ") gives null,
        ("đ" to "dj") gives null,
        ("podesavanja" to "Podešavanja") gives PREFIX,
        ("cas" to "Časovnik") gives PREFIX,
        ("pomoc" to "Pomoć") gives PREFIX,
        ("zur" to "Žurnal") gives PREFIX,
        ("pronadi" to "Pronađi uređaj") gives PREFIX,
        ("uredaj" to "Pronađi uređaj") gives PARTIAL,
        ("dzep" to "Džep") gives PREFIX,
        ("č" to "ć") gives null,
        ("č" to "c") gives null,
        ("ǆep" to "Džep") gives EXACT,
        ("ǉubav" to "Ljubav") gives EXACT,
    )

    /** research/search-equivalents/reviews/be.md */
    @Test
    fun reviewedBe() = check(
        ("слоунік" to "Слоўнік") gives PREFIX,
        ("слоўнік" to "Слоўнік") gives EXACT,
        ("здароу" to "Здароўе") gives PREFIX,
        ("ў" to "у") gives null,
        ("ў" to "ү") gives null,
        ("ў" to "ұ") gives null,
        ("надвор'е" to "Надвор’е") gives EXACT,
        ("надвор’е" to "Надворʼе") gives EXACT,
        ("аб'явы" to "Абʼявы") gives EXACT,
        ("надворе" to "Надвор’е") gives PREFIX,
        ("абявы" to "Аб'явы") gives PREFIX,
        ("надвор'е" to "Надворе") gives null,
        ("едоставка" to "Е-доставка") gives PREFIX,
        ("доставка" to "Е-доставка") gives PARTIAL,
    )

    /** research/search-equivalents/reviews/bn.md */
    @Test
    fun reviewedBn() = check(
        ("মে" to "মৌচাক") gives null,
        ("ফো" to "ফোন") gives PREFIX,
        ("ঘড" to "ঘড়ি") gives PREFIX,
        ("ঘড়ি" to "ঘড়ি") gives EXACT,
        ("ঘড়" to "ঘডি") gives null,
        ("সময" to "সময় টিভি") gives PREFIX,
        ("২৪" to "Channel 24") gives PARTIAL,
        ("র্যাব" to "র‍্যাব") gives EXACT,
        ("উৎসব" to "উত্‍সব") gives EXACT,
        ("বিদ্যুত্" to "বিদ্যুৎ") gives EXACT,
        ("বিদ্যুত" to "বিদ্যুৎ") gives PREFIX,
        ("চাদ" to "চাঁদ") gives null,
        ("ঘর" to "ঘৰ") gives EXACT,
    )

    /** research/search-equivalents/reviews/bs.md */
    @Test
    fun reviewedBs() = check(
        ("uredaj" to "Pronađi moj uređaj") gives PARTIAL,
        ("pronadi" to "Pronađi moj uređaj") gives PREFIX,
        ("djakovo" to "Đakovo") gives null,
        ("biljeske" to "Bilješke") gives PREFIX,
        ("cevapi" to "Ćevapi") gives PREFIX,
        ("citac" to "Čitač") gives PREFIX,
        ("ć" to "Čitač") gives null,
        ("č" to "Ćevapi") gives null,
        ("é" to "è") gives null,
        ("dz" to "ǆep") gives PREFIX,
    )

    /** research/search-equivalents/reviews/de.md */
    @Test
    fun reviewedDe() = check(
        ("strasse" to "STRAẞE") gives EXACT,
        ("fus" to "Fußball") gives PREFIX,
        ("grüsse" to "Grüße") gives EXACT,
        ("grusse" to "Grüße") gives PREFIX,
        ("meß" to "Messenger") gives PREFIX,
        ("obb" to "ÖBB") gives PREFIX,
        ("öbb" to "ÖBB") gives EXACT,
        ("munchen" to "MVG Fahrinfo München") gives PARTIAL,
        ("über" to "Uber") gives null,
        ("email" to "E-Mail") gives PREFIX,
        ("e-mail" to "E-Mail") gives EXACT,
        ("sbahn" to "S-Bahn München") gives PREFIX,
    )

    /** research/search-equivalents/reviews/el.md */
    @Test
    fun reviewedEl() = check(
        ("ρυθμίσ" to "Ρυθμίσεις") gives PREFIX,
        ("φως" to "Φωσφόρος") gives PREFIX,
        ("ας" to "ΑΣ.gr") gives PREFIX,
        ("τασ" to "ΤΑΣ2") gives PREFIX,
        ("μάιος" to "ΜΑΪΟΣ") gives PREFIX,
        ("πρωτεινη" to "Πρωτεΐνη") gives PREFIX,
        ("ϊ" to "ΐ") gives EXACT,
        ("ΐ" to "Ϊ") gives EXACT,
        ("ωρα" to "Ώρα") gives EXACT,
        ("σ" to "ϲ") gives EXACT,
        ("αγια" to "Ἁγία Γραφή") gives PREFIX,
    )

    /** research/search-equivalents/reviews/en.md */
    @Test
    fun reviewedEn() = check(
        ("mcdonald's" to "McDonald’s") gives EXACT,
        ("mcdonald" to "McDonald’s") gives PREFIX,
        ("sams club" to "Sam's Club") gives PREFIX,
        ("dunkin" to "Dunkin'") gives PREFIX,
        ("tmobile" to "T-Mobile") gives PREFIX,
        ("chickfila" to "Chick-fil-A") gives PREFIX,
        ("7eleven" to "7-Eleven") gives PREFIX,
        ("wifi" to "Wi-Fi Analyzer") gives PREFIX,
        ("t-mobile" to "T‑Mobile") gives EXACT,
        ("pokemon" to "Pokémon GO") gives PREFIX,
        ("naive" to "naïve") gives PREFIX,
        ("haagendazs" to "Häagen-Dazs") gives PREFIX,
    )

    /** research/search-equivalents/reviews/fa.md */
    @Test
    fun reviewedFa() = check(
        ("بانک ملت" to "بانك ملت") gives EXACT,
        ("دیوار" to "ديوار") gives EXACT,
        ("موسیقی" to "موسيقى") gives EXACT,
        ("پاییز" to "پائیز") gives PREFIX,
        ("موسسه" to "مؤسسه") gives PREFIX,
        ("مؤسسه" to "موسسه") gives null,
        ("خانه" to "خانۀ") gives PREFIX,
        ("خانهٔ" to "خانۀ") gives EXACT,
        ("خانه" to "خانهٔ") gives PREFIX,
        ("قران" to "قُرآن") gives PREFIX,
        ("حافظ" to "حافِظ") gives PREFIX,
        ("ب" to "پ") gives null,
        ("ک" to "گ") gives null,
        ("ی" to "ﯼ") gives EXACT,
        ("پیامها" to "پیام‌ها") gives EXACT,
        ("دیجی‌کالا" to "دیجیکالا") gives EXACT,
        ("اسنپفود" to "اسنپ‌فود") gives EXACT,
        ("tap۳۰" to "Tap30") gives EXACT,
        ("۴" to "٤") gives EXACT,
        ("بانک" to "بـانک") gives EXACT,
    )

    /** research/search-equivalents/reviews/fr.md */
    @Test
    fun reviewedFr() = check(
        ("caisse d'epargne" to "Caisse d’Épargne") gives PREFIX,
        ("lequipe" to "L’Équipe") gives PREFIX,
        ("equipe" to "L’Équipe") gives PARTIAL,
        ("meteofrance" to "Météo-France") gives PREFIX,
        ("meteo-france" to "Météo‑France") gives PREFIX,
        ("iledefrance" to "Île-de-France Mobilités") gives PREFIX,
        ("ecole" to "ÉcoleDirecte") gives PREFIX,
        ("francais" to "Français") gives PREFIX,
        ("noel" to "Noël") gives PREFIX,
        ("météo" to "Meteo") gives null,
        ("coeur" to "Cœur") gives EXACT,
    )

    /** research/search-equivalents/reviews/gu.md */
    @Test
    fun reviewedGu() = check(
        ("ઍપ" to "એપ") gives EXACT,
        ("કે" to "કૅમેરા") gives PREFIX,
        ("ડો" to "ડૉક્ટર") gives PREFIX,
        ("ક" to "કૅમેરા") gives PREFIX,
        ("ઓ" to "ઍપ") gives null,
        ("કો" to "કૅમેરા") gives null,
        ("કમ" to "કૅમેરા") gives null,
        ("કષ" to "ક્ષ") gives null,
        ("૧૦૮" to "108") gives EXACT,
        ("ક્ષ" to "ક્‍ષ") gives EXACT,
    )

    /** research/search-equivalents/reviews/hi.md */
    @Test
    fun reviewedHi() = check(
        ("ड" to "\u095C") gives PREFIX,
        ("बडा" to "बड़ा") gives PREFIX,
        ("घड" to "घड़ी") gives PREFIX,
        ("जोमैटो" to "ज़ोमैटो") gives PREFIX,
        ("फाइल" to "फ़ाइलें") gives PREFIX,
        ("\u095E" to "फ\u093Cोन") gives PREFIX,
        ("फ\u093Cो" to "\u095Eोन") gives PREFIX,
        ("ड\u093C" to "ड") gives null,
        ("ज़" to "फ़ोन") gives null,
        ("क्ष" to "क्\u200Dष") gives EXACT,
        ("क्ष" to "क्\u200Cष") gives EXACT,
        ("९९acres" to "99acres") gives EXACT,
        ("dream११" to "Dream11") gives EXACT,
        ("मां" to "माँ") gives null,
        ("हिंदी" to "हिन्दी") gives null,
        ("डाक्टर" to "डॉक्टर") gives null,
        ("कि" to "की") gives null,
    )

    /** research/search-equivalents/reviews/hr.md */
    @Test
    fun reviewedHr() = check(
        ("vecernji" to "Večernji list") gives PREFIX,
        ("njuskalo" to "Njuškalo") gives PREFIX,
        ("večernji list" to "Večernji list") gives EXACT,
        ("većernji" to "Večernji list") gives null,
        ("gradjani" to "e-Građani") gives null,
        ("dz" to "ǆ") gives PREFIX,
    )

    /** research/search-equivalents/reviews/in.md */
    @Test
    fun reviewedIn() = check(
        ("quran" to "Qur’an Kemenag") gives PREFIX,
        ("qur'an" to "Al-Qur’an") gives PARTIAL,
        ("al-quran" to "Al-Qur'an") gives PREFIX,
        ("jumat" to "Jum'at") gives PREFIX,
        ("livin by" to "Livin' by Mandiri") gives PREFIX,
        ("mbca" to "m-BCA") gives PREFIX,
        ("ektp" to "e-KTP") gives PREFIX,
        ("kupukupu" to "Kupu-Kupu") gives PREFIX,
    )

    /** research/search-equivalents/reviews/iw.md */
    @Test
    fun reviewedIw() = check(
        ("ספר" to "סֵפֶר") gives PREFIX,
        ("ברכות" to "בְּרָכוֹת") gives PREFIX,
        ("חמש" to "חֻמָּשׁ") gives PREFIX,
        ("אלהים" to "אֱלֹהִים") gives PREFIX,
        ("מלך" to "מֶלֶךְ") gives PREFIX,
        ("תפ" to "תְּפִלָּה") gives PREFIX,
        ("בראשית" to "בְּרֵאשִׁ֖ית") gives PREFIX,
        ("לך" to "מֶלֶךְ") gives PARTIAL,
        ("שׁבת" to "שַׁבָּת") gives PREFIX,
        ("שׂ" to "שַׁבָּת") gives null,
        ("ש" to "שָׂרָה") gives PREFIX,
        ("סֶ" to "סֵפֶר") gives null,
        ("סֵ" to "סֵפֶר") gives PREFIX,
        ("שבת" to "שׁבת") gives PREFIX,
        ("שׁבת" to "שׁבת") gives EXACT,
        ("ן" to "נ") gives EXACT,
        ("ף" to "פ") gives EXACT,
        ("כ" to "ך") gives EXACT,
        ("מחשבונ" to "מחשבון") gives EXACT,
        ("שבון" to "מחשבון") gives PARTIAL,
        ("צ'יפס" to "צ׳יפס") gives EXACT,
        ("ציפס" to "צ׳יפס") gives PREFIX,
        ("רב-קו" to "רב־קו") gives EXACT,
        ("רבקו" to "רב־קו") gives PREFIX,
    )

    /** research/search-equivalents/reviews/ja.md */
    @Test
    fun reviewedJa() = check(
        ("しよ" to "ジョルダン乗換案内") gives PREFIX,
        ("ﾏｯﾌﾟ" to "マップ") gives EXACT,
        ("まつぷ" to "ﾏｯﾌﾟ") gives PREFIX,
        ("っ" to "つ") gives null,
        ("こひ" to "コーヒー") gives null,
        ("ｽｰ" to "スーパー") gives PREFIX,
        ("せぶんいれぶん" to "セブン-イレブン") gives PREFIX,
        ("わ" to "ヷ") gives PREFIX,
        ("ヹ" to "ヹ") gives EXACT,
    )

    /** research/search-equivalents/reviews/kk.md */
    @Test
    fun reviewedKk() = check(
        ("жаналыктар" to "Жаңалықтар") gives PREFIX,
        ("улттык" to "Ұлттық") gives PREFIX,
        ("онер" to "Өнер") gives PREFIX,
        ("ануран" to "Әнұран") gives PREFIX,
        ("у" to "Үй") gives PREFIX,
        ("у" to "Ұя") gives PREFIX,
        ("ү" to "ұ") gives null,
        ("ұ" to "ү") gives null,
        ("к" to "қ") gives PREFIX,
        ("қ" to "к") gives null,
        ("сағат" to "Сағат") gives EXACT,
        ("қала" to "ҚАЛА") gives EXACT,
        ("алыктар" to "Жаңалықтар") gives PARTIAL,
        ("ойын" to "Ойындар") gives PREFIX,
        ("ои" to "Ойындар") gives PREFIX,
        ("ки" to "Кітаптар") gives null,
        ("изд" to "Іздеу") gives null,
        ("і" to "и") gives null,
    )

    /** research/search-equivalents/reviews/kn.md */
    @Test
    fun reviewedKn() = check(
        ("ಫೊ" to "ಫೋಟೋಗಳು") gives null,
        ("ಫೇ" to "ಫೋನ್") gives null,
        ("ಫೆ" to "ಫೈಲ್‌ಗಳು") gives null,
        ("ಫೋ" to "ಫೋಟೋಗಳು") gives PREFIX,
        ("ಫೋನ್" to "ಫೋನ್") gives EXACT,
        ("ಧರ್ಮಸ್ಥಳ" to "ಧರ‍್ಮಸ್ಥಳ") gives EXACT,
        ("೧೧೨" to "112 India") gives PREFIX,
    )

    /** research/search-equivalents/reviews/ko.md */
    @Test
    fun reviewedKo() = check(
        ("다" to "당근") gives PREFIX,
        ("당ㄱ" to "당근") gives PREFIX,
        ("당그" to "당근") gives PREFIX,
        ("멜ㄹ" to "멜론") gives PREFIX,
        ("멜로" to "멜론") gives PREFIX,
        ("배달으" to "배달의민족") gives PREFIX,
        ("네이버 우" to "네이버 웹툰") gives PREFIX,
        ("민ㅈ" to "배달의민족") gives PARTIAL,
        ("kb스" to "KB스타뱅킹") gives PREFIX,
        ("kbㅅ" to "KB스타뱅킹") gives PREFIX,
        ("ㅅ" to "KB스타뱅킹") gives PARTIAL,
        ("고" to "과일") gives PREFIX,
        ("괴" to "과일") gives null,
        ("가방" to "강방") gives null,
        ("가게" to "각에") gives null,
        ("ㅋㅋ" to "카카오톡") gives null,
        ("ㄱ" to "까치") gives null,
    )

    /** research/search-equivalents/reviews/ky.md */
    @Test
    fun reviewedKy() = check(
        ("сүрот" to "Сүрөттөр") gives PREFIX,
        ("сүрөттөр" to "Сүрөттөр") gives EXACT,
        ("доо" to "Жөндөөлөр") gives PARTIAL,
        ("окмот" to "Өкмөт") gives PREFIX,
        ("тундук" to "Түндүк") gives PREFIX,
        ("уи" to "Үй") gives PREFIX,
        ("ү" to "у") gives null,
        ("ң" to "н") gives null,
        ("түн" to "Тундук") gives null,
    )

    /** research/search-equivalents/reviews/lo.md */
    @Test
    fun reviewedLo() = check(
        ("ເຄື່ອງຄິດ" to "ເຄື່ອງ​ຄິດ​ເລກ") gives PREFIX,
        ("ຄິດເລກ" to "ເຄື່ອງ​ຄິດ​ເລກ") gives PARTIAL,
        ("ໜ້າຈໍຫລັກ" to "ໜ້າ​ຈໍ​ຫຼັກ") gives EXACT,
        ("ຫລວງ" to "ຫຼວງພະບາງ") gives PREFIX,
        ("ຫາຍ" to "ຫຼາຍ") gives null,
        ("ຫນ້າຈໍ" to "ໜ້າຈໍຫຼັກ") gives PREFIX,
        ("ໝາ" to "ຫມາ") gives EXACT,
        ("ຄໍາ" to "ຄຳ") gives EXACT,
        ("ຄຳ" to "ຄໍາ") gives EXACT,
        ("ກ້ອງ" to "ກ້ອງຖ່າຍຮູບ") gives PREFIX,
        ("ກອງຖາຍ" to "ກ້ອງຖ່າຍຮູບ") gives null,
        ("໑໒" to "12") gives EXACT,
    )

    /** research/search-equivalents/reviews/ml.md */
    @Test
    fun reviewedMl() = check(
        ("ഫോണ" to "ഫോൺ") gives PREFIX,
        ("കോൺ" to "കോൺടാക്റ്റുകൾ") gives PREFIX,
        ("സന്ദേശങ്ങള്" to "സന്ദേശങ്ങൾ") gives EXACT,
        ("എന്റെ" to "എന്‍റെ") gives EXACT,
        ("എൻ്റെ" to "എന്റെ") gives EXACT,
        ("എൻ" to "എന്റെ") gives PREFIX,
        ("നെറ്റ്വർക്ക്" to "നെറ്റ്‌വർക്ക്") gives EXACT,
        ("കേ" to "കോഴിക്കോട്") gives null,
        ("കാ" to "കോൺടാക്റ്റുകൾ") gives null,
        ("ക" to "കൊല്ലം") gives PREFIX,
        ("കൊ" to "കൊല്ലം") gives PREFIX,
        ("ഡൗൺലോഡുകൾ" to "ഡൌൺലോഡുകൾ") gives EXACT,
        ("ഡൌൺലോഡുകൾ" to "ഡൗൺലോഡുകൾ") gives EXACT,
    )

    /** research/search-equivalents/reviews/mn.md */
    @Test
    fun reviewedMn() = check(
        ("тор" to "Төрийн банк") gives PREFIX,
        ("торийн банк" to "Төрийн банк") gives PREFIX,
        ("төрийн банк" to "Төрийн банк") gives EXACT,
        ("унэ" to "Үнэ") gives PREFIX,
        ("ү" to "у") gives null,
        ("ОНООДОР" to "Өнөөдөр") gives PREFIX,
        ("толбор" to "Төлбөр") gives PREFIX,
    )

    /** research/search-equivalents/reviews/mr.md */
    @Test
    fun reviewedMr() = check(
        ("अ" to "ॲप") gives PREFIX,
        ("ॲ" to "अ‍ॅप") gives PREFIX,
        ("अॅप" to "अ‍ॅप") gives EXACT,
        ("ॲप्स" to "ॲप्स") gives EXACT,
        ("दर्या" to "दऱ्या") gives PREFIX,
        ("दर्या" to "दर्‍या") gives EXACT,
        ("दऱ्या" to "दर्या") gives null,
        ("कॅ" to "कॅमेरा") gives PREFIX,
        ("क" to "कॅमेरा") gives PREFIX,
        ("के" to "कॅमेरा") gives null,
        ("क्" to "क्षितिज") gives PREFIX,
        ("९" to "TV9 मराठी") gives PARTIAL,
    )

    /** research/search-equivalents/reviews/my.md */
    @Test
    fun reviewedMy() = check(
        ("ပြက္ခဒိန်" to "ပြက်ခဒိန်") gives EXACT,
        ("ပြက်" to "ပြက္ခဒိန်") gives PREFIX,
        ("ပြက္" to "ပြက္ခဒိန်") gives PREFIX,
        ("မင်္" to "မင်္ဂလာ") gives PREFIX,
        ("မင္ဂလာ" to "မင်္ဂလာ") gives EXACT,
        ("ပြကခ" to "ပြက္ခဒိန်") gives null,
        ("ဦ" to "ဦ") gives EXACT,
        ("ဦ" to "ဥ") gives null,
        ("ငွေလွှဲ" to "ငွေ​လွှဲ") gives EXACT,
        ("mpt၄u" to "MPT4U") gives EXACT,
    )

    /** research/search-equivalents/reviews/or.md */
    @Test
    fun reviewedOr() = check(
        ("ଫୋ" to "ଫୋନ") gives PREFIX,
        ("କେ" to "କୈ") gives null,
        ("କେ" to "କୌ") gives null,
        ("କା" to "କୋ") gives null,
        ("କୋ" to "କୋ") gives EXACT,
        ("ଓଡିଆ" to "ଓଡ଼ିଆ") gives PREFIX,
        ("ଓଡିଆ" to "ଓଡ଼ିଆ") gives PREFIX,
        ("ପଢ" to "ପଢ଼ା") gives PREFIX,
        ("ଓଡ଼ିଆ" to "ଓଡ଼ିଆ") gives EXACT,
        ("ଓଡ଼ିଆ" to "ଓଡିଆ") gives null,
        ("ୱାଟ୍ସଆପ୍" to "ୱାଟ୍‌ସଆପ୍") gives EXACT,
        ("2026" to "୨୦୨୬") gives EXACT,
        ("ଫେସବୁକ" to "ଫେସବୁକ୍") gives PREFIX,
        ("ଫେସବୁକ୍" to "ଫେସବୁକ") gives null,
        ("ଯ" to "ୟ") gives null,
    )

    /** research/search-equivalents/reviews/pa.md */
    @Test
    fun reviewedPa() = check(
        ("ੲੀ" to "ਈਮੇਲ") gives PREFIX,
        ("ੲੇ" to "ਏਅਰਟੈੱਲ") gives PREFIX,
        ("ਅੈ" to "ਐਪਾਂ") gives PREFIX,
        ("ੳੂ" to "ਊ") gives EXACT,
        ("ੳੋ" to "ਓਲਾ") gives PREFIX,
        ("ਅੌਜ਼ਾਰ" to "ਔਜ਼ਾਰ") gives EXACT,
        ("ਆਧਾਰ" to "ਅਾਧਾਰ") gives EXACT,
        ("ਇ" to "ੲਿ") gives EXACT,
        ("ੲ" to "ਇੰਸਟਾਗ੍ਰਾਮ") gives PREFIX,
        ("ੳ" to "ਉਬਰ") gives PREFIX,
        ("ਅ" to "ਔਜ਼ਾਰ") gives PREFIX,
        ("ਆ" to "ਐਪਾਂ") gives null,
        ("ਇ" to "ਈਮੇਲ") gives null,
        ("ੲੀ" to "ਇ") gives null,
        ("ਸ" to "ਸ਼") gives PREFIX,
        ("ਸ਼" to "ਸ਼") gives EXACT,
        ("ਫੋਨ" to "ਫ਼ੋਨ") gives PREFIX,
        ("ਖਬਰਾਂ" to "ਖ਼ਬਰਾਂ") gives PREFIX,
        ("ਫ਼ੋਨ" to "ਫੋਨ") gives null,
        ("ਅੌਜਾਰ" to "ਔਜ਼ਾਰ") gives PREFIX,
        ("੧੨" to "12") gives EXACT,
        ("12" to "੧੨") gives EXACT,
        ("ਸੈਟਿੰਗਾਂ" to "ਸੈੱਟਿੰਗਾਂ") gives null,
        ("ਕਰੋਮ" to "ਕ੍ਰੋਮ") gives null,
    )

    /** research/search-equivalents/reviews/pl.md */
    @Test
    fun reviewedPl() = check(
        ("łodz" to "Łódź") gives PREFIX,
        ("lódź" to "Łódź") gives PREFIX,
        ("ŁÓDŹ" to "Łódź") gives EXACT,
        ("wroclaw" to "Wrocław") gives PREFIX,
        ("zabka" to "Żabka") gives PREFIX,
        ("zdjecia" to "Zdjęcia") gives PREFIX,
        ("wiadomosci" to "Wiadomości") gives PREFIX,
        ("ź" to "Żabka") gives null,
        ("é" to "è") gives null,
        ("ż" to "Zabka") gives null,
    )

    /** research/search-equivalents/reviews/ro.md */
    @Test
    fun reviewedRo() = check(
        ("tara" to "Ţara") gives PREFIX,
        ("ştiinţă" to "Știință") gives EXACT,
        ("ŞTIRI" to "știri") gives EXACT,
        ("plati" to "Facturi și plăți") gives PARTIAL,
        ("plăţi" to "Facturi și plăți") gives PARTIAL,
        ("romania" to "România") gives PREFIX,
        ("posta romana" to "Poșta Română") gives PREFIX,
        ("știri" to "Stiri") gives null,
        ("românia" to "Romania") gives null,
    )

    /** research/search-equivalents/reviews/ru.md */
    @Test
    fun reviewedRu() = check(
        ("пятерочка" to "Пятёрочка") gives EXACT,
        ("пятёрочка" to "Пятёрочка") gives EXACT,
        ("е" to "Ёлка") gives PREFIX,
        ("й" to "иогурт") gives null,
        ("ё" to "елка") gives PREFIX,
        ("мои" to "Мой МТС") gives PREFIX,
        ("альфабанк" to "Альфа-Банк") gives PREFIX,
    )

    /** research/search-equivalents/reviews/si.md */
    @Test
    fun reviewedSi() = check(
        ("ශ්රී" to "ශ්‍රී") gives EXACT,
        ("ගණක යන්ත්ර" to "ගණක යන්ත්‍රය") gives PREFIX,
        ("විද්යා" to "විද්‍යාව") gives PREFIX,
        ("ශ්රී" to "ශ‍්‍රී") gives EXACT,
        ("කො" to "කොළඹ") gives PREFIX,
        ("කො" to "කොළඹ") gives PREFIX,
        ("කෙ" to "කේ") gives null,
        ("කො" to "කෝපි") gives null,
        ("කෝ" to "කෝපි") gives PREFIX,
        ("සම" to "සම්බන්ධතා") gives PREFIX,
        ("සමබ" to "සම්බන්ධතා") gives null,
    )

    /** research/search-equivalents/reviews/sr.md */
    @Test
    fun reviewedSr() = check(
        ("uredaj" to "Pronađi uređaj") gives PARTIAL,
        ("pronadi" to "Pronađi uređaj") gives PREFIX,
        ("dzep" to "Džep") gives PREFIX,
        ("pronadji" to "Pronađi uređaj") gives null,
        ("подеш" to "Подешавања") gives PREFIX,
        ("д" to "Ђорђе") gives null,
        ("ц" to "Ћирилично") gives null,
        ("л" to "Љубав") gives null,
        ("н" to "Њива") gives null,
        ("и" to "ѝ") gives PREFIX,
        ("ѝ" to "и") gives null,
        ("podes" to "Подешавања") gives null,
        ("kamera" to "Камера") gives null,
    )

    /** research/search-equivalents/reviews/sw.md */
    @Test
    fun reviewedSw() = check(
        ("ngombe" to "Ng'ombe") gives PREFIX,
        ("ngo" to "Ng'ombe") gives PREFIX,
        ("gombe" to "Ng'ombe") gives PARTIAL,
        ("nganga" to "Ng'ang'a") gives PREFIX,
        ("ng'ombe" to "Ng’ombe") gives EXACT,
        ("ng'ombe" to "Ngʼombe") gives EXACT,
        ("ng'ombe" to "Ngombe") gives null,
        ("mshwari" to "M-Shwari") gives PREFIX,
        ("ecitizen" to "e-Citizen") gives PREFIX,
        ("mpesa" to "M‑PESA") gives PREFIX,
    )

    /** research/search-equivalents/reviews/ta.md */
    @Test
    fun reviewedTa() = check(
        ("தொ" to "தொடர்புகள்") gives PREFIX,
        ("தெ" to "தொடர்புகள்") gives null,
        ("கே" to "கோப்புகள்") gives null,
        ("கெ" to "கௌரவம்") gives PREFIX,
        ("கா" to "கொ") gives null,
        ("க" to "கொ") gives PREFIX,
        ("ஔ" to "ஒ") gives null,
        ("ஒ" to "ஔவையார்") gives PREFIX,
        ("தொ" to "தொடர்புகள்") gives PREFIX,
        ("கௌ" to "கௌ") gives EXACT,
        ("ஒளவையார்" to "ஔவையார்") gives EXACT,
        ("ஔவை" to "ஒளவையார் ஆத்திசூடி") gives PREFIX,
        ("மெளனம்" to "மௌனம்") gives EXACT,
        ("ஸ்ரீ" to "ஶ்ரீ ரங்கம்") gives PREFIX,
        ("ஶ்ரீ" to "ஸ்ரீ ராமஜெயம்") gives PREFIX,
    )

    /** research/search-equivalents/reviews/te.md */
    @Test
    fun reviewedTe() = check(
        ("మై" to "మైక్రోసాఫ్ట్") gives PREFIX,
        ("మె" to "మైక్రోసాఫ్ట్") gives null,
        ("కై" to "కై") gives EXACT,
        ("సెట్టింగ్ల" to "సెట్టింగ్‌లు") gives PREFIX,
        ("సెట్టింగ్‌లు" to "సెట్టింగ్లు") gives EXACT,
        ("నెట్వర్క్" to "మొబైల్ నెట్‌వర్క్") gives PARTIAL,
        ("కంటెంట్ను" to "కంటెంట్‍ను") gives EXACT,
        ("౧౨" to "12") gives EXACT,
    )

    /** research/search-equivalents/reviews/th.md */
    @Test
    fun reviewedTh() = check(
        ("ทา" to "ท่า") gives null,
        ("ท่" to "ทา") gives null,
        ("น้ํา" to "น้ำ") gives EXACT,
        ("ทำ" to "ทํางาน") gives PREFIX,
        ("ปู่" to "ปู่") gives EXACT,
        ("การตั้งค่า" to "การ​ตั้ง​ค่า") gives EXACT,
        ("ช่อง 3" to "ช่อง ๓") gives EXACT,
        ("๓" to "ช่อง 3") gives PARTIAL,
    )

    /** research/search-equivalents/reviews/tr.md */
    @Test
    fun reviewedTr() = check(
        ("hatırlatıcı" to "Hatırlatıcı") gives EXACT,
        ("dosyalarim" to "Dosyalarım") gives PREFIX,
        ("kisiler" to "Kişiler") gives PREFIX,
        ("ogrenci" to "Öğrenci") gives PREFIX,
        ("isc" to "İşCep") gives PREFIX,
        ("istanbul" to "İstanbulkart") gives PREFIX,
        ("İş" to "İşCep") gives PREFIX,
        ("yapi" to "Yapı Kredi") gives PREFIX,
        ("kagit" to "Kâğıt") gives PREFIX,
    )

    /** research/search-equivalents/reviews/uk.md */
    @Test
    fun reviewedUk() = check(
        ("здоров'я" to "Здоров’я") gives EXACT,
        ("здоров'я" to "Здоровʼя") gives EXACT,
        ("пʼять" to "П'ять") gives EXACT,
        ("здоровя" to "Здоровʼя") gives PREFIX,
        ("інтернетбанк" to "Інтернет-банк") gives PREFIX,
        ("киів" to "Київ Цифровий") gives PREFIX,
        ("київ" to "Киів") gives null,
        ("кит" to "кіт") gives null,
        ("е" to "є") gives null,
        ("гудзик" to "Ґудзик") gives PREFIX,
        ("ґ" to "г") gives null,
    )

    /** research/search-equivalents/reviews/ur.md */
    @Test
    fun reviewedUr() = check(
        ("ترتيبات" to "ترتیبات") gives EXACT,
        ("كيلكوليٹر" to "کیلکولیٹر") gives EXACT,
        ("صفحه" to "صفحہ") gives EXACT,
        ("نقطہ" to "نقطۂ نظر") gives PREFIX,
        ("نقطه" to "نقطۂ نظر") gives PREFIX,
        ("ہ" to "ھ") gives null,
        ("گہڑی" to "گھڑی") gives null,
        ("ی" to "ے") gives null,
        ("ے" to "ۓ") gives PREFIX,
        ("کویٔی" to "کوئی") gives EXACT,
        ("اعلی" to "اعلیٰ") gives PREFIX,
        ("صلوة" to "صلوۃ") gives EXACT,
        ("۱۱۲۲" to "Rescue 1122") gives PARTIAL,
    )

    /** research/search-equivalents/reviews/uz.md */
    @Test
    fun reviewedUz() = check(
        ("o`zbekiston" to "Oʻzbekiston") gives EXACT,
        ("o'zbekiston" to "O‘zbekiston") gives EXACT,
        ("qo'ng'iroqlar" to "Qoʻngʻiroqlar") gives EXACT,
        ("qongiroq" to "Qoʻngʻiroqlar") gives PREFIX,
        ("qo'ngiroq" to "Qoʻngʻiroqlar") gives PREFIX,
        ("malumot" to "Maʼlumot") gives PREFIX,
        ("yoli" to "Ipak Yoʻli Banki") gives PARTIAL,
        ("o'zbek" to "Ozbekiston") gives null,
        ("o'" to "Oʻzbekiston") gives PREFIX,
    )

    /** research/search-equivalents/reviews/vi.md */
    @Test
    fun reviewedVi() = check(
        ("tié" to "Tiếng Việt") gives PREFIX,
        ("dă" to "Đặt lịch") gives PREFIX,
        ("â" to "ặ") gives null,
        ("ơ" to "ô") gives null,
        ("tư" to "Từ điển") gives PREFIX,
        ("tu" to "Từ điển") gives PREFIX,
        ("d" to "Đồng hồ") gives PREFIX,
        ("điện thoại" to "Điện thoại") gives EXACT,
        ("dong ho" to "Đồng hồ") gives PREFIX,
        ("hoa" to "Hoà Bình") gives PREFIX,
        ("hòa" to "Hoà Bình") gives null,
    )

    /** research/search-equivalents/reviews/zh-rTW.md */
    @Test
    fun reviewedZhTw() = check(
        ("台" to "臺灣銀行") gives PREFIX,
        ("台南" to "臺南市") gives PREFIX,
        ("台灣" to "國立臺灣博物館") gives PARTIAL,
        ("臺北" to "台北捷運Go") gives PREFIX,
        ("台" to "颱風") gives null,
        ("台" to "檯燈") gives null,
    )
}
