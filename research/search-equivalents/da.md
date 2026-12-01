# Danish (da)

Answered from the point of view of a native Danish Android user.

Danish uses the Latin alphabet plus three extra letters at the end: `æ` (U+00E6), `ø` (U+00F8), `å` (U+00E5) (uppercase `Æ` U+00C6, `Ø` U+00D8, `Å` U+00C5). There is only one script, no positional letter forms, only Western Arabic digits, and the Danish Gboard layout has dedicated keys for `æ`, `ø`, `å`, so there are no composing states while typing. The only relevant issues are around these three letters.

Under the planned rules, `å` decomposes (U+0061 + U+030A COMBINING RING ABOVE), while `æ` and `ø` do not decompose. That asymmetry is the main thing to look at.

## Patterns

### 1. `ø` (U+00F8) and `o` (U+006F)

- Direction: one way. Query `o` matches `ø` in the name; query `ø` does not match `o`.
- How often: very common. `ø` is one of the most frequent non-ASCII letters in Danish. The cases where it matters are users typing on a non-Danish layout (English or another language set as the active Gboard language, which is common among Danes who also type English), or users who just skip the long-press. Typing `fotex` for "Føtex" is a typical example.
- App names: "Føtex" (Salling Group), "Google Play Bøger" (Danish name of Play Books), "Søstrene Grene", "Ørsted"-type brand names, "Rødovre"-type municipality apps.
- Importance: nice to have. It also makes `ø` behave like `å` will under the planned decomposition (see below), so all three Danish letters would be lenient the same way.

### 2. `å` (U+00E5) and `aa`

- Direction: both ways would be ideal (`aa` matches `å`, and `å` matches `aa`).
- How often: moderately common. `aa` is the pre-1948 spelling of `å` and is still official in many place and personal names and brands: "Aarhus" (officially spelled "Aarhus" again since 2011, but "Århus" is still widely written), "Aalborg", "Aabenraa", personal names like "Aage". A user may type `århus` to find an app named "Aarhus ...", or `aarhus` to find one named "Århus ...". `aa` is also what Danes write when `å` is not available (domains, e-mail addresses, foreign keyboards).
- App names: municipal, university and local transport apps whose names contain "Aarhus" or "Aalborg" (e.g. "Aarhus Kommune"-style or "Aalborg Universitet"-style apps). I am not certain of the exact current names of such apps in Play.
- Importance: nice to have. It needs a one-to-two character mapping, which is harder than the other rules, and the number of affected apps on a given phone is small.

### 3. `ø` (U+00F8) and `oe`, `æ` (U+00E6) and `ae`

- Direction: one way. Query `oe` matches `ø`, query `ae` matches `æ`. The reverse (query `ø` matching `oe` in the name) is rarely needed.
- How often: occasional. This is the standard ASCII fallback (e.g. "Foetex" in URLs, "Laegevagten" in domains), and some users on a non-Danish layout type it this way. In app names themselves the fallback is rare, because apps published for Danes use the real letters.
- App names: "Min Læge" (typed `laege`), "Lægevagten", "Føtex" (typed `foetex`), "Ældre Sagen" (typed `aeldre`).
- Importance: nice to have, lower priority than pattern 1. Most users without the letter at hand would type `o` / `a` rather than `oe` / `ae`.

### 4. `æ` (U+00E6) and `a` / `e`

- Direction: if anything, one way (query `a` matches `æ`).
- How often: rare. Unlike `ø`→`o`, there is no single obvious base letter for `æ`; users who lack the key more often type `ae`.
- Importance: not needed.

### 5. `ø` / `æ` and the Swedish/German `ö` (U+00F6) / `ä` (U+00E4)

- Direction: query `ö` matches `ø`, query `ä` matches `æ`.
- How often: rare. Only for users with a Swedish, Finnish or German keyboard layout active.
- Importance: not needed.

## Effects of the planned decomposition

- `å` (U+00E5) decomposes to `a` + U+030A, so query `a` will match `å` (e.g. `lan` finds "Lån & Spar Bank", `pa` finds names starting with "På..."). In the Danish alphabet `å` is a separate letter, not an accented `a`, but in a launcher search this is not a problem; it is helpful for users typing without the `å` key, and Danes are used to search engines treating `å` loosely. Query `å` still requires `å`, which is correct.
- The real issue is inconsistency rather than a wrong match: `a` will find `å`, but `o` will not find `ø` and `ae` will not find `æ`, even though Danes think of `æ`, `ø`, `å` as one group of equal standing. A user who learns that `lan` finds "Lån" will expect `fotex` to find "Føtex". Pattern 1 above fixes the most visible part of this.
- Accented letters in loanwords (`é` in "idé", "café", "allé") behave exactly as Danes expect: `e` matches `é`.
- Otherwise none.

## Notes

- I am confident about the letters and directions above; I am less sure about exact current Play Store names of local apps ("Aarhus ..." / "Aalborg ..." apps, "Lægevagten"). The general point (place names spelled with `aa` and commonly written with `å`, and vice versa) is solid.
- Pattern 2 (`aa` ↔ `å`) is a multi-character equivalence like `ß`/`ss`. If the implementation only supports single-character rules, I would skip it rather than approximate it; `a` already matching `å` through decomposition covers part of the need (`arhus` would find "Århus", but not "Aarhus" with `århus`).
- In Danish collation `aa` sorts as `å`, which is a hint that Danish users accept `aa` and `å` as the same letter, but that does not mean every `aa` in a name is an `å` (e.g. compounds like "ekstraarbejde"). In a prefix/partial search this would at most cause rare extra matches, which is harmless.
- `&` versus `og` ("Lån & Spar" vs. "Lån og Spar") is a common variation but not a character-normalization issue, so I left it out of Patterns.
