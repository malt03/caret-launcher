# Review: Bosnian (bs)

Reviewed `hrBsSrViStrokeD` (lines 284-294 of `SearchTextTest.kt`). No other row is marked `bs`.

## Verdict

ok

All the hr/bs/sr rows give the results a Bosnian user wants. The "d" finds "đ" rule is the "must" from my answer, and it is implemented one way, as I asked. The decomposition rule already covers č, ć, š and ž. I checked the code points with `unicodedata`: Đ is U+0110 and đ is U+0111 (not the look-alike Icelandic Ð U+00D0 or ð U+00F0), and none of them decompose. The rows below are suggestions, not fixes.

## Changes

none

- `("gradani" to "e-Građani") gives PARTIAL`: correct under the rules. It would be nicer if a match at the start of a word were treated as a prefix match, but there is no word-start rule, so PARTIAL is what I expect.
- `("egradani" to "e-Građani") gives PREFIX`: correct. Users type the name without the hyphen and without đ.
- `("dakovo" to "Đakovo") gives PREFIX`, `("đakovo" to "Đakovo") gives EXACT`, `("đ" to "d") gives null`: correct. "Đakovo" is a place name, not an app, but it is a real spelling and shows a capital Đ at the start of a word, so it is fine as a test.
- I did not judge the Vietnamese rows.

## Additions

- `("uredaj" to "Pronađi moj uređaj") gives PARTIAL`: đ in the middle of a later word, in a realistic Google app label written in bs/hr. This is the typical way people type without diacritics.
- `("pronadi" to "Pronađi moj uređaj") gives PREFIX`: the same label, found from its first word.
- `("djakovo" to "Đakovo") gives null`: records the decision not to handle the ASCII spelling "dj" for đ (one letter cannot match two). In my answer "dj" was only "nice to have", so null is acceptable, but a row should pin the behavior down.
- `("biljeske" to "Bilješke") gives PREFIX`: š found from "s" through decomposition, in a common Bosnian app label (Notes). It confirms the most frequent Bosnian case on top of the general accent rows.
- `("cevapi" to "Ćevapi") gives PREFIX`: ć found from "c" (acute, U+0107).
- `("citac" to "Čitač") gives PREFIX`: č found from "c" (caron, U+010D). "Čitač" means "reader", as in "Čitač QR koda".
- `("ć" to "Čitač") gives null` and `("č" to "Ćevapi") gives null`: č and ć are separate letters, so typing one must not find the other. This is the Bosnian version of `("é" to "è") gives null`.
- `("dz" to "ǆep") gives PREFIX` (optional): NFKC turns U+01C6 ǆ into "dž" (d U+0064 + ž U+017E), and decomposition then lets "dz" find it. This pair is rare in real text, so the row only protects the NFKC step.

## Notes

- Google renamed "Find My Device" to "Find Hub", so the "Pronađi moj uređaj" label may be out of date on current devices. The words "uređaj" (device) and "pronađi" (find) still appear in many system and settings labels in bs/hr. Any realistic label with đ in the middle of a word would serve just as well.
- Under the rules, a query with a diacritic does not find a name written without it (`("ćevapi" to "Cevapi") gives null`). Bosnian names written without diacritics are common. I accepted this trade-off in my answer and still think it is right.
- Transliteration between Cyrillic and Latin is not handled. That was "nice to have" for Bosnian, so it is fine to leave it out. Serbian users have the stronger case for it.
- I have not run the suggested rows. Their expected results follow from the rules in the class comment.
