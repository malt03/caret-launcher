# Review: French (France)

Reviewed methods: `apostrophesAreOneCharacter`, `apostrophesAndHyphensMayBeLeftOut`, `accentsMatchOneWay`, `otherUndecomposableLettersAreNotChanged`. No other rows in the file are marked `// fr`.

## Verdict

ok

Every existing row gives a result that follows the stated rules and is acceptable to a French user. The code points are right: precomposed `é` U+00E9, `è` U+00E8, `É` U+00C9, `œ` U+0153, `æ` U+00E6, and `’` U+2019 in "L’Équipe" (checked with `unicodedata`). "L’Équipe" is the real name of the sports daily and its app, and "Résumé" is a real French word (meaning a summary). The additions below are worth having but none of them changes an existing row.

## Changes

none

## Additions

`apostrophesAreOneCharacter`:

- `("caisse d'epargne" to "Caisse d’Épargne") gives PREFIX // fr` — a real bank app. The query has U+0027, the name has U+2019 and an accent the query leaves out. This is the most common French shape: an elided article plus a capital letter written with its accent.

`apostrophesAndHyphensMayBeLeftOut`:

- `("lequipe" to "L’Équipe") gives PREFIX // fr` — a French user often types the name without the apostrophe. This checks that leaving out both the apostrophe and the accent works.
- `("equipe" to "L’Équipe") gives PARTIAL // fr` — users type the noun without the article.
- `("meteofrance" to "Météo-France") gives PREFIX // fr` — a real app; the hyphen and both accents are left out.
- `("meteo-france" to "Météo‑France") gives PREFIX // fr` — U+2011 (non-breaking hyphen), which French text uses to keep compound proper names on one line. NFKC maps it to U+2010, not U+002D, so this checks that U+2011 also counts as a hyphen.
- `("iledefrance" to "Île-de-France Mobilités") gives PREFIX // fr` — a real transit app with two hyphens and `Î` U+00CE.

`accentsMatchOneWay`:

- `("ecole" to "ÉcoleDirecte") gives PREFIX // fr` — a widely used school app. A capital `É` is found from a plain `e`; French users seldom type accents on capitals.
- `("francais" to "Français") gives PREFIX // fr` — the cedilla `ç` U+00E7 decomposes into `c` + U+0327.
- `("noel" to "Noël") gives PREFIX // fr` — the diaeresis `ë` U+00EB.
- `("météo" to "Meteo") gives null // fr` — the reverse direction, which is "not handled now". The row documents the decision; see Notes.

`otherUndecomposableLettersAreNotChanged`:

- `("coeur" to "Cœur") gives null // fr` — a real French word, to record that `œ` is not handled now. If `œ` → "oe" is added later as a table entry on both sides, like "ß" → "ss", this row and `("oe" to "œ")` would become EXACT.

## Notes

- `œ` (U+0153 / U+0152): leaving it unhandled is acceptable for app names, which seldom contain it. A later table entry should still be considered: expand `œ` → "oe" (and `æ` → "ae") on both sides, the way "ß" → "ss" is handled. That entry would make "coeur" find "cœur" and also "cœur" find "Coeur". The second case matters because Gboard French autocorrect can insert `œ` into the query.
- The reverse direction (`("café" to "Cafe") gives null`, `("météo" to "Meteo") gives null`) is the weakest point for French. Accents are not separate letters in French, so a user whose query got accents (typed on purpose, or added by Gboard autocorrect if the field allows suggestions) will not understand why an unaccented label is missed. One way would be to turn this on by device language for languages that do not count accented letters as separate letters, such as fr, es, pt, it and ca. That is a product decision; the one-way rule is still fine for the common case, a query typed without accents.
- `("google maps" to "Google-Maps") gives null` (spaces are not hyphens) is a little harsh for French compound names: "meteo france" will not find "Météo-France", and "ile de france" will not find "Île-de-France Mobilités". Typing the first word still finds them as a prefix, so this is not a blocker. Spaces are listed as not handled now; I mention it only so the cost for French is on record.
- I did not add rows for `‘` U+2018, `´` U+00B4 or `` ` `` U+0060 used as apostrophes. They are occasional typos in French labels, and I am not sure the implementation counts them as apostrophe variants.
- I could not check the exact installed launcher labels (for example whether ÉcoleDirecte's label is "ÉcoleDirecte" or "EcoleDirecte"). The names are as they are commonly written in France.
