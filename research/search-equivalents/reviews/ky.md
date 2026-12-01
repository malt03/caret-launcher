# Review: Kyrgyz (ky)

Reviewed `kkKyCyrillicLetters` in `app/src/test/java/com/malt03/caretlauncher/search/SearchTextTest.kt`. I looked at the rows marked `// ky` and the ones without a marker that concern Kyrgyz (`("ө" to "о")`). I also looked at the related Russian rows in `decomposableLettersOfOtherLanguages` (`е`/`ё`, `и`/`й`), because both letters are in the Kyrgyz alphabet.

## Verdict

ok. One row should change to a more realistic word, but no expected result is wrong.

All the Kyrgyz rows have the expected results a Kyrgyz user wants under the stated rules:

- `("суроттор" to "Сүрөттөр") gives PREFIX` is right: о finds ө and у finds ү. It is PREFIX rather than EXACT because letters were left out, which is fine; what matters is that the name is found.
- `("жондоолор" to "Жөндөөлөр") gives PREFIX` is right.
- `("мен" to "Мең") gives PREFIX` is right as a result (н finds ң).
- `("ө" to "о") gives null` is right: a Kyrgyz letter typed on purpose should find only itself.
- From the Russian rows, `("е" to "ёлка") gives PREFIX` and `("и" to "йогурт") gives PREFIX` are acceptable for Kyrgyz too. I explained why in my answer: native words never start with й, and е for ё is normal.

I checked the code points with `unicodedata`. Every character in the Kyrgyz rows is Cyrillic, with no Latin look-alikes. ө is U+04E9, ү is U+04AF and ң is U+04A3: the standard Kyrgyz letters, not the variants ɵ U+0275, ұ U+04B1 or ӊ U+04CA. The spellings "Сүрөттөр" (photos) and "Жөндөөлөр" (settings) are correct Kyrgyz.

## Changes

- `("мен" to "Мең") gives PREFIX` → `("жаны" to "Жаңылыктар") gives PREFIX`.
  - **Why:** "Мең" (a mole on the skin) is a real word but not a plausible app or shortcut name. "Мен" is also the everyday pronoun "I", which makes the row look odd to a Kyrgyz reader.
  - "Жаңылыктар" (news) is a realistic label for a news app or shortcut. It puts ң in the middle of the word, where ң usually appears in Kyrgyz.
  - The expected result stays PREFIX.

## Additions

- `("сүрот" to "Сүрөттөр") gives PREFIX`: a mixed query. The user typed ү (it was easy to reach) but skipped ө. This is very common when Kyrgyz letters sit on long-press, and the rules should give PREFIX. Worth pinning down.
- `("сүрөттөр" to "Сүрөттөр") gives EXACT`: the fully correct Kyrgyz spelling is exact.
- `("доо" to "Жөндөөлөр") gives PARTIAL`: the substitution also works in the middle of a name.
- `("окмот" to "Өкмөт") gives PREFIX`: a capital Ө (U+04E8) at the start of a name is found by a lowercase о after lowercasing. "Өкмөт" (government) is a plausible name for a government-services shortcut.
- `("тундук" to "Түндүк") gives PREFIX`: the whole name typed with Russian letters.
- `("уи" to "Үй") gives PREFIX`: combines a one-way letter (у finds ү) with canonical decomposition (и finds й). "Үй" (home) is a common word, e.g. for smart-home apps or a home shortcut.
- `("ү" to "у") gives null` and `("ң" to "н") gives null`: reverse direction for the other two Kyrgyz letters, alongside the existing `("ө" to "о")`.
- `("түн" to "Тундук") gives null`: a correctly typed Kyrgyz letter does not find a name written with the Russian letter. This is the reverse direction, which the brief says is not handled. That is acceptable, because such names are uncommon (see Notes).

## Notes

- **PREFIX instead of EXACT** when the whole name is typed with Russian letters (`"тундук"` for `"Түндүк"`) is fine for Kyrgyz users. Ranking it slightly below a true exact match is harmless as long as it is found.
- **Reverse direction** (a Kyrgyz letter in the query finding о/у/н in the name) not being handled is acceptable. Some local apps and user shortcuts are written without the Kyrgyz letters ("Тундук"), but that is uncommon.
- The test comment says "kk, ky, mn". Mongolian shares ө and ү, so one table for all three is sensible from the Kyrgyz side. I did not review the Kazakh-only rows (ғ, қ, ә, һ, і, ұ).
- I am not certain of the exact current Kyrgyz labels Android and Google apps use ("Сүрөттөр", "Жөндөөлөр", "Жаңылыктар"), but they are correct Kyrgyz words for those apps and plausible as names.
