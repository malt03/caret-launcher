# Dutch (Nederlands)

## Patterns

### 1. Apostrophe variants: U+0027 `'` and U+2019 `’` (also U+2018 `‘`, U+00B4 `´`, U+0060 `` ` ``)

- Characters:
  - U+0027 APOSTROPHE `'`: what Gboard, the Samsung keyboard and SwiftKey insert from the apostrophe key on the Dutch layout
  - U+2019 RIGHT SINGLE QUOTATION MARK `’`: what professionally typeset text, copy-paste from websites, and some translated string resources use
  - U+2018 `‘`, U+00B4 ACUTE ACCENT `´` and U+0060 GRAVE ACCENT `` ` ``: occasionally typed by mistake for an apostrophe (`´` and `` ` `` sit next to `'` on physical keyboards and in symbol layers). These are rare; U+00B4 becomes U+0020 + U+0301 under NFKC, so it is not equal to `'` either.
- Why it matters in Dutch: the apostrophe is part of normal spelling. Plurals of words ending in a long vowel take `'s` (`foto's`, `video's`, `menu's`, `auto's`, `radio's`, `agenda's`), as do plurals of abbreviations (`sms'jes`, `pdf's`) and genitives and contractions (`'s-Hertogenbosch`, `'s Morgens`, `z'n`, `m'n`). With the current normalization a query `foto's` typed with U+0027 does not match a label `Foto’s` with U+2019.
- Direction: both directions. To a Dutch user these are all just "the apostrophe"; nobody picks one on purpose.
- How often: the apostrophe itself is very common in Dutch app labels; the mismatch only happens when the label (or the user's registered search text) uses U+2019. My impression is that most Android string resources use U+0027, so actual mismatches are occasional.
- Examples: `Foto's` (Google Photos with the phone set to Dutch; also the photo app name this project already uses for nl-NL), `Video's`, `Notities & lijsten`-style labels in other apps, shortcut labels such as `Foto's en video's`, Dutch place names in transport apps (`'s-Hertogenbosch`, `'s-Gravenhage`).
- Need: nice to have.

### 2. Typing the word without the apostrophe (`fotos` for `Foto's`)

- Characters: U+0027 `'` (or U+2019) present in the name, absent from the query.
- Direction: one-way. A query without the apostrophe should match a name with it (`fotos` → `Foto's`). A query with the apostrophe does not need to match a name without it.
- How often: common. The apostrophe is on the symbol layer or a long-press on most Dutch phone keyboards, and `fotos` is a very frequent misspelling in Dutch anyway. The prefix `foto` already finds `Foto's`; the miss only happens when the user types the final `s`.
- Examples: `fotos` → `Foto's`, `videos` → `Video's`, `shertogenbosch` → `'s-Hertogenbosch` (registered search text or shortcuts).
- Need: nice to have. This is not a character equivalence but "the name may skip the apostrophe"; it fits the same one-way model as the combining marks (the name side may drop it, the query side may not).

### 3. Typing a hyphenated compound without the hyphen (`email` for `E-mail`)

- Characters: U+002D HYPHEN-MINUS `-` present in the name, absent from the query (also `e mail` with a space, much rarer).
- Direction: one-way. A query without the hyphen should match a name with it (`email` → `E-mail`).
- How often: fairly common. Official Dutch spelling requires a hyphen in many compounds and in words where vowels would otherwise collide (`e-mail`, `e-book`, `zee-egel`, `auto-onderdelen`, `sms-dienst`, `Wi-Fi`), but in everyday typing people very often write `email`, `ebook`, `wifi`. The hyphen is also on the symbol layer.
- Examples: `E-mail` (the Samsung email app as labelled on a Dutch-language phone), `Wi-Fi` (settings shortcuts), `E-books`-style labels in reading apps, `Thuisbezorgd.nl`/`NU.nl` (a dot rather than a hyphen, but the same idea: `nunl` is not how people type it, they type `nu` which already matches by prefix).
- Need: nice to have. Not specific to Dutch; listed because Dutch spelling makes hyphenated labels more frequent than in English.

No other patterns apply to Dutch: it is written only in the Latin script, has no positional letter forms, uses only the ASCII digits 0–9, has no simplified/traditional split, and there is no keyboard intermediate state (accented letters are entered by long-press as finished characters). The Dutch-specific ligature `ĳ`/`Ĳ` (U+0133/U+0132) already becomes `ij` under NFKC, so it needs no extra handling. Every Dutch accented letter (`ë`, `ï`, `ö`, `ü`, `é`, `è`, `ê`, `á`, `ó`, `ú`, `à`, `ç`) decomposes under NFD, so the planned one-way matching covers typing `belgie` for `België`, `ideeen` for `ideeën`, `cafe` for `Café`.

## Effects of the planned decomposition

none

In Dutch the trema (`ë`, `ï`, `ü`, `ö`) and the accents (`é`, `è`, `ê`, `á`, `ó`) are not separate letters; they mark syllable breaks (`ideeën`, `coördinatie`, `België`), emphasis (`één`, `vóór`) or loanword spelling (`café`, `crème`). They are alphabetized with the base letter and are routinely left out when typing on a phone. A Dutch user typing `belgie` would expect to find `België`, so the one-way rule (plain letter finds accented letter, accented letter only finds the same accent) is exactly what is wanted.

## Notes

- `ij` vs `y`: in older spelling, some surnames and place names, and in Afrikaans, `ij` and `y` are related (`Rijswijk`/`Ryswyk`, `Heijn`/`Heyn`), and in handwriting/old signage `ÿ` was used for `ij`. Modern Dutch users do not type `y` to mean `ij` when searching, so I did not list it as a pattern. Mapping them would cause false hits (`y` in English app names). Not needed.
- The capital digraph `IJ` (`IJsland`, `IJmuiden`) is handled by lowercasing; `Ijsland` and `IJsland` both become `ijsland`.
- I am not certain whether Google's and Samsung's Dutch labels use U+0027 or U+2019 in `Foto's`, nor of the exact Dutch label of the Samsung email app (`E-mail` is what I would expect from Dutch spelling rules). Patterns 1 to 3 are cheap to cover and also help other languages (French `l’`, Afrikaans `'n`, German `E-Mail`).
- If the search field ever lets the keyboard autocorrect, Dutch Gboard can turn `ideeen` into `ideeën` or `fotos` into `foto's`. An accented query then only matches the accented form, which is fine because app labels use correct spelling. With autocorrect off (the usual case for a launcher search field) this does not arise.
- Many Dutch speakers keep their phone in English, so many app names they search are English; the patterns above matter mainly for Dutch-localized labels and user-registered search text.
