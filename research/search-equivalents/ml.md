# Malayalam (ml)

## Patterns

### 1. Atomic chillu vs. the old chillu sequence (consonant + virama + ZWJ)

- Characters:
  - ൺ U+0D7A ↔ ണ്‍ U+0D23 U+0D4D U+200D
  - ൻ U+0D7B ↔ ന്‍ U+0D28 U+0D4D U+200D
  - ർ U+0D7C ↔ ര്‍ U+0D30 U+0D4D U+200D
  - ൽ U+0D7D ↔ ല്‍ U+0D32 U+0D4D U+200D
  - ൾ U+0D7E ↔ ള്‍ U+0D33 U+0D4D U+200D
  - ൿ U+0D7F ↔ ക്‍ U+0D15 U+0D4D U+200D (rare)
- NFKC does not relate them (the atomic chillus have no decomposition). Before Unicode 5.1 the sequence form was the only encoding, and it still shows up in text copied from the web, from older keyboards and from some apps' labels.
- Direction: both ways.
- How common: very common. Word-final chillus are everywhere in Malayalam, and Android's own Malayalam labels use them, e.g. ഫോൺ (Phone), സന്ദേശങ്ങൾ (Messages), കോൺടാക്റ്റുകൾ (Contacts), കലണ്ടർ (Calendar), ഫയലുകൾ (Files), Play സ്റ്റോർ.
- Example: typing ഫോണ്‍ (sequence form) must find ഫോൺ (atomic form), and the other way round.
- Level: **must**

### 2. Chillu vs. plain consonant + virama (no ZWJ)

- Characters: ൺ/ൻ/ർ/ൽ/ൾ/ൿ (U+0D7A–U+0D7F) ↔ ണ്/ന്/ര്/ല്/ള്/ക് (consonant + U+0D4D)
- This is the keyboard's in-between state: on keyboards that build a chillu as consonant, then virama, then ZWJ, the query is ഫോണ് for one keystroke before it becomes ഫോണ്‍. People also leave out the ZWJ, or the keyboard drops it.
- Folding every chillu to "consonant + virama" (and removing ZWJ, see 3) covers patterns 1 and 2 at once. It also merges a few real minimal pairs, such as അവൻ "he" and അവന് "to him". I would not mind that in app search.
- Direction: both ways (simplest). If it has to be one way only: a query with consonant + virama should match a name with the chillu.
- How common: common.
- Level: **must** (together with 1)

### 3. Ignore ZWJ / ZWNJ

- Characters: U+200D ZERO WIDTH JOINER, U+200C ZERO WIDTH NON-JOINER
- Malayalam text uses ZWNJ after a virama to stop a conjunct from forming, e.g. നെറ്റ്‌വർക്ക് (network) is often written as നെറ്റ് U+200C വർക്ക്. Android's Malayalam strings do this too, e.g. "നെറ്റ്‌വർക്കും ഇന്റർനെറ്റും". Nobody types ZWNJ in a search box, so നെറ്റ്വ has to find നെറ്റ്‌വ. ZWJ only changes the shape (old chillus, see 1).
- Direction: both ways (strip them from both the query and the name).
- How common: common in labels; almost never typed in queries.
- Level: **must**

### 4. NTA (ന്റ) encoded two ways

- Characters: ന്റ U+0D28 U+0D4D U+0D31 ↔ ൻ്റ U+0D7B U+0D4D U+0D31 (also the old ന്‍റ U+0D28 U+0D4D U+200D U+0D31)
- Unicode 6.0 recommended chillu + virama + RRA. Later Unicode went back to NA + virama + RRA. Text, fonts and keyboards in use today produce both forms.
- If chillus fold to consonant + virama (2), ൻ്റ becomes ന + ് + ് + റ. The repeated virama then has to collapse to one so that it equals ന്റ.
- Direction: both ways.
- How common: common. ന്റ is a very frequent cluster: എന്റെ "my", ഇന്റർനെറ്റ് (Internet), കറന്റ്, പേറ്റന്റ്.
- Level: **must**

### 5. AU vowel sign: ൌ vs ൗ

- Characters: ൌ U+0D4C (two-part form, = U+0D46 U+0D57) ↔ ൗ U+0D57 (AU length mark alone, the reformed spelling)
- Today au is usually written with ൗ alone (ഡൗൺലോഡ്, കൗമുദി). Older text and some keyboards use ൌ (ഡൌൺലോഡ്, കൌമുദി). They are the same vowel.
- Direction: both ways.
- How common: occasional; au is not a frequent vowel. Examples: ഡൗൺലോഡുകൾ (Downloads), കേരള കൗമുദി (newspaper app).
- Level: **nice to have**

### 6. Keyboard in-between state at the end of the query (transliteration keyboards)

- Characters: query ending in consonant + virama (ക് …) or anusvara ം U+0D02 → name where that consonant (or മ U+0D2E for ം) is followed by something else
- Phonetic (Manglish → Malayalam) keyboards that render as you type show "k" as ക് and then change it to ക when "a" follows. They show "n" at the end as ൻ and then change it to ന when "e" follows (avan → അവൻ, avane → അവനെ), and "m" as ം, which becomes മ… later. For one keystroke the query is not a prefix of the target.
- Direction: one way only, and only at the very end of the query: a query's trailing virama or chillu may match the bare consonant followed by anything, and a trailing ം may match മ.
- How common: every word typed that way, but only for one keystroke at a time. The next keystroke fixes it.
- Level: **nice to have**

