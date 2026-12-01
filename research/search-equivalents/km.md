# Khmer (km)

Answered as a native Khmer-speaking Android user. Background facts checked with Python's
`unicodedata` (Unicode 16.0): no character in the Khmer block (U+1780–U+17FF) has a canonical or
compatibility decomposition, only U+17D2 (coeng, ccc 9) and U+17DD (atthacan, ccc 230) have a
non-zero combining class, and NFKC leaves U+200B/U+200C/U+200D and the Khmer digits unchanged.
Khmer has no letter case and no positional (final) forms, and there is no second script or
simplified/traditional split, so those example categories do not apply.

## Patterns

### 1. Zero-width space and other invisible format characters

- Characters: U+200B ZERO WIDTH SPACE (also U+200C ZWNJ, U+200D ZWJ) vs nothing
- Direction: both ways (remove them from the query and from the name before comparing)
- Frequency: common. Khmer writes no spaces between words, so ZWSP is inserted to mark word
  breaks for line wrapping. Text prepared in Word, translation tools or copied from the web often
  carries it invisibly, and on the standard NiDA Khmer layout the space bar itself types ZWSP
  (Shift+Space types a normal space), so a query can contain it too.
- Example: a label stored as `ម៉ាស៊ីន​គិតលេខ` (Calculator, with ZWSP between ម៉ាស៊ីន and គិតលេខ)
  is not found by the prefix `ម៉ាស៊ីនគិត`, and an app label without ZWSP is not found by a query
  typed with it. The user sees no difference between the two strings.
- Level: must

### 2. Subscript ta `្ត` vs subscript da `្ដ`

- Characters: U+17D2 U+178F (`្ត`, coeng ta) vs U+17D2 U+178A (`្ដ`, coeng da)
- Direction: both ways
- Frequency: very common. The two subscripts have the same glyph in practically every font, so
  nobody can tell from the screen which one a word uses. The traditional dictionary (Chuon Nath)
  spells many words with `្ដ`, but most people type `្ត` everywhere, and app translators are just
  as mixed.
- Examples: `ស្ដាប់` / `ស្តាប់` (listen, e.g. music or podcast apps), `ក្ដារចុច` / `ក្តារចុច`
  (keyboard, e.g. keyboard settings apps), `ផ្ដល់` / `ផ្តល់`, `ស្ដង់ដារ` / `ស្តង់ដារ`,
  `ស្ត្រី` / `ស្ដ្រី`
- Level: must

### 3. Vowel sign `ុ` typed instead of a register shifter `៊` / `៉` under an upper vowel

- Characters: U+17BB (`ុ`) vs U+17CA (`៊`, triisap) and U+17C9 (`៉`, muusikatoan), when the next
  character is an upper vowel sign: U+17B7 `ិ`, U+17B8 `ី`, U+17B9 `ឹ`, U+17BA `ឺ`, U+17BE `ើ`
- Direction: both ways (treat `ុ`, `៊` and `៉` as the same character in that position only)
- Frequency: very common. When a register shifter meets an upper vowel, fonts draw the shifter
  below the consonant in the shape of `ុ`, so many people type what they see: `ុ` + vowel. The
  sequence `ុ` + upper vowel is not otherwise valid Khmer, so folding it is safe.
- Examples: `ម៉ាស៊ីនគិតលេខ` (Calculator, the Android system app name) is often typed
  `ម៉ាសុីនគិតលេខ`; `អ៊ីនធឺណិត` / `អុីនធឺណិត` (internet, e.g. browser or data apps);
  `អ៊ីមែល` / `អុីមែល` (email); `ស៊ីម` / `សុីម` (SIM, e.g. SIM toolkit / carrier apps);
  `ប៊ីត` / `បុីត`
- Level: must

### 4. Split vowels typed as two signs instead of the single code point

- Characters: U+17C4 `ោ` vs U+17C1 U+17B6 (`េ` + `ា`); U+17BE `ើ` vs U+17C1 U+17B8 (`េ` + `ី`)
  (similar, less common: U+17C5 `ៅ`, U+17C0 `ៀ`, U+17BF `ឿ` built from `េ` + another sign)
- Direction: both ways (fold the two-sign sequence into the single code point)
- Frequency: occasional. Unicode has no decomposition for these and says not to use the
  sequences, but they render identically in most fonts, and people on keyboards where the
  combined key is hard to find build them from parts.
- Examples: `ផ្ញើ` / `ផ្ញេី` (send, e.g. money transfer features labelled `ផ្ញើប្រាក់`),
  `ហោរាសាស្ត្រ` / `ហេារាសាស្ត្រ` (horoscope apps), `កោះ` / `កេាះ`
- Level: nice to have

### 5. Independent vowels vs អ + dependent vowel

- Characters: U+17AF `ឯ` vs `អែ`; U+17A7 `ឧ` vs `អុ`; U+17B1 `ឱ` (and U+17B2 `ឲ`) vs `អោ`;
  U+17A5 `ឥ` vs `អិ`; U+17A6 `ឦ` vs `អី`; U+17A9 `ឩ` vs `អូ`; U+17B0 `ឰ` vs `អៃ`;
  U+17B3 `ឳ` vs `អៅ`
- Direction: at least from the អ form in the query to the independent vowel in the name; both
  ways is also acceptable (the reverse direction would only add harmless extra hits)
