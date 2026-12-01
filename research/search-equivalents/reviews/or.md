# Review: Odia (or)

## Verdict

ok

The one Odia row, `("ଫେ" to "ଫୋନ") gives null` in `vowelSignsThatSplitIntoVowelSignsStayWhole`, is right. «ଫେ» (phe) must not find «ଫୋନ» (phon, Phone); an Odia reader sees େ and ୋ as clearly different vowels. The code points are correct: ଫ U+0B2B, େ U+0B47, ୋ U+0B4B (precomposed, which is what Gboard sends), ନ U+0B28. «ଫୋନ» without a final hasanta is a real, common spelling (also «ଫୋନ୍»). The rule "only marks split off a letter are one-way; vowel signs that split into vowel signs stay whole" is what I asked for, and the other rows in that method look right to me as well.

The additions below are not corrections. They pin down the other Odia cases from my answer, mainly the nukta, which is the one Odia case the new rules make better.

## Changes

None.

## Additions

For `vowelSignsThatSplitIntoVowelSignsStayWhole` (Odia; the other two-part vowels and the second risk from my answer):

- `("ଫୋ" to "ଫୋନ") gives PREFIX` // or: ୋ still finds itself (the Bengali row has this; Odia should too)
- `("କେ" to "କୈ") gives null` // or: e does not find ai (ୈ U+0B48 = େ + ୖ U+0B56)
- `("କେ" to "କୌ") gives null` // or: e does not find au (ୌ U+0B4C = େ + ୗ U+0B57)
- `("କା" to "କୋ") gives null` // or: ā does not find o, even though ୋ decomposes to େ + ା, and ା U+0B3E is the same character as the ā sign. An implementation that did loosen ୋ into "େ plus a mark" could get this one wrong in a different way from the e-to-o case.
- `("କୋ" to "କୋ") gives EXACT` // or: ୋ typed in visual order (େ then ା) is composed by NFKC before the "stay whole" rule applies. Some older Odia keyboards and users type it this way.

New method, or a row in the nukta tests (Odia nukta; the new rules make this work):

- `("ଓଡିଆ" to "ଓଡ଼ିଆ") gives PREFIX` // or: precomposed ଡ଼ U+0B5C. This is the most common Odia case: people often leave the nukta out of «ଓଡ଼ିଆ» (Odia), which appears in many Odia app names (calendars, news, keyboards).
- `("ଓଡିଆ" to "ଓଡ଼ିଆ") gives PREFIX` // or: ଡ U+0B21 + nukta U+0B3C
- `("ପଢ" to "ପଢ଼ା") gives PREFIX` // or: ଢ଼ U+0B5D
- `("ଓଡ଼ିଆ" to "ଓଡ଼ିଆ") gives EXACT` // or: the two forms of ଡ଼ are the same
- `("ଓଡ଼ିଆ" to "ଓଡିଆ") gives null` // or: the reverse is not handled now (see Notes)

For `zeroWidthCharactersAreIgnored`:

- `("ୱାଟ୍ସଆପ୍" to "ୱାଟ୍‌ସଆପ୍") gives EXACT` // or: ZWNJ after the hasanta, used to show the hasanta instead of a conjunct

For `digitsOfEveryScriptAreAscii`:

- `("2026" to "୨୦୨୬") gives EXACT` // or: Odia digits U+0B66–U+0B6F. Gboard's Odia layout types ASCII digits by default, so this direction is the one that matters.

For `marksTypedAsCharactersMatchAsBefore` (the hasanta stays a plain character):

- `("ଫେସବୁକ" to "ଫେସବୁକ୍") gives PREFIX` // or: leaving out a final hasanta still works, because the query is a prefix
- `("ଫେସବୁକ୍" to "ଫେସବୁକ") gives null` // or: by the rules; see Notes
- `("ଯ" to "ୟ") gives null` // or: ଯ U+0B2F (ja) and ୟ U+0B5F (ya) are different letters; ୟ does not decompose

## Notes

- The hasanta ୍ U+0B4D stays a plain character under the new rules. In my answer I suggested ignoring it (nice to have), because loanwords are written both with and without it («ଫେସବୁକ୍ / ଫେସବୁକ», «ୱାଟ୍ସଆପ୍ / ୱାଟସଆପ»). The rule gives a slightly bad result only when the user types the hasanta and the name does not have it, or when a hasanta appears in the middle of a word in only one of them. A name that has an extra final hasanta is still found by prefix. I can accept this for now. It is not a "must", and it is the same for all Indic scripts, so it fits better as a general decision later than as an Odia exception.
- The reverse nukta direction (a typed «ଓଡ଼ିଆ» finding a name spelled «ଓଡିଆ») is in the rules' "not handled now" list. Both spellings are common in names, so this would be nice later, but it is fine to leave out.
- I checked every code point above with Python's `unicodedata` (Unicode 16): U+0B5C and U+0B5D decompose to U+0B21/U+0B22 + U+0B3C (and are composition exclusions, so NFKC leaves them decomposed); U+0B48/U+0B4B/U+0B4C decompose to U+0B47 + U+0B56/U+0B3E/U+0B57; NFKC turns U+0B47 U+0B3E into U+0B4B; U+0B5F has no decomposition.
- I am not sure of the exact Odia names Android uses for system apps («ଫୋନ» or «ଫୋନ୍»). The rows do not depend on that.
