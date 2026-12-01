# Review: Tamil (ta)

Rows reviewed: the Tamil rows of `vowelSignsThatSplitIntoVowelSignsStayWhole` (the only rows marked `ta`).

## Verdict

ok

Both Tamil rows are what a Tamil user wants under the rules, and the code points are right (checked with
`unicodedata`):

- `("கெ" to "கொ") gives null`: க U+0B95 + ெ U+0BC6 against க U+0B95 + ொ U+0BCA (NFD ெ U+0BC6 + ா U+0BBE,
  both vowel signs). கெ (ke) and கொ (ko) are different syllables, so not finding it is correct. In my answer I
  said finding it would also be acceptable, because a keyboard that builds ொ in two steps passes through "கெ".
  Keeping the vowel sign whole is equally fine and matches today's behavior.
- `("ஒ" to "ஔ") gives PREFIX`: ஒ U+0B92 against ஔ U+0B94 (NFD ஒ U+0B92 + ௗ U+0BD7). ஔ is drawn as ஒ plus
  the au mark, and people often type it as ஒ + ள, so "ஒ" finding it is natural.

## Changes

None.

## Additions

Rows that follow from the current rules (for `vowelSignsThatSplitIntoVowelSignsStayWhole` or the plain-string
tests). They use real labels from a phone set to Tamil and cover the other two Tamil vowel signs that split in
two:

```kotlin
("தொ" to "தொடர்புகள்") gives PREFIX, // ta: Contacts
("தெ" to "தொடர்புகள்") gives null, // ta: e does not find o (ொ = ெ + ா)
("கே" to "கோப்புகள்") gives null, // ta: ee does not find oo (ோ = ே + ா)
("கெ" to "கௌரவம்") gives null, // ta: e does not find au (ௌ = ெ + ௗ, both vowel signs)
("கா" to "கொ") gives null, // ta: ா typed alone must not find the right half of ொ
("க" to "கொ") gives PREFIX, // ta: the consonant alone finds it, as today
("ஔ" to "ஒ") gives null, // ta: no reverse direction
("ஒ" to "ஔவையார்") gives PREFIX, // ta
```

Why the `கா` row matters: ொ decomposes into ெ + ா. If an implementation compares the decomposed name as a
plain string, "கா" must still not be found inside கொ.

Row checking that the two-code-point spelling and the single code point are the same (NFKC already does this):

```kotlin
("தொ" to "தொடர்புகள்") gives PREFIX, // ta: ொ typed as ெ + ா
("கௌ" to "கௌ") gives EXACT, // ta: ௌ typed as ெ + ௗ
```

Optional: rows for a small Tamil table, if one is added. This is pattern 2 and pattern 3 of my answer, both
"nice to have". I am not asking for them; skip them if the tables are not added.

- ௗ (U+0BD7) and ள (U+0BB3) are the same on both sides. U+0BD7 only occurs in ௌ and ஔ, and it looks the same
  as ள in almost every font. Many people write ௌ as ெ + ள and ஔ as ஒ + ள. Fold it after decomposing, as
  U+0BD7 → U+0BB3; NFKC would recompose ெ + ௗ otherwise. A side effect is that "கெ" would then find "கௌ" as a
  plain prefix, which is fine because people type கெள for it anyway.

  ```kotlin
  ("ஒளவையார்" to "ஔவையார்") gives EXACT, // ta: ஔ typed as ஒ + ள
  ("ஔவை" to "ஒளவையார் ஆத்திசூடி") gives PREFIX, // ta
  ("மெளனம்" to "மௌனம்") gives EXACT, // ta: ௌ typed as ெ + ள
  ("கெ" to "கௌரவம்") gives PREFIX, // ta: replaces the null row above if this table is added
  ```

- ஶ (U+0BB6) and ஸ (U+0BB8) are the same on both sides. ஶ is used almost only in ஶ்ரீ, which looks the same
  as ஸ்ரீ.

  ```kotlin
  ("ஸ்ரீ" to "ஶ்ரீ ரங்கம்") gives PREFIX, // ta: Sri with SA finds Sri with SHA
  ("ஶ்ரீ" to "ஸ்ரீ ராமஜெயம்") gives PREFIX, // ta
  ```

## Notes

- ஔ (a letter + ௗ) is one-way, but ௌ (ெ + ௗ, two vowel signs) stays whole. So "ஒ" finds "ஔவையார்", while
  "கெ" does not find "கௌரவம்". This is a small inconsistency within Tamil, but it follows the general rule and
  neither result is wrong to a Tamil user. The optional ௗ/ள table above would make them consistent.
- Not covered by the rules, and fine to leave for now: a pulli at the end of the query, from phonetic
  keyboards that put "க்" in the field before the vowel. `("க்" to "கடிகாரம்")` is null today; ideally it would
  be PREFIX, but only when the pulli is the last character of the query. I am unsure how many current keyboards
  do this.
- Tamil digits ௦–௯ becoming ASCII is correct but does not matter in practice: Tamil app names use 0–9.
- Zero-width characters: Tamil rarely uses ZWJ or ZWNJ (only to block the க்ஷ ligature), so removing them is
  harmless.
- I could not check the exact Tamil labels of Google's apps on a device. "தொடர்புகள்" (Contacts) is certain;
  "கோப்புகள்" (Files) is how I remember it.
