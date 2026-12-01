# Croatian (hr)

## Patterns

### 1. „d” → „đ” (letter that does not decompose, typed without its stroke)

- Characters: `đ` U+0111 LATIN SMALL LETTER D WITH STROKE (`Đ` U+0110 lowercases to it). Query side: `d` U+0064.
- Direction: one-way, `d` in the query matches `đ` in the name. `đ` in the query should still match only `đ`.
- Frequency: typing Croatian without diacritics ("ošišana latinica", literally "shaved Latin") is very common. People type on English layouts, or skip the long-press for speed, and write `c s z` for `č ć š ž` and `d` for `đ`. The planned decomposition already covers `č ć š ž` (they decompose to c/s/z + caron/acute). `đ` has no decomposition, so it would be the only Croatian letter that breaks this habit. Few app names contain `đ`, so the case is rare but noticeable when it happens.
- App name examples: "e-Građani" (the government e-services app; a user types "gradani"); place names in transit and tourism apps, such as "Đakovo" and "Međugorje".
- Inclusion: must. It is cheap, and without it the "type without diacritics" behaviour is inconsistent for exactly one letter of the alphabet.

### 2. „dj” → „đ” (traditional ASCII spelling of đ)

- Characters: query `dj` (U+0064 U+006A) ↔ name `đ` U+0111.
- Direction: one-way, `dj` in the query matches `đ` in the name. The reverse direction is not needed (a name containing "dj" should not match a query "đ").
- Frequency: "dj" is the established fallback for `đ` when diacritics are unavailable (in older systems, e-mail addresses and domain names, e.g. "Gradjani"). Plain "d" (pattern 1) is at least as common in casual typing. Both habits exist.
- App name examples: "e-Građani" typed as "gradjani"; "Đakovo" typed as "Djakovo".
- Inclusion: nice to have. It changes the length of the match (two characters against one), so it is more complex to implement than pattern 1. Pattern 1 alone already gives users a working way to find the app.

### 3. „č” ↔ „ć” (similar letters confused when typing)

- Characters: `č` U+010D (c + U+030C caron) and `ć` U+0107 (c + U+0301 acute).
- Direction: both ways (`č` in the query matches `ć`, and `ć` matches `č`).
- Frequency: confusing č and ć is the most common spelling mistake among native speakers; many people, especially in regions where the two sounds have merged in speech, are unsure which one a word takes. However, someone unsure of the letter will usually just type `c`, which the planned rule already handles.
- App name examples: "Večernji list" (typed "Većernji"); place names with "-ić"/"-ič" in maps and transit apps.
- Inclusion: nice to have, low priority. Typing "c" already works with the plan.

## Effects of the planned decomposition

none

`č ć š ž` are separate letters of the Croatian alphabet (they have their own place in alphabetical order), but `c` matching `č`/`ć`, `s` matching `š` and `z` matching `ž` is exactly what Croatian users expect, because typing without diacritics is so common. I can't think of a case where a Croatian user would be bothered by e.g. "c" matching "Čitaj" or "s" matching "Škola". The one-way rule (typing `š` does not match `s`) also matches intuition: if I take the trouble to type the diacritic, I mean that letter.

## Notes

- Digraphs `dž`, `lj`, `nj` are single letters of the alphabet, but are almost always typed as two characters. The single-codepoint forms (U+01C4–U+01CC) are practically never used; NFKC already turns them into two characters (`ǆ` → `dž`, which then decomposes to d + z + caron), so nothing extra is needed.
- Croatian is written only in Latin script. Glagolitic is historical and not used for typing; Cyrillic belongs to Serbian, not Croatian. No script equivalence is needed.
- Digits: only ASCII digits are used. Roman numerals appear in some names but people type them as Latin letters anyway. Nothing needed.
- Keyboard: the Gboard Croatian layout has direct keys (or long-press) for `č ć đ š ž`. There is no composing intermediate state that differs from the final letter.
- A small side effect of the one-way rule: if an app name is officially written without diacritics (some brands drop them, especially in names meant for international use) and the user types the diacritic, it will not match. I don't know any specific real app where this is a real problem, so I didn't list it.
- I am not fully sure of the exact Play Store title of the government app ("e-Građani" vs. "mGrađani" or similar); the example is meant as "an app whose name contains Građani".
