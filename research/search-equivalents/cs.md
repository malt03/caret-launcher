# Czech (cs)

## Patterns

Every Czech letter with a diacritic decomposes under NFD (checked with Python's `unicodedata`), so the planned one-way decomposition already covers the main thing a Czech user wants: typing without háčky and čárky.

| Letter | Code point | NFD |
|---|---|---|
| á é í ó ú ý | U+00E1 U+00E9 U+00ED U+00F3 U+00FA U+00FD | base + U+0301 (čárka, acute) |
| č ď ě ň ř š ť ž | U+010D U+010F U+011B U+0148 U+0159 U+0161 U+0165 U+017E | base + U+030C (háček, caron) |
| ů | U+016F | u + U+030A (kroužek, ring above) |

Typing without diacritics is very common in Czech, especially on phones (SMS habits, quick search, people who keep an English keyboard on). Google, Seznam.cz and the Play Store all ignore diacritics, so Czech users expect "kalkulacka" to find "Kalkulačka", "zasilkovna" to find "Zásilkovna", "muj" to find "Můj vlak", "pocasi" to find "Počasí", "nastaveni" to find "Nastavení", "litacka" to find "Lítačka", "csob" to find "ČSOB Smart". The plan handles all of these. Nothing else is needed for these.

Remaining candidates. Neither of them becomes equal under the plan, and I don't think either should be added:

1. **ú (U+00FA) vs ů (U+016F)**: both are a long "u" and they sound the same. The spelling rule is ú at the start of a word (and in a few loanwords/prefixed words), ů elsewhere. People rarely get it wrong in their own language, and when they do, they usually leave it out entirely ("u"), which the plan already matches. Direction if added: both ways. Frequency: rare. App examples: "Můj vlak", "Můj O2", "Úřad práce" (not really an app name). **not needed**.
2. **i/y, í/ý (U+0069/U+0079, U+00ED/U+00FD)**: same pronunciation, the classic Czech spelling mistake (vyjmenovaná slova). But they are different letters, and treating them as equal would add a lot of noise to every search with "i" or "y". **not needed**.

The other categories in the brief do not apply to Czech: one script only (Latin), no positional letter forms, only Western Arabic digits, no Chinese characters, and no intermediate states while typing (Gboard's Czech layout puts accented letters on long-press, and on a hardware Czech QWERTZ keyboard the dead keys ˇ ´ ° don't commit anything to the text field until the letter is typed; the composed character is precomposed or normalized by NFKC anyway).

## Effects of the planned decomposition

none

Czech textbooks and collation treat č, ř, š, ž (and "ch") as separate letters of the alphabet, but for searching, nobody expects that difference to matter. "c" finding "Čeština" or "Česká spořitelna", or "r" finding "Řidičák", feels natural and is exactly how every search engine Czech people use behaves. The opposite, the háček-less query failing, would be the annoying case. The one-way rule (typing "č" does not find "c") is also fine: someone who bothers to type the háček wants the háček.

## Notes

- I'm slightly unsure about the ú/ů pair. A user who types "ú" in the middle of a word by mistake would not find "ů", but this is uncommon enough that I would leave it.
- Hardware Czech QWERTZ keyboards put "ě š č ř ž ý á í é" on the number row (digits need Shift). A user with such a keyboard might type "é" when they meant "0", for example. That is a typing mistake, not a character equivalence, and it doesn't happen with Gboard, so I don't recommend handling it.
- People who switch between Czech QWERTZ and English QWERTY sometimes swap "y" and "z". Also a typo, not an equivalence: not needed.
- Slovak letters (ä ľ ĺ ŕ ô), which Czech users sometimes see in app names, also decompose, so they behave the same way.
