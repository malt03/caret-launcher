# Afrikaans

## Patterns

### 1. Apostrophe variants: U+0027 `'`, U+2019 `’`, U+02BC `ʼ` (and U+0149 `ŉ`)

- Characters:
  - U+0027 APOSTROPHE `'` (what Gboard and most Android keyboards insert from the apostrophe key)
  - U+2019 RIGHT SINGLE QUOTATION MARK `’` (what "smart quote" text, copy-paste from the web, and some translators put into strings)
  - U+02BC MODIFIER LETTER APOSTROPHE `ʼ` (NFKC turns the legacy letter U+0149 `ŉ` into U+02BC + `n`, so a name containing `ŉ` ends up with U+02BC after the current normalization)
- Why it matters in Afrikaans: the apostrophe is part of ordinary spelling, not just punctuation. It appears in the indefinite article `'n`, in plurals of words ending in a vowel (`foto's`, `kamera's`, `radio's`, `video's`, `menu's`), in plurals of abbreviations (`SMS'e`, `PDF'e`), and in possessives (`Pa's`, `s'n`). A user types it with U+0027, but the app name may contain U+2019. With the current normalization `foto's` (U+0027) does not match `Foto’s` (U+2019).
- Direction: both directions (all three are the same character to the user; nobody intentionally types one rather than another).
- How often: the apostrophe itself is common in Afrikaans app labels; the mismatch only happens when the label uses U+2019 or `ŉ`. U+0149 is deprecated and rare; U+2019 is plausible in professionally translated strings.
- Examples: `Foto's` (Google Photos with the phone set to Afrikaans), `Video's`, `Kamera's`, `'n Nuwe lêer`-style shortcut labels, `SMS'e`.
- Need: nice to have.

### 2. Typing the word without the apostrophe (`fotos` for `Foto's`)

- Characters: U+0027 `'` (or U+2019) present in the name, absent in the query.
- Direction: one-way — a query without the apostrophe should match a name with it (`fotos` → `Foto's`). A query with the apostrophe should not need to match a name without it.
- How often: common. Typing an apostrophe on a phone keyboard often means switching to the symbol layer or long-pressing, so many people just type `fotos`. Prefix search (`foto`) already works; the problem is only when the user keeps typing past the apostrophe position, which with the plural `'s` is the last letter or two.
- Examples: `fotos` → `Foto's`, `videos` → `Video's`.
- Need: nice to have. This is not a character equivalence but "ignore the apostrophe in the name"; treat it like a skippable combining mark (one-way, the name side can drop it).

No other patterns apply to Afrikaans: it is written only in Latin script (no second script in current use), has no positional letter forms, uses only ASCII digits 0–9, has no simplified/traditional split, and there is no keyboard intermediate state (accented letters are entered by long-press as finished characters). Every Afrikaans diacritic letter (`ê`, `ë`, `é`, `è`, `ô`, `û`, `î`, `ï`, `ö`, `ü`, `á`, `ó`, `ú`) decomposes under NFD, so the planned one-way matching already covers the very common habit of typing `leers` for `Lêers`, `ske` for `Skêr`, `naief` for `naïef`, etc.

## Effects of the planned decomposition

none

Afrikaans speakers treat `ê`, `ë`, `ô`, `û`, `î`, `ï`, `é`, `è` as the base letter with a mark (they are alphabetized with the base letter and are not separate letters of the alphabet). The marks do distinguish words (`se` vs `sê`, `ver` vs `vêr`, `lees` vs `lêers`), but in a launcher search it is desirable that `leers` finds `Lêers` and `instellings` finds `Instellings`; people routinely leave the marks out on phones because they require a long-press. The planned one-way rule (an accented query only matches the same accent) is exactly what an Afrikaans user would want.

## Notes

- I am not certain whether Google's and Samsung's Afrikaans app labels use U+0027 or U+2019 in `Foto's` and similar words; my impression is that most Android string resources use the straight U+0027, in which case pattern 1 rarely triggers. It is cheap to cover regardless, and it helps other languages too (French `l’`, Italian `dell’`, etc.).
- `ŉ` (U+0149) is officially deprecated in Unicode and Afrikaans text almost always writes `'n` as two characters. I list it only because NFKC turns it into U+02BC, which would then fail to match the U+0027 a user types.
- Pattern 2 overlaps with a more general question of ignoring punctuation and hyphens in names (e.g. `E-pos`/`epos` for e-mail, `Woordeboek`-type compounds written with or without spaces). Hyphen handling is not Afrikaans-specific so I did not list it as a pattern.
- Many Afrikaans speakers run their phones in English, so in practice most app names they search will be English; the patterns above matter only for Afrikaans-localized labels and user-registered search text.
