# Review: Polish (pl)

Reviewed: `plStrokeL`, `accentsMatchOneWay` (no other rows in the file are marked `pl`).

## Verdict

ok

## Changes

none

All rows give what a Polish user expects under the stated rules:

- `plStrokeL`: "lodz" → "Łódź" PREFIX (ł, ó, ź all left out, so not exact), "tlumacz" → "Tłumacz" PREFIX, "tłumacz" → "Tłumacz" EXACT, "ł" → "l" null (one way). Correct.
- `accentsMatchOneWay`: the French-style rows are language-neutral and match how Polish users expect ó/ś/ę etc. to behave (unmarked query finds the marked letter, a marked query finds only the same mark, uppercase query works). Correct.

Code points checked with `unicodedata`: `Ł` U+0141, `ł` U+0142, `ó` U+00F3, `ź` U+017A, `é` U+00E9, `è` U+00E8, `É` U+00C9, all precomposed. "Łódź" and "Tłumacz" are real spellings; "Tłumacz" is Google Translate's Polish name (Play title "Tłumacz Google").

## Additions

Rows that would go in `plStrokeL` (or a Polish block next to it):

- `("łodz" to "Łódź") gives PREFIX`: mixed typing, with the ł typed but ó and ź left out. This checks that the one-way letter and the one-way marks work together in one word.
- `("lódź" to "Łódź") gives PREFIX`: the opposite mix, with only the ł left out.
- `("ŁÓDŹ" to "Łódź") gives EXACT`: an uppercase Ł and marked letters in the query, with nothing left out.
- `("wroclaw" to "Wrocław") gives PREFIX`: ł in the middle of a word, a common place name in transit and map apps.
- `("zabka" to "Żabka") gives PREFIX`: ż is z + U+0307 DOT ABOVE, a mark that none of the current rows use.
- `("zdjecia" to "Zdjęcia") gives PREFIX`: ę is e + U+0328 OGONEK, another mark the tests do not cover ("Zdjęcia" is the Polish name of Google Photos).
- `("wiadomosci" to "Wiadomości") gives PREFIX`: ś (s + acute) at the end of a word ("Wiadomości" is the Polish name of the Messages app).
- `("ź" to "Żabka") gives null`: ź (acute) and ż (dot above) are both z with a mark but are different letters, so a query with one must not find the other. This is the Polish case of `("é" to "è") gives null`.
- `("ż" to "Zabka") gives null`: a marked query does not find an unmarked name.

## Notes

- I see no rule above that gives a bad result for Polish. The one-way `l` → `ł` fixes the only Polish letter that the decomposition did not cover, so typing without Polish letters now works for all nine of them (ą ć ę ł ń ó ś ź ż).
- "Żabka" is the chain's name; its app is called "Żappka", so the row is still realistic with either word ("zappka" → "Żappka" gives PREFIX too).
- I did not run the tests; the additions are what I expect from the rules as written.
