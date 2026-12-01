# isiZulu (Zulu)

## Patterns

### 1. Hyphen after a noun-class prefix: U+002D `-` (and U+2010 `‐`, U+2011 `‑`)

- Characters:
  - U+002D HYPHEN-MINUS `-` (what keyboards insert)
  - U+2010 HYPHEN `‐` and U+2011 NON-BREAKING HYPHEN `‑` (can appear in professionally typeset or copy-pasted strings; NFKC does not fold them to U+002D)
- Why it matters in isiZulu: Zulu attaches a noun-class prefix or locative/possessive prefix to every noun. When the noun is a proper name, brand, acronym, or a loanword that starts with a vowel, the prefix is joined with a hyphen: `i-imeyili` (e-mail), `i-app`, `ama-app`, `i-Wi-Fi`, `e-Google`, `ku-YouTube`, `i-SMS`. A user who types without the hyphen (`iimeyili`, `iapp`) does not get a match against `I-imeyili`. The hyphen is on the symbol layer of most keyboards, so people often leave it out.
- Direction: one-way — a query without the hyphen should match a name with it (`iimeyili` → `I-imeyili`). A query with a hyphen does not need to match a name without one. Among the hyphen variants (U+002D / U+2010 / U+2011), both directions.
- How often: occasional. Most Zulu app labels on Android are plain nouns with no hyphen (`Izilungiselelo`, `Ikhamera`, `Izithombe`, `Imiyalezo`, `Ifoni`, `Ikhalenda`, `Iwashi`), and brand apps (Gmail, Chrome, WhatsApp) keep their English names without a prefix. The hyphen shows up mainly in labels for loanwords beginning with a vowel and in user-registered search text.
- Examples: `I-imeyili` (Samsung Email in Zulu, if localized), `I-Wi-Fi`-style shortcut labels, user-registered aliases like `i-WhatsApp`.
- Need: nice to have. This is not isiZulu-specific — it is the general "ignore hyphens/punctuation in the name" rule. In practice the user also gets a match by typing the part after the hyphen (`imeyili`), because the partial match already finds it mid-word.

No other patterns apply to isiZulu:

- Only one script in use (Latin). There is no second writing system for the same words in everyday use.
- No positional letter forms.
- No letters with diacritics in standard orthography. The click consonants are written with plain ASCII letters (`c`, `q`, `x`), and other sounds with plain digraphs/trigraphs (`hl`, `dl`, `sh`, `ph`, `kh`, `ngc`, `nhl`, etc.). Nothing needs to be decomposed or substituted.
- Only ASCII digits 0–9.
- No simplified/traditional split.
- No keyboard intermediate state: Gboard's isiZulu layout is a plain QWERTY layout and every letter is a finished ASCII character.

## Effects of the planned decomposition

none

Standard isiZulu text contains no combining marks, so NFD decomposition changes nothing for Zulu words. Tone is not written in ordinary text. When linguistic or dictionary text does mark tone with acute/grave/circumflex accents (`á`, `à`, `â`), those are understood as the plain vowel plus a pronunciation hint, not separate letters, so having `a` match `á` (one-way) is exactly what a Zulu speaker would expect.

## Notes

- The bigger practical issue for Zulu search is the noun-class prefix itself, not a character equivalence: a user may type the stem `khamera` or `zithombe` rather than `Ikhamera` / `Izithombe`, or the singular `isithombe` for the plural label `Izithombe`. The planned partial (mid-word) match already finds the stem forms. Matching singular against plural (`isithombe` → `Izithombe`, prefix `isi-` vs `izi-`) is morphological, not orthographic, and is outside the scope of this question; I mention it only for completeness.
- Informal written Zulu sometimes uses an apostrophe for elision (`ng'yabonga`, `ng'phakathi`). This does not appear in Android app labels as far as I know. If it ever occurs, the general apostrophe rule (U+0027 / U+2019 equivalence, and skipping the apostrophe one-way) that other languages need would cover it.
- I am not certain which Zulu labels Google and Samsung actually ship with a hyphen; the examples in pattern 1 follow standard Zulu orthography, but the exact localized strings may differ by vendor and version (for example, Samsung may label its e-mail app `I-imeyili` or keep `Email`).
- Ditema tsa Dinoko is a recently devised featural script for Sotho-Tswana and Nguni languages, including Zulu. It is not encoded in Unicode and is not used on phones, so it is not relevant here.
- Many Zulu speakers run their phones in English, so most app names they search are English; the pattern above matters only for Zulu-localized labels and user-registered search text.
