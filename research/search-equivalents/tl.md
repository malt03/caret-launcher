# Filipino (Tagalog)

Filipino is written today in the Latin alphabet (the 28-letter "abakada" alphabet: the 26 English letters plus Ñ and the digraph Ng). Most Android app names a Filipino user sees are in English or in plain-ASCII Filipino (GCash, Maya, Shopee, Lazada, Jollibee, eGov PH, BPI, GrabFood, Angkas, Lalamove). The only non-ASCII letter that shows up in practice is ñ, mostly in Spanish-origin names and place names. Users usually type it as plain n, because the default Gboard Filipino/English layout has no ñ key (it is behind a long-press on n). Baybayin, the old native script, is in Unicode but is decorative in everyday use.

## Patterns

### 1. Ñ / ñ (U+00D1 / U+00F1) ← N / n (U+004E / U+006E)

- Direction: one way. Typing n should match ñ. Typing ñ should match only ñ.
- How common: very common in names. Most people skip the long-press and type n, so "Paranaque" is the usual way to look for "Parañaque".
- Examples: "Parañaque", "Las Piñas", "Dasmariñas", "Biñan" in city and LGU apps; "Niño", "Señor Santo Niño" in parish and church apps; "Piña", "Ñam" in food and shop names.
- Level: must. The planned NFD rule already covers this (ñ = n + U+0303 COMBINING TILDE), so nothing extra is needed.

### 2. Ñ (U+00D1) ↔ "ny" (Filipinized spelling)

- Direction: would be both ways, but this is a spelling variant, not a character pair. Modern Filipino spelling often rewrites ñ as "ny" ("piña" → "pinya", "baño" → "banyo", "Señor" → "Senyor").
- How common: common in ordinary words, rare as a mismatch between an app name and a query. The user usually knows which spelling the app uses.
- Level: not needed. It is a whole-string rewrite, and users can add the other spelling as their own search string.

### 3. Baybayin (U+1700–U+171F, Unicode "Tagalog" block) ↔ Latin

- Direction: would be both ways, but this is transliteration, not a character mapping. Baybayin writes syllables (ᜊ = ba, ᜊᜒ = bi, ᜊᜓ = bu) and leaves out final consonants in the traditional form, so one Latin word can have several Baybayin spellings.
- How common: very rare in app names. It appears in Baybayin-learning or keyboard apps, and those also have a Latin name. Users type in Latin.
- Example: "ᜊᜌ᜔ᜊᜌᜒᜈ᜔" (Baybayin) for "Baybayin".
- Level: not needed.

No other categories apply:

- Position-dependent letter forms: none (Latin script; Baybayin has none either).
- Characters that do not decompose and are typed as a substitute: none. Ñ decomposes. The digraph Ng is written as two ASCII letters. The old 19th-century spelling "ñg" or "ng̃" (g + U+0303) for the ng sound decomposes too, and is not used today.
- Similar characters used inconsistently: none specific to Filipino beyond ñ/n above.
- Numerals: only 0–9. Baybayin has no digits of its own.
- Simplified/traditional Chinese: not applicable.
- Keyboard composing states: none. The Filipino Gboard layout is QWERTY with direct input; ñ is a long-press, not a composition.

## Effects of the planned decomposition

none

Ñ is officially a separate letter in the Filipino alphabet, but people do not feel it as a different letter the way Russians feel й. Typing n and finding a name with ñ is what a Filipino user expects, because most people type n anyway. The accent marks used in dictionaries and textbooks (á pahilís, à paiwà, â pakupyâ, e.g. "bayáni", "batà", "dugô") decompose, so plain vowels will match them, which is also welcome. They almost never appear in app names.

Baybayin vowel marks (kudlit U+1712, U+1713) and the virama/pamudpod (U+1714, U+1715) are separate code points typed one by one, with no precomposed letters. NFD does not touch them, so Baybayin keeps comparing character by character as before.

## Notes

- I am not sure whether some apps write "ñ" in the decomposed form (n + U+0303) in their labels. If they do, the NFD step makes it the same as the precomposed form, so this is only a curiosity.
- The reverse direction for ñ (typing ñ matches a name spelled with plain n, such as "Paranaque") could help a user who types ñ carefully when the app name drops the tilde. This is rare, and the brief's one-way rule (marked input matches only the same mark) still feels right. Such a user would delete the ñ and retype n.
- Apostrophe variants (' U+0027 vs ’ U+2019) appear in some English-style app names, but they are not specific to Filipino and are outside this brief.
- Other Philippine languages (Cebuano, Ilocano, Hiligaynon, and others) have the same situation: Latin script, ñ in Spanish-origin names, and no extra character pairs. The Hanunoo, Buhid and Tagbanwa scripts (U+1720–U+177F) are like Baybayin: transliteration, not needed.
