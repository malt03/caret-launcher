# Galician (gl)

Written from the point of view of a native Galician speaker using Android in Galician (official ILG-RAG spelling, which is what Android's Galician localization uses).

Short version: Galician is written in plain Latin script with a small set of diacritics (á é í ó ú, ñ, ü, and ç only in reintegrationist spelling), all of which decompose canonically. There are no second scripts, positional letter forms, special digits or IME intermediate states. The planned NFD-based one-way leniency already covers what a Galician user needs. Nothing below is a "must".

## Patterns

### 1. Typographic apostrophe vs ASCII apostrophe

- Characters: `’` U+2019 RIGHT SINGLE QUOTATION MARK and `'` U+0027 APOSTROPHE (also `‘` U+2018 and `ʼ` U+02BC)
- Direction: both ways
- Frequency: low in Galician. Standard Galician spelling barely uses apostrophes, but they show up in place names and brand names (`O Porriño` no, but `d'Ourense`-style forms in older or informal names, and foreign names like `McDonald's`, `Domino's`). Store listings often use `’`, the keyboard types `'`.
- Android examples: `McDonald's`, `Domino's Pizza` (not Galician-specific)
- Level: nice to have (and it is a general issue, not a Galician one)

### 2. Reintegrationist spelling vs official spelling (`nh`/`ñ`, `lh`/`ll`, `ç`/`z`, `-çom`/`-ción`, `j`/`x`)

- Characters: `nh` vs `ñ` U+00F1, `lh` vs `ll`, `ç` U+00E7 vs `z`/`c`, `j`/`g` vs `x`
- Direction: would have to be both ways
- Frequency: a minority of users write in the reintegrationist (Portuguese-like) norm, e.g. `Galiza`, `informaçom`, `mensagens` vs official `mensaxes`
- Android examples: app names are almost never spelled this way; such users usually run Android in Portuguese, so they see Portuguese names anyway
- Level: not needed. These are different spellings (multi-letter, context dependent), not character equivalences, and mapping them would cause false matches.

### 3. `ñ` typed as `n` (or as `nh`/`ny`) when the keyboard has no `ñ`

- Characters: `n` U+006E for `ñ` U+00F1
- Direction: `n` → `ñ` only
- Frequency: moderate in casual typing; most users have a Spanish/Galician keyboard with `ñ`, but people often skip it when typing fast
- Android examples: `Soño`-type names, `O Porriño` (place name in transport/council apps), `Española` in Spanish-named apps
- Level: already covered by the planned decomposition (`ñ` = `n` + U+0303). `nh`/`ny` → `ñ` is not needed.

## Effects of the planned decomposition

Mostly none. In Galician, accented vowels (á é í ó ú) and `ü` are not separate letters, so `a` matching `á` (`camara` → `Cámara`, `musica` → `Música`, `galeria` → `Galería`) is exactly what a Galician user expects. Typing without accents is very common, so this is a clear improvement.

The only analogue to the Russian `й` case is `ñ`, which is a separate letter of the Galician alphabet (a b c d e f g h i l m n ñ o p q r s t u v x z). With the plan, `n` will also match `ñ`, e.g. `sono` (sleep) would also match `soño` (dream), and `son` would match `Soño...`. I don't find this uncomfortable:

- Many people omit the tilde in quick typing anyway, so it helps more than it hurts.
- App names rarely form `n`/`ñ` minimal pairs, and the launcher already does prefix and partial matches, so an extra hit is not surprising.
- It is one-way: typing `ñ` still only matches `ñ`, so a user who types the letter correctly gets a precise result.

If ranking can put a match without the leniency (e.g. `n` = `n`) above a match that needed it (`n` → `ñ`), that would be a nice touch, but it is not required.

## Notes

- One-way strictness for marked characters (`é` does not match `e`) could occasionally hurt: a user who carefully types `cámara` will not find an app whose label was written without the accent (`Camara`), which happens with poorly localized or all-caps names. In practice Galician users type accents less often than they omit them, so this is rare. I would keep the one-way rule but mention it as a possible point to revisit.
- Diacritic accents that distinguish words (`é` "is" vs `e` "and", `dá` vs `da`, `pór` vs `por`) are irrelevant for app search.
- `ç` only appears in reintegrationist spelling; it decomposes to `c` + U+0327, so `c` → `ç` works with the plan. Not something the official-norm user will notice.
- `º`/`ª` (ordinal indicators, e.g. `1º`) are folded to `o`/`a` by NFKC already; very unlikely in app names.
- I am not fully sure how Gboard's Galician layout handles `ñ` (dedicated key vs long-press on `n`); either way it does not produce intermediate states that differ from the final character, and physical-keyboard dead keys produce precomposed characters.
- The patterns above (especially the apostrophe one) are not really Galician-specific; I list them only for completeness. For Galician itself, the honest answer to question 1 is essentially "none".
