# Telugu (te)

Answered as a native Telugu speaker who uses Android.

Background that matters for everything below: in the Telugu block (U+0C00–U+0C7F) the only
character with a canonical decomposition is ై U+0C48 VOWEL SIGN AI = ె U+0C46 VOWEL SIGN E +
ౖ U+0C56 AI LENGTH MARK (Unicode 16.0 data). NFKC leaves it composed, and NFD splits it. The other
combining-class marks are the nukta U+0C3C (ccc 7, no precomposed letters use it), the virama U+0C4D
(ccc 9) and the length mark U+0C55 (ccc 84), none of which comes out of a decomposition of a modern
letter. Most apps on a Telugu-language phone still show English (Latin) names; Telugu-script names
are mostly the system and Google apps plus some local news, devotional, government and OTT apps.

## Patterns

### 1. Zero width non-joiner / joiner (U+200C, U+200D) inside words

- Characters: ZWNJ U+200C (and, rarely, ZWJ U+200D) placed after a virama ్ U+0C4D to stop the
  following consonant from becoming a subscript (vattu). Google's Telugu localization uses this
  pattern for almost every English loanword that ends in a consonant plus a Telugu suffix:
  "సెట్టింగ్‌లు" = సెట్టింగ్ + U+200C + లు (Settings), "నెట్‌వర్క్", "పాస్‌వర్డ్", "అన్‌లాక్",
  "ఇన్‌కమింగ్", "ఫైల్‌లు", "అలర్ట్‌లు", "మెసేజ్‌లు". In the Android 16 framework's
  `values-te/strings.xml`, 1154 of 2503 strings contain U+200C; a few contain U+200D or both
  ("కంటెంట్‍ను", "ల్యాండ్‍స్కేప్").
- Direction: both ways (ignore U+200C and U+200D on both sides).
- Frequency: very common in labels, almost never in typed queries. On the Gboard Telugu layout a user
  types సెట్టింగ్ then ల and gets the conjunct "సెట్టింగ్లు" (గ్ల), not "సెట్టింగ్‌లు". The two look
  different on screen, but the user does not know an invisible character is the difference. The
  query matches up to "సెట్టింగ్" and then suddenly stops matching when the next letter is typed.
  NFKC keeps both characters, so today they are compared as real characters.
- Examples: "సెట్టింగ్‌లు" (Settings), "కాంటాక్ట్‌లు" (Contacts), "మెసేజ్‌లు" (Messages),
  "ఫైల్‌లు" (Files), "డౌన్‌లోడ్‌లు" (Downloads), and any app or shortcut name built the same way.
- Level: **must** (cheap, no downside, and it is the commonest reason a correctly spelled Telugu
  query would fail).

### 2. Anusvara ం (U+0C02) and nasal consonant + virama (న్, మ్, ణ్, ఙ్, ఞ్) before a consonant

- Characters: ం U+0C02 versus న U+0C28 / మ U+0C2E / ణ U+0C23 / ఙ U+0C19 / ఞ U+0C1E followed by
  ్ U+0C4D.
- Direction: both ways. This is a sequence-level mapping, and which nasal is "right" depends on the
  next consonant; ం ↔ న్ and ం ↔ మ్ cover nearly all real cases.
- Frequency: common in loanwords and Sanskrit words. Native Telugu spelling prefers ం
  ("సంగీతం", "హిందీ"), but localizations often write న్ (with ZWNJ) in English loanwords
  ("ఇన్‌కమింగ్", "అన్‌లాక్"), and users write either: "ఇంకమింగ్" / "ఇన్‌కమింగ్",
  "హిందీ" / "హిన్దీ", "ఇంగ్లీష్" / "ఇన్గ్లీష్", "బ్యాంక్" / "బ్యాన్క్".
- Level: nice to have (low). Real, but context-dependent and not a character mapping.

### 3. Telugu digits ౦–౯ (U+0C66–U+0C6F) and ASCII digits 0–9

- Direction: both ways.
- Frequency: rare. Telugu digits are almost never used in app names or everyday typing; Gboard's
  Telugu layout gives ASCII digits by default. Telugu zero ౦ also looks like anusvara ం, which makes
  people avoid it.
- Examples: "99acres", "Dream11", "1mg" (none of them is written with Telugu digits in practice).
- Level: nice to have (only if a generic "all Nd digits → ASCII" rule is added for other languages
  anyway).

### 4. Telugu typed in Latin letters versus Telugu-script labels

