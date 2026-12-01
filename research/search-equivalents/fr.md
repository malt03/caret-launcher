# French (France)

## Patterns

### 1. Ligatures œ / æ and their two-letter spellings

- Characters: `œ` U+0153 / `Œ` U+0152 ↔ `oe` (U+006F U+0065); `æ` U+00E6 / `Æ` U+00C6 ↔ `ae` (U+0061 U+0065)
- Neither NFKC nor NFD touches these characters, so today "coeur" does not find "cœur", and "cœur" does not find "Coeur".
- Direction: both ways. The cleanest way is to expand `œ` → `oe` and `æ` → `ae` on both sides before comparing (after lowercasing), so that:
  - "coeur" finds "Cœur …" (the usual case: typing `œ` on Gboard AZERTY needs a long press on `o`, and on a physical AZERTY keyboard it is not on any key, so most people type "oe")
  - "cœur" finds "Coeur …" (many names and user strings are written with "oe" because the ligature is hard to type; a user whose autocorrect inserted `œ` should still find them)
  - prefix search still works: "co", "coe" find "Cœur"
- Frequency: `œ` is common in ordinary French words (cœur, sœur, œuvre, œil, œuf, bœuf, vœu, manœuvre, œnologie), but rare in Android app names. `æ` is very rare in French (ex æquo, curriculum vitæ, Lætitia) and almost never appears in app names.
- Real app examples: I could not name a widely used French app whose launcher label contains `œ`; it is more likely to show up in user-registered search strings or small apps (recipes "Œufs …", dating/charity apps with "cœur").
- Necessity: `œ` ↔ `oe`: nice to have. `æ` ↔ `ae`: nice to have (low value, but free if done together with `œ`).

### 2. Apostrophe variants

