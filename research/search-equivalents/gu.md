# Gujarati (gu)

Answered as a native Gujarati-speaking Android user.

Background that matters for everything below: Gujarati script (U+0A80–U+0AFF) has **no** characters
with a canonical or compatibility decomposition (checked against Unicode 16.0 data: the only
combining-class marks in the block are U+0ABC NUKTA, ccc 7, and U+0ACD VIRAMA, ccc 9, and neither is
produced by decomposition). So NFKC and NFD leave Gujarati text unchanged, and every pattern below
needs an explicit mapping if it is wanted at all. Also, most apps a Gujarati user has installed show
English (Latin) names even with the device set to Gujarati, so Gujarati-script app names are mostly
the system / Google apps and a few local news, religious and government apps.

## Patterns

### 1. Candra vowels vs plain vowels (English loanwords)

- ઍ U+0A8D (CANDRA E) ↔ એ U+0A8F (E); vowel sign ૅ U+0AC5 ↔ ે U+0AC7
- ઑ U+0A91 (CANDRA O) ↔ ઓ U+0A93 (O); vowel sign ૉ U+0AC9 ↔ ો U+0ACB
- Direction: both directions preferred. If only one direction is possible, plain → candra
  (typing એ/ે/ઓ/ો finds names written with ઍ/ૅ/ઑ/ૉ), which fits the planned
  "unmarked input matches marked text" rule.
- Frequency: very common. The candra forms are the "correct" spelling for English loanwords and
  are used in Google's own Gujarati translations, but most people type the plain vowel because it
  is easier to reach on the keyboard and because many publications use the plain one anyway.
  Both spellings appear everywhere: ઍપ / એપ (app), કૅમેરા / કેમેરા (Camera),
  કૅલેન્ડર / કેલેન્ડર (Calendar), ડૉક્ટર / ડોક્ટર, ઑફિસ / ઓફિસ, કૉલ / કોલ.
  (As far as I remember, Android/Google localizations use forms like ઍપ and કૅમેરા, while a user
  will almost certainly type કેમેરા.)
- Level: **must**

### 2. Short vs long i / u (spelling inconsistency)

- ઇ U+0A87 ↔ ઈ U+0A88; િ U+0ABF ↔ ી U+0AC0
- ઉ U+0A89 ↔ ઊ U+0A8A; ુ U+0AC1 ↔ ૂ U+0AC2
- Direction: both directions (neither spelling is reliably "the base" one).
- Frequency: very common. Gujarati speech does not distinguish vowel length, and real-world
  spelling of loanwords is inconsistent: ફાઇલ / ફાઈલ (File), ગૂગલ / ગુગલ (Google),
  મ્યુઝિક / મ્યૂઝિક (Music), વિડિઓ / વીડિયો / વિડીયો (Video), યુટ્યૂબ / યૂટ્યુબ (YouTube).
  Even the official dictionary spelling is not known by most users.
- Level: **nice to have** (very useful, but it is a deliberate spelling-folding decision, not a
  pure encoding equivalence; folding these makes ગુજરાતી and ગૂજરાતી identical, which no Gujarati
  user would object to in a launcher search)

### 3. Anusvara vs nasal consonant + virama

- ં U+0A82 (ANUSVARA) ↔ a nasal consonant + ્ U+0ACD before a consonant
  (ન્ U+0AA8+U+0ACD, મ્ U+0AAE+U+0ACD, ણ્ U+0AA3+U+0ACD, ઙ્ U+0A99+U+0ACD, ઞ્ U+0A9E+U+0ACD)
- Direction: both directions. This is a sequence-level mapping (one mark vs two code points),
  and which nasal it maps to depends on the following consonant.
- Frequency: common. Examples: કૅલેન્ડર / કૅલેંડર (Calendar), હિન્દી / હિંદી, સન્દેશ / સંદેશ,
  સેટિંગ / સેટિન્ગ (Settings), બૅન્ક / બૅંક / બેંક (Bank — also combined with pattern 1).
- Level: **nice to have**

### 4. Anusvara vs candrabindu

- ં U+0A82 ↔ ઁ U+0A81 (CANDRABINDU)
- Direction: candrabindu in the name should be found by anusvara input (people rarely type ઁ).
- Frequency: rare in modern Gujarati and in app names.
- Level: **nice to have** (low priority)

### 5. Nukta

- consonant + ઼ U+0ABC (e.g. ફ઼, ઝ઼, જ઼) vs the same consonant without nukta
- Direction: one direction — input without nukta finds names with nukta.
- Frequency: rare. Gujarati normally writes ફ / ઝ / જ for Persian/English f / z sounds; nukta
  appears only in some careful or Hindi-influenced texts.
