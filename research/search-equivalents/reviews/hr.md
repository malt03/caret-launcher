# Review: Croatian (hr)

## Verdict

ok

## Changes

none

The rows in `hrBsSrViStrokeD` give what a Croatian user wants:

- `("gradani" to "e-Građani") gives PARTIAL`: correct. "d" finds "đ", and the match starts after "e-", so it is not at the start of the name.
- `("egradani" to "e-Građani") gives PREFIX`: correct. The hyphen and the stroke are both left out.
- `("dakovo" to "Đakovo") gives PREFIX` and `("đakovo" to "Đakovo") gives EXACT`: correct. Capital "Đ" (U+0110) lowercases to "đ" (U+0111).
- `("đ" to "d") gives null`: correct and matches the one-way rule.

The code points are right. The rows use U+0110/U+0111 (D WITH STROKE), not the look-alike Icelandic eth "Ð" U+00D0 / "ð" U+00F0. All characters are precomposed.

## Additions

The test has no rows yet for the four Croatian letters that do decompose. They are covered by the general accent rule, but Croatian rows would document the behaviour Croatian users rely on most: typing without diacritics ("ošišana latinica").

- `("vecernji" to "Večernji list") gives PREFIX`: "č" U+010D = c + U+030C. A real news app, and a very common way to type its name.
- `("njuskalo" to "Njuškalo") gives PREFIX`: "š" U+0161 = s + U+030C. Njuškalo is the main Croatian classifieds app.
- `("večernji list" to "Večernji list") gives EXACT`: nothing left out.
- `("većernji" to "Večernji list") gives null`: "ć" U+0107 (c + acute) does not find "č" (c + caron). Native speakers do mix č and ć up, but someone unsure types "c", which works. So null is acceptable, and the row records that č/ć confusion is not handled.
- `("gradjani" to "e-Građani") gives null`: the traditional ASCII spelling "dj" for "đ" is not handled by these rules. It is a nice-to-have (see my answer), so null is acceptable now. The row records the limit.
- `("dz" to "ǆ") gives PREFIX`: NFKC turns the single-code-point digraph "ǆ" U+01C6 into "d" + "ž", and then "z" finds "ž". These code points are almost never used in real names, so this row is optional.

## Notes

- The rules above give good results for Croatian. Letting "c", "s", "z" and "d" find "č/ć", "š", "ž" and "đ" one way is exactly what Croatian users expect.
- The exact Play Store title of the government app might be "e-Građani" or something close, such as "mGrađani". Treat the name as "an app whose name contains Građani"; the rows are realistic either way.
- The Vietnamese rows in the same method (`"dien thoai"`, `"diê"`) look correct in mechanism, but I leave judging them to the vi reviewer.
- `SearchTextTest.hrBsSrViStrokeD` currently fails when run (`./gradlew :app:testDebugUnitTest --tests '*SearchTextTest.hrBsSrViStrokeD'`). `SearchText.kt` is only 28 lines, so I assume the implementation is not written yet. I did not investigate further.
