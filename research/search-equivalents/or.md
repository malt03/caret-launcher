# Odia (or)

## Patterns

### 1. Nukta letters ଡ଼ / ଢ଼ and their plain forms ଡ / ଢ

- Characters:
  - ଡ଼ U+0B5C (canonically ଡ U+0B21 + ଼ U+0B3C) ↔ ଡ U+0B21
  - ଢ଼ U+0B5D (canonically ଢ U+0B22 + ଼ U+0B3C) ↔ ଢ U+0B22
- Note that U+0B5C and U+0B5D are composition exclusions, so NFKC (step 1) already turns them into the two-character sequence. A keyboard may send either form; both are already the same after step 1. What is not yet the same is the plain letter vs. the letter with nukta.
- Direction: at least one-way, plain finds nukta (typing «ଓଡିଆ» finds «ଓଡ଼ିଆ»). This is exactly what the planned one-way mark matching gives, as long as the nukta U+0B3C is treated as a loose mark (see Effects). Two-way would be nicer, because names themselves are spelled both ways: many Odia app names and titles on Play are written «ଓଡିଆ» without nukta, and a user who types the correct «ଓଡ଼ିଆ» would then miss them.
- Frequency: common. ଡ଼ and ଡ are pronounced differently (ṛa vs. ḍa), but people very often leave the nukta out when typing, because it is one extra key (or a long-press) on most Odia layouts. «ଓଡ଼ିଆ / ଓଡିଆ», «ବଡ଼ / ବଡ», «ପଢ଼ା / ପଢା» are all seen in everyday text.
- Examples: apps with «ଓଡ଼ିଆ» in the name (Odia calendars/panjika, news, keyboards, dictionaries), which a user is likely to search by typing «ଓଡ...».
- Need: nice to have (one-way comes for free with the planned change; the reverse direction is a small extra).

### 2. Hasanta / virama ୍ (U+0B4D) present or absent, mostly in English loanwords

- Characters: ୍ U+0B4D (ORIYA SIGN VIRAMA, gc=Mn, ccc=9). Not split off by decomposition; it is always typed as a separate character.
- Direction: ignoring it on both sides is the simplest and fits how people write. At minimum, a query without ୍ should find a name with ୍.
- Frequency: common for transliterated brand / English words, which is most of what an Odia-localized phone shows. The final hasanta in particular is written by some and dropped by others: «ଫେସବୁକ୍ / ଫେସବୁକ», «ଫୋନ୍ / ଫୋନ», «ୱାଟ୍ସଆପ୍ / ୱାଟସଆପ», «ଇନଷ୍ଟାଗ୍ରାମ୍ / ଇନଷ୍ଟାଗ୍ରାମ». Inside a word, a conjunct vs. two letters is also inconsistent («ୱାଟ୍ସ» vs. «ୱାଟସ»).
- Examples: Odia names of system apps and big brands, e.g. «ଫୋନ୍» (Phone), «ଫାଇଲ୍» (Files), «କ୍ୟାମେରା» (Camera), «ସେଟିଂସ୍» (Settings), «ୟୁଟ୍ୟୁବ୍» (YouTube). Because a query that stops before the final ୍ is still a prefix, the trouble is mainly: (a) the user types the hasanta and the name has none, and (b) a mid-word hasanta in one and not the other.
- Need: nice to have. Dropping it makes «କ୍ସ» and «କସ» equal, which in practice never causes a wrong app to show up.

### 3. Zero-width joiner / non-joiner (U+200D / U+200C) inside names

- Characters: ZWJ U+200D, ZWNJ U+200C. Used occasionally in Odia text right after ୍ to force a visible hasanta instead of a conjunct (e.g. «କ୍‌ସ»). NFKC keeps them.
- Direction: ignore them on both sides (strip). Users never type them in a search box.
- Frequency: rare in app names, but when present the name cannot be found across that point at all.
- Example: a name like «ୱାଟ୍‌ସଆପ୍» with ZWNJ after ୍ would not be found by «ୱାଟ୍ସ» or «ୱାଟସ».
- Need: nice to have (cheap, and it is the same for all Indic scripts).

### 4. Odia digits ୦–୯ (U+0B66–U+0B6F) and ASCII 0–9

- Characters: ୦ U+0B66 … ୯ U+0B6F ↔ 0 U+0030 … 9 U+0039. NFKC does not map them.
- Direction: two-way (same value). If only one way: ASCII digit finds Odia digit, because the Gboard Odia layout shows ASCII digits by default.
- Frequency: rare in app names; Odia digits are used in printed dates, calendars and some news titles, but app names almost always use ASCII digits.
- Example: an Odia calendar app titled with a year in Odia digits, «ଓଡ଼ିଆ ପାଞ୍ଜି ୨୦୨୬», searched as «2026».
- Need: nice to have. Can be done generically for every script's decimal digits (Character.digit / gc=Nd).

### Not included

- Two scripts for Odia: none. Odia is written only in the Odia script (romanized Odia is informal chat writing, not something app names use; see Notes).
- Positional letter forms (like final forms): none. Shapes change by conjunct formation, not by position, and that is handled by the font, not by different code points.
- Simplified / traditional: not applicable.
- Keyboard intermediate states: none that differ from a prefix of the final text. On Gboard Odia, vowel signs and ୍ are typed after the consonant, so every intermediate state is a prefix. The one exception (typing େ and then ା for ୋ, in visual order) is already merged by NFKC into ୋ U+0B4B.

