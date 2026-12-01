# Review: Punjabi (Gurmukhi), `paVowelLetters`

## Verdict

ok

All five rows are correct. Below are some additions to cover the rest of the vowel-letter table, the opposite direction, and nukta cases.

## Changes

None needed. Checked each row:

- `("ਅਾ" to "ਆ") gives EXACT`: U+0A05 U+0A3E vs U+0A06. Correct: the same text spelled two ways, with nothing left out.
- `("ੲਿ" to "ਇ") gives EXACT`: U+0A72 U+0A3F vs U+0A07. Correct.
- `("ੳੁ" to "ਉ") gives EXACT`: U+0A73 U+0A41 vs U+0A09. Correct.
- `("ਅ" to "ਆਪ") gives PREFIX`: the carrier you type first finds the vowel letter. This is what users want, like "は" finding "ば". ਆਪ is a real word ("self/you") but not much of an app name. ਆਧਾਰ (Aadhaar) would be more realistic. This is optional.
- `("ਸ" to "ਸ਼") gives PREFIX`: correct (the nukta is left out of the query). The name in this row is already decomposed in the source (U+0A38 U+0A3C), so it does not test the precomposed ਸ਼ U+0A36. See Additions.

## Additions

The rest of the vowel-letter table, with realistic labels:

- `("ੲੀ" to "ਈਮੇਲ") gives PREFIX`: ਈ U+0A08 = ੲ + ੀ (Email)
- `("ੲੇ" to "ਏਅਰਟੈੱਲ") gives PREFIX`: ਏ U+0A0F = ੲ + ੇ (Airtel)
- `("ਅੈ" to "ਐਪਾਂ") gives PREFIX`: ਐ U+0A10 = ਅ + ੈ (Apps)
- `("ੳੂ" to "ਊ") gives EXACT`: ਊ U+0A0A = ੳ + ੂ
- `("ੳੋ" to "ਓਲਾ") gives PREFIX`: ਓ U+0A13 = ੳ + ੋ (Ola)
- `("ਅੌਜ਼ਾਰ" to "ਔਜ਼ਾਰ") gives EXACT`: ਔ U+0A14 = ਅ + ੌ. ਔਜ਼ਾਰ means "Tools".

The opposite direction (precomposed query, name spelled with carrier + sign). Real labels sometimes come this way from legacy-font conversion:

- `("ਆਧਾਰ" to "ਅਾਧਾਰ") gives EXACT`
- `("ਇ" to "ੲਿ") gives EXACT`

A carrier typed alone finds every vowel letter built on it:

- `("ੲ" to "ਇੰਸਟਾਗ੍ਰਾਮ") gives PREFIX`: Instagram
- `("ੳ" to "ਉਬਰ") gives PREFIX`: Uber
- `("ਅ" to "ਔਜ਼ਾਰ") gives PREFIX`

Different vowels on the same carrier must not match (guards against folding too much):

- `("ਆ" to "ਐਪਾਂ") gives null`: ਅ+ਾ vs ਅ+ੈ
- `("ਇ" to "ਈਮੇਲ") gives null`: ੲ+ਿ vs ੲ+ੀ
- `("ੲੀ" to "ਇ") gives null`

Nukta letters: the precomposed form, the common words, and the combination with a carrier:

- `("ਸ" to "ਸ਼") gives PREFIX`: precomposed ਸ਼, which NFKC splits (it is a composition exclusion)
- `("ਸ਼" to "ਸ਼") gives EXACT`
- `("ਫੋਨ" to "ਫ਼ੋਨ") gives PREFIX`: Phone. In Punjabi the nukta is often left out.
- `("ਖਬਰਾਂ" to "ਖ਼ਬਰਾਂ") gives PREFIX`: News
- `("ਫ਼ੋਨ" to "ਫੋਨ") gives null`: the opposite direction is not handled now, as the rules say
- `("ਅੌਜਾਰ" to "ਔਜ਼ਾਰ") gives PREFIX`: the carrier spelling and a nukta left out, in one query

Digits:

- `("੧੨" to "12") gives EXACT`: Gurmukhi digits U+0A67 U+0A68 become ASCII digits
- `("12" to "੧੨") gives EXACT`

Optional rows that record the current limits (characters typed on their own stay plain). I rated these "nice to have" in my answer and am fine with them not matching for now:

- `("ਸੈਟਿੰਗਾਂ" to "ਸੈੱਟਿੰਗਾਂ") gives null`: addak ੱ U+0A71 left out
- `("ਕਰੋਮ" to "ਕ੍ਰੋਮ") gives null`: virama ੍ U+0A4D left out (Chrome)

## Notes

- I checked all the code points above with Python's `unicodedata`. None of the Gurmukhi vowel letters has a Unicode decomposition, and NFKC leaves both spellings as they are, so the carrier table has to be a per-language table as planned. The pairs follow the Unicode Standard's Gurmukhi list of vowel-letter sequences to avoid.
- When I wrote this, `Normalizer.kt` had no Gurmukhi table yet. I reviewed the expected results only, not an implementation.
- In the source, the Gurmukhi literals with a nukta are stored decomposed (base + U+0A3C). Use `ਸ਼` and the like to test precomposed forms, as `hiNukta` does with a comment.
- Bindi ਂ / tippi ੰ mix-ups, the addak and the virama are left as ordinary characters under the current rules. That is acceptable. They are the next Punjabi improvements if these rules are ever relaxed.
