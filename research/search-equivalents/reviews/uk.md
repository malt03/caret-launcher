# Review: Ukrainian (uk)

Reviewed: `apostrophesAreOneCharacter`, `apostrophesAndHyphensMayBeLeftOut`, `kkKyCyrillicLetters` (for effects on Ukrainian), `decomposableLettersOfOtherLanguages`. There are no rows marked `uk` in the test file.

## Verdict

ok

None of the existing rows needs to change. I suggest a few Ukrainian rows below.

## Changes

none

I checked the code points with Python's `unicodedata`. In `apostrophesAreOneCharacter` the apostrophes are U+2019, U+02BB and U+02BC, as the comments say, and the hyphen in "M‐PESA" is U+2010. "ёлка" starts with precomposed ё U+0451, "йогурт" with precomposed й U+0439, and the і in "Күнтізбе" is Cyrillic U+0456, not Latin i. Every expected result in these four methods is what a Ukrainian user would want:

- `apostrophesAreOneCharacter` / `apostrophesAndHyphensMayBeLeftOut`: this is the apostrophe pattern from my answer. Leaving the name's apostrophe out of the query is better than I asked for: many Ukrainians type "мясо" and "пять" without one.
- `kkKyCyrillicLetters`: the one-way letters (ғ қ ң ә ө ұ ү һ found from г к н а о у х) are not used in Ukrainian, so a Ukrainian name never contains them and Ukrainian results can't change. What matters is the row `("кунтизбе" to "Күнтізбе") gives null`. и must not find і: in Ukrainian they are two different letters with different sounds ("кит" whale / "кіт" cat, "лис" fox / "ліс" forest, "нис"…). Please keep і out of that table.
- `decomposableLettersOfOtherLanguages`: "и" finding "й" is a harmless extra hit for Ukrainian too (see my answer). "е" finding "ё" only touches Russian names, and that is welcome.

## Additions

In `apostrophesAreOneCharacter`:

```kotlin
("здоров'я" to "Здоров’я") gives EXACT, // uk: U+0027 in the query, U+2019 in the name
("здоров'я" to "Здоровʼя") gives EXACT, // uk: U+02BC, the apostrophe of official Ukrainian texts
("пʼять" to "П'ять") gives EXACT, // uk: a keyboard that inserts U+02BC, a name with U+0027
```

Why: Ukrainian has all three apostrophes in the wild, and U+02BC is the one Unicode recommends for Ukrainian, so it appears in government and official names. The current rows test U+02BC only for Uzbek.

In `apostrophesAndHyphensMayBeLeftOut`:

```kotlin
("здоровя" to "Здоровʼя") gives PREFIX, // uk: the apostrophe is often not typed
("інтернетбанк" to "Інтернет-банк") gives PREFIX, // uk
```

Why: people often leave the apostrophe out of Ukrainian words. "Інтернет-банк" is a usual spelling in Ukrainian bank app names.

In `decomposableLettersOfOtherLanguages` (ї U+0457 = і U+0456 + U+0308):

```kotlin
("киів" to "Київ Цифровий") gives PREFIX, // uk: і finds ї
("київ" to "Киів") gives null, // uk: ї does not find і
```

Why: ї is the Ukrainian letter that this rule actually loosens. "Київ Цифровий" is a real app (Kyiv city services). Typing і in place of ї is common among people who type quickly or are used to a Russian layout, so this result is welcome.

In `otherUndecomposableLettersAreNotChanged` (guard rows, so that a future table doesn't merge Ukrainian letters):

```kotlin
("кит" to "кіт") gives null, // uk: и and і are different letters
("е" to "є") gives null, // uk: є U+0454 does not decompose and is its own letter
```

Optional, only if the one-way letter table is extended (see Notes). It would fit in `kkKyCyrillicLetters` or in a `ukGhe` method:

```kotlin
("гудзик" to "Ґудзик") gives PREFIX, // uk: г finds ґ (U+0491)
("ґ" to "г") gives null,
```

## Notes

- **г → ґ** (from my answer, nice to have) is not in the rules listed in review.md. It fits the same mechanism as the Kazakh/Kyrgyz letters: a letter that doesn't decompose, found from the letter people type in its place. ґ was out of the alphabet from 1933 to 1990, and many people still type г. Leaving it out doesn't give a wrong result, only a missed one in rare names, so this is not a blocker.
- **Cyrillic і vs Latin i** (low priority in my answer) is not handled. That's fine. I don't think a null row is needed for it.
- I don't know which "other" apostrophe variants the implementation folds. Ukrainian text sometimes has the backtick ` (U+0060) or ´ (U+00B4) where an apostrophe should be (from desktop layouts). They are rare in app names, so folding them is not important. If they are folded, a row like `("п'ять" to "П`ять") gives EXACT` would cover it.
- I'm not sure of specific Play Store titles that contain an apostrophe. "Здоров’я", "П'ять", "Інтернет-банк" are common words in names, not verified titles. "Київ Цифровий" is a real app name.