## Effects of the planned decomposition

- Two-part vowel signs decompose into two vowel signs, and the first one is a different vowel on its own:
  - ୋ U+0B4B → େ U+0B47 + ା U+0B3E
  - ୈ U+0B48 → େ U+0B47 + ୖ U+0B56
  - ୌ U+0B4C → େ U+0B47 + ୗ U+0B57
  If the split-off second part (ା / ୖ / ୗ) is treated as a loose mark, then a query with େ (e) finds names with ୋ (o), ୈ (ai) and ୌ (au). These are four separate vowels in Odia, like Russian и and й but more severe, because e and o are among the most frequent vowels in loanwords. For example, typing «ଫେ» on the way to «ଫେସବୁକ୍» (Facebook) would also give «ଫୋନ୍» (Phone) and «ଫୋଟୋ» as prefix matches, ranked the same as Facebook; «ମେ» (for «ମେସେଜ୍», Messages) would also give names starting with «ମୋ» («ମୋବାଇଲ୍ ...»). This feels wrong to an Odia reader: «ଫେ» and «ଫୋ» look clearly different.
  - Depending on how the implementation groups marks, there is a second risk: if ା is treated as a mark that "may be on the letter", «କା» (kā) might also match «କୋ» (ko). That would be even worse.
  - Suggestion: do not apply one-way matching to parts split off from a character that is itself a mark (gc=Mc/Mn). Only loosen marks split off from a precomposed letter (gc=L*). For Odia this keeps ଡ଼/ଢ଼ → ଡ/ଢ + nukta (pattern 1, wanted) and leaves ୋ ୈ ୌ as whole vowels. A check on "only marks with ccc ≠ 0" also works for Odia (U+0B3E, U+0B56, U+0B57 all have ccc 0, the nukta has ccc 7), but not for all scripts (Telugu U+0C56 has ccc 91, Sinhala U+0DCA ccc 9), so the "base must be a letter" rule is safer.
  - The same issue exists in Bengali (ো ৌ), Tamil (ொ ோ ௌ), Malayalam (ൊ ോ ൌ), Kannada (ೀ ೇ ೈ ೊ ೋ, where even ಿ i would find ೀ ii), Telugu (ై) and Sinhala.
- Nukta letters ଡ଼ / ଢ଼: the planned change helps (pattern 1), but note that NFKC already gives the decomposed sequence U+0B21 U+0B3C, and a keyboard can also send that sequence directly. The one-way rule should therefore apply to the nukta whether it came from decomposing U+0B5C or was already a separate character; otherwise it will never apply, because step 1 has already decomposed it.

## Notes

- I am not sure of the exact Odia strings Android and phone makers use for system apps («ସେଟିଂସ୍» or «ସେଟିଙ୍ଗ», «ଫୋନ୍» or «ଫୋନ», whether Photos is «ଫଟୋ» or «ଫୋଟୋ», Clock «ଘଣ୍ଟା» or «ଘଡ଼ି»). They vary by vendor and version, which is itself why patterns 1 and 2 matter. Most third-party apps keep English names even on an Odia-language phone, and many Odia users search in Latin letters; those cases are outside this list.
- Romanized Odia ↔ Odia script (typing «odia» to find «ଓଡ଼ିଆ», «phone» to find «ଫୋନ୍») would be useful but is transliteration, not character equivalence. Registered search strings cover it. Not needed in the normalizer.
- Spelling-level confusions are very common in Odia but I would not add them, because they would make clearly different words match: short/long vowels ି/ୀ, ୁ/ୂ, ଇ/ଈ, ଉ/ଊ; the three sibilants ଶ/ଷ/ସ (all pronounced «sa»); ଣ/ନ; ଜ/ଯ (both «ja»); ଳ/ଲ; anusvara vs. nasal conjunct «ସଂଗୀତ / ସଙ୍ଗୀତ». If any one were considered, ି/ୀ and ୁ/ୂ in loanwords are the most frequent (e.g. «ମ୍ୟୁଜିକ୍ / ମ୍ୟୁଜୀକ୍»), but I lean to not needed.
- ୟ U+0B5F (ya) and ଯ U+0B2F (ja) are separate letters and should stay separate. Unlike Devanagari य़, ୟ has no decomposition. I think a few old input methods produced ୟ as ଯ + ଼ (U+0B2F U+0B3C); if so, that sequence would be equal to ୟ two-way, and with a nukta loosening «ଯ» would find it, which is slightly wrong. I am not sure this still occurs; probably negligible.
- ୱ U+0B71 (wa), ଵ U+0B35 (va) and ବ U+0B2C (ba): loanwords with w/v are spelled inconsistently («ୱାଇଫାଇ», «ଵାଇଫାଇ», «ଓ୍ୱାଇଫାଇ»), and ଵ is rarely used and looks close to ବ. I am not confident enough about how common each form is to propose a mapping; not needed for now.
- Independent vowels built from ଅ + vowel sign (e.g. ଅ + ା for ଆ) are discouraged by Unicode but appear from some older/phonetic keyboards. NFKC does not merge them. Rare with Gboard; not needed.
