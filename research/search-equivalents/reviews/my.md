# Review: Burmese (my), `myStackedConsonants`

## Verdict

ok

All three rows are what a Burmese user wants, and the code points are right. I would still add the rows below. They pin down the reverse direction and the keyboard states the user actually passes through while typing.

## Changes

none

I checked each row with Python's `unicodedata`. NFKC leaves all of these strings unchanged, except that it composes U+1025 U+102E into U+1026.

- `("ပြက်ခဒိန်" to "ပြက္ခဒိန်") gives EXACT`: the query is U+1015 U+103C U+1000 **U+103A** U+1001 U+1012 U+102D U+1014 U+103A, and the name has **U+1039** in the same place. `ပြက္ခဒိန်` is the correct spelling of "calendar", and `ပြက်ခဒိန်` is how people commonly type it. EXACT is right because the per-language table turns the virama into the asat on both sides, so nothing is left out.
- `("မင်ဂလာ" to "မင်္ဂလာ") gives EXACT`: the name uses kinzi, U+1004 U+103A U+1039 U+1002. `မင်္ဂလာ` (as in `မင်္ဂလာပါ`) is the correct spelling, and `မင်ဂလာ` is the common way it gets typed. Right.
- `("ဥ" to "ဦ") gives PREFIX`: U+1026 decomposes canonically into U+1025 + U+102E, so this follows from the one-way mark rule. It is PREFIX, not EXACT, because the vowel sign was left out. Right. It is also the state the user is in while typing `ဦ`, because keyboards produce U+1025 and then U+102E.

## Additions

```kotlin
("ပြက္ခဒိန်" to "ပြက်ခဒိန်") gives EXACT,
```
The table works on both sides: a name written with the asat is found by a query that uses the stacker.

```kotlin
("ပြက်" to "ပြက္ခဒိန်") gives PREFIX,
```
This is the most important row in practice. Before this change, the match broke at exactly this keystroke: the user typed `ပြက` and then the asat. With the table, the calendar stays in the results.

```kotlin
("ပြက္" to "ပြက္ခဒိန်") gives PREFIX,
("မင်္" to "မင်္ဂလာ") gives PREFIX,
```
These cover the intermediate state where the stacker (or the kinzi) has been typed but the lower consonant has not. The query ends in U+1039, which maps to U+103A, so it must still be a prefix.

```kotlin
("မင္ဂလာ" to "မင်္ဂလာ") gives EXACT,
```
This is the pre-Unicode 5.1 kinzi, U+1004 U+1039 with no asat. Some older keyboards and older text still produce it. Mapping U+1039 to U+103A makes both forms U+1004 U+103A, so this works for free, and a row keeps it working.

```kotlin
("ပြကခ" to "ပြက္ခဒိန်") gives null,
```
This is the boundary. Leaving out the stacker (or the asat) completely is not covered by the table, and I would not want it to be: `ကခ` and `က်ခ` are different syllable structures. This row documents that the decision was deliberate.

```kotlin
("ဦ" to "ဦ") gives EXACT,
("ဦ" to "ဥ") gives null,
```
The first row is what keyboards really produce for `ဦ`, the two code points, which NFKC composes. The second row shows that the marked letter does not find the plain one; that is the one-way rule.

```kotlin
("ငွေလွှဲ" to "ငွေ​လွှဲ") gives EXACT, // my: zero-width space
("mpt၄u" to "MPT4U") gives EXACT, // my: Myanmar digit typed on the Burmese layout
```
Both rows follow from the general rules. They are worth adding as Burmese examples because Burmese text often contains U+200B, and the Burmese keyboard layout's number row types Myanmar digits (U+1044 here). They could go into `zeroWidthCharactersAreIgnored` and `digitsOfEveryScriptAreAscii` with a `// my` comment.

## Notes

- The general rule list says the virama "stays a plain character". For Myanmar, U+1039 is handled by the per-language table instead, which is what I asked for. The class comment may want to mention this so that the two do not look contradictory.
- The table must collapse kinzi (U+103A U+1039 → U+103A) **before** or **together with** the U+1039 → U+103A step. If it maps U+1039 first, kinzi becomes U+103A U+103A and the `မင်ဂလာ` row fails. The rows above catch this.
- Digits to ASCII: U+1040 `၀` becomes `0`, so a word mistyped with `၀` in place of `ဝ` U+101D still does not match the correct word. Before this change it did not match either, so this is not a regression. I proposed `ဝ`/`၀` handling in my answer as nice to have; it is fine to leave it out.
- My other suggestions are not handled, and I agree that none of them is essential: the order of combining marks within a syllable (`ို`/`ုံ`/`ွှ`), Zawgyi labels, `ဥ`/`ဉ`, `ဩ`/`သြ`, and the dangling pre-base `ေ` while typing. Of these, mark order would matter most. It is invisible to the user, but it only happens with some third-party keyboards.
- I am fairly but not completely sure that `ပြက္ခဒိန်` is the label of the Calendar app in the Burmese system locale. The spelling itself is correct either way.
