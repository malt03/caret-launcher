# Review: Urdu (ur)

Reviewed: `arFaUrArabicScript` (shared with ar, fa) and `digitsOfEveryScriptAreAscii`. No other rows are marked `ur`.

## Verdict

ok

All existing rows give what an Urdu user wants. All code points were checked with `unicodedata`. Kaf is U+0643/U+06A9. Yeh is U+064A/U+06CC/U+0649. Heh is U+06C1/U+0647, and do-chashmi heh is U+06BE. The harakat are U+064E/U+064F/U+0651. The digits are U+06F0–U+06F9 and U+0660–U+0669. The rows have the intended code points, and `کتاب` is also a normal Urdu word. The only suggested change is to a comment. The additions below add Urdu coverage that is not tested yet.

## Changes

- `("یک" to "يک") gives EXACT, // fa: yeh`: the result is right; only the comment changes. Make it `// fa, ur: yeh`. Urdu also uses U+06CC, and text that has the Arabic U+064A in place of the Urdu yeh is the most common Urdu mismatch (see `ur.md`, pattern 1). The ur addition below also covers this.

No changes to expected results.

On the shared rules as they affect Urdu:

- Alef with madda and alef with hamza match both ways (`القران` / `القرآن` EXACT). For Urdu this means `اپ` and `آپ` are EXACT. That is fine; people often leave out the madda when typing, and nobody would be surprised.
- Teh marbuta `ة` = `ه` (ar) together with `ه` = `ہ` (ur) means that `ة` and `ہ` are also the same. That is harmless for Urdu.
- `("ه" to "ھ") gives null`: acceptable. It keeps do-chashmi heh separate, which matters more than the small help it would give users of Arabic or Persian keyboards (see Notes).

## Additions

Yeh and kaf in Urdu words, typed with Arabic code points:

- `("ترتيبات" to "ترتیبات") gives EXACT, // ur: Arabic yeh U+064A for Urdu yeh U+06CC (Settings)`
- `("كيلكوليٹر" to "کیلکولیٹر") gives EXACT, // ur: Arabic kaf and yeh (Calculator)`. Both the kaf and the yeh differ, and `ٹ` U+0679 is an Urdu-only letter, so this is a realistic mixed string.

Heh goal at the end of a word, and heh goal with hamza:

- `("صفحه" to "صفحہ") gives EXACT, // ur: Arabic heh U+0647 for heh goal U+06C1 at the end of a word`
- `("نقطہ" to "نقطۂ نظر") gives PREFIX, // ur: heh goal with hamza U+06C2 splits into heh goal and hamza above`
- `("نقطه" to "نقطۂ نظر") gives PREFIX, // ur: the same, typed with Arabic heh`

Letters that must stay separate:

- `("ہ" to "ھ") gives null, // ur: gol he and do-chashmi he are different letters`. Row 337 tests `ه`; this row tests the Urdu letter itself. It guards against a fold that sends U+0647, U+06C1 and U+06BE to one letter.
- `("گہڑی" to "گھڑی") gives null, // ur: the same, in a word (Clock)`
- `("ی" to "ے") gives null, // ur: choti ye and bari ye are different letters`

Yeh barree with hamza, and yeh with hamza typed as two characters:

- `("ے" to "ۓ") gives PREFIX, // ur: yeh barree with hamza U+06D3 splits into yeh barree U+06D2 and hamza above`
- `("کویٔی" to "کوئی") gives EXACT, // ur: Farsi yeh + hamza above typed separately, against U+0626`. Some Urdu keyboards produce U+06CC + U+0654. U+0626 decomposes to U+064A + U+0654, and U+064A is U+06CC, so this should be EXACT. It is the case that row 335 is about, in the other direction.

Superscript alef (khari zabar):

- `("اعلی" to "اعلیٰ") gives PREFIX, // ur: superscript alef U+0670 is left out of the query like the harakat`. U+0670 is a combining mark (Mn) outside U+064B–U+065F. If the harakat set is defined as a range, it should include U+0670. It is common in Urdu: `اعلیٰ`, `عیسیٰ`, `زکوٰۃ`, `صلوٰۃ`.

Teh marbuta goal:

- `("صلوة" to "صلوۃ") gives EXACT, // ur: teh marbuta goal U+06C3 is teh marbuta U+0629`. This is nice to have: rare, mostly in religious app names. It needs U+06C3 in the Arabic letter-form table.

Digits:

- `("۱۱۲۲" to "Rescue 1122") gives PARTIAL, // ur: Urdu digits (same code points as fa) for ASCII digits`

## Notes

- Do-chashmi heh: in `ur.md` I listed a one-way `ه` → `ھ` as nice to have, for users of Arabic or Persian keyboards, which have no `ھ`. Row 337 says null, and I accept that. Because `ہ` and `ه` are one letter, a one-way `ه` → `ھ` would also make `ہ` find `ھ`. Urdu itself has spelling variants between the two (`انہوں`/`انھوں`, `تمہارا`/`تمھارا`), so that would not be terrible, but it is not needed for app names. Keeping them apart is the safer choice.
- Noon ghunna `ں` U+06BA: under the current rules, `ن` does not find `ں` (`مین` → `میں` is null). I called this borderline in `ur.md`; I am fine with it staying null and did not add a row.
- Tatweel U+0640 is not in the list of removed characters. It only appears in stretched titles and is rare in app names. Removing it on both sides, like the zero-width characters, would be nice to have but is not important.
- `ۓ` (U+06D3) and `ئے` (U+0626 U+06D2) are both used for the same ending (`آۓ` / `آئے`). They will not match each other under the rules. This is a spelling variant, not a character variant, and it is rare in app names, so I did not propose a row.
- The `\u` escapes in the `کوئی` row are only there to show the code points. In the test file it can be a literal string, as the other rows are.
- I did not run the tests; `SearchText` does not implement these rules yet (its TODO says so), so I only checked the expected values against the rules in `review.md`.
