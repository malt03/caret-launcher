# Amharic (am)

Amharic is written in the Ethiopic script (fidel, ፊደል). It is an abugida: every consonant + vowel syllable is one precomposed code point (e.g. the `s` family `ሰ ሱ ሲ ሳ ሴ ስ ሶ` = U+1230–U+1236, the seven "orders"). No character in the Ethiopic block U+1200–U+139F has a canonical or compatibility decomposition, and the script has no case, so NFKC, lowercasing and the planned NFD step all leave Amharic text unchanged (checked with Python's `unicodedata`). Everything below is therefore about spelling variation that Unicode does not know about.

## Patterns

### 1. Homophone letter families (ሀ/ሐ/ኀ, ሰ/ሠ, አ/ዐ, ጸ/ፀ)

Amharic inherited from Ge'ez several consonant letters whose sounds have merged. In modern Amharic they are pronounced identically and used interchangeably; there is no reliable rule people follow, dictionaries disagree, and the same word is routinely written several ways. This is the Amharic counterpart of hiragana/katakana: the user cannot know which letter the app name uses.

- Characters (each family has seven orders; the same order maps to the same order):
  - h: `ሀ ሁ ሂ ሃ ሄ ህ ሆ` U+1200–U+1206 = `ሐ ሑ ሒ ሓ ሔ ሕ ሖ` U+1210–U+1216 = `ኀ ኁ ኂ ኃ ኄ ኅ ኆ` U+1280–U+1286
  - s: `ሰ ሱ ሲ ሳ ሴ ስ ሶ ሷ` U+1230–U+1237 = `ሠ ሡ ሢ ሣ ሤ ሥ ሦ ሧ` U+1220–U+1227
  - glottal/pharyngeal: `አ ኡ ኢ ኣ ኤ እ ኦ` U+12A0–U+12A6 = `ዐ ዑ ዒ ዓ ዔ ዕ ዖ` U+12D0–U+12D6
  - ts': `ጸ ጹ ጺ ጻ ጼ ጽ ጾ` U+1338–U+133E = `ፀ ፁ ፂ ፃ ፄ ፅ ፆ` U+1340–U+1346 (`ጿ` U+133F has no ፀ counterpart; leave it alone)
- Additional merge for the h and glottal families only: the 1st order of these letters is pronounced with "a", the same as the 4th order, and both spellings are common (`ሀገር` / `ሃገር` "country", `አለም` / `ኣለም` / `ዓለም` "world"). So `ሀ ሃ ሐ ሓ ኀ ኃ` are all one class and `አ ኣ ዐ ዓ` are one class. Do not merge 1st and 4th order for ሰ/ሠ or ጸ/ፀ (`ሰ` "sä" and `ሳ` "sa" are different there).
- Direction: both ways. Neither spelling is "plain" or "marked"; either can be in the name and either in the query. Implement as a fold applied to both sides, e.g. ሐ→ሀ, ኀ→ሀ, ሠ→ሰ, ዐ→አ, ፀ→ጸ (same order), then ሃ→ሀ and ኣ→አ.
- Frequency: very high in Amharic text. Examples relevant to Android:
  - Android/Google Amharic labels: Clock `ሰዓት` (ዓ U+12D3), commonly typed `ሰአት` or `ሰኣት`; Messages `መልዕክቶች` (ዕ U+12D5), commonly typed `መልእክት` (እ U+12A5).
  - Bible apps: `መጽሐፍ ቅዱስ`, also written `መፅሐፍ ቅዱስ`, `መጽሀፍ ቅዱስ`, `መፅሃፍ ቅዱስ`.
  - Prayer / Orthodox apps: `ጸሎት` / `ፀሎት` (prayer), `ውዳሴ ማርያም`, `ሐዲስ` / `ሀዲስ`; `ሐበሻ` / `ሀበሻ` (Habesha) in many app and shop names; `ፀሐይ` / `ጸሀይ` (sun).
- Inclusion: must.

### 2. Labialized syllables vs. two-letter spellings (ሏ vs ሉዋ, ጓ vs ጉዋ, ቋ vs ቁዋ)

The "-wa" syllables are single code points, but many people (and some keyboards that do not offer them) write them as the 2nd-order syllable + `ዋ`.

- Characters: e.g. `ሏ` U+120F vs `ሉ` U+1209 + `ዋ` U+12CB; `ጓ` U+1313 vs `ጉ` U+1309 + `ዋ`; `ቋ` U+124B vs `ቁ` U+1241 + `ዋ`; `ኳ` U+12B3 vs `ኩ` U+12A9 + `ዋ`; `ኋ` U+128B vs `ሁ` + `ዋ`. The same applies to every "Cwa" letter (`ሟ ሯ ሷ ሿ ቧ ቷ ቿ ኗ ኟ ዟ ዧ ዷ ጧ ጯ ጿ ፏ` …).
- Examples: `ጓደኛ` / `ጉዋደኛ` (friend), `ቋንቋ` / `ቁዋንቁዋ` (language, e.g. in dictionary or language-learning app names), `ሟርት`.
- Direction: both ways (expand the single letter to the two-letter form on both sides). It is a 1-to-2 character mapping, so it is more work than pattern 1.
- Frequency: occasional; less common than pattern 1, and rare in app names.
- Inclusion: nice to have.

### 3. ዉ vs ው

- Characters: `ዉ` U+12C9 (wu, 2nd order) and `ው` U+12CD (w/wə, 6th order). They sound almost the same, especially at the start of a word, and are mixed up often: `ውሃ` / `ዉሃ` (water), `ውድ` / `ዉድ`, `ውዳሴ` / `ዉዳሴ`.
- Direction: both ways.
- Frequency: fairly common in informal writing; in app names only occasionally (e.g. `ውዳሴ ማርያም`).
- Inclusion: nice to have.

### 4. Keyboard intermediate state: 6th-order letter while a syllable is being typed

Phonetic Amharic keyboards (Keyman's Amharic keyboard, the many "Amharic/Geez keyboard" apps, and the transliteration-style input that most desktop users know from Power Geez) produce a syllable in two steps: typing `s` first inserts the 6th-order `ስ`, and the following vowel replaces it with `ሰ`/`ሱ`/`ሲ`/`ሳ`/…. So while typing `ሰላም`, the query momentarily is `ሰል` (ል U+120D) instead of the prefix `ሰላ`.

- Direction: one way, and only for the last character of the query: a 6th-order letter at the end of the query (`ስ`, `ል`, `ም` …) could match any order of the same consonant in the name (`ል` → `ለ ሉ ሊ ላ ሌ ል ሎ ሏ`). It must not apply in the other direction or in the middle of the query.
- Frequency: every keystroke with such keyboards, but the mismatch lasts only until the vowel key is pressed, so it shows up as a one-keystroke flicker of the results rather than a failure.
- Inclusion: nice to have (low priority). See Notes about which keyboards actually behave this way.

### Not needed

- Latin transliteration ("Amharic in English letters", `selam` = `ሰላም`): very widespread in chat, but it is not a character mapping (no standard romanization), and most Ethiopian apps already have Latin names (`telebirr`, `CBE Birr`, `M-PESA`, `Ride`, `Feres`). Not needed as a normalization rule; user-registered search strings cover the rest.
- Ethiopic numerals `፩`–`፱` U+1369–U+1371, `፲` U+1372 …: not positional, no zero, only used in calendars, Bible chapter numbers and formal documents. App names use ASCII digits. Not needed.
- Ethiopic wordspace `፡` U+1361 vs a space, full stop `።` U+1362: not used in app names in practice. Not needed.
- Position-dependent letter forms, case, Simplified/Traditional style splits: do not exist in Ethiopic.

## Effects of the planned decomposition

none

No Ethiopic syllable decomposes under NFD, so `ሰ` and `ስ` (or any other pair of orders) stay distinct, which is correct: unlike Russian `й`, the orders are not "letter + accent" for Unicode. The only combining characters in the block, `፝ ፞ ፟` U+135D–U+135F (gemination / vowel-length marks, gc=Mn), are almost never used in modern text; if they did appear in a name, the planned one-way loosening (query without the mark matches the name with it) is the desired behavior.

## Notes

- The 1st/4th-order merge in pattern 1 (`ሀ` = `ሃ`, `አ` = `ዓ`) is how standard Amharic is pronounced and written in practice, but some writers and teachers still distinguish `ሀ` "hä" from `ሃ` "ha". Merging them loses nothing for app search, so I would still do it.
- The homophone letters are not completely free in prescriptive Amharic (some dictionaries keep `ሠ`/`ሰ` or `ፀ`/`ጸ` to tell rare words apart), but users cannot hear the difference and I do not know of any pair of app names that would collide because of the fold.
- I am not sure how the Gboard Amharic keyboard emits syllables (whether it goes through a 6th-order intermediate like the phonetic keyboards, or picks the finished syllable from a consonant-then-vowel popup). Pattern 4 matters only for the phonetic style of keyboard; it should be checked on a device before investing in it.
- The Android/Google Amharic labels I quoted (`ሰዓት`, `መልዕክቶች`) are from memory of the Amharic UI; the exact strings may differ by app version, but both words are standard examples of the ዓ/አ and ዕ/እ variation.
- I treated `ኸ` (U+12B8, historically /x/, pronounced /h/ in Amharic) as not part of the h family: it is used in only a few words and folding it is more likely to confuse than help.
