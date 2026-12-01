# Punjabi (Gurmukhi)

Answered as a native Punjabi (Gurmukhi) Android user.

## Patterns

### 1. Independent vowel letters vs. vowel carrier + vowel sign (must)

Gurmukhi writes word-initial vowels on three carriers: ੳ (U+0A73 URA), ਅ (U+0A05 AIRA), ੲ (U+0A72 IRI). Unicode encodes most carrier + vowel-sign combinations as single letters and has no canonical decomposition for them, so NFKC and NFD leave the two spellings different. The Unicode Standard (Gurmukhi section) explicitly lists these sequences as ones to avoid, but they still turn up, because the carriers are the first three letters of the alphabet (ੳ ਅ ੲ ਸ ਹ…) and some keyboards and converted texts build the vowel from carrier + sign.

| Single letter | Same text built from carrier + sign |
|---|---|
| ਆ U+0A06 | ਅ U+0A05 + ਾ U+0A3E |
| ਇ U+0A07 | ੲ U+0A72 + ਿ U+0A3F |
| ਈ U+0A08 | ੲ U+0A72 + ੀ U+0A40 |
| ਏ U+0A0F | ੲ U+0A72 + ੇ U+0A47 |
| ਐ U+0A10 | ਅ U+0A05 + ੈ U+0A48 |
| ਉ U+0A09 | ੳ U+0A73 + ੁ U+0A41 |
| ਊ U+0A0A | ੳ U+0A73 + ੂ U+0A42 |
| ਓ U+0A13 | ੳ U+0A73 + ੋ U+0A4B |
| ਔ U+0A14 | ਅ U+0A05 + ੌ U+0A4C |

- Direction: both ways. The two spellings look the same on screen, so a mismatch is invisible and very confusing. A simple approach is to rewrite each single letter on the left as its two-character sequence before comparing (or the other way round).
- Rewriting into the two-character form also handles the half-typed state: someone who types ਅ while heading for ਆ gets prefix matches on "ਆਧਾਰ", the same way "は" finds "ば".
- How often: vowel-initial words are very common (ਆਧਾਰ, ਇੰਸਟਾਗ੍ਰਾਮ, ਉਬਰ, ਐਮਾਜ਼ਾਨ, ਏਅਰਟੈੱਲ, ਓਲਾ). The two-character spelling is less common than the single letter, but it does occur.
- Examples of real Android app names / labels in Gurmukhi: ਆਧਾਰ (mAadhaar shown in Punjabi), ਇੰਸਟਾਗ੍ਰਾਮ (Instagram), ਈਮੇਲ (Email), ਐਪਾਂ (Apps), ਓਲਾ (Ola), ਉਬਰ (Uber).

### 2. Nukta ("pair bindi") letters: base letter vs. letter with nukta (handled by the plan; reverse direction nice to have)

ਸ਼ U+0A36, ਖ਼ U+0A59, ਗ਼ U+0A5A, ਜ਼ U+0A5B, ਫ਼ U+0A5E, ਲ਼ U+0A33 all decompose canonically to base + nukta ਼ U+0A3C (ccc 7). They are also composition exclusions, so NFKC already turns them into base + nukta. That means the precomposed and the two-character forms are already the same today.

- The planned one-way rule (no nukta in the query matches a nukta in the name) is right and welcome: in everyday Punjabi the nukta is left out all the time (ਸਹਿਰ for ਸ਼ਹਿਰ, ਜਰੂਰੀ for ਜ਼ਰੂਰੀ, ਫੋਨ for ਫ਼ੋਨ).
- Reverse direction (ਸ਼ in the query matches a name written with plain ਸ): nice to have. App names and translations also leave the nukta out, so someone who carefully types ਫ਼ੋਨ may not find a label written "ਫੋਨ". Both "ਫ਼ੋਨ" and "ਫੋਨ" turn up in Android Punjabi translations.
- Nukta on letters with no precomposed code point (ਕ਼ = ਕ + ਼) works the same way. These are rare.
- Examples: ਫ਼ੋਨ / ਫੋਨ (Phone), ਸ਼ੇਅਰ / ਸੇਅਰ, ਜ਼ੂਮ / ਜੂਮ (Zoom), ਖ਼ਬਰਾਂ / ਖਬਰਾਂ (News).

### 3. Addak ੱ U+0A71 (gemination mark) left out (nice to have)

