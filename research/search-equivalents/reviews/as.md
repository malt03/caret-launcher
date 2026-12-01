# Review: Assamese (as)

## Verdict

ok (the existing rows are correct; the additions below are recommended)

## Changes

None. Checked with `unicodedata`:

- `asRa`: `ৰ` is U+09F0 (BENGALI LETTER RA WITH MIDDLE DIAGONAL), `র` is U+09B0 (BENGALI LETTER RA); `ঘৰ` / `ঘর` are U+0998 + U+09F0 / U+09B0. Both rows give EXACT, which is what an Assamese user wants. `ঘৰ` ("house") is a real word but not an app name; it is fine as a minimal row. A realistic row in a conjunct is added below.
- `vowelSignsThatSplitIntoVowelSignsStayWhole`, Bengali-script rows: `ফে` = U+09AB U+09C7, `ফোন` = U+09AB U+09CB U+09A8 (U+09CB decomposes into U+09C7 + U+09BE). `ফে` not finding `ফোন` (null) is right for Assamese too: e and o are different vowels. `ফো` finding `ফোন` as PREFIX is right. (`ফোন` is the Bengali spelling; the Assamese one is `ফ’ন`, but the row is labelled bn and is valid for both.)

## Additions

Assamese ra in realistic names (both ways, inside a conjunct):

- `("কেমেরা" to "কেমেৰা") gives EXACT` — "Camera" in Assamese, typed on a Bengali keyboard that has no `ৰ`.
- `("প্রতিদিন" to "প্ৰতিদিন") gives EXACT` — ra-phala after a hasanta (U+09CD U+09B0 vs U+09CD U+09F0), as in the news app name `অসমীয়া প্ৰতিদিন`.
- `("প্ৰতি" to "প্রতিদিন") gives PREFIX` — the other direction, with a prefix.

The other two-part vowel sign, and the second half of `ো`:

- `("কে" to "কৌশল") gives null` — U+09CC splits into U+09C7 + U+09D7; e must not find au.
- `("কৌ" to "কৌশল") gives PREFIX`
- `("ফা" to "ফোন") gives null` — the `া` half of `ো` must not find it either.

Bengali-script nukta letters (U+09DC, U+09DD, U+09DF are composition exclusions, so NFKC already leaves them as base + U+09BC; the one-way rule must still apply):

- `("অসমীযা" to "অসমীয়া") gives PREFIX` — `য` finds `য়` in the language's own name.
- `("অসমীযা" to "অসমীয়া") gives PREFIX` — the same with the precomposed U+09DF.
- `("অসমীয়া" to "অসমীয়া") gives EXACT`
- `("ঘডী" to "ঘড়ী") gives PREFIX` — "Clock".
- `("অসমীয়া" to "অসমীযা") gives null` — not the reverse.

The apostrophe used as a vowel marker in the middle of a word (the most common Assamese case of the general rule):

- `("ফন" to "ফ’ন") gives PREFIX` — "Phone"; most people leave the marker out.
- `("ফ'ন" to "ফ’ন") gives EXACT` — U+0027 typed, U+2019 in the name.
- `("ম'বাইল" to "ম’বাইল ডেটা") gives PREFIX`

Bengali-Assamese digits:

- `("১২৩" to "123") gives EXACT` — U+09E7–U+09E9.

ZWNJ after a hasanta:

- `("ক্ষমা" to "ক্‌ষমা") gives EXACT`

Optional (only if the one-way letter list is extended; I rated it nice to have):

- `("বাই" to "ৱাই-ফাই") gives PREFIX` — Bengali keyboards have no `ৱ` (U+09F1), so people type `ব` (U+09AC) for it. Not the reverse: `("ৱা" to "বাংলা") gives null`. If this is not adopted, no row is needed.

## Notes

- Keeping `ো` / `ৌ` whole has one small cost: on keyboards where `ো` is typed as `ে` then `া`, the query after the first key (`ফে`) briefly finds nothing until the second key. That is much better than letting e find o, so I agree with the rule.
- Not handled, and I agree they can wait: short/long vowels (`ি`/`ী`, `ু`/`ূ`, e.g. `ঘড়ি` vs `ঘড়ী`), `ৎ` vs `ত্`, and romanized Assamese. With the current rules `("ঘড়ি" to "ঘড়ী") gives null`; that is acceptable, since users can register a keyword.
- Treating `ৰ` and `র` as the same affects Bengali users too (a `র` query finds Assamese names). I see no harm there; `ৰ` is not used in Bengali.
- I have not confirmed the exact Assamese strings in Android (`ফ’ন` with U+2019 vs U+0027, `ঘড়ী` vs `ঘড়ি`); the rows use the usual spellings.
