# Review: Gujarati (gu)

Reviewed `guCandraVowels` and the general rows that apply to Gujarati script. No other rows are
marked `gu`.

## Verdict

ok

The four rows in `guCandraVowels` are right. The code points are correct (checked with
`unicodedata`): ઍ U+0A8D against એ U+0A8F, ૅ U+0AC5 against ે U+0AC7, ૉ U+0AC9 against ો U+0ACB,
and ઑ U+0A91 against ઓ U+0A93. The rest of each word is the same on both sides. EXACT is the
right result: for a Gujarati user, the candra and plain spellings of a loanword are the same word,
not "the same word with something left out". The words are real, common spellings, and ઍપ and
કૅમેરા are the kind of spelling Android's own Gujarati strings use.

## Changes

none

## Additions

All of these follow from the rules above. The first group checks that the candra table works in
both directions, while typing, and only between the matching vowels.

- `("ઍપ" to "એપ") gives EXACT`: the table applies to both sides, so a user who types the candra
  form finds a name written with the plain one. Both spellings are common, and the test should pin
  down the reverse direction too.
- `("કે" to "કૅમેરા") gives PREFIX`: the usual case while typing. The vowel sign alone, not only
  the whole word.
- `("ડો" to "ડૉક્ટર") gives PREFIX`: the same for the o sign.
- `("ક" to "કૅમેરા") gives PREFIX`: a bare consonant finds the syllable with a candra sign. This
  already works as a plain prefix, but it is the first keystroke a user makes.
- `("ઓ" to "ઍપ") gives null`: the table maps each candra vowel to its own plain vowel only.
  e does not find o.
- `("કો" to "કૅમેરા") gives null`: the same for the vowel signs.
- `("કમ" to "કૅમેરા") gives null`: Gujarati vowel signs are not left out of the query (they are
  not split off any letter). This is the Gujarati version of the Devanagari `("कि" to "कताब")`
  row, and it is the result Gujarati users want.
- `("કષ" to "ક્ષ") gives null`: the virama is not left out (Gujarati version of the existing
  Devanagari row).
- `("૧૦૮" to "108") gives EXACT`: Gujarati digits U+0AE7 U+0AE6 U+0AEF. 108 is the emergency
  ambulance number and appears in app names.
- `("ક્ષ" to "ક્‍ષ") gives EXACT`: ZWJ inside a Gujarati conjunct, which is how a visible
  half form is forced.

## Notes

- Nukta: the Devanagari, Bengali and Gurmukhi nuktas are in canonical decompositions, so under the
  rules they can be left out of the query. The Gujarati nukta U+0ABC is in no decomposition
  (checked: no character decomposes into it), so it stays a plain character. That means
  `("ફોન" to "ફ઼ોન")` gives null, while the Hindi `("फोन" to "फ़ोन")` gives PREFIX. Leaving
  U+0ABC out of the query the same way would be nice to have and consistent, but nukta is rare in
  Gujarati app names, so it is not important. If it is not done, a row
  `("ફોન" to "ફ઼ોન") gives null` would document it.
- Not handled, and acceptable for now: short and long i/u (ઇ/ઈ, િ/ી, ઉ/ઊ, ુ/ૂ), and anusvara
  against nasal consonant plus virama (હિંદી/હિન્દી). I rated these nice to have. They are
  common spelling variations, but folding them is a spelling decision, not an encoding one, so
  leaving them out is reasonable.
- અ plus a vowel sign written instead of the vowel letter (અા for આ, અૅ for ઍ, અૉ for ઑ) is
  handled for Punjabi (`paVowelLetters`) and Marathi (`mrCandraA`), but not for Gujarati. It is
  rare in installed app names, so it is low priority. If it is added, the rows would be
  `("અાજ" to "આજ") gives EXACT` and `("અૅપ" to "ઍપ") gives EXACT`.
- I could not check the current Android/Google Gujarati strings on a device; the examples come
  from memory of common spellings.
