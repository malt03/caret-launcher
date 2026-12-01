# Brazilian Portuguese (pt-BR)

## Patterns

Most of what Brazilian users need is already covered by the planned one-way decomposition. Accented letters in Portuguese (á à â ã é ê í ó ô õ ú ü ç) all decompose canonically, and Brazilians very often type searches without accents. So "configuracoes" will find "Configurações", "camera" will find "Câmera", "itau" will find "Itaú", and "acucar" will find "Pão de Açúcar Mais". For pt-BR, this planned change is a must. Right now these queries fail. The patterns below are the few things it leaves out.

### Accented query against an unaccented name (reverse direction of the planned rule)

- Characters: any precomposed vowel with a mark, typed in the query (U+00E1 á, U+00E0 à, U+00E2 â, U+00E3 ã, U+00E9 é, U+00EA ê, U+00ED í, U+00F3 ó, U+00F4 ô, U+00F5 õ, U+00FA ú, U+00FC ü, U+00E7 ç), against the same base letter without the mark in the app name.
- Direction: one way, accented query → unaccented name ("é" should also find "e"). The planned rule already handles the opposite direction.
- Frequency: low. Most people type searches without accents. It happens when a user types the word "correctly" with accents (Gboard pt-BR offers accented suggestions and may auto-accent a word, e.g. "musica" → "música"), or when a brand or an app's label drops the accents of a normal Portuguese word.
- Real examples:
  - "Drogaria Araujo" (the brand is spelled without the accent of the surname "Araújo"; a user who types "araújo" would not find it)
  - Apps whose labels are written in ASCII only, e.g. "Farmacia"/"Musica"/"Agua" in small third-party apps, or "Sao Paulo" in some transit and city apps. A user who types "farmácia", "música" or "são" would not find these.
  - Pre-2009 spellings in older app names versus the current ones: "idéia"/"ideia", "vôo"/"voo", "lingüiça"/"linguiça", "pára"/"para". Typing the current form already finds the old one under the planned rule (it has no accent, or fewer accents). Typing the old accented form does not find the new spelling.
- Inclusion: nice to have. In Portuguese an accent is not a separate letter, so treating "é" and "e" as fully equal in both directions would feel natural and would never surprise anyone. But the one-way rule covers the common case, and missing this one is a small annoyance.

### Degree sign used as an ordinal indicator

- Characters: "°" U+00B0 DEGREE SIGN, often written where "º" U+00BA MASCULINE ORDINAL INDICATOR is meant (e.g. "1°", "N°"). NFKC already turns "º" into "o" and "ª" U+00AA into "a", but it leaves "°" alone.
- Direction: both ways ("°" ↔ "º"/"o").
- Frequency: very rare in app names.
- Real examples: none known in popular apps. It mostly appears in titles like "Nº da Sorte"-style lottery or utility apps.
- Inclusion: not needed.

### "&" and "+" against the words "e" and "mais"

- Characters: "&" U+0026 versus "e"; "+" U+002B versus "mais".
- Direction: symbol → word would be the useful direction (typing "mais" finds "+").
- Frequency: rare, and users normally type the brand as it is written or just its first word.
- Real examples: "Inter&Co" (Banco Inter), "Disney+", "Paramount+", "Pão de Açúcar Mais" (spelled out, so no issue).
- Inclusion: not needed.

Nothing else from the list applies to pt-BR:
- Portuguese has one script.
- No letters change shape by position.
- Every special letter decomposes (ç = c + U+0327).
- Western digits are the only ones in use.
- There is no simplified/traditional split.
- The common keyboards (Gboard, Samsung Keyboard, SwiftKey) do not leave intermediate states. Accents come from long-press and are committed as precomposed characters. Hardware dead keys on ABNT2 keyboards are resolved by Android before anything is committed.

## Effects of the planned decomposition

none

Portuguese speakers think of accented letters and "ç" as the base letter plus a mark, not as separate letters. "ç" is even sorted together with "c" in dictionaries. So letting "a" find "ã"/"á"/"â"/"à", "e" find "é"/"ê", "o" find "ó"/"ô"/"õ", and "c" find "ç" is exactly what users expect. Some word pairs differ only by an accent: "pais"/"país", "avo"/"avó"/"avô", "coco"/"cocô", "maca"/"maçã", "por"/"pôr". Showing both in a list of app results is harmless. The only side effect is a few more matches for very short queries, which is fine for app search.

## Notes

- I am confident that the main need for pt-BR is the base-letter → accented-letter matching that is already planned. Typing without accents is the norm in search boxes and in casual writing in Brazil.
- I am unsure how often the reverse case ("é" query, "e" name) actually happens. It depends on whether the search field lets Gboard show suggestions or autocorrect. If the field disables autocorrect and suggestions, users will almost never type accents in it, and this pattern becomes "not needed".
- Not language-specific but relevant to Brazilian app names: punctuation and spacing inside names. Examples: "gov.br" (users may type "govbr"), "e-Título" ("etitulo"), "Detran.SP", "Meu INSS", "99Food". Also the typographic apostrophe U+2019 versus U+0027 ("McDonald's"). Brazilians often type these without punctuation or spaces. Ignoring punctuation and spaces when comparing would help, but that is a general search design question and not a character equivalence for Portuguese.
- European Portuguese (pt-PT) users would give almost the same answer. The only difference is a few spellings (e.g. "câmara"/"câmera", "facto"/"fato"), and those are different words, not equivalences.
