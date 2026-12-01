# Mongolian review

## Verdict

ok

None of the existing rows needs to change. There is no row with Mongolian text yet. I suggest a few under Additions.

## Changes

none

From a Mongolian point of view, the rows in `kkKyCyrillicLetters` that concern the shared letters are right:

- `("суроттор" to "Сүрөттөр") gives PREFIX` and `("жондоолор" to "Жөндөөлөр") gives PREFIX` are exactly what a Mongolian user wants for `о` → `ө` and `у` → `ү`. These are the Kyrgyz words; Mongolian has the same two letters at the same code points.
- `("ө" to "о") gives null` is right: someone who typed `ө` means `ө`.
- I checked the code points with `unicodedata`. `ө` is U+04E9 and `ү` is U+04AF in every row (no Latin or other lookalikes).

The general rows that touch Mongolian are fine too:

- `("и" to "йогурт") gives PREFIX` and `("е" to "ёлка") gives PREFIX` in `decomposableLettersOfOtherLanguages`. Mongolian counts `й` and `ё` as letters of their own, but one-way matching only adds candidates, so I accept it (as in my answer).

## Additions

Please add these to `kkKyCyrillicLetters`, tagged `// mn`. The comment above the method already names mn.

- `("тор" to "Төрийн банк") gives PREFIX` — `о` finds `ө`. Төрийн банк is the State Bank of Mongolia, and its name is often written in Cyrillic.
- `("торийн банк" to "Төрийн банк") gives PREFIX` — the whole name typed on a keyboard without `ө` is still found. It is not exact, because something was left out.
- `("төрийн банк" to "Төрийн банк") gives EXACT` — with the right letter it is exact.
- `("унэ" to "Үнэ") gives PREFIX` — `у` finds `ү` at the start of a word (Үнэ means "price").
- `("ү" to "у") gives null` — the mirror of the existing `("ө" to "о")` row: the marked letter does not find the plain one. `ус` (water) and `үс` (hair) are different words.
- `("ОНООДОР" to "Өнөөдөр") gives PREFIX` — lowercasing, then four `о` → `ө` in one word (Өнөөдөр means "today"). It also checks that capital `Ө` (U+04E8) lowercases to `ө` (U+04E9) before the one-way rule is applied.
- `("толбор" to "Төлбөр") gives PREFIX` — a common word in payment app names (Төлбөр means "payment").

## Notes

- The rules leave out transliteration, so `("khaan" to "Хаан банк")` and `("хаан" to "Khan Bank")` give null. I agree that this is out of scope. Many Mongolian apps use Latin brand names, and the user-registered search strings cover the rest.
- The old Windows-1251 font workaround (`є` U+0454 for `ө`, `ї` U+0457 for `ү`) is not handled. That is fine: it does not appear in app names today, so no row is needed.
- I skipped the traditional Mongolian script (U+1800 block) because app names in it are very rare on Android. After NFKC, U+202F narrow no-break space becomes a space, so it is handled. The free variation selectors U+180B–U+180D and U+180F are Mn marks that no letter decomposes into, so under the new rules they stay plain characters. A plain query will therefore not find a name containing them. This is acceptable, given how rare such names are.
- The one-way letter table is shared by every language. A table that also makes `у` find Kazakh `ұ` (U+04B1) would not hurt Mongolian, because Mongolian names never contain `ұ`.
- `SearchText.kt` is not implemented yet (it has 28 lines), so I reviewed against the rules in `review.md` and the test class comment, not against the code's behaviour.
- The app names come from memory. I am confident about Төрийн банк and the ordinary words (Үнэ, Өнөөдөр, Төлбөр), but not about the exact labels of Google apps in Mongolian, so I did not use any.
