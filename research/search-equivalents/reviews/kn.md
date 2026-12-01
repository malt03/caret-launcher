# Review: Kannada (kn)

Reviewed: `vowelSignsThatSplitIntoVowelSignsStayWhole` (kn rows), `zeroWidthCharactersAreIgnored`
(kn row). No other rows in the file are marked kn. Code points were checked with Python's
`unicodedata` (Unicode 16.0).

## Verdict

ok

The kn rows are correct and give what a Kannada user wants under the rules:

- `("ಫೆ" to "ಫೋನ್") gives null`: ಫ U+0CAB, ೆ U+0CC6, ೋ U+0CCB, ನ U+0CA8, ್ U+0CCD. ಫೋನ್ is the
  real Kannada name of the Phone app, and keeping ೋ whole stops e from finding oo. This is the
  most important Kannada row.
- `("ಿ" to "ೀ") gives null`: U+0CBF / U+0CC0. The expectation is right (see the optional change
  below).
- `("ಸೆಟ್ಟಿಂಗ್ಗಳು" to "ಸೆಟ್ಟಿಂಗ್‌ಗಳು") gives EXACT`: the spelling and code points are right
  (ಸ ೆ ಟ ್ ಟ ಿ ಂ ಗ ್ [ZWNJ] ಗ ಳ ು), and it is the Android Settings label with ZWNJ before the
  plural ಗಳು. A user types it without ZWNJ, so EXACT is right.

Keeping two-part vowel signs whole fixes the problem I raised in my answer: e no longer finds
ai, o or oo. I accept the cost that short vowels no longer find long ones (ಕಿ does not find ಕೀ).
That was only a "nice to have" for loanwords, and having no folding is better than folding only
some vowels.

## Changes

Nothing is required. One optional change:

- `("ಿ" to "ೀ") gives null` → `("ಕಿ" to "ಕೀ") gives null` (the comment `// kn: i does not find ii`
  stays). A bare vowel sign with no consonant is a string nobody types and no app name has.
  With a consonant, the row tests the same thing in a form a user would type. The expected result
  stays null.

## Additions

In `vowelSignsThatSplitIntoVowelSignsStayWhole`. These rows check that a whole sign is not
matched as a set of marks either:

- `("ಫೊ" to "ಫೋಟೋಗಳು") gives null, // kn: o does not find oo` — ೊ U+0CCA is ೆ+ೂ and ೋ U+0CCB is
  ೆ+ೂ+ೕ. If the "query marks must be among the name's marks" rule were ever used here, o would
  find oo. ಫೋಟೋಗಳು is the Kannada label of Google Photos.
- `("ಫೇ" to "ಫೋನ್") gives null, // kn: ee does not find oo` — ೇ (ೆ+ೕ) and ೋ (ೆ+ೂ+ೕ) both contain
  ೕ, so this catches the same subset mistake.
- `("ಫೆ" to "ಫೈಲ್‌ಗಳು") gives null, // kn: e does not find ai` — ೈ U+0CC8 is ೆ+ೖ. ಫೈಲ್‌ಗಳು
  is the Files app.
- `("ಫೋ" to "ಫೋಟೋಗಳು") gives PREFIX, // kn` — a whole sign still finds itself.

In `precomposedAndDecomposedLettersAreTheSame`:

- `("ಫೋನ್" to "ಫೋನ್") gives EXACT, // kn` — older fonts and converters store ೋ
  as its parts. NFKC turns them back into U+0CCB (I checked), so the stored text and the typed
  text are the same.

In `zeroWidthCharactersAreIgnored`:

- `("ಧರ್ಮಸ್ಥಳ" to "ಧರ‍್ಮಸ್ಥಳ") gives EXACT, // kn: ZWJ` — the older way to show a visible ರ್
  instead of the arkavattu puts ZWJ between ರ and the virama. Dharmasthala is a real place name
  used in temple and travel apps.

In `digitsOfEveryScriptAreAscii`:

- `("೧೧೨" to "112 India") gives PREFIX, // kn` — Kannada digits ೦–೯ are U+0CE6–U+0CEF. 112 India
  is the government emergency app.

## Notes

- Nukta: Kannada has no precomposed nukta letters, so under the stated rules ಼ U+0CBC is a mark
  that no letter decomposes into and stays a plain character. That makes
  `("ಫೋನ್" to "ಫ಼ೋನ್")` null, while Hindi `("फोन" to "फ़ोन")` gives PREFIX. I would mildly prefer
  PREFIX for Kannada too, but nukta is rare in Kannada, so null is acceptable. If the
  implementation makes every nukta (ccc 7) one-way, as the hiNukta row with the decomposed फ़
  suggests, please add this row as PREFIX. Otherwise add it as null to record the behavior.
- The virama ್ U+0CCD has ccc 9. It must stay a plain character, as Devanagari's does in
  `marksTypedAsCharactersMatchAsBefore` (`"कष"` does not find `"क्ष"`). The Kannada version would be
  `("ಕಷ" to "ಕ್ಷೇಮ") gives null`. I left it out because the Devanagari row already covers the
  same logic.
- The Android label strings (ಫೋನ್, ಫೋಟೋಗಳು, ಫೈಲ್‌ಗಳು, ಸೆಟ್ಟಿಂಗ್‌ಗಳು) are from memory. Whether
  each one really has ZWNJ may differ by Android version, but the test rows do not depend on that.
- I could not run the tests: `SearchText.kt` still has the TODO and does not implement the new
  rules yet.
