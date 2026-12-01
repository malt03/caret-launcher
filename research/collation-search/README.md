# Searching with ICU collation

Whether the app search (docs/spec.md 2.2, 2.3) could match with ICU's collation instead of its own normalization, so that, without code for one language:

- "は" finds "ば" and "ぱ", but "ば" does not find "は" (marks one way);
- "e" finds "è", but "é" does not find "e";
- "あ" finds "ア" and "ｱ", both ways (as the katakana-to-hiragana step does now).

## Method

`android.icu.text.StringSearch` (in the Android SDK since API 24; nothing to add) finds a pattern in a text with a `RuleBasedCollator`. With the collator at secondary strength (accents and voiced marks count, case, width and kana type do not) and the element comparison `PATTERN_BASE_WEIGHT_IS_WILDCARD`, a pattern's character without a secondary mark matches the same character with any mark in the text, but not the other way around.

`app/src/androidTest/java/com/malt03/caretlauncher/search/CollationSearchTest.kt` runs this on the device's own ICU (the `Pixel_10` emulator, Android 17) for each query and text below and each collator locale, and prints the results. A match is classed as `EXACT` (from the text's start to its end), `PREFIX` (from its start), `SUBSTRING` (elsewhere) or `NONE`. The cases with an expected result (the decided behaviors) must give it in the root (`und`) and Japanese (`ja`) collators; the test passes.

