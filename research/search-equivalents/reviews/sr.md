# Review: Serbian, Cyrillic (sr)

## Verdict

ok

The rows in `hrBsSrViStrokeD` are correct for Serbian (Latin) users, and the code points are right: `đ` U+0111 and `Đ` U+0110, which lowercases to U+0111. No row is marked for Serbian Cyrillic, so I propose some additions below.

## Changes

None. Each row checked:

- `("gradani" to "e-Građani") gives PARTIAL`: right. A diacritic-less "d" finds "đ", and the match starts inside the name.
- `("egradani" to "e-Građani") gives PREFIX`: right. The hyphen and the stroke are both left out, so the match is not exact.
- `("dakovo" to "Đakovo") gives PREFIX` and `("đakovo" to "Đakovo") gives EXACT`: right.
- `("đ" to "d") gives null`: right. A user who types the stroke means that letter.

The examples are Croatian place names and a Croatian app. They are spelled correctly and read naturally to a Serbian Latin user too. Serbian examples would be "Pronađi uređaj" or "Đurđevdan" (rows below).

## Additions

Serbian Latin (the same rule, with Serbian wording):

- `("uredaj" to "Pronađi uređaj") gives PARTIAL`: the most common way to look for Find My Device without diacritics.
- `("pronadi" to "Pronađi uređaj") gives PREFIX`
- `("dzep" to "Džep") gives PREFIX`: "ž" decomposes, so "dž" is reached from "dz". This row confirms the digraph letter works without an extra rule.
- `("pronadji" to "Pronađi uređaj") gives null`: "dj" for "đ" is not handled. This row records the current state, and I would accept it as a known gap. The answer asked for it only as nice to have.

Serbian Cyrillic (the letters that do not decompose stay separate, and the optional accents are left out):

- `("подеш" to "Подешавања") gives PREFIX`: the basic Cyrillic case with ш and њ. Both stay as they are.
- `("д" to "Ђурђевдан") gives null`: ђ U+0452 is a letter of its own. "d" finds "đ" in Latin, but Cyrillic "д" must not find "ђ", and the Cyrillic keyboard has a ђ key.
- `("ц" to "Ћирилица") gives null`: ћ U+045B is not ц.
- `("л" to "Љубав") gives null` and `("н" to "Њива") gives null`: љ U+0459 and њ U+045A are single letters, not л or н with a mark.
- `("и" to "ѝ") gives PREFIX`: ѝ U+045D decomposes to и + U+0300. This accent is optional in Serbian text and is never typed, so finding it from "и" is wanted.
- `("ѝ" to "и") gives null`: the one-way rule.

Latin query, Cyrillic name (not handled now):

- `("podes" to "Подешавања") gives null`
- `("kamera" to "Камера") gives null`

These rows record the gap described in the notes. When transliteration is added, they should become PREFIX.

## Notes

- **What the missing Latin → Cyrillic transliteration means for Serbian users.** This is the largest gap for Serbian. With the `sr` (Cyrillic) locale, the system and OEM apps show Cyrillic names ("Подешавања", "Камера", "Поруке", "Контакти", "Галерија", "Play продавница"). Yet many, probably most, Serbs type day to day in Latin, often on a Latin or English keyboard and often without diacritics. Such a user types "podes" or "kamera" and finds nothing. The launcher is built around typing, and for that user it would seem broken for the system apps. Their workarounds today are:
  - switch the keyboard to Cyrillic for the launcher, which is awkward when the keyboard is always open, or
  - register a Latin search string for each app by hand, which works but is tedious, or
  - set the phone to Serbian Latin (`b+sr+Latn`), which many Latin typists already do. Those users are not affected.

  So the gap hits Cyrillic-locale users who type in Latin. That is a common mix, not an edge case.
- **Scoping it without affecting other Cyrillic languages.** If transliteration comes later, it does not need to be a general Cyrillic rule. The Serbian table (а a … ђ đ, ћ ć, ј j, љ lj, њ nj, џ dž, ч č, ш š, ж ž) could be used only when the device or app language is Serbian. It would add a Latin form of the name as a second search key, leaving the query unchanged. Then Russian, Ukrainian, Bulgarian and other Cyrillic users see no change. A Cyrillic query also keeps matching only the Cyrillic form, so "ц" never reaches "ч" or "ћ" through Latin c/č/ć. The planned one-way marks then give "podesavanja" → "Подешавања" (ш → š) for free.
- The Russian rows in `decomposableLettersOfOtherLanguages` (`"и"` finds `"йогурт"`) are fine from a Serbian point of view. Serbian keyboards have no й, so this only helps when a Serbian user looks up a Russian app name.
- I am not certain of every exact Serbian Cyrillic system app label (for example the exact Find My Device or Google Photos labels). The suggested rows use plain words, so they do not depend on that.