- Characters: `'` U+0027 (APOSTROPHE) ↔ `’` U+2019 (RIGHT SINGLE QUOTATION MARK); also occasionally `ʼ` U+02BC and `‘` U+2018 / `´` U+00B4 / `` ` `` U+0060 used by mistake.
- NFKC does not unify U+0027 and U+2019.
- Direction: both ways (treat them as the same character).
- Frequency: high. Elision makes apostrophes very common at the start of French names (L', D', l', d', qu'). Gboard's French layout types U+0027; app names written on a Mac/iPhone or by designers often use the typographic U+2019 (French typography recommends `’`). Examples of French app names with an apostrophe: "L'Équipe", "L'Officiel", "Caisse d'Épargne", "L'Express", "L'Humanité", "L'Oréal …". Whether the store label uses U+0027 or U+2019 varies from app to app, and the user cannot see the difference.
- Necessity: must. A user typing "l'e" and not finding "L’Équipe" (or "caisse d'" not finding "Caisse d’Épargne") would look like a bug.

### 3. Hyphen / space / no separator in compound names

- Characters: `-` U+002D ↔ ` ` U+0020 ↔ nothing; plus hyphen look-alikes `‐` U+2010, `‑` U+2011 (non-breaking hyphen, NFKC maps it to U+2010, not U+002D), `–` U+2013.
- Direction: at least U+2010 / U+2011 / U+2013 → treated as U+002D both ways (they look identical). Ignoring the hyphen entirely (so that "meteo france" or "meteofrance" finds "Météo-France") is a broader design choice; if done, it should be both ways.
- Frequency: common in French proper names: "Météo-France", "Ouest-France", "Île-de-France Mobilités", "Saint-Gobain", "Rhône-Alpes …", and "Le Bon Coin" vs the official "leboncoin". Users often type a space or nothing instead of the hyphen.
- Necessity: hyphen look-alikes → U+002D: nice to have. Separator-insensitive matching (hyphen/space/none): nice to have. Prefix search on the first word ("meteo") already works without it, which limits the pain.

### 4. Accented query vs unaccented name (é → e)

- Characters: any precomposed Latin letter used in French (`à â ä ç é è ê ë î ï ô ö ù û ü ÿ` and uppercase) as the query, against the bare letter in the name.
- The planned decomposition handles "e" → "é" (bare query finds accented name), but not "é" → "e" (accented query does not find a bare name).
- Direction wanted for French: accented query → bare name, in addition to the planned bare query → accented name, i.e. effectively both ways for French.
- Frequency: fairly common. In French, accents are not separate letters (dictionaries and collation ignore them at the primary level), and:
  - Capitals are very often written without accents ("ECOLE", "ETAT"), and many app names drop accents for branding or ASCII reasons: third-party "Meteo …" weather apps, "Credit …"-style legacy bank labels, and user-registered search strings typed without accents.
  - Gboard French autocorrect and the AZERTY layout make it easy to type "météo", "crédit", "télé", "écoles" with accents. If the search field has suggestions/autocorrect enabled, the query may get accents the user did not consciously add.
  - Example: query "météo" does not find an app labelled "Meteo" or "Meteo Pro"; query "télé" does not find "Tele 7"; query "crédit" does not find a label "Credit Agricole".
- Necessity: nice to have. French users would not be surprised by "é" finding "e"; they would be surprised by the opposite failing. But since most users type the start of a name and many type without accents, the planned one-way rule covers the majority of cases.

### Not applicable to French (France)

- Two scripts for one language, positional forms, simplified/traditional Chinese: none.
- Digit types: only ASCII digits are used. Ordinal superscripts ("1ᵉʳ", "2ᵉ", "Nº") are already folded by NFKC (U+1D49 → e, U+02B3 → r, U+00BA → o).
- Spaces: French typography puts U+00A0 (no-break space) or U+202F (narrow no-break space) before `: ; ! ?` and inside « ». NFKC already maps both to U+0020, so this is covered.
- Intermediate keyboard states: Gboard AZERTY commits final characters (accents come from long press). Physical AZERTY dead keys (`^`, `¨`) are resolved by Android's key character map and do not leave the dead key in the committed text, as far as I know. Not needed.
- Characters that do not decompose (other than œ / æ): none specific to French; `ç` decomposes to `c` + U+0327 and is covered.

## Effects of the planned decomposition

none

In French, accents and the cedilla are not considered separate letters: "e" finding "é/è/ê/ë", "c" finding "ç", "a" finding "à/â", "i" finding "î/ï", "o" finding "ô", "u" finding "ù/û/ü" is exactly what French users expect (it matches how dictionaries, Google search and most French apps behave). Minimal pairs like "ou"/"où", "a"/"à", "du"/"dû", "sale"/"salé" differ only by an accent, but in an app launcher nobody relies on that distinction to filter results. Matching foreign accented letters ("n" finding "ñ", "o" finding "ö" in foreign brand names) is also welcome.

## Notes

- Pattern 4 (accented query finding bare names) conflicts with the planned global one-way rule. For French alone, two-way accent folding would be fine; whether it can be enabled per language (e.g. by device locale) or should stay one-way for the sake of languages where the marked letter is distinct (Russian й, Swedish å/ä/ö, Spanish ñ) is a product decision. I rated it "nice to have" rather than "must" because typing without accents is the more common French habit in search boxes.
- For `œ`, I proposed expanding it to "oe" rather than mapping it to "o", so that "coe" and "co" both find "cœur". Mapping `œ` to a single letter would break "coeur" → "cœur", which is the main case. Uppercase `Œ` needs lowercasing first (U+0152 → U+0153), which the current pipeline already does.
- I am not certain how often current Play Store labels of major French apps use U+2019 rather than U+0027; I rated apostrophes "must" because the two are visually indistinguishable and elided articles start many French names, so a mismatch would be very confusing even if rare.
- Ignoring punctuation and spaces altogether ("lequipe" → "L'Équipe", "meteofrance" → "Météo-France") would also help French users, but it is a general matching question, not a French-specific character equivalence.
- `&` vs "et" ("Pierre & Vacances", "Marks & Spencer") is sometimes typed both ways, but it is a word substitution rather than a character pair; not needed.
- I did not check the exact launcher labels of the example apps on a device; the examples are names as commonly known in France and may differ slightly from the installed labels.
