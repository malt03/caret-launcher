# Kannada (kn)

Answered as a native Kannada-speaking Android user.

Background that matters for everything below: unlike most Indic scripts, Kannada **does** have
canonical decompositions (Unicode 16.0, checked with Python's `unicodedata`). Five two-part vowel
signs decompose, and the "base" of each is itself a vowel sign, not a letter:

| char | name | NFD |
|---|---|---|
| ೀ U+0CC0 | VOWEL SIGN II | ಿ U+0CBF (Mn, ccc 0) + ೕ U+0CD5 LENGTH MARK (Mc, ccc 0) |
| ೇ U+0CC7 | VOWEL SIGN EE | ೆ U+0CC6 (Mn, ccc 0) + ೕ U+0CD5 (Mc, ccc 0) |
| ೈ U+0CC8 | VOWEL SIGN AI | ೆ U+0CC6 + ೖ U+0CD6 AI LENGTH MARK (Mc, ccc 0) |
| ೊ U+0CCA | VOWEL SIGN O | ೆ U+0CC6 + ೂ U+0CC2 VOWEL SIGN UU (Mc, ccc 0) |
| ೋ U+0CCB | VOWEL SIGN OO | ೆ U+0CC6 + ೂ U+0CC2 + ೕ U+0CD5 |

NFKC (step 1 of the current normalization) recomposes all of these, so text that was stored in
decomposed form (old fonts / converters typing ೆ + ೂ for ೊ) already matches today. No other
Kannada character decomposes; the nukta ಼ U+0CBC (ccc 7) and virama ್ U+0CCD (ccc 9) are always
separate code points. See "Effects of the planned decomposition" for why this matters.

Also: with the device in Kannada, most third-party apps still show English (Latin) names
(WhatsApp, PhonePe, Instagram...). Kannada-script names are mainly the system / Google apps
(ಫೋನ್, ಸಂದೇಶಗಳು, ಸಂಪರ್ಕಗಳು, ಕ್ಯಾಮರಾ, ಗ್ಯಾಲರಿ, ಸೆಟ್ಟಿಂಗ್‌ಗಳು, ಫೈಲ್‌ಗಳು, ಗಡಿಯಾರ, ಕ್ಯಾಲೆಂಡರ್)
and some government / news / bank apps.

## Patterns

### 1. ZWNJ / ZWJ inside words

- U+200C ZERO WIDTH NON-JOINER, U+200D ZERO WIDTH JOINER
- Direction: ignore them on both sides (strip before comparing).
- Frequency: common in system strings. Kannada localizations put ZWNJ between an English
  loanword ending in ್ and a Kannada suffix, so that the suffix is not stacked as a conjunct:
  ಸೆಟ್ಟಿಂಗ್‌ಗಳು (Settings = ಸೆಟ್ಟಿಂಗ್ + ZWNJ + ಗಳು), ಫೈಲ್‌ಗಳು (Files), ಆ್ಯಪ್‌ಗಳು (Apps),
  ಫೇಸ್‌ಬುಕ್, ಇನ್‌ಸ್ಟಾಗ್ರಾಮ್. A user typing on Gboard normally types ಸೆಟ್ಟಿಂಗ್ಗಳು / ಫೈಲ್ಗಳು
  without ZWNJ (it is invisible and I don't think the stock Kannada layout has an easy key for it),
  so the search fails as soon as the query passes the ZWNJ position. ZWJ appears in the older way of
  writing a visible ರ್ before a consonant (ಧರ‍್ಮ = ರ + ZWJ + ್ + ಮ, vs the normal arkavattu ಧರ್ಮ).
- Level: **must** (invisible, cheap, no downside)

### 2. Short vs long vowels in loanwords

- Vowel signs: ಿ U+0CBF ↔ ೀ U+0CC0, ು U+0CC1 ↔ ೂ U+0CC2, ೆ U+0CC6 ↔ ೇ U+0CC7, ೊ U+0CCA ↔ ೋ U+0CCB
- Independent vowels: ಇ U+0C87 ↔ ಈ U+0C88, ಉ U+0C89 ↔ ಊ U+0C8A, ಎ U+0C8E ↔ ಏ U+0C8F,
  ಒ U+0C92 ↔ ಓ U+0C93
- Direction: both directions. For English loanwords there is no "right" spelling the user can be
  expected to know, and variation goes both ways.
- Frequency: very common in loanwords (which is what most Kannada app names are):
  ಫೋಟೋ / ಫೋಟೊ (Photos: ಫೋಟೋಗಳು), ವೀಡಿಯೊ / ವಿಡಿಯೋ / ವೀಡಿಯೋ (Video), ಯೂಟ್ಯೂಬ್ / ಯುಟ್ಯೂಬ್
  (YouTube), ಮ್ಯೂಸಿಕ್ / ಮ್ಯುಸಿಕ್ (Music), ಮೆಸೇಜ್ / ಮೆಸೆಜ್ (Messages), ಏರ್‌ಟೆಲ್ / ಎರ್‌ಟೆಲ್ (Airtel),
  ಓಲಾ / ಒಲಾ (Ola). In native Kannada words length is distinctive (ಕಿರು / ಕೀರು), but in a launcher
  with a few hundred app names a few extra matches would not bother anyone.
- Level: **nice to have**. Note that the planned decomposition accidentally gives a partial,
  one-way version of this (ಿ→ೀ, ೆ→ೇ, ೊ→ೋ but not ು→ೂ and not the independent vowels) plus wrong
  extra matches; see the next section. If this is wanted, it should be an explicit table, not a
  side effect of NFD.

### 3. Anusvara vs nasal consonant + virama

- ಂ U+0C82 ↔ ನ್ (U+0CA8 U+0CCD), ಮ್ (U+0CAE U+0CCD), ಣ್ (U+0CA3 U+0CCD), ಙ್ (U+0C99 U+0CCD),
  ಞ್ (U+0C9E U+0CCD) before a consonant
- Direction: both directions (sequence-level; which nasal depends on the following consonant).
- Frequency: fairly common in loanwords: ಇಂಟರ್ನೆಟ್ / ಇನ್ಟರ್ನೆಟ್, ಇನ್‌ಸ್ಟಾಗ್ರಾಮ್ / ಇಂಸ್ಟಾಗ್ರಾಮ್
  (Instagram), ಕ್ಯಾಲೆಂಡರ್ / ಕ್ಯಾಲೆನ್ಡರ್ (Calendar), ಹಿಂದಿ / ಹಿನ್ದಿ. Modern Kannada prefers ಂ
  before a consonant, but English-derived words written with ನ್ are frequent.
- Level: **nice to have** (lower priority than 1 and 2)

### 4. Kannada digits vs ASCII digits

- ೦–೯ U+0CE6–U+0CEF ↔ 0–9 (NFKC does not map them)
- Direction: both directions.
- Frequency: rare. Kannada digits are used in some government / newspaper contexts and can be
  enabled on some keyboards; app names almost always use ASCII digits (ಕನ್ನಡ ಪಂಚಾಂಗ ೨೦೨೬-style
  names exist but are uncommon).
- Level: **nice to have** (low priority)

### 5. Nukta

- consonant + ಼ U+0CBC (ಫ಼ for "f", ಜ಼ for "z") vs the same consonant without nukta
- Direction: one way: input without nukta finds names with nukta.
- Frequency: rare. Kannada normally writes ಫ / ಜ for f / z (ಫೋನ್, not ಫ಼ೋನ್); nukta shows up only
  in some careful or Hindi/Urdu-influenced text. Since the nukta is already a separate code point
  (no precomposed Kannada nukta letters), the planned decomposition rule does not cover it.
- Level: **nice to have** (low priority)

### 6. Trailing virama while typing with an inline transliteration keyboard

- query ending in consonant + ್ U+0CCD vs the same consonant followed by a vowel sign / another
  consonant in the target
- Direction: one way, only at the end of the query: a final C + ್ in the query should also match
  C + anything.
- Frequency: depends on the keyboard. Third-party Kannada keyboards popular in Karnataka that
  transliterate inline (e.g. typing "kyamara" letter by letter) show each consonant with a virama
  until the vowel is typed: ಕ್ → ಕ್ಯ → ಕ್ಯಾ → ಕ್ಯಾಮ್ → ಕ್ಯಾಮ → ಕ್ಯಾಮರ್ → ... At ಕ್ಯಾಮ್ and ಕ್ಯಾಮರ್ the
  query is not a prefix of ಕ್ಯಾಮರಾ (Camera), so the result list would blink empty on every other
  keystroke. With the stock Gboard native layout this does not happen (see Notes).
- Level: **nice to have**

### Considered and not wanted

- Two scripts for one language: Kannada written in Latin ("Kanglish") is common in chat, and
  people may type ವಾಟ್ಸಾಪ್ to find WhatsApp, but both are transliteration, not character
  equivalence; user-registered search texts cover them. **not needed**
- Position-dependent letter forms: none. Conjuncts (ಒತ್ತಕ್ಷರ), arkavattu and the like are font
  rendering of the same code points. **not needed**
- Archaic letters ಱ U+0CB1 / ೞ U+0CDE vs ರ / ಳ: not used in app names. **not needed**
- ಋ / ೃ U+0C8B / U+0CC3 vs ರು (ಕೃಷಿ / ಕ್ರುಷಿ): a real spelling error people make, but it is a
  sequence-level fuzzy match and ೃ is rare in app names. **not needed**
- Look-alike / sound-alike letters (ಲ / ಳ, ನ / ಣ, ಶ / ಷ / ಸ, ಅ / ಹ): genuinely different letters;
  folding them would give wrong matches. **not needed**
- Loanword "æ" spellings (ಆ್ಯಪ್ / ಆಪ್, ಕ್ಯಾಮರಾ / ಕ್ಯಾಮೆರಾ / ಕೆಮರಾ, ಬ್ಯಾಂಕ್ / ಬೇಂಕ್): whole-syllable
  variation that a character mapping cannot express safely. **not needed** (user search texts)
- Simplified / traditional Chinese: does not apply.
- Native Gboard layout intermediate states: input is in logical order (consonant, then vowel sign
  or virama), so every intermediate state is a prefix of the final text (ಕ → ಕ್ → ಕ್ಷ, ಕ → ಕೊ).
  Two-part signs like ೊ are entered as one key / one code point. **not needed**

## Effects of the planned decomposition

Yes, there is a problem, and it is specific to Kannada (and other Brahmic scripts with two-part
vowel signs). If the implementation treats "first code point of the NFD = base, the rest = loose
marks", the five Kannada vowel signs above become:

- ೀ = base ಿ + mark ೕ
- ೇ = base ೆ + mark ೕ
- ೈ = base ೆ + mark ೖ
- ೊ = base ೆ + mark ೂ
- ೋ = base ೆ + marks ೂ ೕ

Consequences:

1. **ೆ (e) matches ೈ (ai), ೊ (o) and ೋ (oo).** These are different vowels, exactly like the
   Russian и / й case, but worse because the input ೆ is not even a "plain" version of ೊ — the
   visual resemblance is just how the glyph is drawn. Examples with real Kannada app names:
   query ಫೆ (intending ಫೇಸ್‌ಬುಕ್ / Facebook) also matches ಫೋನ್ (Phone), ಫೋಟೋಗಳು (Photos) and
   ಫೈಲ್‌ಗಳು (Files); query ಮೆ (ಮೆಸೇಜ್‌ಗಳು / Messages) also matches ಮೊಬೈಲ್ (any "Mobile ..."
   bank or recharge app) and ಮೈ...; query ರೆ (ರೆಕಾರ್ಡರ್ / Recorder) also matches ರೋಮಿಂಗ್, ರೈಲು
   (railway apps). Since matching is also partial, every ೆ in the query widens over every
   ೈ/ೊ/ೋ in every name. I would find this confusing ("why does ಫೆ show Phone?").
2. ಿ → ೀ, ೆ → ೇ, ೊ → ೋ (short to long, one way) would become loose. This alone is harmless or even
   helpful (pattern 2), but it is inconsistent: ು → ೂ and ಇ → ಈ etc. would stay strict, because
   those do not decompose.
3. Depending on how "a marked character matches only the same mark" is implemented: if the input's
   marks only need to be a subset of the target's, then ೇ (marks {ೕ}) would match ೋ (marks
   {ೂ, ೕ}), and ೊ would match ೋ. ee → oo would be wrong.

Recommendation: do not apply the loose-mark rule when the NFD base is itself a combining mark
(gc M*), or equivalently only loosen split-off marks with a non-zero canonical combining class.
Either rule keeps Latin accents (ccc 230), Japanese dakuten (U+3099, ccc 8) and the Devanagari
nukta (ccc 7, base is a letter) working, and excludes the Kannada signs (base ಿ/ೆ are Mn, marks
are ccc 0). The same issue exists in Bengali (ো, ৌ), Oriya, Tamil (ொ, ோ, ௌ), Telugu (ై),
Malayalam (ൊ, ോ, ൌ) and Sinhala; the "base is a mark" rule covers all of them (59 code points in
Unicode 16.0, all Brahmic vowel signs, Tibetan subjoined letters and U+0344). If short/long folding
is wanted for Kannada, add it explicitly as pattern 2.

## Notes

- The Android/Google Kannada strings I cite (ಸೆಟ್ಟಿಂಗ್‌ಗಳು, ಫೈಲ್‌ಗಳು, ಫೋಟೋಗಳು, ಕ್ಯಾಮರಾ,
  ಸಂದೇಶಗಳು / ಮೆಸೇಜ್‌ಗಳು) are from memory and may differ by Android version / OEM; the exact
  presence of ZWNJ in each string should be checked against the real resources before relying on
  a specific example. The point is that ZWNJ before plural ಗಳು is the standard Google style.
- I am not sure whether the stock Gboard Kannada layout offers a ZWNJ key; even if it does, users
  rarely use it.
- Gboard's Kannada transliteration mode (abc → ಕನ್ನಡ), as far as I know, keeps the Latin letters
  as composing text and replaces them with Kannada only on commit, so the launcher sees Latin
  while typing; pattern 6 is about third-party keyboards that convert inline. I did not verify
  either keyboard's exact behavior.
- Pattern 2 also makes ಇ/ಈ etc. tie at the exact-match rank; acceptable for a launcher in my view,
  but it is a judgment call, and patterns 2 and 3 often combine in one word (ವೀಡಿಯೊ / ವಿಡಿಯೋ), so
  any folding should be per character, not per word.
- Whether point 2 of the decomposition effects (short → long only for i/e/o) is "bad" is
  debatable; I would rather have no folding than inconsistent folding, but it would not hurt much.
