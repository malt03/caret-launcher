# Catalan (català)

## Patterns

Every Catalan letter with a diacritic decomposes under NFD (checked with Python's `unicodedata`): `à è é í ï ò ó ú ü` (base + U+0300 / U+0301 / U+0308) and `ç` U+00E7 (c + U+0327 cedilla). So the planned one-way rule already covers the main habit of typing without accents: `camera` → `Càmera`, `configuracio` → `Configuració`, `telefon` → `Telèfon`, `rellotge` → `Rellotge`, `musica` → `Música`, `traductor` → `Traductor`, `placa` → `Plaça`. The remaining Catalan-specific cases are below.

### 1. The ela geminada `l·l`: middle dot typed differently or left out

- Characters:
  - U+00B7 MIDDLE DOT `·` (the correct form, `l·l`, as in `Instal·lador`, `Col·lecció`, `Intel·ligència`, `Cel·lular`, `Pel·lícules`, `Novel·la`)
  - U+002E FULL STOP `.` (`l.l`: very common substitute, because the period is on the main keyboard layer and `·` is not)
  - U+2022 BULLET `•`, U+2027 HYPHENATION POINT `‧`, U+22C5 DOT OPERATOR `⋅`, U+2219 BULLET OPERATOR `∙` (occasionally used as look-alikes, mostly in copy-pasted or older text; I would treat them like U+00B7 only between two `l`s)
  - Nothing at all (`ll`): many people simply skip the dot on a phone
  - U+0140 / U+013F `ŀ` `Ŀ` (legacy precomposed "l with middle dot"): already fine, NFKC turns them into `l` + U+00B7. U+0387 GREEK ANO TELEIA also becomes U+00B7 under NFKC.
- Direction:
  - `ll` (no dot) → `l·l`: one way, query without the dot finds the name with it (`instalador`/`installador` → `Instal·lador`). This is like the one-way combining-mark rule: the dot can be skipped on the name side.
  - `l.l` ↔ `l·l` (and the look-alike dots): both directions; nobody means a different thing by them. Simplest implementation: between two `l`s, map `.`, `•`, `‧`, `⋅`, `∙` to `·` on both sides, then let the name-side `·` be skippable.
  - `l·l` query → `ll` name: not needed (a name spelled `ll` where `l·l` is correct is just a spelling mistake in the name; harmless if it happens to match anyway).
- How often: `l·l` is frequent in Catalan vocabulary, but only moderately frequent in app labels. With prefix search the problem only appears once the user types past the dot (`instal` already finds `Instal·lador`; `install` does not). The dot is hard to type: on Gboard's Catalan layout it is behind a long-press (see Notes), so `ll` and `l.l` are what people actually type.
- Examples: `Instal·lador de paquets` (Android's Package installer label in Catalan), `Col·leccions`, `Intel·ligència artificial`, `Pel·lícules` / `Google TV`-style film apps localized in Catalan, `Col·legi ...` (school / professional-association apps), user-registered search strings.
- Need: nice to have (the `ll` → `l·l` one-way part is the most useful piece; `l.l` ↔ `l·l` second).

### 2. Apostrophe variants: U+0027 `'`, U+2019 `’`, U+02BC `ʼ`, U+00B4 `´`

- Characters:
  - U+0027 APOSTROPHE `'` (what Gboard inserts)
  - U+2019 RIGHT SINGLE QUOTATION MARK `’` (typographic apostrophe, common in professionally written names and copy-pasted text)
  - U+02BC MODIFIER LETTER APOSTROPHE `ʼ` (rare)
  - U+00B4 ACUTE ACCENT `´` (a typing mistake on Spanish/Catalan hardware keyboards, where the dead accent key sits next to the apostrophe key; NFKC turns it into a space + U+0301, which then would not match at all)
- Why it matters in Catalan: elision with an apostrophe is part of ordinary spelling and very common: `l'`, `d'`, `s'`, `m'`, `n'`, `-'n`. It appears in names like `L'Esportiu`, `Diari d'Andorra`, `Ajuntament de l'Hospitalet`, `Escola d'Idiomes`, and in system strings such as `Eines de l'administrador` style labels.
- Direction: `'` ↔ `’` ↔ `ʼ` both directions. `´` → `'`: only a query-side cleanup, low priority.
- Also related, one way: a query without the apostrophe finding the name with it (`lesportiu` → `L'Esportiu`, `dandorra` → `Diari d'Andorra`). Partial match on the word after the apostrophe (`esportiu`) already works, so this is minor.
- How often: apostrophes in Catalan names are common; the U+0027 vs U+2019 mismatch happens whenever the label uses the typographic one.
- Need: nice to have (it is not Catalan-only; French and Italian have the same issue).

### 3. Grave vs acute on `e` / `o` (`è`/`é`, `ò`/`ó`) across dialects

- Characters: U+00E8 `è` / U+00E9 `é`, U+00F2 `ò` / U+00F3 `ó`.
- Why: Central Catalan writes an open `è`/`ò` where Valencian (and in some words Balearic) writes a closed `é`/`ó`: `anglès`/`anglés`, `francès`/`francés`, `cafè`/`café`, `conèixer`/`conéixer`, `vèncer`/`véncer`. Both are correct standard spellings (AVL / IEC). A Valencian user typing `é` would not find a name written with `è`.
- Direction: both directions, if done at all.
- How often: rare in practice. These words are not common in app names, and users almost never type accents in a search box; with no accent, the planned rule already finds both.
- Need: not needed.

The other categories in the brief do not apply to Catalan: one script only (Latin), no positional letter forms, only ASCII digits, no Chinese characters, and no intermediate typing state (Gboard's Catalan layout gives finished accented letters on long-press; on hardware Catalan/Spanish keyboards the dead keys `´` `` ` `` `¨` do not commit anything until the letter is typed). Catalan has no undecomposable letters (no `ø`/`ł`-type letters); the digraphs `ny`, `ll`, `ix`, `tx`, `ig` are written with plain ASCII letters.

## Effects of the planned decomposition

none

Catalan treats `à è é í ï ò ó ú ü` as the base vowel plus a mark, and `ç` is alphabetized with `c`; none of them is a separate letter of the alphabet. `c` finding `Plaça` or `e` finding `Telèfon` is exactly what a Catalan user expects (Google, the Play Store and the phone's own settings search all ignore accents). The one-way rule (typing `é` does not find `e`) is also fine.

## Notes

- I am not completely sure what Gboard's Catalan layout offers for the middle dot. My understanding is that it is reachable by long-pressing a key (on some keyboards long-pressing `l` offers `l·l` directly), but it is never on the main layer, which is why `l.l` and `ll` are so common. If a keyboard inserts `ŀ` (U+0140), NFKC already handles it.
- I would only normalize the look-alike dots when they sit between two `l`s. U+00B7 is also used as a separator in app names (`Notes · Tasques`), and a period appears in names like `Vilaweb.cat`; stripping them everywhere could cause odd matches.
- The `ll` → `l·l` rule creates a small ambiguity with the real Catalan digraph `ll` (the palatal sound in `llibre`, `Rellotge`). Since it is one way (the name's `·` is skippable, the query's `ll` stays `ll`), `rellotge` still only finds `Rellotge`, and `installador` finds `Instal·lador`; I don't see a bad case.
- I have not verified that each example app name exists on Google Play with exactly that spelling or apostrophe character; `Instal·lador de paquets` and `Càmera`/`Telèfon`/`Rellotge`/`Configuració` are from the Catalan Android system UI as I remember it.
- Many Catalan users see apps with Spanish or bilingual names (`Rodalies` vs `Cercanías`). Those are translations, not character equivalences, so the user-registered search strings are the right tool for them.
- Spanish `ñ` appears in some names Catalan users see (`España`); `n` finding `ñ` under the plan is fine for Catalan users.