### 7. Old-spelling sequences for independent vowels

- Characters: ഇൗ U+0D07 U+0D57 → ഈ U+0D08; ഉൗ U+0D09 U+0D57 → ഊ U+0D0A; ഒാ U+0D12 U+0D3E → ഓ U+0D13
- These come from old non-Unicode fonts and converters. NFKC does not compose them.
- Direction: both ways.
- How common: rare in app names.
- Level: **not needed** (cheap to add, though)

### 8. Dot reph

- Characters: ൎ U+0D4E + consonant ↔ ർ U+0D7C + consonant (old spelling: കൎമ്മം vs കർമ്മം)
- Direction: both ways.
- How common: very rare; only archaic text.
- Level: **not needed**

### 9. Malayalam digits

- Characters: ൦–൯ U+0D66–U+0D6F ↔ 0–9 (NFKC does not map them)
- Malayalam digits are almost never used today. App names and phones use ASCII digits.
- Direction: both ways.
- Level: **not needed**

### Not applicable

- Two scripts for the same language: Arabi-Malayalam is historical and niche. Romanized "Manglish" is extremely common in chat, but it is transliteration, not a character mapping (see Notes).
- Positional letter forms: none apart from the chillus above.
- Simplified/Traditional Chinese: n/a.

## Effects of the planned decomposition

The planned NFD step has a real problem in Malayalam, and it is not the й-type case.

Malayalam has exactly three canonically decomposable characters, and all three are vowel signs:

- ൊ U+0D4A (o) → െ U+0D46 (e) + ാ U+0D3E (aa)
- ോ U+0D4B (oo) → േ U+0D47 (ee) + ാ U+0D3E (aa)
- ൌ U+0D4C (au) → െ U+0D46 (e) + ൗ U+0D57

The two parts are not "a letter plus an accent". Each part is a complete vowel sign of its own: െ is "e" and ാ is "aa". Each of ൊ/ോ/ൌ is one distinct vowel that people type with a single key, just like the Devanagari matras that the plan already treats as ordinary characters. Depending on how the one-way loosening is applied to a character that splits into two marks and no base letter, these results would appear:

- കെ (ke) matches കൊ (ko), and കേ (kee) matches കോ (koo): typing കേ for കേരളം also brings up കോഴിക്കോട്, കോൺടാക്റ്റുകൾ.
- If the parts are matched "position does not matter" against the preceding consonant's cluster, കാ (kaa) would also match കൊ/കോ. Typing കാ for കാൽക്കുലേറ്റർ (Calculator) or ക്യാമറ… would bring up കോൺടാക്റ്റുകൾ. To a Malayalam reader that is as wrong as "a" matching "o".
- A bare consonant would match ൊ/ോ/ൌ but not any other vowel sign: ക would match കൊ but not കാ, കി, കെ. The result is inconsistent.

To me these look like matching different vowels, not like an accent being ignored. That feels clearly worse than й/и. I would exclude U+0D4A, U+0D4B and U+0D4C from the decomposition and keep them as single characters (NFKC already composes typed െ + ാ into ൊ). If pattern 5 is wanted, add it as an explicit ൌ ↔ ൗ fold.

Apart from these three, nothing in Malayalam decomposes, so the plan does nothing else here.

## Notes

- Suggested order for Malayalam, after NFKC:
  1. remove U+200C/U+200D;
  2. map chillus U+0D7A–U+0D7F to consonant + U+0D4D;
  3. collapse a repeated U+0D4D;
  4. optionally map U+0D4C → U+0D57.

  This covers patterns 1–5 in both directions with a plain string comparison.
- The same two-part vowel-sign problem exists in other Indic and Brahmic scripts that the brief doesn't mention:
  - Tamil ொ ோ ௌ
  - Bengali ো ৌ
  - Odia ୈ ୋ ୌ
  - Kannada ೀ ೇ ೈ ೊ ೋ
  - Telugu ై
  - Sinhala ේ ො ෝ ෞ

  Each of these decomposes into two vowel signs, or a vowel sign plus a length mark. Speakers of those languages should confirm this, but I expect the same objection.
- I am not sure how Gboard's Malayalam transliteration mode shows composing text in the field: native script that changes as you type, or Latin letters. Pattern 6 only matters for keyboards that put the live Malayalam rendering into the field. I am also not sure whether Gboard's native Malayalam layout ever puts chillu-sequence or ZWJ text into the field. Folding 1–3 makes either case safe.
- Old vs reformed orthography (പഴയ ലിപി / പുതിയ ലിപി) differs only in font glyphs (ligatures, detached u/uu signs). It uses the same code points, so search needs nothing for it.
- Samvruthokaram spellings (അത്, അതു്, അതു) are a real spelling variation in older text, but they rarely matter for app names. I left them out.
- What Malayalam users would most often want is cross-script matching: typing Manglish/English ("phone", "camera") to find Malayalam labels (ഫോൺ, ക്യാമറ) when the phone is set to Malayalam. That needs transliteration or translation, not normalization, so I have not listed it as a pattern. Users can cover it with their own search strings.
- Pattern 2 (both directions) merges a few distinct words, such as അവൻ and അവന്. For app search I think that is acceptable. If you prefer to be strict, make 2 one-way (query with virama → name with chillu) and keep 1 two-way.
