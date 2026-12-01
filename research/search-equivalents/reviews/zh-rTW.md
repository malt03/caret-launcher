# Review: Chinese, Traditional, Taiwan (zh-rTW)

## Verdict

ok

The two rows in `zhTwTai` are right: a user who types 「台北通」 wants 「臺北通」 as an exact match, and a user who types 「臺灣」 (rare, but government staff and careful writers do) wants 「台灣」 as an exact match. Folding 臺 to 台 on both sides is the correct rule, and nothing is left out of the query, so EXACT is right. The code points are correct: 台 U+53F0, 臺 U+81FA, 北 U+5317, 通 U+901A, 灣 U+7063, all CJK unified ideographs (no compatibility ideographs). 「臺北通」 is a real app name (the Taipei City government's TaipeiPass app). None of the general rules gives a bad result for Traditional Chinese.

## Changes

none

## Additions

- `("台" to "臺灣銀行") gives PREFIX` — the most common real case: one character typed, a public-sector name written with 臺 (Bank of Taiwan's app).
- `("台南" to "臺南市") gives PREFIX` — 臺 at the start, followed by more text; checks the fold inside a prefix match, not only a whole-string match.
- `("台灣" to "國立臺灣博物館") gives PARTIAL` — 臺 in the middle of a name; checks the fold also applies inside a partial match. Names of this shape (「國立臺灣…」) are common for public institutions; this exact label is illustrative.
- `("臺北" to "台北捷運Go") gives PREFIX` — the other direction inside a longer name (query has 臺, name has 台), to show the fold is two-way and not only "台 finds 臺".
- `("台" to "颱風") gives null` — 颱 U+98B1 (typhoon) is a different character. In Simplified Chinese both 颱 and 臺 become 台, so this guards against the 臺 rule being implemented through a Traditional-to-Simplified table, which would bring in other merges too. A weather app may well be called 「颱風…」.
- `("台" to "檯燈") gives null` — 檯 U+6AAF (table, as in a desk lamp) is also a different character that only Simplified writes as 台. Same reason as above.

## Notes

- I suggested in my answer that variant pairs such as 裡/裏, 為/爲, 啟/啓, 眾/衆, 溫/温, 說/説, 線/綫 be folded too, as nice to have. They are not in the rules, and I agree that 臺/台 alone is the part that matters; the others mostly come from Hong Kong or Japanese-origin labels and are rare on a Taiwan phone. If a variant table is added later, the same guard rows (颱, 檯) still apply.
- Simplified/Traditional and Zhuyin (Bopomofo) reading search are not handled, as stated. I did not add rows that pin them to null (e.g. `("台湾" to "臺灣")`), because such rows would only get in the way when the feature is added.
- Digits: 〇 U+3007 is category Nl with numeric value 0, not Nd. If "every script's digits become ASCII digits" is implemented with a numeric value rather than the Nd category, 〇 would turn into "0", and that would be wrong (〇 is used as a written character in names and years). Chinese numerals like 一 have no numeric value in the main Unicode data (only in Unihan), so they are safe either way. I did not add a row because 〇 in an app name is rare; it is only something to keep in mind for the implementation.
- The Zhuyin neutral-tone mark ˙ U+02D9 becomes U+0020 U+0307 (a space and a combining dot above) under NFKC. It only appears in the query while a Zhuyin syllable is being composed, and nothing matches it either way, so it is harmless under the one-way mark rule. Mentioned only in case the implementation treats a mark after a space specially.
- I am not sure the 臺→台 rule is meant to apply in every locale. I think it should: in Japanese 臺 is the old form of 台 as well, so folding does no harm there.
