# Review: Hebrew (iw)

Reviewed `iwFinalFormsAndPoints` in `SearchTextTest.kt` (no other rows in the file are marked iw).
I checked the code points with Python's `unicodedata`.

## Verdict

changes needed

The final-form rows are right. The problem is the rule for points. Only the points that some
letter decomposes into (from the presentation forms U+FB1D–U+FB4F) are left out one way:

| Covered (a presentation form decomposes into it) | |
|---|---|
| U+05B4 hiriq, U+05B7 patah, U+05B8 qamats, U+05B9 holam | vowels |
| U+05BC dagesh/mapiq, U+05BF rafe, U+05C1 shin dot, U+05C2 sin dot | other points |

All the other Hebrew marks stay plain characters:

- Very common vowel points: **U+05B0 sheva**, **U+05B5 tsere** and **U+05B6 segol**. Sheva and
  segol are on almost every pointed word.
- Common vowel points: U+05BB qubuts, U+05B1 hataf segol, U+05B2 hataf patah, U+05B3 hataf qamats.
- Less common: U+05BA holam haser for vav, U+05BD meteg, U+05C7 qamats qatan, U+05C4/U+05C5 upper
  and lower dots.
- All cantillation marks, U+0591–U+05AF (Bible apps).

So most pointed names are still not found from the unpointed word: "ספר" does not find "סֵפֶר"
(tsere, segol), and "ברכות" does not find "בְּרָכוֹת" (sheva). That is the exact failure the one-way
rule is meant to prevent. The test row "שַׁבָּת" passes only because it happens to use only covered
points (patah, shin dot, dagesh, qamats). To a Hebrew reader, sheva and segol are the same kind of
thing as patah and qamats, and no one would expect the search to treat them differently.

Proposed rule: treat every Hebrew mark (General_Category Mn in U+0591–U+05C7) as one-way, the
same way the Arabic harakat are handled. None of them is ever typed in place of a letter, and none
is a separate letter, so this cannot cause a wrong match. The class comment would change from
"the points that letters decompose into" to "Hebrew points and cantillation marks".

## Changes

- The method's KDoc, "the points that letters decompose into are left out", should become
  "Hebrew points and cantillation marks are left out one way" (see Verdict).
- The existing rows stay as they are. All six are correct and realistic:
  - `("שעון" to "שעונים") gives PREFIX`: ן U+05DF folded to נ U+05E0. Correct.
  - `("וואטסאפ" to "וואטסאף") gives EXACT`: both spellings are in real use. Correct.
  - `("ך" to "כ")`, `("ם" to "מ")`, `("ץ" to "צ") gives EXACT`: correct.
  - `("שבת" to "שַׁבָּת") gives PREFIX`: correct. It is PREFIX and not EXACT because points were
    left out, which matches the rules.

## Additions

Points that no letter decomposes into (these fail under the current rule and should pass):

```kotlin
("ספר" to "סֵפֶר") gives PREFIX,        // U+05B5 tsere, U+05B6 segol
("ברכות" to "בְּרָכוֹת") gives PREFIX,    // U+05B0 sheva (with dagesh, qamats, holam)
("חמש" to "חֻמָּשׁ") gives PREFIX,        // U+05BB qubuts
("אלהים" to "אֱלֹהִים") gives PREFIX,    // U+05B1 hataf segol
("מלך" to "מֶלֶךְ") gives PREFIX,        // segol, and sheva on a final kaf
("תפ" to "תְּפִלָּה") gives PREFIX,       // sheva right after the first letter
("בראשית" to "בְּרֵאשִׁ֖ית") gives PREFIX, // U+0596 tipeha (cantillation), Bible apps
("לך" to "מֶלֶךְ") gives PARTIAL,        // partial match across points and a final form
```

A query with a point finds only the same point (one way, as for the other marks):

```kotlin
("שׁבת" to "שַׁבָּת") gives PREFIX,      // U+05C1 shin dot in the query, also in the name
("שׂ" to "שַׁבָּת") gives null,          // U+05C2 sin dot does not find shin dot
("ש" to "שָׂרָה") gives PREFIX,          // a plain shin finds a sin
("סֶ" to "סֵפֶר") gives null,            // segol does not find tsere
("סֵ" to "סֵפֶר") gives PREFIX,
```

A presentation form is the letter with its point (NFKC already gives this):

```kotlin
("שבת" to "שׁבת") gives PREFIX,     // U+FB2A SHIN WITH SHIN DOT
("שׁבת" to "שׁבת") gives EXACT,
```

The remaining final-form pairs and the other direction:

```kotlin
("ן" to "נ") gives EXACT,
("ף" to "פ") gives EXACT,
("כ" to "ך") gives EXACT,
("מחשבונ" to "מחשבון") gives EXACT,    // a regular letter typed at the end of a word
("שבון" to "מחשבון") gives PARTIAL,
```

Geresh, gershayim and maqaf, if they are to be included in "apostrophes" and "hyphens" (see Notes):

```kotlin
("צ'יפס" to "צ׳יפס") gives EXACT,      // U+05F3 geresh is an apostrophe
("ציפס" to "צ׳יפס") gives PREFIX,      // the name's geresh may be left out
("רב-קו" to "רב־קו") gives EXACT,      // U+05BE maqaf is a hyphen
("רבקו" to "רב־קו") gives PREFIX,      // the name's maqaf may be left out
```

## Notes

- Code points: every Hebrew string in the existing rows and in the additions is the ordinary
  letters U+05D0–U+05EA plus points. The pointed spellings are standard ("סֵפֶר", "בְּרָכוֹת",
  "חֻמָּשׁ", "אֱלֹהִים", "מֶלֶךְ", "תְּפִלָּה", "שָׂרָה"). "בְּרֵאשִׁ֖ית" is Genesis 1:1 with its
  tipeha accent.
- The order of points: the order they are typed in differs between keyboards and sources (for
  example shin + patah + shin dot or shin + shin dot + patah). NFD sorts them by combining class,
  so that should not matter, but a test like `("שׁבת" to "שַׁבָּת")` covers it.
- "תפלה" against "תְּפִלָּה": the unpointed everyday spelling is "תפילה" (with yod, ktiv male), not
  "תפלה". Since this is a spelling difference and not a character difference, "תפילה" will not
  find the pointed "תְּפִלָּה", and that is fine. That is why the addition for this word uses only
  the prefix "תפ".
- Geresh U+05F3 and gershayim U+05F4: the rules say "apostrophe variants", but it is not clear
  whether U+05F3 counts as one. It should, because the phone keyboard gives ' (U+0027) for it. The
  gershayim U+05F4 is typed as " (U+0022), which is not an apostrophe. Treating " / ״ as one
  character and letting the name's gershayim be left out ("צהל" finds "צה״ל") would also help, but
  it is lower priority.
- Maqaf U+05BE: whether it counts as a hyphen for the "may be left out" rule is also unclear. It
  should. It is rare in app names.
- Bidirectional marks (U+200E LRM, U+200F RLM) are not in the zero-width list. They are invisible
  like the zero-width characters, and they appear in mixed Hebrew/Latin text. It is worth adding
  them, for example `("כאן 11" to "כאן ‎11") gives EXACT`. I am not sure how often real app
  labels contain them.
- Extending the one-way rule to all Hebrew marks is the one change that matters. Everything else
  here is low priority.
