# Review: Lao (lo)

Reviewed as a native Lao-speaking Android user: `loSubscriptLo`, `zeroWidthCharactersAreIgnored` (the Lao row), `marksTypedAsCharactersMatchAsBefore` (the Lao row). I checked the code points with Python's `unicodedata`. I checked the expected results of the proposed additions with a small Python model of the rules: NFKC, lowercasing, removing U+200B/200C/200D/2060/FEFF, ຼ → ລ, and digits → ASCII. The Kotlin implementation is not in place yet, so I did not run the Kotlin tests.

## Verdict

ok

The existing Lao rows are correct and give the results a Lao user wants. The additions below cover cases that the rules already get right but that no Lao row currently tests.

## Changes

None. Checked rows:

- `("ຄາ" to "ຄຳ") gives null`. U+0E84 U+0EB2 vs U+0E84 U+0EB3. Correct. After NFKC, ຳ is ໍ U+0ECD + າ U+0EB2, and ໍ must stay a plain character: ຄາ ("to be stuck") and ຄຳ ("word, gold") are different words.
- `("ເອົາອອກ" to "ເອົາ​ອອກ") gives EXACT`. U+0EC0 U+0EAD U+0EBB U+0EB2 U+200B U+0EAD U+0EAD U+0E81. Correct and realistic: this exact string, with the zero-width space, is in this app's own `values-lo/strings.xml` ("Remove").
- `("ດາວໂຫລດ" to "ດາວໂຫຼດ") gives EXACT` and the reverse. ຫລ is U+0EAB U+0EA5 and ຫຼ is U+0EAB U+0EBC. Correct, both directions. "ດາວໂຫລດ" (download) is spelled with ຫລ in Google's own Launcher3 Lao strings, and ຫຼ is the standard spelling. Both are real.

## Additions

ZWSP inside a real app label. Prefix and partial matches must span the removed U+200B, not only exact ones. Google's Lao app labels have more than one word with U+200B between them; Calculator is the example here.

```kotlin
("ເຄື່ອງຄິດ" to "ເຄື່ອງ​ຄິດ​ເລກ") gives PREFIX, // lo: zero-width space
("ຄິດເລກ" to "ເຄື່ອງ​ຄິດ​ເລກ") gives PARTIAL, // lo
```

ຼ folding combined with a zero-width space and a prefix match ("home screen", as written in the Launcher3 Lao strings):

```kotlin
("ໜ້າຈໍຫລັກ" to "ໜ້າ​ຈໍ​ຫຼັກ") gives EXACT, // lo
("ຫລວງ" to "ຫຼວງພະບາງ") gives PREFIX, // lo: Luang Prabang
```

ຼ is folded into ລ. It is not a mark that may be left out of the query. ຫາຍ ("disappear") and ຫຼາຍ ("many") are different words:

```kotlin
("ຫາຍ" to "ຫຼາຍ") gives null, // lo
```

ໜ/ໝ vs ຫນ/ຫມ and ຳ vs ໍ+າ are handled by NFKC. My original answer marked these "must, already covered". A test guards against NFKC ever being replaced by NFC. Both forms of ຳ really occur: this app's own Lao strings use ໍ+າ ("ຄໍາສໍາຄັນ"), and the Launcher3 ones use U+0EB3.

```kotlin
("ຫນ້າຈໍ" to "ໜ້າຈໍຫຼັກ") gives PREFIX, // lo: ໜ U+0EDC is ຫ + ນ
("ໝາ" to "ຫມາ") gives EXACT, // lo: ໝ U+0EDD is ຫ + ມ
("ຄໍາ" to "ຄຳ") gives EXACT, // lo: ຳ U+0EB3 is ໍ + າ
("ຄຳ" to "ຄໍາ") gives EXACT, // lo
```

Tone marks stay plain characters ("Camera"; for `marksTypedAsCharactersMatchAsBefore`):

```kotlin
("ກ້ອງ" to "ກ້ອງຖ່າຍຮູບ") gives PREFIX, // lo
("ກອງຖາຍ" to "ກ້ອງຖ່າຍຮູບ") gives null, // lo: tone marks are not left out
```

Lao digits (for `digitsOfEveryScriptAreAscii`):

```kotlin
("໑໒" to "12") gives EXACT, // lo
```

## Notes

- I am not sure of the exact current Lao labels of Calculator ("ເຄື່ອງຄິດເລກ") and Camera ("ກ້ອງຖ່າຍຮູບ"), or whether their labels contain U+200B. The words are real and standard; the U+200B is the pattern Google's Lao translations use. "ໜ້າຈໍຫຼັກ" and "ດາວໂຫລດ" are taken from the repository's Launcher3 strings, with U+200B added as Google writes them.
- My answer listed some nice-to-haves that the rules do not cover: ຣ vs ລ in loanwords, ເເ vs ແ, and a query without the cancellation mark ໌. Leaving them out is fine; none of them is a must for Lao.
- A tone mark and ຳ typed in the wrong order (ນຳ້ instead of ນ້ຳ) still does not match, because NFKC does not reorder them. That is acceptable, as I said in the answer: it is rare. A tone mark typed before ຸ/ູ is reordered by NFKC; for example "ຢູ່" equals "ຢູ່". If you want a guard for it, this row works: `("ຢູ່" to "ຢູ່") gives EXACT`. It is optional.
- The ຼ → ລ fold applied everywhere, not only after ຫ, is fine, as I explained in my answer.
