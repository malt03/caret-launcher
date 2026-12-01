# Review: Amharic (am)

Reviewed `amHomophoneLetters` in `app/src/test/java/com/malt03/caretlauncher/search/SearchTextTest.kt`. No other rows in the file are marked `am`.

## Verdict

ok

All seven rows give what an Amharic user wants, and every code point is what it should be (checked with Python's `unicodedata`):

| Row | Code points | Comment |
|---|---|---|
| `ሰአት` / `ሰዓት` EXACT | አ U+12A0 GLOTTAL A / ዓ U+12D3 PHARYNGEAL AA | The Clock app's name, and the most common way people type it. Needs both the አ/ዐ fold and the 4th order = 1st order rule. Good. |
| `መጽሐፍ` / `መፅሀፍ` EXACT | ጽ U+133D / ፅ U+1345, ሐ U+1210 / ሀ U+1200 | Real spellings ("book", as in Bible app names). Two folds in one word. Good. |
| `ሀበሻ` / `ሐበሻ` EXACT | ሀ U+1200 / ሐ U+1210 | Common in app and shop names. Good. |
| `ሰላም` / `ሠላም` EXACT | ሰ U+1230 / ሠ U+1220 | Good. |
| `ጸሎት` / `ፀሎት` EXACT | ጸ U+1338 / ፀ U+1340 | Prayer apps. Good. |
| `ኃይል` / `ሀይል` EXACT | ኃ U+1283 XAA / ሀ U+1200 | `ኃይል` ("power") is the dictionary spelling; `ሀይል`/`ሃይል` are common. Needs the ኀ fold and the 4th order rule. Good. |
| `ሰ` / `ሸ` null | ሰ U+1230 / ሸ U+1238 | Different sounds (s / sh), so they must stay apart. Good. |

EXACT is right for these rows: the user has typed the whole word, only in a different but equally correct spelling. Nothing was left out.

## Changes

none

## Additions

The current rows cover only the 1st order and the 4th order of the h family. These rows pin down two things: the fold keeps the vowel order, and the 1st = 4th merge applies only to the h and glottal families.

- `("መልእክቶች" to "መልዕክቶች") gives EXACT`: the Messages app's Amharic name. እ U+12A5 / ዕ U+12D5 are the 6th order of the glottal family. Users very often type `መልእክት`.
- `("መልእክት" to "መልዕክቶች") gives PREFIX`: the same word typed in the singular, which is how people start typing it.
- `("ሃገር" to "ሀገር") gives EXACT`: ሃ U+1203 / ሀ U+1200. The 1st/4th merge inside one letter, with no change of family.
- `("አለም" to "ዓለም") gives EXACT`: አ U+12A0 / ዓ U+12D3 at the start of a word ("world").
- `("ፀሐይ" to "ጸሀይ") gives EXACT`: both folds in a 2-letter prefix ("sun").
- `("ሱ" to "ሡ") gives EXACT` and `("ሁ" to "ኁ") gives EXACT`: the same order in another family (ሱ U+1231 / ሡ U+1221, ሁ U+1201 / ኁ U+1281).
- `("ሁ" to "ሀ") gives null`: the 2nd order (hu) is not the 1st order (ha). The fold must keep the order.
- `("ሳ" to "ሰ") gives null` and `("ጻ" to "ጸ") gives null`: for the s and ts' families, the 4th order (sa, ts'a) is not the 1st order (sä, ts'ä). The 1st = 4th merge is only for ሀ and አ.
- `("አ" to "ሀ") gives null`: the glottal family and the h family stay apart.
- `("ሀ" to "ኸ") gives null`: ኸ U+12B8 is not part of the h family (as in my answer).
- `("መፅሀፍ" to "መጽሐፍ ቅዱስ") gives PREFIX`: a folded query as the prefix of a longer, real app name (Bible).

## Notes

- **Sixth-order letter while typing.** The keyboard in-between state from my answer (`ሰል` while typing `ሰላም`) is not handled. So `("ሰል" to "ሰላም")` gives null. That is acceptable: it lasts one keystroke, and only on phonetic keyboards. Adding that row as null would document the decision, but it is not required.
- **Labialized letters.**
  - ሷ U+1237 / ሧ U+1227 should fold like the rest of the s family. That is rare in app names, so I did not add a row.
  - In the h family, the -wa letters (ሗ U+1217, ኋ U+128B) do not line up one to one, and ሀ has an extra ሇ U+1207. Leaving them unfolded is fine.
- **The "-wa" spellings and ዉ/ው.** The two-letter spelling of -wa syllables (ሏ vs ሉዋ) and ዉ/ው were "nice to have" in my answer. Not handling them is acceptable.
- **Ethiopic numerals.** ፩–፱ U+1369–U+1371 and ፲ U+1372 and up are general category No, not Nd, and they are not positional. If the "every script's digits into ASCII digits" step uses `Character.getNumericValue` instead of decimal digits only, `፲` would become `10` and `፻` `100`. That is harmless for app names, but I would limit the step to Nd digits so that Ethiopic numerals stay as they are.
- **Combining marks.** The Ethiopic combining marks U+135D–U+135F are not produced by any decomposition. Under the rules they stay plain characters. That is fine: they essentially never appear in app names.
- **No implementation yet.** I could not find the Amharic fold in `app/src/main/java/com/malt03/caretlauncher/search/` (`SearchText.kt` is not there yet in this checkout). I reviewed the expected results only and did not run the tests.
