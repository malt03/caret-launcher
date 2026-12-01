# Italian (it)

Answered as a native Italian-speaking Android user.

Italian is written in the Latin alphabet with one script and only Western Arabic digits. The only letters outside basic ASCII are the accented vowels à è é ì í ò ó ù ú (and rarely î). They all decompose under NFD, so the planned one-way rule already covers the main case: users type `citta` and expect it to find `Città`. What remains are small spelling habits around accents and apostrophes.

## Patterns

### 1. Grave vs. acute on the same vowel: è ↔ é, ò ↔ ó (also ì ↔ í, ù ↔ ú, à ↔ á)

- Characters: è U+00E8 / é U+00E9, ò U+00F2 / ó U+00F3, ì U+00EC / í U+00ED, ù U+00F9 / ú U+00FA, à U+00E0 / á U+00E1 (and the capitals)
- Direction: both. Under the planned rule a query with é finds only é, so `caffé` would not find `Caffè`, and `perchè` would not find `Perché`.
- Frequency: confusing grave and acute is one of the most common spelling mistakes in Italian (`perchè`, `poichè`, `caffé`, `né`/`nè`). Standard Italian uses the acute only on final closed e and o (`perché`, `né`, `sé`), and many writers, and even some brand names, do it the other way. In a launcher, though, most people leave the accent out entirely (`citta`, `caffe`), and that already works. The mismatch only matters when someone types an accent on purpose, which is uncommon on Gboard because accents need a long press.
- Examples: `TuttoCittà` (maps), brand and shop apps with `Caffè` in the name, and app or shortcut names a user saves with words like `Perché`, `Più`, `Novità`. In practice the trouble is è/é and ò/ó. à/á, ì/í and ù/ú are rare because Italian normally uses only the grave on a, i and u.
- Necessity: nice to have. If you add it, the simplest form is "any accent on a vowel matches any other accent on the same vowel", or at least è↔é and ò↔ó.

### 2. Apostrophe written in place of the accent: `e'` → è, `citta'` → città

- Characters: base vowel + U+0027 (or U+2019) used as a stand-in for the precomposed accented vowel (U+00E0, U+00E8, U+00E9, U+00EC, U+00F2, U+00F9)
- Direction: one way, query `a'` / `e'` / `o'` and so on finds `à` / `è` / `ò`. Never the other way.
- Frequency: a common habit from typing on keyboards without accented capitals or on non-Italian layouts (`E'` for `È`, `piu'`, `perche'`, `citta'`). On an Android phone with an Italian keyboard it is much less common, because accents are a long press away and autocorrect fixes them. Also, typing the word without the trailing apostrophe (`citta`) already finds `Città`.
- Examples: `citta'` → `TuttoCittà`, `piu'` → a name with `Più`
- Necessity: not needed. The user can simply stop before the apostrophe, and it would be a two-character to one-character mapping that adds complexity for little gain.

### 3. Typographic apostrophe vs. ASCII apostrophe: ’ ↔ '

- Characters: U+2019 RIGHT SINGLE QUOTATION MARK ↔ U+0027 APOSTROPHE (NFKC does not unify them)
- Direction: both. App names may use either. The Gboard symbol key types U+0027, but some keyboards and autocorrect insert U+2019.
- Frequency: common in Italian names because of elision (`L'`, `dell'`, `un'`, `dov'è`). Not specific to Italian: French, Catalan and English have the same issue.
- Examples: `L'Espresso` (news), `L'Eco di Bergamo` (news), `L'Unione Sarda` (news). A query `l'esp` typed with ’ would miss a name stored with ', or the other way round.
- Necessity: nice to have. A related wish is that the apostrophe could be skipped (`lespresso` finding `L'Espresso`), but people usually just type `espresso`, which already matches partially, so that is not needed.

Nothing else applies to Italian: there is no second script, no positional letter forms, no non-decomposing letters in native words, no alternative digits, no Chinese variants, and no intermediate typing states (accents come from a long press or from dedicated keys on Italian hardware layouts, not from a composing sequence).

## Effects of the planned decomposition

none

Italian speakers treat à/è/é/ì/ò/ù as the plain vowel plus an accent, not as separate letters, so `e` finding `è` or `Perché` and `papa` finding `Papà` is exactly what they expect. Some pairs are different words (`e` "and" / `è` "is", `papa` "pope" / `papà` "dad", `pero` "pear tree" / `però` "but"), but nobody would find it odd that an unaccented query matches both in an app search.

## Notes

- I am confident about pattern 1 as a real spelling habit. I am less sure how often it matters in launcher searches, because most users leave accents out of search queries entirely.
- I named app titles (`TuttoCittà`, `L'Espresso`, `L'Eco di Bergamo`, `L'Unione Sarda`) from memory and did not check the exact titles on Google Play, in particular whether they use ' or ’, or whether the apostrophe is present at all in the launcher label.
- Italian system app labels in AOSP and Pixel (`Impostazioni`, `Fotocamera`, `Galleria`, `Orologio`, `Calcolatrice`, `Contatti`, `Telefono`, `Messaggi`) contain no accented letters as far as I remember, so accents come up mainly in third-party app names and user-registered search strings.
- `&` ↔ `e` (as in brand names written with `&`) is a general word-level question rather than a character equivalence, so I left it out.
