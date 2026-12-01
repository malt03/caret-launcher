# Slovak (sk)

## Patterns

Every Slovak letter with a diacritic decomposes under NFD (checked with Python's `unicodedata`), so the planned one-way decomposition already covers what a Slovak user wants most: typing without diacritics ("bez diakritiky").

| Letter | Code point | NFD |
|---|---|---|
| á é í ĺ ó ŕ ú ý | U+00E1 U+00E9 U+00ED U+013A U+00F3 U+0155 U+00FA U+00FD | base + U+0301 (dĺžeň, acute) |
| č ď ľ ň š ť ž | U+010D U+010F U+013E U+0148 U+0161 U+0165 U+017E | base + U+030C (mäkčeň, caron) |
| ä | U+00E4 | a + U+0308 (dve bodky, diaeresis) |
| ô | U+00F4 | o + U+0302 (vokáň, circumflex) |

Lowercase ď, ť, ľ look like a letter followed by an apostrophe in most fonts, but they are still U+030C canonically, so "l" finds "ľ" like any other caron letter. The uppercase forms (Ď U+010E, Ť U+0164, Ľ U+013D) decompose the same way.

Typing without diacritics is very common in Slovak on phones (SMS habit, people keeping an English keyboard, speed). Google, the Play Store and Android's own contact search ignore diacritics, so Slovak users expect "kalkulacka" to find "Kalkulačka", "fotoaparat" to find "Fotoaparát", "kalendar" to find "Kalendár", "spravy" to find "Správy", "subory" to find "Súbory", "zlavomat" to find "Zľavomat", "novy cas" to find "Nový Čas", "postova" to find "Poštová banka", "vub" to find "VÚB". The plan handles all of these. Nothing has to be added for them.

Remaining candidates. None of them becomes equal under the plan, and I don't think any should be added:

1. **ľ (U+013E) vs "l'" (l + U+0027 or U+2019)**, likewise ď/"d'" and ť/"t'": on old systems without the letters, people wrote an apostrophe after the letter. Nobody types this on a modern phone, and app names use the real letters. Direction if added: "l'" → "ľ" (one way). Frequency: practically never. **not needed**.
2. **ä (U+00E4) vs e**: in everyday speech most Slovaks pronounce "ä" as "e", so "mäso" may be thought of as "meso". But in writing people either type "ä" or drop the dots ("a"), which the plan already matches. Matching "e" to "ä" would be a spelling-by-sound rule, not a character equivalence. Frequency: rare. **not needed**.
3. **ô (U+00F4) vs "uo"**: "ô" is pronounced "uo", but nobody writes it that way. **not needed**.
4. **i/y, í/ý**: same pronunciation, the classic Slovak spelling mistake (vybrané slová), but they are different letters and treating them as equal would add noise to every search. **not needed**.
5. **Apostrophe U+0027 vs U+2019**: not Slovak-specific, but an app name could contain the typographic ’ while the keyboard types '. Slovak app names rarely contain apostrophes at all. Direction if added: both ways. **nice to have** at most, and only if it is cheap and done for all languages.

The other categories in the brief do not apply to Slovak: one script only (Latin), no positional letter forms, only Western Arabic digits, no Chinese characters. The digraphs "ch", "dz", "dž" are written as two (or three) ordinary characters, and the rare ligature ǆ (U+01C6) is turned into "d" + "ž" by NFKC already. There are no intermediate states while typing: Gboard's Slovak layout puts the accented letters on long-press and commits the finished character, and on a hardware Slovak QWERTZ keyboard the dead keys ˇ and ´ do not commit anything until the letter is typed.

## Effects of the planned decomposition

none

Slovak collation treats ä, č, ď, dz, dž, ch, ľ, ň, ô, š, ť, ž as separate letters of the alphabet, but for searching no Slovak user expects that difference to matter. "c" finding "Čas" or "Čokoláda", "s" finding "Slovenská sporiteľňa" and "Šport", or "z" finding "Zľavomat" and "Železnice" feels natural and is how every search box Slovaks use behaves. The opposite, a query without diacritics failing, would be the annoying case. The one-way rule ("č" does not find "c") is also fine: someone who bothers to type the mäkčeň wants it.

## Notes

- I am not completely sure of the exact Play Store names of some third-party apps I used as examples ("Zľavomat", "Nový Čas", "Poštová banka", "VÚB"); the Android system app names in Slovak ("Kalkulačka", "Fotoaparát", "Kalendár", "Správy", "Súbory", "Telefón", "Nastavenia") are reliable.
- One-way matching has a small gap: a few Slovak app names are written without diacritics (sometimes domain-style names like "Bazos.sk" or "Cestovne poriadky"), and a user who types "bazoš" would not find "Bazos". I think this is rare enough to leave: most users who think of the name with the diacritic would still start typing "baz", which matches.
- A hardware Slovak QWERTZ keyboard puts "ľ š č ť ž ý á í é" on the number row (digits need Shift), so a user might type "é" when they meant "0". That is a typing mistake, not an equivalence, and it does not happen with Gboard. Not recommended.
- Users who switch between Slovak QWERTZ and English QWERTY sometimes swap "y" and "z". Also a typo: not needed.
- Czech letters (ě, ř, ů), which Slovak users often see in Czech app names, also decompose, so they behave the same way.
