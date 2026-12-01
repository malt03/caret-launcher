# Armenian (hy)

## Patterns

### 1. The ligature և and its spellings եւ / եվ

- Characters:
  - `և` U+0587 ARMENIAN SMALL LIGATURE ECH YIWN (a letter of its own on Armenian keyboards; used in the reformed orthography of Armenia)
  - `եւ` U+0565 U+0582 (classical orthography, used by the diaspora and Western Armenian; also what NFKC already turns `և` into)
  - `եվ` U+0565 U+057E (what many people type instead of `և` because it is quicker to reach, and how `և` is written in capitals under the reformed rules: `ԵՎ`, e.g. `ԵՐԵՎԱՆ`)
- Current state: NFKC already maps `և` to `եւ`, so `և` and `եւ` match each other. `եվ` matches neither. In addition, `"և".uppercase()` per Unicode is `ԵՒ`, but Armenian typesetting in Armenia writes `ԵՎ`, so an all-caps name like `ԵՐԵՎԱՆ` lowercases to `երեվան` and does not match a query `Երևան` (→ `երեւան`), and vice versa.
- Direction: both ways. Treat `եւ` (after NFKC) and `եվ` as the same, e.g. by rewriting the two-character sequence `եւ` to `եվ` (or the reverse) after NFKC and lowercasing, on both the query and the name. This is safe: `ւ` directly after `ե` never forms the vowel `ու` (that would be `եու`, where `ո` sits between them), so the rewrite only touches the `և` sound.
- Frequency: the ligature is common in ordinary words (`և` "and", `Երևան`, `Սևան`, `նաև`, `արև`, `ևս`). In app names it is uncommon; it would appear mostly in names containing `Երևան` (city, transport, delivery, news apps) or the conjunction `և`. I cannot name a specific Android app with confidence; the built-in Android Armenian app names (`Կարգավորումներ`, `Ժամացույց`, `Օրացույց`, `Հաշվիչ`, `Լուսանկարներ`, `Տեսախցիկ`, `Քարտեզներ`) do not contain it.
- Inclusion: nice to have (cheap and without side effects, but rarely hit in app names).

### 2. Armenian intra-word punctuation ՛ ՜ ՞

- Characters: `՛` U+055B emphasis mark, `՜` U+055C exclamation mark, `՞` U+055E question mark (also `՚` U+055A apostrophe). They are placed inside a word, over the stressed vowel (`ինչո՞ւ`, `Ո՞վ`). They are spacing punctuation (gc=Po), not combining marks, so NFD does not remove them.
- Direction: one way. A query without the mark should match a name with it (`ով` → `Ո՞վ`, `ինչու` → `ինչո՞ւ`). A query containing the mark need only match names with it.
- Frequency: rare in app names; mainly titles of quiz games or question-style names. I cannot point to a verified app.
- Inclusion: nice to have (low priority). Ignoring these four characters in names when building the search key would be enough.

### 3. Latin transliteration (Armenglish) vs Armenian script

- Many Armenians write Armenian in Latin letters (`barev` = `բարև`), and many local apps already have Latin names (Idram, Tellcell, list.am, menu.am). With an Armenian system language, built-in apps get Armenian names, and a user whose keyboard is set to Latin might type `karg` expecting `Կարգավորումներ`.
- Direction: would be both ways, but transliteration is ambiguous (`r` = `ր`/`ռ`, `t` = `տ`/`թ`, `ch` = `չ`/`ճ`/`ջ`, `u` = `ու`, `e` = `ե`/`է`, `o` = `ո`/`օ`, schwa `ը` often omitted), so it is not a character-level equivalence.
- Inclusion: not needed as a normalization rule. The user-registered search strings already cover this for the few apps where it matters.

### Not applicable to Armenian

- Position-dependent letter forms: none (no final forms). The other Armenian ligatures U+FB13–U+FB17 (`ﬓ` etc.) are already split by NFKC.
- Digits: Armenian uses ASCII digits. Armenian letter numerals (`Ա` = 1 …) are not used in app names.
- Keyboard intermediate states: Armenian keyboards commit finished letters directly; there is no composition stage.
- Classical vs reformed orthography beyond `և`: the differences (`Աւետիք`/`Ավետիք`, `գիւղ`/`գյուղ`, `եա`/`յա`, word-final `յ`) are word-level spelling rules, not character mappings. Mapping `ւ` ↔ `վ` in general would break the vowel `ու`, so I would not do it.
- Look-alike characters (`օ` vs Latin `o`, `ս` vs `u`, `հ` vs `h`): people type with an Armenian layout, so these are not confused in practice.

## Effects of the planned decomposition

none

Nothing in the Armenian block (U+0530–U+058F) has a canonical decomposition; the only decomposition there is the compatibility one of `և`, which NFKC already applies. Armenian has no combining diacritics in modern use, so NFD and the one-way mark loosening leave Armenian text untouched.

## Notes

- How often people type `եվ` instead of `և` depends on the keyboard: Gboard's Armenian layout and most phonetic layouts have a `և` key, but it is on a secondary position on some layouts, and many users simply type `եվ`. Treating them as equal also fixes all-caps names, so I would still include pattern 1.
- Armenian full stop `։` U+0589 vs ASCII `:`, and Armenian hyphen `֊` U+058A vs `-`, are also interchangeable in practice and not unified by NFKC, but they are punctuation and almost never typed in a launcher search, so I left them out of the patterns.
- I could not verify specific Android app names containing `և` or `՞`; the frequency estimates are from general usage, not from a survey of the Play Store.
