# Nepali (ne)

## Patterns

Background that sets the priorities below: on a Nepali phone most app labels are Latin ("eSewa", "Khalti", "Daraz", "Pathao", "Hamro Patro", "Nagarik App", "Ncell", "Nepal Telecom", "Facebook", "TikTok"). Devanagari labels come mainly from system and Google apps translated into Nepali, for example "सेटिङहरू" (Settings), "क्यामेरा" (Camera), "घडी" (Clock), "क्याल्कुलेटर" (Calculator), "सम्पर्क ठेगानाहरू" (Contacts), "फाइलहरू" (Files), plus the user's own search strings. Search is also incremental, so a user can often stop typing before reaching a letter that is spelled differently. Because of both points, none of the Nepali patterns below is a "must".

### Independent vowel vs अ/ए + vowel sign (आ U+0906 vs अ U+0905 + ा U+093E, and similar)

- Pairs: आ (U+0906) = अ + ा (U+0905 U+093E); ओ (U+0913) = अ + ो (U+0905 U+094B); औ (U+0914) = अ + ौ (U+0905 U+094C); ऐ (U+0910) = ए + े (U+090F U+0947). Unicode says the right-hand sequences should not be used, and they have no normalization mapping, but in many fonts they look exactly like the precomposed vowel.
- Direction: both directions (fold the two-code-point sequence into the single independent vowel on both sides).
- Frequency: low, but real. Some Nepali keyboards and legacy-font (Preeti/Kantipur) converters produce "अा" for "आ", and some users type अ then the ा key because the result looks right. The user then cannot see why "आमा" does not find "अामा".
- Real examples: names starting with these vowels, e.g. "ओके" style loanwords, "आफ्नो …", "औषधि …" (pharmacy apps), and user search strings.
- Need: nice to have. Cheap to add (four fixed pairs) and never harmful.

### ZERO WIDTH JOINER / NON-JOINER (U+200D / U+200C) inside conjuncts

- Pattern: "क्‍ष" (क ् ZWJ ष) or "क्‌ष" (with ZWNJ) vs "क्ष"; "द्‍ध" vs "द्ध". ZWJ/ZWNJ only change how a conjunct is drawn (half form or visible halant). NFKC keeps them.
- Direction: both directions (ignore U+200C and U+200D on both sides).
- Frequency: low. They appear in text converted from legacy fonts and in text typed on some desktop Nepali layouts; on Android keyboards a user rarely types them. Invisible characters make a miss very hard to understand, though.
- Real examples: none known in actual app labels; more likely in user search strings pasted from elsewhere.
- Need: nice to have.

### Devanagari digits vs ASCII digits (० U+0966 … ९ U+096F vs 0 … 9)

- Direction: both directions (०↔0 … ९↔9). NFKC does not map them.
- Frequency: low for app search. The Nepali keyboard layouts on Android put Devanagari digits on the number row, so a user typing in Devanagari mode gets "१" not "1". App labels almost always use ASCII digits.
- Real examples: names with digits such as "1Password", "7-Eleven"-style names, or a user's own search string like "२०८१ पात्रो" (a calendar year). Uncommon.
- Need: nice to have.

### Similar-sounding letters and spelling variation

Nepali spelling is notoriously unstable in everyday writing, and transliterated loanwords (which is what most translated app labels are) are spelled inconsistently. The common confusions are:

- श U+0936 / ष U+0937 / स U+0938 (all pronounced the same)
- ि U+093F / ी U+0940, इ U+0907 / ई U+0908 (short/long i); ु U+0941 / ू U+0942, उ U+0909 / ऊ U+090A (short/long u)
- ब U+092C / व U+0935
- ँ U+0901 (chandrabindu) / ं U+0902 (anusvara), and both often omitted
- anusvara vs nasal consonant + halant: "हिंदी" / "हिन्दी", "पंडित" / "पण्डित", and ङ vs ंग in loanwords: "सेटिङ" / "सेटिंग"
- ऋ / रि, कृ / क्रि: "ऋषि" / "रिषि", "कृषि" / "क्रिषि"
- ज्ञ / ग्य (ज्ञ is pronounced "gya" in Nepali): "ज्ञान" / "ग्यान"
- ए / ये after a vowel (old vs new standard spelling): "गए" / "गये"
- word-final halant written or omitted: "विद्वान्" / "विद्वान"

