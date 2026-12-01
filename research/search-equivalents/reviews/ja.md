# Review: Japanese (ja)

Reviewed: `jaSmallKana`, `kanaTypeAndWidthMatchBothWays`, `voicedMarksMatchOneWay`, `voicedMarksMatchAtAnyPosition`, `aMatchWithSomethingLeftOutIsNotExact`. I checked every non-ASCII string in these methods with `unicodedata`. All are precomposed, with the intended code points: `ば` U+3070, `ぱ` U+3071, `ヴ` U+30F4, `ゔ` U+3094, `ヵ` U+30F5, half-width `ﾊﾞ` U+FF8A U+FF9E (NFKC turns it into `バ` U+30D0), `ぃ` U+3043, `ゃ` U+3083, `ォ` U+30A9, `っ` U+3063.

## Verdict

ok

Every expected result is what a Japanese user wants under the rules. The changes below are optional: they swap made-up strings for real words and change no expected result.

## Changes

Optional changes, for realism only:

- `voicedMarksMatchAtAnyPosition`: `("かき" to "がぎごげ") gives PREFIX` → `("くーくる" to "グーグル") gives PREFIX`. `がぎごげ` is not a word. `くーくる` → `グーグル` is what a flick user who skips both dakuten actually types (Google's own apps are titled in Latin, but `グーグル` turns up in names and in user-registered search strings). Same result, because two marks are left out at different positions.
- `voicedMarksMatchAtAnyPosition`: `("へあ" to "すーぱーべあ") gives PARTIAL` is fine as a test. A real-word option is `("たん" to "ジョルダン乗換案内") gives PARTIAL` (`だ` U+3060 → `た` + U+3099).
- `jaSmallKana`: `("きつね" to "きっね") gives PREFIX` → `("まつぷ" to "マップ") gives PREFIX`. `きっね` is not a word. `マップ` is the Japanese name of Google Maps, and `まつぷ` is the flick intermediate state (`つ` before the `小゛゜` key makes it `っ`, `ふ` before it becomes `ぷ`). This one row tests both the small-kana rule and the handakuten rule, and the result is the same.

## Additions

```kotlin
// jaSmallKana: a small kana and a voiced mark left out of the same syllable (flick typing "じょ"
// passes through "しよ"). ジョルダン乗換案内 is a real transit app.
("しよ" to "ジョルダン乗換案内") gives PREFIX,

// jaSmallKana: half-width kana with a separate voiced mark and a small kana; NFKC composes them,
// and the result is then the same as full-width.
("ﾏｯﾌﾟ" to "マップ") gives EXACT,
("まつぷ" to "ﾏｯﾌﾟ") gives PREFIX,

// jaSmallKana: one-way, so a small kana in the query does not find the full-size one.
("っ" to "つ") gives null,

// kanaTypeAndWidthMatchBothWays: the long-vowel mark ー (U+30FC; half-width ｰ U+FF70) is part of
// the word, not a hyphen, so the "hyphens may be left out" rule must not drop it.
("こひ" to "コーヒー") gives null,
("ｽｰ" to "スーパー") gives PREFIX,

// apostrophesAndHyphensMayBeLeftOut (ja): a hyphen inside a Japanese brand name.
("せぶんいれぶん" to "セブン-イレブン") gives PREFIX,

// kanaTypeAndWidthMatchBothWays: katakana outside U+30A1..U+30F6 with a canonical decomposition.
// ヷ (U+30F7) splits into ワ (U+30EF) + U+3099. Converting to hiragana after the decomposition makes
// "わ" find it. Also guards against widening the range: U+30F9 - 0x60 would be the combining mark
// U+3099.
("わ" to "ヷ") gives PREFIX,
("ヹ" to "ヹ") gives EXACT,
```

Priority: the `しよ` → `ジョルダン乗換案内` row and the `こひ` → `コーヒー` row matter most. The first is the most common real case where both rules are needed together. The second keeps a very common character from being dropped by mistake. The `ヷ` / `ヹ` rows are edge-case guards and can be left out.

## Notes

- `("ば" to "ぱあ") gives null`: right. On the 12-key keyboard, `ぱ` is typed `は` → `ば` → `ぱ`, so `ば` shows for one keystroke and the results flicker once. That is acceptable, and making `ば` find `ぱ` would be wrong.
- `("きゃの" to "キヤノン") gives null`: consistent with "the reverse direction is not handled". It is a real but small gap (`キヤノン`, `キユーピー`, `富士フイルム` use full-size kana where people say a small one). I am fine with leaving it out for now.
- `ヶ` (U+30F6) is read "ga" or "ka" in names like `霞ヶ関`, so users type `が`, and `が` will not find `ヶ` (the mark is on the query side). This is rare in app names; I am not asking for a row.
- `ヽ` / `ヾ` (U+30FD / U+30FE) are also outside the conversion range, so `ゞ` and `ヾ` don't match each other. This is negligible in app names.
- The romaji-in-progress pattern (`かm`) was decided against. Users of the QWERTY romaji layout will see the list empty and refill on every consonant keystroke. That is the main remaining rough edge for Japanese after this change, apart from kanji readings, which need aliases.
- Japanese names often separate words with `・` (U+30FB) or spaces. Neither may be left out under the rules (spaces are explicitly not handled), so `ゆーちゅーぶみゅーじっく` does not find `ユーチューブ・ミュージック`. I am not asking for it now, since prefix typing usually stops before the separator.
- I am not certain which hyphen character the official `セブン‐イレブン` app title uses. If it is U+2010 or U+30FC-like, the row above should use that character. Under the rules, U+30FC must not be treated as a hyphen.
