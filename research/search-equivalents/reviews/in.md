# Review: Indonesian (in)

Methods reviewed: `apostrophesAreOneCharacter`, `apostrophesAndHyphensMayBeLeftOut` (including the row marked
`// in`). I checked the code points with Python's `unicodedata`. Every apostrophe and hyphen in these rows is
the one its comment names (U+0027, U+2019, U+02BB, U+02BC, U+002D, U+2010).

## Verdict

ok

## Changes

none

The Indonesian rows give what I want. `("quran" to "Al-Qur'an") gives PARTIAL` and
`("alquran" to "Al-Qur'an") gives PREFIX` fix the main problem from my answer: before, "quran" did not find
"Al-Qur'an" at all. The other rows also make sense to an Indonesian user:

- `("foto's" to "Fotos") gives null` is correct as a rule. Indonesian users seldom type the apostrophe, so it
  hardly matters that the reverse direction ("qur'an" finding "Quran") does not work.
- `("google maps" to "Google-Maps") gives null` is acceptable for now. In my answer, hyphen = space was only
  "nice to have".

## Additions

Some Indonesian rows that are worth having. Each one tests a different part of the rules with a real Indonesian
spelling.

- `("quran" to "Qur’an Kemenag") gives PREFIX`: the curly apostrophe (U+2019) left out at the start of the name.
  This is the government's Quran app. Its label may use either apostrophe, so this row checks that both can
  be left out, not just U+0027.
- `("qur'an" to "Al-Qur’an") gives PARTIAL`: a typed U+0027 finds U+2019 in a partial match. The tests already
  have exact rows for this but no partial one.
- `("al-quran" to "Al-Qur'an") gives PREFIX`: the hyphen is typed and the apostrophe is left out in the same query.
  Mixing them like this is how people really type it.
- `("jumat" to "Jum'at") gives PREFIX`: the common apostrophe-in-loanword case ("Jum'at", "Do'a" and others).
- `("livin by" to "Livin' by Mandiri") gives PREFIX`: an apostrophe at the end of a word, followed by a space
  (Bank Mandiri's app). The prefix "livin" already worked before, but "livin by" did not.
- `("mbca" to "m-BCA") gives PREFIX` and `("ektp" to "e-KTP") gives PREFIX`: the Indonesian e- / m- prefixes
  (e-KTP, e-Samsat, m-Banking, m-BCA). They work like the `efatura` row, but here the part after the hyphen is
  short and in capitals.
- `("kupukupu" to "Kupu-Kupu") gives PREFIX`: a hyphenated reduplicated word, which is very common in Indonesian.

## Notes

- I'm not sure which apostrophe the Play Store label "Qur'an Kemenag" uses, or whether the label is "Quran Kemenag".
  The rows above hold either way, as long as the name has an apostrophe.
- The rules don't say whether other dash characters count as hyphens. These are – (U+2013), — (U+2014) and
  − (U+2212); NFKC does not turn them into "-". In Indonesian app names they mostly show up as a spaced
  separator ("SIGNAL – Samsat Digital Nasional"). Since spaces are not ignored, they don't matter much there.
  Only U+2010 is tested now, and I have no strong opinion either way.
- These rules don't cover hyphen = space ("al quran" finding "Al-Quran") or ignoring spaces ("alquran" finding
  "Al Quran Indonesia"). These are the remaining gaps that Indonesian users will notice; they are nice to have,
  not must.
