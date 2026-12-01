# Review of the search tests: Persian (fa)

Reviewed: `arFaUrArabicScript`, `zeroWidthCharactersAreIgnored`, `digitsOfEveryScriptAreAscii`, and
the other rows marked `fa`. I checked the code points of every row with `unicodedata`. The Persian
rows use Farsi yeh U+06CC and keheh U+06A9 where they should, the ZWNJ in `دیجی‌کالا` sits
between the two parts, and the Persian digits are U+06F1–U+06F3.

## Verdict

ok

## Changes

None. Every expected result is what a Persian user wants:

- `("كتاب" to "کتاب") gives EXACT` and `("یک" to "يک") gives EXACT`: Arabic kaf/yeh and the
  Persian ones must be one letter both ways. Correct.
- `("ی" to "ئ") gives PREFIX`: one way, from the letter without the hamza. Correct (`پاییز` →
  `پائیز`).
- Alef with hamza or madda folded both ways (`("القران" to "القرآن") gives EXACT`): for Persian
  that is fine. In my answer I asked only for `ا` → `آ` one way, but `آ` in the query finding `ا`
  in the name hurts nobody. Persian has no pair of words that differ only in `آ`/`ا` and that
  would both be app names.
- Teh marbuta and alef maksura folded both ways: fine for Persian (`ة` and `ى` only appear in
  Arabic words or as a typing variant of `ه`/`ی`).
- `("ہ" to "ه") gives EXACT` and `("ه" to "ھ") gives null` (Urdu): no effect on Persian, which uses
  only U+0647. See Notes about `ھ`.
- Harakat one way (`("محمد" to "مُحَمَّد") gives PREFIX`, the reverse null): correct.
- `("دیجیکالا" to "دیجی‌کالا") gives EXACT`: correct, this was the most important case.
- `("۱۲۳" to "123") gives EXACT`, `("١٢" to "۱۲۳") gives PREFIX`: correct.

## Additions

In `arFaUrArabicScript`:

- `("بانک ملت" to "بانك ملت") gives EXACT` — kaf in the name rather than the query (real bank
  app, Bank Mellat). The existing row only has the Arabic kaf in the query.
- `("دیوار" to "ديوار") gives EXACT` — Arabic yeh in the name (Divar, a real app).
- `("موسیقی" to "موسيقى") gives EXACT` — a name typed on an Arabic layout: Arabic yeh in the
  middle, alef maksura U+0649 at the end, both found by Farsi yeh U+06CC. "Music" is a common app
  label.
- `("پاییز" to "پائیز") gives PREFIX` — a common spelling variant. This only works if NFD runs
  first and the yeh folding comes after (U+0626 → U+064A + U+0654 → U+06CC + U+0654). It is a
  real word, not just a single letter, which guards that order.
- `("موسسه" to "مؤسسه") gives PREFIX` — waw with hamza U+0624, one way by decomposition. Both
  spellings are in use.
- `("مؤسسه" to "موسسه") gives null` — the reverse, by the one-way rule.
- `("خانه" to "خانۀ") gives PREFIX` — U+06C0 decomposes to U+06D5 (ae) + U+0654, *not* to U+0647
  heh. This needs a table entry U+06D5 → U+0647, otherwise `ه` will not find `ۀ`. U+06D5 is a
  Kurdish letter and is not used in Persian, so folding it on both sides is safe for Persian.
  Nice to have.
- `("خانهٔ" to "خانۀ") gives EXACT` — the same ezafe written as heh + U+0654 (what the Persian
  keyboard's hamza key types) vs precomposed U+06C0. Follows from the entry above.
- `("خانه" to "خانهٔ") gives PREFIX` — the hamza typed as its own mark U+0654 is left out of the
  query.
- `("قران" to "قُرآن") gives PREFIX` — damma U+064F plus madda in a Persian/Arabic religious name.
- `("حافظ" to "حافِظ") gives PREFIX` — kasra U+0650 (Hafez poetry apps sometimes write it).
- `("ب" to "پ") gives null`, `("ک" to "گ") gives null` — the Persian-only letters پ U+067E and
  گ U+06AF have no decomposition and must stay letters of their own (guards against a table that
  folds "letters with extra dots").
- `("ی" to "ﯼ") gives EXACT` — a presentation form (U+FBFC) folded by NFKC; cheap guard.

In `zeroWidthCharactersAreIgnored`:

- `("پیامها" to "پیام‌ها") gives EXACT` — the stock "Messages" label in Persian.
- `("دیجی‌کالا" to "دیجیکالا") gives EXACT` — ZWNJ in the query (users who do type it) and
  not in the name or search string.
- `("اسنپفود" to "اسنپ‌فود") gives EXACT` — Snappfood, real app.

In `digitsOfEveryScriptAreAscii`:

- `("tap۳۰" to "Tap30") gives EXACT` — Latin letters then Persian digits, as typed after switching
  the layout (Tap30 is the Latin name of تپسی).
- `("۴" to "٤") gives EXACT` — Persian 4 U+06F4 vs Arabic-Indic 4 U+0664; the glyphs differ, so
  this is the pair most likely to be mixed up in tables.

Not covered by the rules, proposed as nice to have (only if the coordinator agrees to extend the
rules):

- `("بانک" to "بـانک") gives EXACT` — tatweel/kashida U+0640 removed on both sides like the
  zero-width characters. NFKC keeps it. It is used only to stretch letters in stylised names, and
  nobody types it.

## Notes

- Spaces vs ZWNJ: `("دیجی کالا" to "دیجی‌کالا")` gives null under the current rules,
  because spaces are not ignored. Many Persian users type a space where the ZWNJ belongs
  (`پیام ها`, `دیجی کالا`). It is a real miss, but since ignoring spaces is out of scope for now,
  I accept null. If spaces are ever handled, a query's space should also match a ZWNJ (or
  nothing) in the name.
- Do-chashmi heh `ھ` U+06BE: some Persian text, mostly from older fonts or Arabic-layout habits,
  uses it for the initial heh (`ھمراه`). For Urdu it is a letter of its own, so I agree it cannot
  be folded globally. I don't know a current Persian app label with it, so I leave it out.
- I'm not sure whether superscript alef U+0670 (`رحمٰن`) counts as one of "the Arabic harakat" in
  the implementation. If it does, `("رحمن" to "رحمٰن") gives PREFIX` would be a good row. It is
  rare in Persian app names.
- `SearchText.kt` currently only compares the normalized strings (its TODO says so), so I reviewed
  the expected results against the rules in `review.md`, not against the code.
