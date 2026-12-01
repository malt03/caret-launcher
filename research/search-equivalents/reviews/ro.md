# Review: Romanian (ro)

Reviewed: `roCommaAndCedilla` in `app/src/test/java/com/malt03/caretlauncher/search/SearchTextTest.kt` (no other rows are marked `ro`).

## Verdict

ok

All four rows give what a Romanian user wants, and the code points are correct (checked with `unicodedata`):

- `("știri" to "Ştiri") gives EXACT`: query «ș» U+0219 (comma below), name «Ş» U+015E (capital, cedilla).
- `("ştiri" to "Știri") gives EXACT`: query «ş» U+015F (cedilla), name «Ș» U+0218 (capital, comma below).
- `("țara" to "Ţara") gives EXACT`: query «ț» U+021B (comma below), name «Ţ» U+0162 (capital, cedilla).
- `("stiri" to "Știri") gives PREFIX`: the plain letter finds the comma-below letter, which is not an exact match because the mark was left out.

The rows cover both directions of the comma/cedilla pair and the capital forms in names, which is how they usually appear (as the first letter of an app name). «Știri» (news) and «Țara» (the country) are real words that appear in Romanian app and site names.

## Changes

none

## Additions

```kotlin
("tara" to "Ţara") gives PREFIX,
```
The plain «t» finds the cedilla «ţ» too (the existing plain-letter row tests only «s» with a comma below). Users very often type without diacritics, and names with the old cedilla forms are common.

```kotlin
("ştiinţă" to "Știință") gives EXACT,
```
A whole word with both «ş»/«ș» and «ţ»/«ț» in the other form, plus «ă». This is the realistic case: text typed on an old Windows layout has all its «s»/«t» letters in the cedilla form.

```kotlin
("ŞTIRI" to "știri") gives EXACT,
```
A capital cedilla letter in the query against a lowercase comma-below letter in the name, so that the mapping is shown to work after lowercasing on the query side too.

```kotlin
("plati" to "Facturi și plăți") gives PARTIAL,
("plăţi" to "Facturi și plăți") gives PARTIAL,
```
A word inside the name, with «ă» and «ț» left out, and then typed with the cedilla «ţ». «Plăți» (payments) is common in bank and utility app names.

```kotlin
("romania" to "România") gives PREFIX,
("posta romana" to "Poșta Română") gives PREFIX,
```
«â», «ă» and «ș» left out of the query. This is the most common way Romanians type, so I think it is worth one row even though it follows from the general rule.

```kotlin
("știri" to "Stiri") gives null,
("românia" to "Romania") gives null,
```
The reverse direction (a marked query and an unmarked name) is not handled. In my first answer I called this "nice to have", because Gboard's Romanian autocorrect often adds the diacritics for the user, and many app names are written without them. These rows pin the current behaviour so that a future change is deliberate. If you'd rather not test what is unsupported, leave them out.

## Notes

- The mapping must be applied on both sides (query and name), which the class comment says. This also keeps Turkish and Azerbaijani working: there «ş» U+015F is the native letter, and the existing row `("iş" to "İşCep") gives PREFIX` must still pass. A Turkish user's «ş» finding a Romanian «ș» does no harm.
- The mapping should cover only «s»/«t» (U+015E, U+015F, U+0162, U+0163 to U+0218, U+0219, U+021A, U+021B, or the other way), not U+0327 to U+0326 in general. Otherwise «ç» (French, Portuguese, Turkish, Albanian) would turn into «c̦». No test catches this today; a row like `("ç" to "ç") gives EXACT` does not show it, because both sides change the same way. It is a code-review point rather than a test point.
- Decomposed input (`s` + U+0326, `s` + U+0327) becomes the precomposed letter under NFKC (U+0219 and U+015F are not composition exclusions), so it needs no separate handling. I did not add a row for it.
- «â» / «î» (the 1993 spelling reform, «pîine» / «pâine») is not handled. I said it was not needed, and I agree with leaving it out.
