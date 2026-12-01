# Hungarian (hu)

Answered from the point of view of a native Hungarian Android user.

Hungarian letters with diacritics: á é í ó ö ő ú ü ű (and uppercase). All of them decompose under NFD:

| Letter | Code point | NFD |
|---|---|---|
| á | U+00E1 | a + U+0301 (acute) |
| é | U+00E9 | e + U+0301 |
| í | U+00ED | i + U+0301 |
| ó | U+00F3 | o + U+0301 |
| ö | U+00F6 | o + U+0308 (diaeresis) |
| ő | U+0151 | o + U+030B (double acute) |
| ú | U+00FA | u + U+0301 |
| ü | U+00FC | u + U+0308 |
| ű | U+0171 | u + U+030B |

So the most important Hungarian need, "typing without accents still finds the app" (e.g. `idokep` finds "Időkép", `jofogas` finds "Jófogás", `ugyfelkapu` finds "Ügyfélkapu+", `mav` finds "MÁV"), is already covered by the planned one-way leniency. Hungarian users very often type without accents (habit from old phones, English keyboards, chat), so this is exactly the right default.

The digraphs and trigraph (cs, dz, dzs, gy, ly, ny, sz, ty, zs) are separate letters of the alphabet, but they are typed and stored as two or three ordinary Latin letters, so they need nothing. Hungarian uses only ASCII digits, has one script, no positional letter forms, and keyboards (Gboard Hungarian QWERTZ, long press on other layouts) produce precomposed letters directly, so there are no in-progress composition states to worry about.

## Patterns

### 1. ö ↔ ő and ü ↔ ű (short vs. long umlaut confusion)

- Characters: ö (U+00F6) ↔ ő (U+0151); ü (U+00FC) ↔ ű (U+0171). Uppercase Ö (U+00D6) ↔ Ő (U+0150), Ü (U+00DC) ↔ Ű (U+0170).
- Direction: two-way would be ideal (people mix them up in both directions), but if only one way is possible, typed ö → ő and typed ü → ű matters most, because ö/ü are easier to reach on many layouts (on the Hungarian QWERTZ layout ö/ü sit in the number row, ő/ű at the far right; on non-Hungarian layouts long press may only offer ö/ü).
- How common: vowel length mistakes are the most common Hungarian spelling slip, and ö/ő, ü/ű is the case where they are typed with different keys. Still, in a launcher most people stop after 2 to 3 letters, and they either type the base letter (already covered) or the correct one.
- Examples: "Időkép" typed as `idök`, "Hűtőmágnes"-style names, "Szőnyeg", "Ügyfélkapu+" (typing `ű` instead of `ü` is rarer), "Főnix"-type names.
- Priority: nice to have (low). The base-letter leniency already rescues users who are unsure.

### 2. Long vs. short acute vowels when the user types the accented one (í/i, ó/o, ú/u)

- Characters: í (U+00ED) vs. i, ó (U+00F3) vs. o, ú (U+00FA) vs. u.
- Direction: typed short → long is already covered by the plan. The reverse (typed `í` matching a name with plain `i`) would be one-way accented → plain.
- How common: people sometimes over-lengthen ("hír" vs. "hir", "úti" vs. "uti"), but it is rarer than omitting accents.
- Examples: "Hírstart", "Útinform", "Kréta" / "e-Kréta".
- Priority: not needed. The planned behavior (accented only matches accented) is acceptable; a user who typed the wrong long vowel will just delete it.

### 3. ő/ű written as õ/ô and û (legacy Latin-1 substitutes)

- Characters: ő (U+0151) ↔ õ (U+00F5) or ô (U+00F4); ű (U+0171) ↔ û (U+00FB). Uppercase Õ (U+00D5), Ô (U+00D4), Û (U+00DB).
- Direction: two-way (or at least the substitute in the name should be found by typing ő/ű).
- How common: was very common in the Latin-1 era (web pages, old software, fonts without ő/ű). Today it is rare in Android app names on Google Play; it can still appear in some poorly localized apps or old names. Typing plain `o` / `u` already finds them under the plan.
- Examples: I do not know a current major Android app name that uses õ/û instead of ő/ű.
- Priority: not needed (at most nice to have, very low).

## Effects of the planned decomposition

none (nothing harmful).

Hungarian does treat ö/ő and ü/ű (and in dictionary sorting also á, é) as separate letters of the alphabet, unlike Russian й vs. и which feels like a completely different letter. But Hungarian users are thoroughly used to typing without accents and to search engines ignoring them, so `o` finding "ö/ő/ó" or `u` finding "ü/ű/ú" feels natural, not wrong. The only side effect is a few extra matches for short queries (e.g. `kor` also matching "Kör…", `szep` matching "Szép kártya", `tor` matching "Tőzsde"-like names), which in an app list is harmless and usually desired.

The one-way rule (typed `ö` does not match `o`) is also what a Hungarian user would expect.

## Notes

- Pattern 1 (ö ↔ ő, ü ↔ ű) is the only one I would consider adding, and it is a judgment call: it is a common spelling slip in general writing, but I am not certain how often it actually happens in a launcher search where queries are only a few letters long. If the implementation only supports "base letter matches accented letter", Hungarian works fine without it.
- If pattern 1 is added, it should probably be scoped as "same base letter, any of diaeresis / double acute" rather than general mark-insensitivity, so that typed `ó` still does not match `ö` (those are clearly different vowels to a Hungarian speaker, even though both are "o with something").
- I did not verify current Google Play listings for õ/û substitutes; the assessment of pattern 3 is from general experience.
