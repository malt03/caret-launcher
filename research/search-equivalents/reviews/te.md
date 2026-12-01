# Review: Telugu (te)

Reviewed as a native Telugu speaker who uses Android. Rows reviewed: the Telugu row of
`vowelSignsThatSplitIntoVowelSignsStayWhole` and the Telugu row of `zeroWidthCharactersAreIgnored`
in `SearchTextTest.kt`.

## Verdict

ok

Both rows are right, and the rules give good results for Telugu:

- `("కె" to "కై") gives null`: కె = U+0C15 U+0C46 (ka + vowel sign E), కై = U+0C15 U+0C48
  (ka + vowel sign AI, which NFD splits into U+0C46 + U+0C56). E and AI are different vowels with
  their own keys, so E must not find AI. This is exactly the problem raised in my answer, and the
  "vowel signs stay whole" rule fixes it.
- `("సెట్టింగ్లు" to "సెట్టింగ్‌లు") gives EXACT`: the query (U+0C38 U+0C46 U+0C1F U+0C4D
  U+0C1F U+0C3F U+0C02 U+0C17 U+0C4D U+0C32 U+0C41) is what Gboard gives when the user types
  the word, with a conjunct గ్ల. The name has U+200C after the virama, which is how Google's Telugu
  translations write "Settings". Both spellings are real, and EXACT is what a user wants.

No other Telugu rule gives a bad result. Telugu has no letter that decomposes, so every Telugu
vowel sign, the virama, anusvara and nukta stay plain characters. Half-typed text (a consonant before
its vowel sign, or a consonant + virama before a conjunct) is already a prefix of the finished text.

## Changes

none

## Additions

```kotlin
// vowelSignsThatSplitIntoVowelSignsStayWhole
("మై" to "మైక్రోసాఫ్ట్") gives PREFIX, // te: AI finds AI
("మె" to "మైక్రోసాఫ్ట్") gives null, // te: a real name, E does not find AI
("కై" to "కై") gives EXACT, // te: E + AI length mark is AI (NFKC composes it)

// zeroWidthCharactersAreIgnored
("సెట్టింగ్ల" to "సెట్టింగ్‌లు") gives PREFIX, // te: the letter after ZWNJ, while typing
("సెట్టింగ్‌లు" to "సెట్టింగ్లు") gives EXACT, // te: ZWNJ in the query
("నెట్వర్క్" to "మొబైల్ నెట్‌వర్క్") gives PARTIAL, // te: ZWNJ inside the name
("కంటెంట్ను" to "కంటెంట్‍ను") gives EXACT, // te: ZWJ, as in Android's Telugu strings

// digitsOfEveryScriptAreAscii
("౧౨" to "12") gives EXACT, // te: U+0C67 U+0C68
```

Why:

- The first two rows check the AI rule on a real app name, not only on one syllable, and the
  positive row makes sure ై is still found by ై after the change.
- `"కై"` is the two-part spelling of ై. Keyboards do not type it, but text copied from
  elsewhere can have it. NFKC already composes it, so this row only makes sure the new code does not
  break that.
- `"సెట్టింగ్ల"` is the most important ZWNJ row. In practice the user does not type the whole word:
  the search fails as soon as the letter after the hidden ZWNJ is typed. The existing row only checks
  the whole word.
- The ZWJ row comes from the Android 16 framework strings (`values-te/strings.xml` has
  "కంటెంట్‍ను" with U+200D), so Telugu labels have ZWJ as well as ZWNJ.
- The digits row is low priority (Telugu digits are rare in app names), but it checks that the
  Telugu block is covered by "every script's digits".

I checked all code points with Python's `unicodedata` (Unicode 16.0).

## Notes

- I have not run the tests. The expected results above follow the rules in review.md.
- "మొబైల్ నెట్‌వర్క్" (mobile network) is a settings string, not an app name. A realistic ZWNJ
  app label would be "కాంటాక్ట్‌లు" (Contacts) or "మెసేజ్‌లు" (Messages), but I have not checked
  those against a real device, so I used the framework string.
- From my answer, the anusvara vs nasal + virama spelling (ం vs న్) and Latin transliteration are not
  handled, as review.md says. That is fine for now.
