# Review: Thai (th)

Reviewed: `marksTypedAsCharactersMatchAsBefore` (the Thai rows) and `digitsOfEveryScriptAreAscii` (the `th` row). No other rows in the file are marked `th`.

## Verdict

ok

All five Thai rows and the Thai digit row give what a Thai user wants under the stated rules, and the code points are right (checked with Python's `unicodedata`):

- `("ไ" to "ไทย") gives PREFIX`: U+0E44 / U+0E44 U+0E17 U+0E22. A leading vowel is stored first (visual order), so typing it first is a real prefix. Correct.
- `("ท" to "ท่า") gives PREFIX`: U+0E17 / U+0E17 U+0E48 U+0E32. Plain prefix. Correct.
- `("ท่" to "ทา") gives null`: U+0E17 U+0E48 / U+0E17 U+0E32. A typed tone mark must not be dropped (`ท่า` and `ทา` are different words). Correct.
- `("กน" to "กิน") gives null`: U+0E01 U+0E19 / U+0E01 U+0E34 U+0E19. SARA I (U+0E34, Mn, ccc 0, no decomposition) stays a plain character, so the vowel is not skippable. This is the most important Thai row. Correct.
- `("ทา" to "ทำ") gives null`: U+0E17 U+0E32 / U+0E17 U+0E33. NFKC turns SARA AM into U+0E4D U+0E32 (a *compatibility* decomposition), and NIKHAHIT must not be treated as a mark split off a letter. `ทา` ("to paint") and `ทำ` ("to do") are different words. Correct, and it guards exactly the risk I raised in my answer.
- `("๑" to "1") gives EXACT`: U+0E51 THAI DIGIT ONE. Correct.

The rules drop the "nice to have" Thai items from my answer (tone marks left out one way, reordering an above vowel and a tone mark, `เเ` for `แ`). That is acceptable; none of them was a must, and the current behavior (plain characters) is never wrong, only stricter.

## Changes

none

## Additions

```kotlin
("ทา" to "ท่า") gives null, // th: tone marks are plain characters, not left out one way
```
Documents the decision that Thai tone marks are not relaxed like accents (the mirror of the existing `("ท่" to "ทา") gives null`). If the tone-mark rule from my answer is adopted later, this row flips to `PREFIX` and makes the change visible.

```kotlin
("น้ํา" to "น้ำ") gives EXACT, // th: SARA AM written as NIKHAHIT + SARA AA
("ทำ" to "ทํางาน") gives PREFIX, // th: and the other way round (the query has U+0E33)
```
`ำ` (U+0E33) and `ํา` (U+0E4D U+0E32) look the same and both occur in text; NFKC already unifies them on both sides. These rows protect that, including with a tone mark in between (`น้ำ` → U+0E19 U+0E49 U+0E4D U+0E32).

```kotlin
("ปู่" to "ปู่") gives EXACT, // th: a tone mark typed before a below vowel is reordered by NFKC
```
`ปู่` is U+0E1B U+0E39 U+0E48. Typing the tone mark before SARA UU (U+0E39, ccc 103; MAI EK is ccc 107) is a common invisible mistake, and canonical ordering in NFKC already fixes it. Worth pinning down.

```kotlin
("การตั้งค่า" to "การ​ตั้ง​ค่า") gives EXACT, // th: zero-width space as a word break
```
Thai has no spaces between words, and some text inserts U+200B at word boundaries for line breaking. The existing Lao row covers the rule; a Thai row with a real label (`การตั้งค่า`, Settings) is realistic.

```kotlin
("ช่อง 3" to "ช่อง ๓") gives EXACT, // th: Thai digits inside a name
("๓" to "ช่อง 3") gives PARTIAL,
```
Thai digits appear mixed with Thai letters (TV channel names such as `ช่อง ๓`), not only as standalone numbers.

## Notes

- Not handled, as expected under the rules, and fine for now: an above vowel and a tone mark in the wrong order (`ท่ี` vs `ที่`; above vowels have ccc 0 so NFKC does not reorder them), and `เเ` (U+0E40 U+0E40) vs `แ` (U+0E41). Both are rare in app names. I did not add rows for them because a `null` row would pin down a limitation rather than a decision; add them as `null` if you want the current behavior documented.
- I checked the expected results against the stated rules and Unicode data only; I did not run the tests against the implementation.
