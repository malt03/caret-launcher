# Review: Azerbaijani (az)

Reviewed: `trAzDotlessIAndSchwa` (shared with tr), the only method with az rows. Code points were
checked with Python's `unicodedata`: `ı` U+0131, `ə` U+0259, `İ` U+0130, `ş` U+015F in all rows;
the spellings `Bakı`, `Xidmət` are correct Azerbaijani.

## Verdict

changes needed (one row, about how `İ` is lowercased; everything else is ok)

## Changes

- `("bim" to "BİM") gives PREFIX` → `EXACT`.
  With `Locale.ROOT`, `İ` (U+0130) lowercases to `i` + U+0307 (combining dot above), so under the
  current rules the dot counts as "left out" and the match is only a prefix. For a Turkish or
  Azerbaijani user the dot is not a mark they left out: `i` *is* the lowercase of `İ`, and `bim` is
  the whole name typed correctly. The same goes for `dim` → `DİM` (the state exam centre) and
  `isb` → `İSB` (Azerbaijani insurance). Ranking these below an exact hit would feel wrong.
  Suggested rule: on both sides, drop U+0307 when it directly follows `i` (which is what the
  ROOT lowercasing of `İ` produces; a dot above an already dotted `i` adds nothing in any
  language). This also fixes the problem in the next point.
- No change to the other rows. `("iş" to "İşCep") gives PREFIX` stays PREFIX with the suggested
  rule (it is a prefix anyway). `("artı" to "ARTI") gives null` is acceptable: it is the reverse
  direction, which the rules leave out, and typing `ı` while the name is in capitals is uncommon.

## Additions

Rows for the `İ` rule above (with the current rules the first two give null, which is a real
miss: on the Turkish and Azerbaijani keyboards Shift+`i` types `İ`, so anyone who types a capital
I in the query gets `İ`):

- `("İnstagram" to "Instagram") gives EXACT` — query typed with Shift on the az/tr layout.
- `("İ" to "Instagram") gives PREFIX`
- `("dim" to "DİM") gives EXACT` — az counterpart of the BİM row.
- `("İş" to "İşCep") gives PREFIX` — capital in both, already works.

Azerbaijani rows for the schwa and dotless i:

- `("ə" to "e") gives null` — the counterpart of `("ı" to "i") gives null`; schwa is a separate
  letter and a typed `ə` should find only `ə`.
- `("gence" to "Gəncə") gives PREFIX` — two schwas in one word, both found from `e`.
- `("sirket" to "Şirkət") gives PREFIX` — a decomposable letter (`ş`) and a non-decomposable one
  (`ə`) left out in the same word; this is how people type without the Azerbaijani layout.
- `("əmanət" to "ƏMANƏT") gives EXACT` — capital `Ə` (U+018F) lowercases to `ə` (U+0259).
- `("qis" to "Qış") gives PREFIX` — `ı` and `ş` both left out.
- `("banki" to "Xalq Bankı") gives PARTIAL` — `ı` left out inside the name.
- `("baki" to "BAKI KART") gives PREFIX` — capitals lowercase to `i`, so the ASCII query works.
- `("bakı" to "BAKI KART") gives null` — az counterpart of the `ARTI` row (reverse direction, not
  handled).

## Notes

- Look-alike schwas are not covered by the rules: `ǝ` (U+01DD, the lowercase of the wrong capital
  `Ǝ` U+018E) and Cyrillic `ә` (U+04D9). In my earlier answer I rated treating them as `ə` "nice to
  have". They are rare in app names, so leaving them out now is fine, but if a per-language table
  for az is added later, `ǝ` → `ə` and `ә` → `ə` on both sides would be cheap.
- Unsure: whether dropping U+0307 after `i` could hurt Lithuanian, which writes `i̇` before accents
  (`i̇̀`). Since the query side would get the same treatment and Lithuanian users never type the
  dot by hand, I do not expect a problem, but the Lithuanian reviewer should confirm.
- `İşCep`, `BİM` and `Hatırlatıcı` are Turkish, not Azerbaijani; the tr reviewer should judge them.
  The Azerbaijani word for "reminder" would be `Xatırladıcı`, but the row is fine as a tr row.
