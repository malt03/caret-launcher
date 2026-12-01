# Review: Malayalam (ml)

Reviewed `mlChillus` and the `// ml` row of `vowelSignsThatSplitIntoVowelSignsStayWhole` in `app/src/test/java/com/malt03/caretlauncher/search/SearchTextTest.kt`. I checked the code points with Python's `unicodedata` (Unicode 16.0).

## Verdict

ok

All five rows give the result a Malayalam user wants. The code points are right:

- ഫോൺ = U+0D2B U+0D4B U+0D7A.
- ഫോണ് = U+0D2B U+0D4B U+0D23 U+0D4D.
- The old form adds U+200D.
- എന്റെ = U+0D0E U+0D28 U+0D4D U+0D31 U+0D46.
- എൻ്റെ = U+0D0E U+0D7B U+0D4D U+0D31 U+0D46.
- കെ = U+0D15 U+0D46.
- കൊ = U+0D15 U+0D4A.

ഫോൺ is the label Android itself uses for the Phone app in Malayalam, and എന്റെ ("my") is a very common word. Keeping ൊ/ോ/ൌ whole is exactly what I asked for.

## Changes

None.

## Additions

For `mlChillus`:

- `("ഫോണ" to "ഫോൺ") gives PREFIX`: the state while typing on a native layout, where ണ has been typed and the virama or chillu has not yet. After the chillu folds to ണ്, this is a plain prefix. It guards against an implementation that maps chillus some other way (for example, to the bare consonant).
- `("കോൺ" to "കോൺടാക്റ്റുകൾ") gives PREFIX`: a chillu in the middle of a name (Contacts) as a prefix.
- `("സന്ദേശങ്ങള്" to "സന്ദേശങ്ങൾ") gives EXACT`: the same fold for ൾ U+0D7E (Messages), a word-final chillu that is a different letter from ൺ.
- `("എന്റെ" to "എന്‍റെ") gives EXACT`: the third encoding of NTA, the pre-5.1 form NA + virama + ZWJ + RRA. Removing zero-width characters should already cover it.
- `("എൻ്റെ" to "എന്റെ") gives EXACT`: the reverse of the existing row. The doubled virama has to collapse on whichever side has the chillu.
- `("എൻ" to "എന്റെ") gives PREFIX`: typing chillu ൻ is how many keyboards start ന്റ.
- `("നെറ്റ്വർക്ക്" to "നെറ്റ്‌വർക്ക്") gives EXACT`: "network". Android's Malayalam strings use ZWNJ here, and nobody types it. The row also contains the chillu ർ.

For the `// ml` part of `vowelSignsThatSplitIntoVowelSignsStayWhole`:

- `("കേ" to "കോഴിക്കോട്") gives null`: ee (േ U+0D47) must not find oo (ോ U+0D4B = U+0D47 U+0D3E). കേ is how you start കേരളം.
- `("കാ" to "കോൺടാക്റ്റുകൾ") gives null`: aa (ാ U+0D3E) must not find oo, even though ോ splits into േ + ാ. If the parts were matched one way at any position, typing കാ for കാൽക്കുലേറ്റർ (Calculator) would bring up Contacts.
- `("ക" to "കൊല്ലം") gives PREFIX`: a bare consonant still finds the consonant with any vowel sign, as a plain prefix.
- `("കൊ" to "കൊല്ലം") gives PREFIX`: some people type ൊ as its two visual parts (െ then ാ). NFKC composes them back into U+0D4A, so this works.

Optional, only if a Malayalam table entry ൌ U+0D4C → ൗ U+0D57 is added (see Notes):

- `("ഡൗൺലോഡുകൾ" to "ഡൌൺലോഡുകൾ") gives EXACT`
- `("ഡൌൺലോഡുകൾ" to "ഡൗൺലോഡുകൾ") gives EXACT`

## Notes

- The au vowel sign: ൌ U+0D4C (= U+0D46 U+0D57) and ൗ U+0D57 alone are two spellings of the same vowel. Today ൗ alone is the usual one (ഡൗൺലോഡ്, കേരള കൗമുദി); older text uses ൌ. Under the current rules ൌ stays whole (correctly: it must not be split), so the two spellings do not find each other. A small two-way table entry (U+0D4C → U+0D57 on both sides) would fix it. This is nice to have, not a must, because au is not a frequent vowel. Mapping ൌ to ൗ is safe: ൗ is only ever used for au.
- Not covered and fine for now: a trailing chillu or anusvara in the query finding the consonant followed by a vowel (`("അവൻ" to "അവനെ")` gives null). This only matters for one keystroke on phonetic keyboards that render as you type.
- Malayalam independent vowels (ഓ U+0D13, ഔ U+0D14, ഈ U+0D08, ഊ U+0D0A) do not decompose, so Malayalam has no case like the Tamil ஔ row.
- I could not run the tests: `Normalizer.kt` does not implement the new rules yet. These rows describe the behavior I expect, not checked output.
