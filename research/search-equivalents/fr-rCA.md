# Search equivalents: Canadian French (fr-rCA)

## Patterns

### 1. Ligatures œ / æ and their two-letter spellings

- Characters: `œ` U+0153 / `Œ` U+0152 ↔ `oe` (U+006F U+0065); `æ` U+00E6 / `Æ` U+00C6 ↔ `ae` (U+0061 U+0065). Neither NFKC nor NFD splits these.
- Direction: mainly `oe` → `œ` (typing the two letters finds the ligature). The other way (`œ` typed finds `oe` written in a name) is harmless and nice for consistency, so both ways is fine. Expanding `œ` to `oe` on both sides also makes `o` prefix-match `œuf`, which is what people expect.
- Frequency: `œ` is uncommon in app names but common in ordinary words (cœur, sœur, œuf, œuvre, manœuvre, vœux). Most people type `oe` because `œ` is only reachable by long-pressing `o` on Gboard, and many people (especially in Quebec) don't bother. Names written by developers also often use `oe` instead (e.g. "Coeur" instead of "Cœur"). `æ` is very rare in French (ex æquo, Lætitia).
- Examples: a user-registered search string such as "cœur", app names like "Cœur de Pirate"-style titles, recipe apps with "œufs". I could not confirm a widely installed Android app whose display name contains `œ`.
- Necessity: `œ`/`oe` nice to have; `æ`/`ae` not needed (nice to have only if it comes for free with `œ`).

### 2. Typographic apostrophe vs. ASCII apostrophe

- Characters: `’` U+2019 (right single quotation mark, the typographically correct French apostrophe) ↔ `'` U+0027. Also `ʼ` U+02BC occasionally. NFKC leaves them distinct.
- Direction: both ways. Gboard's French keyboard types U+0027, but app names and pasted search strings frequently contain U+2019 (and the reverse also happens).
- Frequency: the apostrophe itself is very frequent in French (elision: l’, d’, qu’, j’, s’), so names like "L’Équipe", "L’actualité", "Ici l’info" style titles are common. In practice people rarely type the apostrophe in a launcher search; they type "equipe" or "lequipe". So the failure only shows when someone types `l'e…`.
- Examples: "L'Équipe" (sports app; whether its Android label uses U+2019 or U+0027 I could not verify), "McDonald's", "Domino's".
- Necessity: nice to have.

### 3. Hyphen / space / no separator in compound names

- Characters: `-` U+002D (and U+2010, U+2011 non-breaking hyphen) vs. space U+0020 vs. nothing.
- Direction: query → name: a space or nothing in the query should find a hyphen in the name. Both ways is also acceptable.
- Frequency: high in Quebec. Compound names with hyphens are everywhere: "Radio-Canada", "Hydro-Québec", "Loto-Québec", "Télé-Québec", "Météo-France", place names "Saint-Jean-sur-Richelieu", "St-Hubert" (restaurant chain app). The hyphen is on the symbols layer of Gboard, so people type "radio canada" or "radiocanada".
- Examples: "Radio-Canada Info", "Hydro-Québec", "Loto-Québec", "St-Hubert".
- Necessity: nice to have. Partial matching already finds "canada" or "quebec" on their own, so the pain is limited to typing the whole name.
- This is punctuation handling rather than character equivalence; I list it because it is the most frequent "same word, different spelling" case for French names.

### 4. Accented letter typed, unaccented letter in the name (reverse of the planned one-way rule)

- Characters: `é` U+00E9, `è` U+00E8, `ê` U+00EA, `à` U+00E0, `â` U+00E2, `ç` U+00E7, `î` U+00EE, `ô` U+00F4, `û` U+00FB, `ù` U+00F9, `ë` U+00EB, `ï` U+00EF, `ü` U+00FC (and uppercase) in the query → the base letter in the name.
- Direction: accented query → unaccented name (the reverse of what the plan already covers). The plan's direction (`e` finds `é`) is the important one; this is the extra direction.
- Frequency: medium. Two realistic sources:
  - Gboard's French autocorrect can turn a typed word into its accented form when the user hits space or picks a suggestion ("quebec" → "Québec", "meteo" → "météo"), if the search field lets autocorrect run.
  - App names that drop accents, especially on capitals (common in France, less in Quebec where accents on capitals are standard) or names written by non-French developers: "EcoleDirecte", "METEO …", "Telequebec"-style spellings, "Cafe …".
- For French speakers, `é` and `e` are the same letter with an accent, not different letters (dictionary order ignores accents at the first level), so a search for "école" failing to find "Ecole" feels like a bug, not like a correct distinction.
- Necessity: nice to have. If the launcher disables autocorrect in the search field, this drops close to "not needed".

### Not applicable to Canadian French

- Two scripts for one language, positional letter forms, simplified/traditional characters, distinctions between similar letters: none in French.
- Digit types: only ASCII digits are used. Superscript ordinals (`1ᵉʳ`, `2ᵉ`) are already folded by NFKC.
- Intermediate keyboard states: Gboard enters accented letters by long-press, so nothing intermediate is committed. Hardware Canadian French keyboards use dead keys (`^`, `¨`, `` ` ``), but Android holds the dead key internally and commits only the finished letter. Not needed.

## Effects of the planned decomposition

none

In French, accented letters are not separate letters of the alphabet: `é`, `è`, `ê`, `ë` are all "e" with an accent, and `ç` is "c" with a cedilla. Accent-insensitive search is what French speakers expect everywhere (web search, contacts, maps). So `e` finding "Hydro-Québec", `c` finding "Français", `resu` finding "Résumé" is exactly right, and there is no French equivalent of the Russian `и`/`й` problem. Word pairs that differ only by an accent (ou/où, a/à, du/dû, mur/mûr) do exist, but in an app search nobody would be surprised or bothered that typing "ou" also shows a name containing "où".

The only downside comes from keeping it one-way (see pattern 4): an accented query does not find an unaccented name.

## Notes

- Pattern 4 (accented query → unaccented name) depends heavily on whether Gboard autocorrect/suggestions are active in Caret Launcher's search field. I did not check the field's input type. If suggestions are off, users almost always type without accents and the one-way rule is enough.
- I am not sure which apostrophe character specific Play Store apps use in their launcher labels; the examples in pattern 2 are plausible but unverified.
- Patterns 2 and 3 are really about ignoring punctuation (apostrophes, hyphens, periods as in "Tou.tv" → "toutv") rather than character equivalence. If the project prefers not to touch punctuation, they can be dropped without much harm because partial matching on the words themselves already works.
- Quebec abbreviations such as "St-" / "Ste-" for "Saint-" / "Sainte-" ("St-Hubert", "Ste-Foy") are a real spelling variation, but they are word-level abbreviations, not character equivalents. I consider them not needed for a launcher.
- `æ` might be worth folding together with `œ` simply for consistency with other languages (e.g., if a Danish/Norwegian brief treats `æ` as a distinct letter, folding it to `ae` would conflict there; in that case leave `æ` alone and fold only `œ`).