- Direction: n/a. This is transliteration, not a character mapping.
- Frequency: extremely common. Many Telugu speakers type in Latin script even with the phone set to
  Telugu, while system labels are in Telugu script ("కెమెరా", "గడియారం", "సెట్టింగ్‌లు", "ఫోన్").
  Typing "camera" or "gadiyaram" then finds nothing.
- Level: not needed as a normalization rule (romanization is irregular: "gadiyaram", "gadiyaaram",
  "ghadiyaram"). User-registered search text covers it; matching the English label alongside the
  localized one would help most, but that is outside this question.

### 5. Spelling variation in loanwords (short/long vowels, ృ vs రి/రు, ఱ vs ర, ఁ)

- Pairs: ొ U+0C4A / ో U+0C4B, ె U+0C46 / ే U+0C47, ి U+0C3F / ీ U+0C40, ు U+0C41 / ూ U+0C42;
  ృ U+0C43 vs ్రి / రు ("కృష్ణ" / "క్రిష్ణ", "ఋషి" / "రుషి"); archaic ఱ U+0C31 vs ర U+0C30;
  archaic arasunna ఁ U+0C01 (dropped in modern writing).
- Direction: would be both ways (for ఁ, query without it → name with it).
- Frequency: short/long confusion in loanwords is common ("ఫోటో" / "ఫొటో", "వీడియో" / "విడియో",
  "యూట్యూబ్" / "యుట్యూబ్"); ృ vs రి is common in names; ఱ and ఁ are rare in modern text and
  essentially absent from app names.
- Level: not needed. Short and long e/o are contrastive in native Telugu words, so folding them as a
  normalization would add noise. These belong to fuzzy matching, if anywhere.

Not applicable to Telugu: two scripts for the same language (other than Latin romanization above),
position-dependent letter forms (vattulu and gunintalu are rendering, not separate code points),
simplified/traditional Chinese.

## Effects of the planned decomposition

One unwanted effect: ై U+0C48 decomposes to ె U+0C46 + ౖ U+0C56, and ౖ is a combining mark
(Mn, ccc 91). With the planned one-way leniency, a query with ె (short "e") would then also match
names with ై ("ai"), because ె looks like the "base" and ౖ like an optional mark.

- Examples: "మె" (as in "మెసేజ్‌లు") would also match "మైక్రోసాఫ్ట్" (Microsoft), "మైంత్రా" (Myntra);
  "ఫె" would match "ఫైల్‌లు" / "ఫైర్‌ఫాక్స్"; "వె" would match "వైఫై"; "కె" ("కెమెరా") would match
  "కైలాసం".
- Why it is wrong: ె and ై are different vowels (e vs ai), each with its own key on every Telugu
  keyboard, and no Telugu user thinks of ై as "ె with a mark". It is the same kind of problem as
  Russian и / й, though milder because it only adds results and never hides one. The reverse
  direction is fine: typing ై still requires ై in the name.
- Suggestion: do not apply the leniency to U+0C56 (treat ై as one letter), or more generally exclude
  marks that come from Indic two-part vowel signs. The same situation exists in Kannada (ೀ ೇ ೈ ೊ ೋ
  decompose into another vowel sign plus U+0CD5 / U+0CD6 / U+0CC2), Malayalam (ൊ ോ ൌ), Tamil
  (ொ ோ ௌ), Bengali/Assamese (ো ৌ) and Odia (ୈ ୋ ୌ).

## Notes

- I checked the Android 16 framework strings (`platforms/android-36/data/res/values-te/strings.xml`
  in the SDK) for ZWNJ/ZWJ and for ై; launcher-visible app labels come from the system apps
  themselves, which I did not inspect, so the label examples ("సెట్టింగ్‌లు", "కాంటాక్ట్‌లు",
  "మెసేజ్‌లు") are typical Google Telugu spellings rather than verified labels. Labels also vary by OEM.
- I am not sure whether Gboard's Telugu layout offers a ZWNJ key or inserts ZWNJ automatically. Even
  if it does, most users would not use it, so stripping ZWNJ/ZWJ is still worthwhile.
- With the native Telugu layout, half-typed states (consonant alone before its vowel sign, consonant +
  virama before a conjunct) are already code-point prefixes of the finished text, so prefix matching
  handles them. The exception is the ZWNJ case in Pattern 1. With the Gboard transliteration layout
  ("తెలుగు (abc → అ)"), the half-typed state is Latin composing text that changes into Telugu; this
  only matters if the launcher searches the composing text.
- NFKC already composes the typed sequence ె + ౖ (U+0C46 U+0C56) into ై, so a canonical-equivalent
  spelling of ై is already handled today.
- Kannada script looks very similar but is a different language and locale; not relevant here.
