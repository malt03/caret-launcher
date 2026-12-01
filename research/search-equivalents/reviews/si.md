# Review: Sinhala (si)

## Verdict

ok

## Changes

None. Both Sinhala rows are right, and I checked their code points with Python's `unicodedata`:

- `("කෙ" to "කො") gives null` in `vowelSignsThatSplitIntoVowelSignsStayWhole`. කෙ is U+0D9A U+0DD9 and කො is U+0D9A U+0DDC. ො decomposes into ෙ U+0DD9 + ා U+0DCF, which are both vowel signs, so under the rules it stays whole and "ke" does not find "ko". In my answer I said that "ke" finding "ko" would be harmless. Still, e and o are different vowels, and keeping all Sinhala vowel signs whole is consistent: ි/ී and ු/ූ don't match each other either. So null is the better expected result. It also matches what the Bengali, Malayalam and Tamil rows do.
- `("ශ්‍රී" to "ශ්රී") gives EXACT` in `zeroWidthCharactersAreIgnored`. The query is ශ U+0DC1, ් U+0DCA, ZWJ U+200D, ර U+0DBB, ී U+0DD3. This is the correct encoding of ශ්‍රී with the rakaransaya, and dropping the ZWJ on both sides is exactly what Sinhala needs (see Pattern 1 of si.md).

## Additions

The existing ZWJ row has the ZWJ in the query. The usual case is the other way round: the name has the ZWJ (labels are typed carefully), and the user types without it because their keyboard has no rakaransaya or yansaya key.

```kotlin
// zeroWidthCharactersAreIgnored
("ශ්රී" to "ශ්‍රී") gives EXACT, // si: ZWJ only in the name
("ගණක යන්ත්ර" to "ගණක යන්ත්‍රය") gives PREFIX, // si: Calculator, rakaransaya typed without ZWJ
("විද්යා" to "විද්‍යාව") gives PREFIX, // si: yansaya typed without ZWJ
("ශ්රී" to "ශ‍්‍රී") gives EXACT, // si: old text with the ZWJ before the al-lakuna as well
```

```kotlin
// precomposedAndDecomposedLettersAreTheSame (or the si row group): ො typed as two keys, ෙ then ා
("කො" to "කොළඹ") gives PREFIX, // si: NFKC composes ෙ + ා into ො
("කො" to "කොළඹ") gives PREFIX, // si
```

```kotlin
// vowelSignsThatSplitIntoVowelSignsStayWhole: ේ splits into ෙ + ් (al-lakuna), not off a letter
("කෙ" to "කේ") gives null, // si: e does not find ee (stays whole like ො)
("කො" to "කෝපි") gives null, // si: o does not find oo
("කෝ" to "කෝපි") gives PREFIX, // si
```

```kotlin
// marksTypedAsCharactersMatchAsBefore: the al-lakuna is typed as its own key and stays a plain character
("සම" to "සම්බන්ධතා") gives PREFIX, // si: Contacts
("සමබ" to "සම්බන්ධතා") gives null, // si: the al-lakuna may not be left out in the middle
```

Why these rows:
- The ZWJ rows cover the realistic direction, a real app label (ගණක යන්ත්‍රය, Calculator), the yansaya, and the legacy ZWJ order.
- The two-key ො rows make sure NFKC composition still runs before the new mark handling. Several Sinhala keyboards type ො as ෙ then ා.
- The ේ/ෝ rows pin down how the "split off a letter" rule treats the al-lakuna inside ේ U+0DDA (→ U+0DD9 U+0DCA) and ෝ U+0DDD (→ U+0DD9 U+0DCF U+0DCA). The al-lakuna is the one Sinhala mark with a non-zero combining class, so an implementation that picks marks by combining class could easily make "කෙ" find "කේ" by accident.
- The al-lakuna rows check that the virama stays a plain character, as the rules say.

## Notes

- With phonetic keyboards (Helakuru), the short vowel is the state just before the long one: "ke" gives කෙ, then "kee" gives කේ. Because of the rows above, "කෙ" and "කො" find nothing for one keystroke while the user types "මගේ" (my), "සේවා" (services) or "කෝපි" (coffee). The same happens for ි/ී and ු/ූ. This is consistent, and it's acceptable while short-to-long matching is not handled. If it is added later, it should cover all Sinhala short/long pairs together, not just ෙ/ේ and ො/ෝ.
- The trailing al-lakuna rule isn't handled now, so typing phonetically still makes the results disappear on every consonant: `("කැම්" to "කැමරාව") gives null`, Camera. I didn't add that row, so as not to pin down behaviour that should change later. It remains the most noticeable gap for Sinhala users after the ZWJ.
- The Sinhala Lith digits ෦–෯ (U+0DE6–U+0DEF) are Nd, so "every script's digits to ASCII" will cover them. Nobody types them, so no row is needed.
- Not handled and fine to leave for now: ණ/න and ළ/ල, the plain consonant finding the sanyaka letter (ද → ඳ), and ෛ vs ෙෙ.
