# Review: Belarusian (be)

## Verdict

ok

Every expected result in the four methods I reviewed (apostrophesAreOneCharacter, apostrophesAndHyphensMayBeLeftOut, kkKyCyrillicLetters, decomposableLettersOfOtherLanguages) is right for a Belarusian user, and none of the rules gives a bad result for Belarusian. The test file has no rows marked `be`. The only change I suggest is to add Belarusian rows (below), mostly for ў and the apostrophe, which is a real letter-like character in Belarusian spelling.

## Changes

none

I checked the code points of every non-ASCII character in the four methods with Python's `unicodedata`, and they are all correct. "ё" is U+0451 (NFD е U+0435 + U+0308), "й" is U+0439 (NFD и U+0438 + U+0306), "і" in "Күнтізбе" is U+0456, "и" in "кунтизбе" is U+0438, "’" is U+2019, "ʼ" is U+02BC, and "‐" is U+2010.

- `("кунтизбе" to "Күнтізбе") gives null`: agreed, and this one matters for Belarusian. и must not find і. A Belarusian keyboard has no и, and і is a letter of its own in Belarusian (and Ukrainian), so this is the correct boundary.
- `("е" to "ёлка") gives PREFIX` and `("ё" to "елка") gives null`: right for Belarusian too. Belarusian spelling always writes ё, so names have it, and people who type е out of Russian habit should find it.
- The Kazakh/Kyrgyz one-way letters (г→ғ, у→ү/ұ, к→қ, а→ә, х→һ, о→ө, н→ң) don't hurt Belarusian. Those letters never occur in Belarusian names, so a Belarusian query can only find more names if Kazakh or Kyrgyz names happen to be on the phone, which is harmless. None of them touches ў, і, ё, э or ы.

## Additions

ў (U+045E, NFD у U+0443 + U+0306), the letter that is most specific to Belarusian. These are system app labels in the Belarusian locale ("Слоўнік" = dictionary, "Здароўе" = health):

```kotlin
("слоунік" to "Слоўнік") gives PREFIX, // be: у finds ў (people on a Russian layout have no ў key)
("слоўнік" to "Слоўнік") gives EXACT,
("здароу" to "Здароўе") gives PREFIX,
("ў" to "у") gives null, // one way
("ў" to "ү") gives null, // ў is not tied to the Kazakh/Kyrgyz letters
("ў" to "ұ") gives null,
```

Apostrophe: in Belarusian the apostrophe is part of the spelling (where Russian has ъ), e.g. "Надвор'е" (weather), "Аб'явы" (classified ads). Names use ' (U+0027), ’ (U+2019) or ʼ (U+02BC), and the keyboard doesn't always insert the same one:

```kotlin
("надвор'е" to "Надвор’е") gives EXACT, // be: U+0027 and U+2019
("надвор’е" to "Надворʼе") gives EXACT, // be: U+2019 and U+02BC
("аб'явы" to "Абʼявы") gives EXACT,
```

Leaving the apostrophe out, which many people do when typing quickly ("надворе"):

```kotlin
("надворе" to "Надвор’е") gives PREFIX, // be
("абявы" to "Аб'явы") gives PREFIX,
("надвор'е" to "Надворе") gives null, // not the other way
```

A hyphen in a Cyrillic name. "Е-доставка" is a Belarusian grocery delivery service:

```kotlin
("едоставка" to "Е-доставка") gives PREFIX, // be (name in Russian, used in Belarus)
("доставка" to "Е-доставка") gives PARTIAL,
```

## Notes

- I'm not sure whether "Е-доставка" is written with a Cyrillic Е (U+0415) or a Latin E in its current Play listing. If it's Latin, the row still tests the hyphen rule (in mixed script), but then a Cyrillic "е" query would not find it. That is the Latin/Cyrillic look-alike case, which I said in my answer is not needed. If in doubt, replace it with any Cyrillic hyphenated name.
- "Надвор'е" and "Слоўнік" are realistic Belarusian labels (weather app/widget, dictionary), but I don't know of a specific Play app that uses exactly these titles. They stand in for the Belarusian labels of common apps.
- Nothing in the rules covers the Belarusian і vs Russian и pair or Łacinka. That matches my answer (not needed).
- I couldn't check the behaviour against the implementation: `SearchText.kt` in the working tree doesn't have the new rules yet, so this review is only about the expected results.
