# Review: Serbian (Latin script, b+sr+Latn)

Reviewed `hrBsSrViStrokeD`, plus the general rules as they apply to Serbian Latin.

## Verdict

changes needed

The existing rows are correct. However, one case I rated **must** in my answer is not covered by the rules: "dj" in the query finding "đ". I ask for it to be added (see Additions).

## Changes

None to the existing rows.

- `("gradani" to "e-Građani") gives PARTIAL`, `("egradani" to "e-Građani") gives PREFIX`, `("dakovo" to "Đakovo") gives PREFIX`, `("đakovo" to "Đakovo") gives EXACT`, `("đ" to "d") gives null`: all are what a Serbian user expects under the stated rules. I checked the code points with `unicodedata`: Đ is U+0110 and đ is U+0111, both LATIN … LETTER D WITH STROKE, and no Croatian Đ (U+00D0) is used by mistake. "e-Građani" and "Đakovo" are Croatian names, but the spelling and the letters are the same in Serbian Latin, so they work for sr as well.
- I did not review the two Vietnamese rows.

## Additions

**Requires a new rule: "dj" in the query finds "đ" (one way).** "dj" is the standard ASCII spelling of đ in Serbian (and Croatian/Bosnian) when diacritics are skipped: "Djokovic", "uredjaj", "gradjani". In practice it is as common as a bare "d", or more. Under the current rules these queries find nothing, which a Serbian user would read as a bug.

```kotlin
("uredjaj" to "Uređaj") gives EXACT,          // or PREFIX, see Notes
("pronadji" to "Pronađi uređaj") gives PREFIX,
("gradjani" to "e-Građani") gives PARTIAL,
("egradjani" to "e-Građani") gives PREFIX,
("djakovo" to "Đakovo") gives PREFIX,
("dj" to "Đ") gives EXACT,                    // or PREFIX
("đ" to "dj") gives null,                     // still one way
```

**Covered by the current rules. These are worth having as Serbian rows, since diacritic-free typing ("ošišana latinica") is the normal way many Serbs type:**

```kotlin
("podesavanja" to "Podešavanja") gives PREFIX,   // š = s + U+030C
("cas" to "Časovnik") gives PREFIX,              // č = c + U+030C
("pomoc" to "Pomoć") gives PREFIX,               // ć = c + U+0301
("zur" to "Žurnal") gives PREFIX,                // ž = z + U+030C
("pronadi" to "Pronađi uređaj") gives PREFIX,    // bare "d" for đ
("uredaj" to "Pronađi uređaj") gives PARTIAL,
("dzep" to "Džep") gives PREFIX,                 // dž = d + z + U+030C
("č" to "ć") gives null,                         // č and ć stay distinct letters
("č" to "c") gives null,
("ǆep" to "Džep") gives EXACT,                   // U+01C6 is NFKC "dž"
("ǉubav" to "Ljubav") gives EXACT,               // U+01C9 is NFKC "lj"
```

## Notes

- **"dj" → "đ": exact or prefix.** When "dj" fully spells "đ", nothing is really left out, so I would prefer EXACT. PREFIX would also be acceptable if that keeps the "exact only when nothing was left out" logic simpler. Ranking matters less here than whether the name is found at all.
- **Why not a table on both sides (đ → "dj", like ß → "ss").** That would break the existing "d" → "đ" rows: "gradani" against "gradjani" would fail at "a" vs "j". So "dj" should be a one-way alternative in the query, in addition to "d".
- **False positives from "dj".** Real "d"+"j" sequences in Serbian occur only at prefix boundaries ("podjednako", "nadjačati", "odjava"). A one-way "dj" → "đ" rule does not hurt them, because a query "dj" still matches a literal "dj" in the name.
- **Cyrillic ↔ Latin matching is not handled now.** As I wrote in my answer, I rated it "nice to have" rather than "must" for Latin-locale users, so leaving it out is acceptable for now. Expected current behavior: `("podesavanja" to "Подешавања") gives null`.
- **Example app names.** "Podešavanja" (Settings) is the real Android sr-Latn label. "Časovnik", "Pomoć", "Žurnal", "Džep" and "Ljubav" are realistic words rather than verified labels of specific apps. I'm not certain "Pronađi uređaj" is Google's exact sr-Latn label for Find My Device.
