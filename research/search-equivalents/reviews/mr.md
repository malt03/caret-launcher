# Review: Marathi (mr)

Reviewed: `mrCandraA`, the Devanagari rows of `marksTypedAsCharactersMatchAsBefore`, `hiNukta`, and the Devanagari digit row in `digitsOfEveryScriptAreAscii`. Code points were checked with Python `unicodedata`.

## Verdict

ok

All existing rows give the results a Marathi user wants, and the code points are right:

- अॅप = U+0905 U+0945 U+092A
- ॲप = U+0972 U+092A
- the ZWJ row is U+0905 U+200D U+0945 U+092A
- फ़ोन is U+092B U+093C U+094B U+0928, and the precomposed row uses U+095E
- क़ is U+0958 vs U+0915 U+093C
- क्ष = U+0915 U+094D U+0937

## Changes

none

## Additions

All are for `mrCandraA` unless noted.

- `("अ" to "ॲप") gives PREFIX`: after ॲ becomes अॅ, a bare अ finds it. Marathi users see ॲ as "अ with a candra", so this is wanted. It also guards that the mapping is applied to the name and not only compared as a whole letter.
- `("ॲ" to "अ‍ॅप") gives PREFIX`: the name uses the web spelling with ZWJ, and the query is the official letter. Both the table and the ZWJ removal have to work on the name side.
- `("अॅप" to "अ‍ॅप") gives EXACT`: the same with the plain sequence typed. This is the commonest real pair, since pasted Marathi text usually has the ZWJ form.
- `("ॲप्स" to "ॲप्स") gives EXACT`: plain sanity row with a virama after the letter (Play Store / "Apps" label wording).
- For `marksTypedAsCharactersMatchAsBefore` or a new mr method: `("दर्या" to "दऱ्या") gives PREFIX`. ऱ (U+0931) decomposes to र + nukta, so the nukta is left out one way. This is the Marathi eyelash ra and is wanted. It is PREFIX, not EXACT, because something was left out.
- `("दर्या" to "दर्‍या") gives EXACT`: the other encoding of the eyelash ra (र् + ZWJ). ZWJ removal makes it equal to plain र्या.
- `("दऱ्या" to "दर्या") gives null`: one way only. A marked query does not find the unmarked name, per the rules.
- `("कॅ" to "कॅमेरा") gives PREFIX` and `("क" to "कॅमेरा") gives PREFIX`: ॅ (U+0945) is a plain character typed after the consonant, so the in-progress query finds the name ("कॅमेरा" is the Marathi Camera label).
- `("के" to "कॅमेरा") gives null`: in Marathi, ॅ and े are different vowels ("बॅट" bat vs "बेट" island). This guards against carrying the Gujarati rule (`guCandraVowels`, એ = ઍ) over to Devanagari.
- `("क्" to "क्षितिज") gives PREFIX`: the intermediate state while typing a conjunct (consonant + virama) must still find the name.
- For `digitsOfEveryScriptAreAscii`: `("९" to "TV9 मराठी") gives PARTIAL` (mr). This is optional; the hi row already covers Devanagari digits.

## Notes

- Not covered by the implemented rules (from my answer, all "nice to have"). I do not insist on them, but if any is added later, these are the rows:
  - ऑ (U+0911) vs अॉ (U+0905 U+0949) vs आॅ (U+0906 U+0945): `("अॉफिस" to "ऑफिस") gives EXACT`, `("आॅफिस" to "ऑफिस") gives EXACT`. Today these give null.
  - ँ (U+0901) vs ॅं (U+0945 U+0902): `("बॅंक" to "बँक") gives EXACT`. Today it gives null.
  - A query with ऱ against a name with र् + ZWJ (`("दऱ्या" to "दर्‍या")`) gives null under the one-way rule. It is rare in app names and acceptable.
  - Short and long vowels (फाइल / फाईल) are not handled. That is fine for now.
- `किताब` in the generic rows is more Hindi than Marathi (Marathi says पुस्तक), but it is a real word and fine as a script test.
- `hiNukta` is fine from the Marathi side. Marathi rarely uses the nukta and writes English "z" as झ ("झूम"), so `("झ" to "ज़ूम")` gives null. That is correct and not worth a row.
- I did not run the tests. The expected results above are what a user wants under the stated rules.
