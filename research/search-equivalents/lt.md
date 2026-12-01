# Lithuanian (lt)

Answered as an Android user whose native language is Lithuanian.

Background: every Lithuanian letter with a diacritic decomposes canonically under NFD:

| Letter | NFD |
| --- | --- |
| ą U+0105 | a + U+0328 (ogonek) |
| č U+010D | c + U+030C (caron) |
| ę U+0119 | e + U+0328 (ogonek) |
| ė U+0117 | e + U+0307 (dot above) |
| į U+012F | i + U+0328 (ogonek) |
| š U+0161 | s + U+030C (caron) |
| ų U+0173 | u + U+0328 (ogonek) |
| ū U+016B | u + U+0304 (macron) |
| ž U+017E | z + U+030C (caron) |

So the most important Lithuanian case, typing without diacritics ("be lietuviškų raidžių": `zemelapiai` for `Žemėlapiai`, `skaiciuotuvas` for `Skaičiuotuvas`, `pastas` for `Lietuvos paštas`), is already covered by the planned one-way decomposition. That habit is extremely common: many people never switch to a Lithuanian keyboard layout, or skip the long-press for diacritics on Gboard, and texting without diacritics has been the norm for decades. This is a **must**, but it needs nothing beyond the plan.

## Patterns

The remaining candidates are weak. I list them so you can see they were considered; none of them need to be added.

1. **English-style digraphs for caron letters: `sh` → `š`, `ch` → `č`, `zh` → `ž`** (U+0161, U+010D, U+017E)
   - Direction: one way at most (`sh` would find `š`), never the reverse.
   - Frequency: rare. Lithuanians who skip diacritics just drop the caron (`s`, `c`, `z`), they do not write `sh`. The digraph style shows up mostly in usernames or among people abroad. It also conflicts with the real Lithuanian digraph `ch` (`chemija`, `Chrome` typed in Lithuanian context), so mapping `ch` → `č` would give false hits.
   - Examples: `pashtas` for `paštas` (unusual).
   - Importance: **not needed**.

2. **Letters that sound the same: `y` / `į` (U+012F), `ū` (U+016B) / `ų` (U+0173), `ę` (U+0119) / `ė` (U+0117) in some positions, `ą` / `a`**
   - Direction: if anything, one way (`y` finds `į`, `ū` finds `ų`), but I would not want it.
   - Frequency: these are classic spelling mistakes in Lithuanian (`į` and `y` both sound /iː/, `ū` and `ų` both /uː/). But a user who is unsure of the spelling types the bare letter (`i`, `u`, `e`), which the plan already handles. Typing the wrong diacritic letter on purpose to search is rare.
   - Examples: `yvykiai` instead of `įvykiai`.
   - Importance: **not needed**. It is spelling correction, not equivalence.

Other categories from the question do not apply to Lithuanian:
- Two scripts: none. Lithuanian is written only in Latin script (the historical Cyrillic "graždanka" period ended in 1904 and is not used).
- Position-dependent letter forms: none.
- Non-decomposable letters and substitutes: none. All Lithuanian letters decompose (see the table).
- Digit types: none. Only ASCII digits are used.
- Simplified/traditional Chinese: not applicable.
- Keyboard intermediate state: none. Gboard's Lithuanian layout puts `ą č ę ė į š ų ū ž` on the number row or behind long-press; each produces the final precomposed letter directly, with no composing state.

## Effects of the planned decomposition

none

Formally `č`, `š`, `ž`, `ė`, `ū` etc. are separate letters of the Lithuanian alphabet (they have their own place in alphabetical order: c < č < d, s < š < t, z < ž), and `sūris` vs `suris`, `šalis` vs `salis` are different words. Unlike the Russian `й` example, however, Lithuanian users are completely used to text without diacritics being read as Lithuanian, and they expect search (Google, e-shops, contacts) to ignore diacritics. Typing `s` and also seeing `Šviesa` or `Šilas` is natural, not surprising. With app names, where the candidate list is short, the extra hits do no harm. The one-way rule (typing `š` does not find `s`) also matches expectations.

## Notes

- I am not completely sure of the exact Lithuanian labels of the system apps on every device; from memory they include `Nustatymai` (Settings), `Žemėlapiai` (Google Maps), `Skaičiuotuvas` (Calculator), `Laikrodis` (Clock), `Nuotraukos` (Photos), `Failai` (Files), `Žinutės` (Messages), `Kalendorius`, `Kontaktai`, `Orai` (Weather). Several of these start with or contain diacritic letters, which is why the no-diacritics typing case matters.
- Lowercasing: Java's Lithuanian-locale lowercasing adds U+0307 COMBINING DOT ABOVE after `i` in some cases (`Ì` → `i̇̀`, `Í` → `i̇́`, `Ĩ` → `i̇̃`, and `I`/`Į` followed by another accent above). `Normalizer.kt` lowercases with `Locale.ROOT`, so this does not happen. If someone later switches to the device locale, keep it as `Locale.ROOT`. (Even then, under the planned rule the extra dot would only be a combining mark that bare letters skip past.)
- Accented vowels with stress marks (`à`, `á`, `ã`, `ì`, `ý`, `ũ`, ...) appear only in dictionaries and textbooks, never in app names. They decompose too, so they need nothing extra.