- Frequency: occasional. The independent vowels are on a secondary layer or long-press of
  phone keyboards, so people who cannot find them type the sound with អ instead.
- Examples: `ឯកសារ` (Files / Documents, e.g. `ឯកសាររបស់ខ្ញុំ` My Files) typed `អែកសារ`;
  `ឧបករណ៍ថតសំឡេង` (Recorder) typed `អុបករណ៍...`; `ឥឡូវ` typed `អិឡូវ`
- Level: nice to have

### 6. `ឲ` vs `ឱ`

- Characters: U+17B2 `ឲ` (QOO TYPE TWO) vs U+17B1 `ឱ` (QOO TYPE ONE)
- Direction: both ways
- Frequency: common in running text, mainly in the word `ឲ្យ` / `ឱ្យ` (to give / to let), which
  is spelled both ways (older dictionary spelling vs the newer school spelling). Rare in app names.
- Example: a user-registered search string or an app name containing `...ឲ្យ...` vs `...ឱ្យ...`
- Level: nice to have

### 7. Order of marks inside a syllable

- Characters: the same marks in a different logical order that renders the same. Main cases:
  coeng ro `្រ` (U+17D2 U+179A) before instead of after another subscript (`ស្រ្ត` vs `ស្ត្រ`);
  a register shifter `៉`/`៊` after instead of before the vowel (`មា៉` vs `ម៉ា`); nikahit before
  the vowel (`ំា` vs `ាំ`, `ំុ` vs `ុំ`)
- Direction: both ways (reorder both sides into one canonical order, as SIL's Khmer
  normalization `khnormal` does; NFD does not do this because Khmer signs have combining class 0)
- Frequency: occasional. Modern shaping engines draw some wrong orders with a dotted circle, which
  users then fix, but others look identical and survive in app names and in what users type.
- Examples: `ស្ត្រី` / `ស្រ្តី` (woman, e.g. women's health apps), `ម៉ាស៊ីន` / `មា៉ស៊ីន`,
  `ចាំ` / `ចំា`, `ខ្ញុំ` / `ខ្ញំុ`
- Level: nice to have

### 8. Khmer digits vs ASCII digits

- Characters: U+17E0–U+17E9 (`០១២៣៤៥៦៧៨៩`) vs `0`–`9`
- Direction: both ways
- Frequency: rare in app names (names with digits are almost always written with ASCII digits),
  but the Khmer keyboard's number row may produce Khmer digits, so a user typing `៤` while
  looking for something like `Smart 4G` or a `2048` game would get nothing.
- Example: query `២០៤៨` vs app name `2048`
- Level: nice to have

## Effects of the planned decomposition

none. No Khmer character decomposes under NFD, so the planned one-way matching of split-off marks
never applies to Khmer text, and the Khmer signs keep being compared as ordinary characters as the
brief says.

One caution for the implementation: the one-way rule must be limited to marks that NFD actually
split off from a precomposed character, not to every character of category Mn/Mc. Khmer vowel
signs, the coeng `្`, `៉`, `៊`, `ំ` and `ះ` are all Mn/Mc. If they became optional on the name
side, `ក` would match `ក្ក`, `សរ` would match `ស្រី`, `មា` would match `ម៉ា`, and short queries
would return a lot of unrelated apps. That would be disturbing, because each of those marks
changes the consonant cluster, the vowel or the consonant register, which Khmer readers perceive
as different syllables.

## Notes

- Many Cambodian users keep the phone in English and search for apps by their Latin names
  (ABA Mobile, Wing, Bakong, Facebook, Telegram), so the Khmer-specific folding mostly matters for
  users with a Khmer UI and for Khmer user-registered search strings.
- Searching Khmer names by Latin transliteration (the way romaji finds kana) is not expected: there
  is no romanization people agree on, so I left it out.
- Whether the Gboard Khmer keyboard's space bar types U+200B or U+0020, and whether its number row
  gives Khmer or ASCII digits by default, I am not sure; the NiDA desktop layout types ZWSP on the
  space bar. Stripping ZWSP is needed either way, because labels can contain it.
- Users also insert or omit normal spaces between Khmer words inconsistently
  (`ម៉ាស៊ីន គិតលេខ` vs `ម៉ាស៊ីនគិតលេខ`). Ignoring spaces would help, but that is a general
  decision for all languages, not only Khmer.
- In pattern 3 the correct shifter (`៊` after ស ហ អ ប, `៉` after ង ញ ម យ រ វ ន ល and ប) depends on
  the consonant; folding all three characters together before an upper vowel avoids needing that
  rule.
- Deprecated characters (U+17A3 `ឣ` for `អ`, U+17A4 `ឤ` for `អា`, U+17A8 `ឨ` for `ឧក`, the invisible
  inherent vowels U+17B4/U+17B5) are discouraged by Unicode and almost never seen in app names:
  not needed, though dropping U+17B4/U+17B5 would cost nothing.
- I cannot confirm which spelling (`្ត` or `្ដ`, `ឲ` or `ឱ`) the current Android system strings
  and popular Cambodian apps use; the examples in patterns 2–6 are common words, not a verified
  list of real labels, except `ម៉ាស៊ីនគិតលេខ` (Calculator), which I believe is the usual Khmer
  label.
