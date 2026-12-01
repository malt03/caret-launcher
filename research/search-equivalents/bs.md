# Bosnian (bs)

## Patterns

### 1. đ / Đ typed as "d" (or "dj")

- Characters: đ U+0111, Đ U+0110 (lowercased to U+0111 by the existing step). Neither has a canonical decomposition (the stroke is part of the letter), so the planned NFD step does not relate it to "d".
- Direction: one way only, "d" → matches "đ" (and optionally "dj" → matches "đ"). Typing "đ" should not match "d" or "dj", in line with how č/ć/š/ž will be treated.
- Frequency: high. Many Bosnian users type "ošišana latinica" (Latin without diacritics), either out of habit or because their keyboard is set to English. For č, ć, š, ž this is already solved by the planned decomposition (c, s, z will match them), so đ becomes the only letter of the Bosnian alphabet that a diacritic-less query cannot reach. The two common substitutes are "d" (most common in quick typing) and "dj" (the traditional ASCII spelling, e.g. "Djurdjevdan", "Medjugorje").
- Examples of Android app names / labels: "Pronađi moj uređaj" (Google Find My Device in bs/hr localization), "Upravljanje uređajem" style device-care labels, user-registered search strings like "Međugorje", "Đir". A user typing "uredj" or "ured" expects to find "uređaj".
- Need: "d" → "đ": must (it closes the only gap left after the planned decomposition). "dj" → "đ": nice to have (it changes string length, so it is harder to implement than a single-character equivalence).

### 2. Latin ↔ Cyrillic script

- Characters: Bosnian is officially written in both Latin (Gaj's alphabet) and Cyrillic (Vuk's alphabet, same as Serbian Cyrillic). The mapping is one-to-one per letter, but three Latin letters are digraphs: lj ↔ љ U+0459, nj ↔ њ U+045A, dž ↔ џ U+045F; also đ ↔ ђ U+0452, ć ↔ ћ U+045B, č ↔ ч U+0447, š ↔ ш U+0448, ž ↔ ж U+0436, j ↔ ј U+0458, plus the basic letters (a ↔ а, b ↔ б, ... ).
- Direction: both ways would be the ideal (Latin query finds Cyrillic name, Cyrillic query finds Latin name).
- Frequency: low for Bosnian specifically. In practice Bosnian is written almost entirely in Latin, Android's bs localization uses Latin, and app names in Bosnia are Latin or English ("Klix.ba", "OLX.ba", "Moja BH Telecom", "m:tel", "Raiffeisen"). Cyrillic is common in Republika Srpska, but those users generally use the Serbian (sr) locale, so this is a much bigger issue for Serbian than for Bosnian.
- Need: nice to have (low priority for bs).

### 3. Digraph ligature code points (ǆ, ǉ, ǌ)

- Characters: Ǆ ǅ ǆ U+01C4–U+01C6, Ǉ ǈ ǉ U+01C7–U+01C9, Ǌ ǋ ǌ U+01CA–U+01CC.
- These are already expanded to "dž", "lj", "nj" by the existing NFKC step, so they need no extra handling. They are practically never typed anyway (keyboards produce two separate letters). Listed only to confirm it is covered.
- Need: not needed (already handled).

Not applicable to Bosnian: positional letter forms, alternative digit sets (only ASCII digits are used), simplified/traditional Chinese, keyboard composition intermediate states (Gboard's Bosnian layout produces č, ć, đ, š, ž directly via long-press or dedicated keys, with no intermediate state).

## Effects of the planned decomposition

none

č, ć, š, ž are separate letters of the Bosnian alphabet, but "c" matching "č"/"ć", "s" matching "š" and "z" matching "ž" is exactly what Bosnian users want, because typing without diacritics is so widespread. The one-way rule (typing "č" does not match "c" or "ć") is also correct: a user who bothers to type the diacritic means that letter. The Serbian/Bosnian Cyrillic letters (ђ, ћ, ј, љ, њ, џ) have no canonical decomposition, so the Cyrillic side is unaffected (unlike Russian й or Macedonian ѓ/ќ, which are not part of the Bosnian alphabet).

## Notes

- č vs ć confusion: many native speakers are unsure which one a word takes (ćevapi / čevapi, "kuća" vs. misspelled "kuča"), and app names or user strings may contain the "wrong" one. With the planned one-way rule, typing "ć" will not find a name spelled with "č". I judged this not needed, because unsure users simply type "c", which will match both.
- Reverse direction: app names written without diacritics (e.g. a developer writing "Cevapi Sarajevo" instead of "Ćevapi") will not be matched by a query that does contain "ć". This is the accepted cost of the one-way rule and I think it is the right trade-off, but it does happen with local apps.
- Ijekavian vs. ekavian forms ("Bilješke" vs. "Beleške", "Vrijeme" vs. "Vreme") and Bosnian/Croatian/Serbian lexical differences ("Postavke" vs. "Podešavanja") are word-level, not character-level, so I left them out of scope.
- "dj" for đ: I am not sure it is worth the implementation complexity (one character matching two). "d" alone covers most real typing; "dj" is more common among older users and in ASCII-only contexts (URLs, usernames).
- I am not fully certain of the exact current Bosnian localized label of every Google/Samsung system app mentioned above; the examples with "uređaj" are representative of how đ appears in device-related labels.