- Direction: would have to be both directions, except "omitted chandrabindu/anusvara", which fits the planned one-way rule (query without the mark finds the name with it).
- Frequency: high in general writing, but low for app search, because few app labels are in Devanagari and prefix search usually lets the user stop before the variant letter ("सेटि" already finds "सेटिङहरू").
- Real examples: Settings label "सेटिङहरू" while a user types "सेटिंग…"; "क्याल्कुलेटर" while a user types "क्यालकुलेटर" (no halant).
- Need: not needed. These are spelling-level fuzzy matches; folding श/ष/स or ि/ी would merge genuinely different words and produce many false hits. The one candidate worth considering is a one-way loosening for ँ/ं (query without the mark matches a name with it), but it is optional.

### Romanized Nepali vs Devanagari (two scripts for one language)

- Direction: both directions in principle, but not a character mapping.
- Frequency: very common. Many Nepali users type Nepali in Latin letters ("hamro patro", "khalti", "nagarik") and many apps carry Latin names; conversely a user with a Devanagari keyboard may type "खल्ती" for "Khalti".
- Need: not needed as normalization. Romanization is not one-to-one ("Hamro" is "हाम्रो", with ्र and a vowel not written in Latin). The user-registered search strings cover this case.

### Intermediate states while typing

- Typing on Devanagari keyboards (inscript-style and Nepali traditional layouts) is in Unicode logical order: consonant, then halant, then the next consonant ("क" → "क्" → "क्ष"), consonant then vowel sign ("क" → "कि"; ि is drawn on the left but stored after the consonant). Every intermediate state is therefore a code-point prefix of the finished text, so prefix matching already works. Nothing to add.

## Effects of the planned decomposition

none

The only Devanagari letters with a canonical decomposition are the nukta letters: ऩ U+0929, ऱ U+0931, ऴ U+0934 and क़ ख़ ग़ ज़ ड़ ढ़ फ़ य़ (U+0958–U+095F), each = base letter + nukta U+093C. Standard Nepali does not use the nukta; nukta forms come from Hindi-influenced spellings of loanwords ("फ़ोन", "ज़ूम"). Letting "फ" find "फ़ोन" and "ज" find "ज़ूम" is exactly what a Nepali user wants. A nukta query still only finding nukta text is also fine.

## Notes

- Nukta consistency: U+0958–U+095F are composition exclusions, so NFKC already turns them into base + U+093C, while U+0929/U+0931/U+0934 are recomposed by NFKC. Keyboards insert the nukta as a separate key press. As long as both the query and the name are decomposed the same way before comparison, a user-typed "फ + ़" and a precomposed U+095E behave the same. Worth a unit test.
- I am not sure how the Gboard Nepali transliteration mode (type Latin, get Devanagari) reports its composing text to the app. If the field holds the Latin letters while composing and only switches to Devanagari on commit, a search result would flicker between scripts. I could not confirm this behaviour, so I did not list it as a pattern.
- The Android Nepali labels quoted above ("सेटिङहरू", "सम्पर्क ठेगानाहरू", "फाइलहरू", etc.) are from memory of AOSP/Google translations; exact wording may vary by device maker and version.
- A one-way loosening for chandrabindu/anusvara is the only spelling variation I would consider, and only if the mechanism for "unmarked query finds marked name" can be extended cheaply to typed (non-decomposed) marks. I would not extend it to vowel signs or halant; those change the word.
- Legacy visual-order typing (typing ि before the consonant, as with Preeti-era habits) is not produced by Android Unicode keyboards, so I left it out.