Run it with (it uninstalls the app afterwards, which deletes the launcher's data; see the note below):

```
./gradlew :app:connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.malt03.caretlauncher.search.CollationSearchTest
adb logcat -d -s CollationSearch -v raw
```

## Results (2026-12-01)

The two "decomposed" rows are は followed by U+3099 in the query or the text; the log shows them composed.

| query | text | und | ja | en | sv | da | de | ru | vi | ko | expected | note |
| は | ばあ | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX |  |
| はあ | ばあ | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | an equal-length match with the mark ignored |
| ば | はあ | NONE | NONE | NONE | NONE | NONE | NONE | NONE | NONE | NONE | NONE |  |
| ば | ばあ | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX |  |
| は | ぱ | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | an equal-length match with the mark ignored |
| ぱ | ば | NONE | NONE | NONE | NONE | NONE | NONE | NONE | NONE | NONE | NONE |  |
| ば | ばあ | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | decomposed query |
| ば | ばあ | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | decomposed text |
| ほ | ぽけもん | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX |  |
| あ | アプリ | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX |  |
| ア | あぷり | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX |  |
| ｱ | アプリ | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | half-width query |
| ｶﾞ | ガイド | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | half-width voiced |
| か | ｶﾞｲﾄﾞ | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | half-width voiced text |
| ぷ | アプリ | SUBSTRING | SUBSTRING | SUBSTRING | SUBSTRING | SUBSTRING | SUBSTRING | SUBSTRING | SUBSTRING | SUBSTRING | SUBSTRING |  |
| や | ゃ | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT |  | small kana |
| ゃ | や | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT |  | small kana |
| らーめん | ラーメン | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT |  |
| らあめん | ラーメン | NONE | EXACT | NONE | NONE | NONE | NONE | NONE | NONE | NONE |  | ー as the vowel it lengthens |
| らー | らあめん | NONE | PREFIX | NONE | NONE | NONE | NONE | NONE | NONE | NONE |  |  |
| いすず | いすゞ | NONE | EXACT | NONE | NONE | NONE | NONE | NONE | NONE | NONE |  | iteration mark |
| こゝろ | こころ | NONE | EXACT | NONE | NONE | NONE | NONE | NONE | NONE | NONE |  |  |
| e | è | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT |  |
| é | e | NONE | NONE | NONE | NONE | NONE | NONE | NONE | NONE | NONE | NONE |  |
| resu | Résumé | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX |  |
| cafe | Café | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT |  |
| café | Cafe | NONE | NONE | NONE | NONE | NONE | NONE | NONE | NONE | NONE | NONE |  |
| MAP | Maps | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX |  |
| ｇｍａｉｌ | Gmail | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | full-width query |
| a | ä | EXACT | EXACT | EXACT | NONE | NONE | EXACT | EXACT | EXACT | EXACT |  | a letter of its own in Swedish |
| o | ø | EXACT | EXACT | EXACT | NONE | NONE | EXACT | EXACT | EXACT | EXACT |  | a letter of its own in Danish |
| o | ö | EXACT | EXACT | EXACT | NONE | NONE | EXACT | EXACT | EXACT | EXACT |  |  |
| ss | ß | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT |  |  |
| l | ł | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT |  |  |
| googlemaps | Google Maps | NONE | NONE | NONE | NONE | NONE | NONE | NONE | NONE | NONE |  | spaces |
| google maps | Google Maps | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT |  |
| gle ma | Google Maps | SUBSTRING | SUBSTRING | SUBSTRING | SUBSTRING | SUBSTRING | SUBSTRING | SUBSTRING | SUBSTRING | SUBSTRING | SUBSTRING |  |
| 가 | 각 | NONE | NONE | NONE | NONE | NONE | NONE | NONE | NONE | NONE |  | a Hangul syllable being typed |
| ㄱ | 가 | NONE | NONE | NONE | NONE | NONE | NONE | NONE | NONE | NONE |  | a Hangul initial |
| कि | किताब | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX |  |
| क | किताब | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX |  | Devanagari without its vowel sign |
| ه | هٰ | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT |  |  |
| ไ | ไทย | NONE | NONE | NONE | NONE | NONE | NONE | NONE | NONE | NONE |  | a Thai vowel written before its consonant |
| ไท | ไทย | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX |  |  |
| вес | весёлый | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX | PREFIX |  |
| ве | вё | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT |  |  |
| и | й | NONE | NONE | NONE | NONE | NONE | NONE | NONE | NONE | NONE |  | a letter of its own in Russian |
| ang | ẳng | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | EXACT | NONE | EXACT |  | Vietnamese |

Speed, the Japanese collator, one query against 600 strings (300 apps' names and 300 search keywords), on the emulator:

```
speed round 0 "ま": 600 texts, 100 hits; new StringSearch each 47809 us, setTarget 8006 us (100 hits)
speed round 1 "ま": 600 texts, 100 hits; new StringSearch each 4615 us, setTarget 1255 us (100 hits)
speed round 0 "ca": 600 texts, 100 hits; new StringSearch each 3718 us, setTarget 1209 us (100 hits)
speed round 1 "ca": 600 texts, 100 hits; new StringSearch each 3461 us, setTarget 1218 us (100 hits)
speed round 0 "らーめ": 600 texts, 100 hits; new StringSearch each 4299 us, setTarget 1302 us (100 hits)
speed round 1 "らーめ": 600 texts, 100 hits; new StringSearch each 3842 us, setTarget 1293 us (100 hits)
speed round 0 "resume": 600 texts, 100 hits; new StringSearch each 3923 us, setTarget 1307 us (100 hits)
speed round 1 "resume": 600 texts, 100 hits; new StringSearch each 3771 us, setTarget 1222 us (100 hits)
```

## Findings

- **The decided behaviors all hold**, in every locale tried: voiced and semi-voiced marks and accents match one way at any position ("はあ" finds "ばあ", "ば" does not find "は", "resu" finds "Résumé", "é" does not find "e"); hiragana, katakana, half-width kana, case and full-width letters match both ways. A precomposed "ば" and a decomposed one match each other.
- **An equal-length match with a mark ignored is `EXACT`** by position ("は" in "ぱ", "e" in "è"). If exact matches should need the marks too, the match type has to compare the strings once more.
- **Small kana match normal kana both ways** ("や" and "ゃ"); that is a tertiary difference.
- **The Japanese collator alone treats ー and ゝ by the vowel or kana they stand for**: "らあめん" finds "ラーメン", "いすず" finds "いすゞ". The root collator does not.
- **Locales change what is a letter of its own**: Swedish and Danish keep "ä", "ö", "ø" apart from "a" and "o"; Vietnamese keeps "ẳ" apart from "a". Every collator tried keeps Russian "й" apart from "и" and puts "ё" with "е"; "ß" goes with "ss" and "ł" with "l".
- **Thai: a vowel written before its consonant finds nothing by itself**: "ไ" does not find "ไทย", while "ไท" does. The collation puts such a vowel after the consonant that follows it, so the first character typed of such a name matches nothing until the consonant is typed. The current search (a plain string prefix) finds it.
- **Hangul is matched by whole syllables**, as now: "가" does not find "각" (a syllable being typed) and "ㄱ" does not find "가".
- **Spaces count**: "googlemaps" does not find "Google Maps", as now.
- `StringSearch` takes no empty pattern or text (`IllegalArgumentException`); empty strings have to be left out first.
- **Speed is no concern**: about 1.2 ms per keystroke for 600 strings when one `StringSearch` is reused with `setTarget`, about 4 ms with a new one for each string; the very first search takes about 50 ms more, loading the collator.

## Note

`connectedDebugAndroidTest` uninstalls the app when it finishes. Run on the `Pixel_10` AVD set up for the store screenshots, it deleted that launcher's home layout, clock widget and share buttons. Run instrumented tests on an AVD with nothing to keep, or keep the app installed.