- Level: **nice to have** (low priority). Note that the nukta is a separate code point, not a
  decomposition result, so the planned rule does not cover it.

### 6. ZWJ / ZWNJ inside words

- U+200D ZERO WIDTH JOINER, U+200C ZERO WIDTH NON-JOINER (used to force a visible virama /
  half form instead of a ligature, e.g. ક્‍ષ vs ક્ષ, દ્‌ધ vs દ્ધ)
- Direction: ignore them on both sides.
- Frequency: uncommon, but they are invisible, so when they occur the user cannot see why the
  search fails. Some keyboards and text converters insert them.
- Level: **nice to have** (cheap to do, no downside)

### 7. Gujarati digits vs ASCII digits

- ૦–૯ U+0AE6–U+0AEF ↔ 0–9
- Direction: both directions. NFKC does not convert them (they are decimal digits without a
  compatibility decomposition).
- Frequency: low in app names (most use ASCII digits, e.g. 108 for the emergency service).
  Gujarati digits are used in news / calendar contexts (e.g. a name like પંચાંગ ૨૦૨૬).
- Level: **nice to have**

### 8. Independent vowel written as અ + vowel sign (legacy / wrong encoding)

- આ U+0A86 ↔ અ U+0A85 + ા U+0ABE; similarly ઓ ↔ અ + ો, ઔ ↔ અ + ૌ, ઍ ↔ અ + ૅ, ઑ ↔ અ + ૉ
  (આ really looks like અ + ા, so old fonts, converters and some keyboards produce the sequence)
- Direction: both directions (normalize the sequence to the single letter).
- Frequency: rare in installed app names, more common in user-written text.
- Level: **nice to have** (low priority)

### Considered and not wanted

- Two scripts for one language: Gujarati written in Devanagari is not used in app names.
  **not needed**
- Position-dependent letter forms: none in Gujarati (conjuncts and half forms are font rendering
  of the same code points). **not needed**
- Look-alike / sound-alike letters (ળ / લ, શ / ષ / સ, ઋ ૃ / રુ as in કૃષ્ણ / ક્રુષ્ણ, ઘ / ધ):
  these are genuinely different letters; folding them would cause wrong matches. **not needed**
- Simplified / traditional Chinese: does not apply.
- Keyboard intermediate state for the native Gujarati layout: input is in logical order
  (consonant, then vowel sign or virama), so every intermediate state is a prefix of the final
  text (ક → ક્ → ક્ષ, ક → કા). No mapping needed. **not needed** (see Notes for the
  transliteration keyboard).

## Effects of the planned decomposition

none — no Gujarati character decomposes under NFD, so Gujarati text is unaffected. ઍ, ઑ, ૅ, ૉ,
ં, ઁ are all atomic and stay distinct from એ, ઓ, ે, ો unless an explicit mapping is added.

One caution for the implementation: the leniency must apply only to marks that came out of a
decomposition, not to every combining (Mn / Mc) character. Gujarati vowel signs, anusvara, virama
and nukta are all combining characters. If they were skipped leniently, input કમલ would match
કેમેલ / કોમલ, and input કષ would match ક્ષ, which would be wrong (or at least very surprising).

## Notes

- Transliteration keyboards: many Gujarati users type with Gboard's Gujarati transliteration
  layout (type "kem" → કેમ) or simply in English letters. As far as I know, Gboard shows the
  typed Latin letters in the text field as composing text and replaces them with Gujarati only on
  commit (space / tapping a suggestion), so while typing the launcher sees Latin text. This is
  fine for the many apps with English names, but a Gujarati-script name cannot be found until the
  word is committed. Matching Latin "gujarati" to ગુજરાતી is transliteration, not a character
  equivalence, and is out of scope here; I did not verify the exact Gboard composing behavior.
- Patterns 1 and 2 often combine in one word (e.g. વીડિયો / વિડીઓ / વિડિયો), so if they are
  implemented they should be folded at the character level, not as whole-word variants.
- Pattern 3 cannot be done as a one-character mapping; if implemented, the simplest form is to
  rewrite "nasal consonant + virama before a consonant" to anusvara on both sides.
- Folding short/long vowels (pattern 2) also makes ઇ/ઈ etc. collide in the exact-match ranking;
  I consider that acceptable for a launcher, but it is a judgment call.
- The Google/Android Gujarati strings cited (ઍપ, કૅમેરા, કૅલેન્ડર, સેટિંગ) are from memory and
  may differ by Android version; the point is only that both spellings occur in practice.
