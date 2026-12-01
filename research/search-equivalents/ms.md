# Malay (Bahasa Malaysia)

Malay is written today in Rumi (Latin script), with plain ASCII letters and no diacritics. Almost every Android app name a Malaysian user sees is in Rumi or English (Maybank2u, MySejahtera, Touch 'n Go eWallet, Grab, Shopee, Lazada, MyEG, Kamus Dewan). Jawi (Arabic-based script) is the second script for Malay, but people use it on signs, in religious material and in school. It is rare in app names on the home screen. The pairs below are almost all about Jawi.

## Patterns

### 1. Jawi kaf: ک (U+06A9 KEHEH) ↔ ك (U+0643 ARABIC KAF)

- Direction: both ways.
- How common: common in Jawi text. Malaysian Jawi (the DBP spelling) normally writes kaf as ک (U+06A9). Arabic keyboards and many fonts and sources use ك (U+0643). A user on Gboard's Jawi or Arabic layout may type one while the app name has the other. The two look almost the same in the middle of a word.
- Example: "کداي" / "كداي" (kedai), "کامڤوڠ" / "كامڤوڠ" (kampung). Jawi labels show up only on a few Islamic or Jawi-learning apps, so this rarely matters in practice.
- Level: nice to have.

### 2. Jawi ya: ي (U+064A ARABIC YEH) ↔ ی (U+06CC FARSI YEH) ↔ ى (U+0649 ALEF MAKSURA)

- Direction: both ways between U+064A and U+06CC. ى (U+0649) at the end of a word is also often used for the same sound in mixed sources, so it is reasonable to treat all three as one letter.
- How common: common in Jawi text that comes from different keyboards or fonts. The dotless final forms look the same as the dotted ones in some fonts, so the user cannot tell which one is in the name.
- Example: "جاوي" (Jawi) written as "جاوی".
- Level: nice to have.

### 3. Jawi ga: ݢ (U+0762 KEHEH WITH DOT ABOVE) ↔ ڬ (U+06AC KAF WITH DOT ABOVE)

- Direction: both ways.
- How common: occasional. Malaysian Jawi uses ݢ (U+0762) for "g". Older text and fonts, and many sources made before U+0762 was added to Unicode, use ڬ (U+06AC). They are the same letter to a Malay reader.
- Example: "ڤڠݢونا" / "ڤڠڬونا" (pengguna), "بڠݢا" / "بڠڬا" (bangga).
- Level: nice to have.

### 4. Jawi va: ۏ (U+06CF WAW WITH DOT ABOVE) ↔ ۋ (U+06CB VE)

- Direction: both ways.
- How common: rare. ۏ is the Malaysian form; ۋ is sometimes used for the same sound because it is more widely supported.
- Example: "ۏيديو" / "ۋيديو" (video).
- Level: not needed (rare in app names), but cheap to add with the other Jawi pairs.

### 5. Rumi ↔ Jawi (two scripts for the same language)

- Direction: would be both ways, but this is transliteration, not a character mapping. It cannot be done character by character (Jawi does not write most vowels, and the spelling is not one-to-one).
- How common: almost no app has only a Jawi name; users type in Rumi.
- Level: not needed.

### 6. Arabic-Indic digits ٠–٩ (U+0660–U+0669) and ۰–۹ (U+06F0–U+06F9) ↔ 0–9

- Direction: both ways would be fine, but users nearly always type 0–9.
- How common: Malaysian Jawi text normally uses 0–9. Arabic-Indic digits appear only in some religious material.
- Level: not needed for Malay (may matter more for Arabic, Persian or Urdu).

No other categories apply. Rumi has no position-dependent letters, no undecomposed special letters, no simplified/traditional split, and the Malay keyboard has no composing state. Jawi contextual shapes (initial, medial, final) are produced by the renderer from one code point, and the presentation-form code points (U+FB50–U+FDFF, U+FE70–U+FEFF) are already folded by NFKC. Old Malay spellings (pre-1972 "ch" for "c", "dj" for "j", as in "Chempaka" or "Djohor") are spelling variants, not character pairs; they live on in names and are best left to the user's own search strings.

## Effects of the planned decomposition

none

Rumi Malay has no diacritics in normal writing, so nothing a Malay user types gets wrongly matched. In Jawi, NFD splits أ (U+0623), إ (U+0625), ؤ (U+0624) and ئ (U+0626) into a base letter plus a hamza mark (U+0654 or U+0655). With the one-way rule, typing ا, و or ي will match a name with أ, ؤ or ئ. For a Malay reader this is welcome rather than a problem, because hamza seats are often left out or used inconsistently in Jawi. Typing أ will still not match a plain ا, which is also fine. آ (U+0622, alef with madda) likewise matches plain ا, which is acceptable.

## Notes

- I am not sure which code points Gboard's Jawi layout (if present on a given device) outputs for kaf, ya and ga. If it outputs the same code points that app names usually use, patterns 1 to 3 matter even less. They mostly matter when the name comes from one source and the user types on an Arabic layout.
- Patterns 1 and 2 are general Arabic-script issues (they also affect Persian, Urdu and others). It may make more sense to decide them for all Arabic-script languages together than for Malay alone.
- The occasional dictionary spelling with é (e taling, e.g. "pérak" for the metal versus "Perak" the state) is not used in app names. If it ever appears, the planned one-way rule (e matches é) is exactly what a Malay user would want.
