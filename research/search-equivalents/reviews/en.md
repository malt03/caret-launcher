# Review: English (en)

Reviewed `plainStrings`, `accentsMatchOneWay`, `apostrophesAreOneCharacter`, `apostrophesAndHyphensMayBeLeftOut`, and the row marked `// en`. I checked the code points with Python's `unicodedata`: the é/è/É in `accentsMatchOneWay` are precomposed (U+00E9, U+00E8, U+00C9), the ’ in rows 208, 209, 212, 213 and 220 is U+2019, and the hyphen in "M‐PESA" is U+2010. All are what the rows intend.

## Verdict

ok

Every expected result is what an English user wants under the rules. The rules cover the two things I marked as "must" in my answer: ’ and ' are the same character, and the user can leave out the name's apostrophe ("mcdonalds" finds "McDonald’s"). The rest of the rows below are additions, not changes.

## Changes

none

Small remarks, no change needed:

- `("café" to "Cafe") gives null`: correct under the one-way rule, and fine for English. English users almost never type the accent, and the search field turns off Gboard's suggestions, so autocorrect does not put one in.
- `("resume" to "Résumé") gives PREFIX` (not EXACT): fine. The user still sees the app at the top. Only the label of the match changes.
- `("mcdonalds" to "McDonald’s") gives PREFIX`: right, and this is the most important English row. I am not sure whether the real Android label uses ’ or '. It doesn't matter, because both are covered.

## Additions

For `apostrophesAreOneCharacter` (Gboard types U+0027, and the name has U+2019):

- `("mcdonald's" to "McDonald’s") gives EXACT` — the English version of the "foto's" row. The query has the apostrophe typed on the phone, and the name has the typographic one.

For `apostrophesAndHyphensMayBeLeftOut`:

- `("mcdonald" to "McDonald’s") gives PREFIX` — the step just before the apostrophe. This already worked, and it must keep working.
- `("sams club" to "Sam's Club") gives PREFIX` — the query keeps going after the left-out apostrophe, with a space and a second word.
- `("dunkin" to "Dunkin'") gives PREFIX` — the apostrophe is the last character of the name. This is PREFIX, not EXACT, because something was left out.
- `("tmobile" to "T-Mobile") gives PREFIX` — a common US brand name with a hyphen after a single letter.
- `("chickfila" to "Chick-fil-A") gives PREFIX` — two hyphens left out in one query.
- `("7eleven" to "7-Eleven") gives PREFIX` — a hyphen after a digit.
- `("wifi" to "Wi-Fi Analyzer") gives PREFIX` — "Wi-Fi" is in many utility app names, and people type "wifi".
- `("t-mobile" to "T‑Mobile") gives EXACT` — the name has U+2011 NON-BREAKING HYPHEN. NFKC turns it into U+2010, so this row checks that it is the same as the typed U+002D. It is rare in labels. Add it only if it is cheap.

For `accentsMatchOneWay`:

- `("pokemon" to "Pokémon GO") gives PREFIX` — the most common case of an accent in an English user's app list. Nobody types the é.
- `("naive" to "naïve") gives PREFIX` — a diaeresis (U+00EF to i + U+0308), not only acute and grave.
- `("haagendazs" to "Häagen-Dazs") gives PREFIX` — an umlaut and a left-out hyphen in the same query.

## Notes

- Not handled now, as the brief says, and I agree it's acceptable for a first version: spaces ("playstore" does not find "Play Store"; "plays" makes it disappear), and punctuation other than apostrophes and hyphens ("att" for "AT&T", "usbank" for "U.S. Bank", "etrade" for "E*TRADE"). Of these, "playstore" is the one English users will hit most. If ignoring spaces is added later, the rows would be `("playstore" to "Play Store") gives PREFIX` and `("ubereats" to "Uber Eats") gives PREFIX`. Until then, the user can register a search string.
- I did not see which characters count as "hyphens". If only U+002D and U+2010 (and U+2011 through NFKC) count, that is enough for English. En and em dashes (U+2013, U+2014) are separators between words in English labels ("Notes – Notepad"), not hyphens. Treating them as optional would do no harm, but it isn't needed.
- An existing NFKC effect, unchanged by these rules: "UNO™" normalizes to "unotm", so "uno" is a PREFIX match and not an EXACT one. It is harmless.
