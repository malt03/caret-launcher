# Review: Swahili (sw)

Reviewed `apostrophesAreOneCharacter`, `apostrophesAndHyphensMayBeLeftOut`, and the one row marked `// sw`
(`("mpesa" to "M-PESA") gives PREFIX`, which also appears in `aMatchWithSomethingLeftOutIsNotExact`).

## Verdict

ok

The existing rows are right for a Swahili user. `mpesa` finding `M-PESA` is the main thing a Kenyan or Tanzanian
user needs from these rules, and PREFIX (not EXACT) is fine, because the list order is all they see. The rule
that only the name's apostrophes and hyphens may be left out (so `foto's` does not find `Fotos`) causes no
problem for Swahili. Code points checked with `unicodedata`: `M‐PESA` really uses U+2010 HYPHEN, and the
apostrophes are U+2019, U+02BB and U+02BC as the comments say.

The only gap is that no row covers the Swahili `ng'` apostrophe, which was the main Swahili case in my answer. I
suggest the rows below.

## Changes

none

## Additions

The `ng'` letter (as in `ng'ombe` "cow" or `Ng'ang'a`, a common Kikuyu/Kenyan name) is written with an
apostrophe. On phones the apostrophe is usually dropped because it is on the symbol layer.

- `("ngombe" to "Ng'ombe") gives PREFIX` // sw: the usual way of typing an `ng'` word.
- `("ngo" to "Ng'ombe") gives PREFIX` // sw: the query runs past the apostrophe. Today this case fails even though
  `ng` alone works.
- `("gombe" to "Ng'ombe") gives PARTIAL` // sw: a partial match that skips the apostrophe.
- `("nganga" to "Ng'ang'a") gives PREFIX` // sw: two apostrophes left out in one name.
- `("ng'ombe" to "Ng’ombe") gives EXACT` // sw: U+0027 typed, U+2019 in the name.
- `("ng'ombe" to "Ngʼombe") gives EXACT` // sw: U+02BC in the name. Linguists and some Swahili keyboards use the
  modifier letter apostrophe for this letter.
- `("ng'ombe" to "Ngombe") gives null` // sw: consistent with `foto's` / `Fotos`. This is acceptable to me.

More East African `M-` and `e-` brand names, to show that leaving out the hyphen is not tied to one app:

- `("mshwari" to "M-Shwari") gives PREFIX` // sw (Kenya)
- `("ecitizen" to "e-Citizen") gives PREFIX` // sw (Kenya e-government; the brand also writes it `eCitizen`)
- `("mpesa" to "M‑PESA") gives PREFIX` // U+2011 NON-BREAKING HYPHEN, which NFKC turns into U+2010. Copied strings
  sometimes contain it.

## Notes

- Spaces: `("m pesa" to "M-PESA")` and `("mpesa" to "M Pesa")` both give null under the current rules (spaces are
  not hyphens, and spaces are not ignored). Users do sometimes type `m pesa`, and some labels are written
  `M Pesa`. I accept leaving this out for now (partial `pesa` still works), but it is the next thing I would ask
  for from a Swahili point of view.
- En dash: U+2013 is not folded by NFKC. `M–PESA` with an en dash is unlikely in a real label, so I did not add a
  row. If the implementation counts only U+002D, U+2010 and U+2011 as hyphens, that is fine for Swahili.
- I am not sure of the exact launcher label of each app (`M-PESA` vs `M-Pesa`, `e-Citizen` vs `eCitizen`).
  Because of lowercasing, and because the hyphen may be left out, the expected results above hold for either
  spelling, except that `ecitizen` on a label written `eCitizen` would be EXACT, not PREFIX.
- `Ng'ombe` and `Ng'ang'a` are real words or names but not app names. They stand in for user-registered search
  words and for third-party apps (farming, dictionary or news apps) that use `ng'` words.