- Direction: one way. A query with no addak should match a name that has one ("ਪਤਰ" → "ਪੱਤਰ"). A query with addak should not have to match a name without one, though allowing that would also do little harm.
- How often: common. Many people skip the addak when typing quickly, and its use in loanwords is inconsistent (ਏਅਰਟੈੱਲ / ਏਅਰਟੈਲ, ਸੈਟਿੰਗਾਂ vs. ਸੈੱਟਿੰਗਾਂ).
- Example: Android "Settings" in Punjabi shows up as both ਸੈਟਿੰਗਾਂ and ਸੈੱਟਿੰਗਾਂ in different apps.
- Addak is not produced by decomposition (it is typed as its own character), so the plan does not cover it.

### 4. Bindi ਂ U+0A02 vs. tippi ੰ U+0A70 (nice to have)

- Both mark nasalisation. Which one is used depends on the vowel next to it (tippi with mukta, ਿ, ੁ, ੂ; bindi with the others), but people often mix them up, and some also leave them out.
- Direction: both ways for bindi ↔ tippi. Optionally, one way for leaving the mark out (no mark in the query matches a name with one).
- Examples: ਐਪਾਂ (correct, bindi) mistyped as ਐਪਾੰ (tippi), ਸੰਪਰਕ (Contacts, correct, tippi) mistyped as ਸਂਪਰਕ (bindi).
- Not produced by decomposition. Both are Mn with ccc 0 and are typed as separate characters.

### 5. Subjoined letters with virama ੍ U+0A4D (pairin rara / haha / vava) vs. full letter (nice to have)

- ਪ੍ਰ (ਪ + ੍ + ਰ) is often written as plain ਪਰ, for example ਪ੍ਰੋਗਰਾਮ / ਪਰੋਗਰਾਮ, ਇੰਸਟਾਗ੍ਰਾਮ / ਇੰਸਟਾਗਰਾਮ, ਕ੍ਰੋਮ / ਕਰੋਮ (Chrome).
- Direction: one way. A query without ੍ should match a name that has it (ignore U+0A4D in the name when the query does not have it at that point). Typing order (ਪ, ੍, ਰ) already gives correct prefix matches, so the half-typed state is fine as it is.
- How often: common in loanwords with "pr", "gr", "kr", "tr" clusters, which covers many app names written in Gurmukhi.

### 6. Gurmukhi digits ੦–੯ (U+0A66–U+0A6F) vs. ASCII 0–9 (nice to have, low)

- NFKC does not change them. Both ways would be fine, but app names almost never use Gurmukhi digits, and keyboards type ASCII digits by default.

### 7. Two scripts for Punjabi: Gurmukhi and Shahmukhi (not needed)

- Punjabi is also written in Shahmukhi (an Arabic-based script, mainly in Pakistan). Converting between the two is transliteration, not a character mapping, and Gurmukhi users would not expect it from a launcher.
- Gurmukhi users find most apps by typing their Latin names (WhatsApp, YouTube), which already works.

### Not applicable

Word-position letter forms (Gurmukhi has no final forms), indecomposable look-alike letters of the ø/ł kind, simplified vs. traditional Chinese.

## Effects of the planned decomposition

none

The only Gurmukhi characters with canonical decompositions are the six nukta letters (ਸ਼ ਖ਼ ਗ਼ ਜ਼ ਫ਼ ਲ਼). NFKC already splits them into base + nukta today. The planned rule makes ਸ match ਸ਼, ਜ match ਜ਼, and so on, one way. These are listed as separate letters in the alphabet (the "pair bindi" row), but the nukta is so often left out in real writing that this matching is what users want, not a problem like й/и in Russian. The nearest thing to a concern is ਲ vs. ਲ਼, which are different sounds, but ਲ਼ is rare and is usually written as ਲ anyway.

Vowel signs, bindi, tippi, addak and virama are not produced by decomposition, so the plan leaves them as ordinary characters. Patterns 3–5 above would be separate, opt-in rules.

## Notes

- I am not certain how Gboard's Punjabi layout emits the independent vowels (single code point vs. carrier + sign) in every mode. Some third-party and phonetic keyboards, and text converted from legacy fonts, do produce the carrier + sign form. That is why pattern 1 is "must": the mismatch cannot be seen on screen.
- The app names in Gurmukhi are examples of how labels are typically translated (system apps, Punjabi-localised app labels). Exact spellings vary between vendors, and that variation is the reason for patterns 2–5.
- Bindi/tippi and addak are spelling errors as much as variants. Whether a launcher should be this forgiving is a product decision. I rate them nice to have, not must.
