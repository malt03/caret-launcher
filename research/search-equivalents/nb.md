# Norwegian Bokmål (nb)

Answered from the point of view of a native Norwegian Bokmål Android user.

Bokmål uses the Latin alphabet plus three extra letters at the end: `æ` (U+00E6), `ø` (U+00F8), `å` (U+00E5) (uppercase `Æ` U+00C6, `Ø` U+00D8, `Å` U+00C5). There is one script, no positional letter forms, only Western Arabic digits, and the Norwegian Gboard layout has dedicated keys for `æ`, `ø`, `å`, so there are no composing states while typing. Accented letters appear only in a few loanwords (`é` in "kafé", "idé", "allé", "entré"; occasionally `è`, `ê`, `ô` as in "fôr"). So the only relevant issues are around `æ`, `ø`, `å`.

Under the planned rules `å` decomposes (U+0061 + U+030A COMBINING RING ABOVE), while `æ` and `ø` do not. That asymmetry is the main thing to look at.

## Patterns

### 1. `ø` (U+00F8) and `o` (U+006F)

- Direction: one way. Query `o` matches `ø` in the name; query `ø` does not match `o`.
- How often: common. `ø` is the most frequent of the three extra letters. It matters when the active Gboard language is English (many Norwegians keep English as a second layout and switch often), or when the user simply types the ASCII fallback out of habit. The standard ASCII fallback in Norwegian domains and usernames is `o` (elkjop.no, tromso.kommune.no, bodo.kommune.no, rodekors.no), so typing `elkjop` for "Elkjøp" is natural.
- App names: "Elkjøp", "Sunnmørsposten", "iTromsø", "Søstrene Grene", "Førstehjelp" (Røde Kors), "Øya" / Øyafestivalen, municipality and transport apps with place names like "Bodø", "Tromsø", "Lørenskog", "Østfold".
- Importance: nice to have (high on the nice-to-have list). It would also make `ø` behave like `å` under the planned decomposition, so the three Norwegian letters are lenient in the same way.

### 2. `æ` (U+00E6) and `ae`

- Direction: one way. Query `ae` matches `æ`. The reverse (query `æ` matching `ae` in the name) is not needed.
- How often: occasional. `ae` is the standard ASCII fallback for `æ` (baerum.kommune.no, "Faedrelandsvennen" in URLs), but `æ` is much less frequent than `ø` in app names, and in practice a user who lacks the key often types just `a` or `e` for a prefix search and stops before the `æ`.
- App names: "Fædrelandsvennen", "Bærum kommune"-style municipality apps, "Lærdal"-style place names, "Nær"-type shop names.
- Importance: nice to have, lower than pattern 1. It is a one-to-two character mapping, so it is harder to implement.

### 3. `ø` (U+00F8) and `oe`

- Direction: one way. Query `oe` matches `ø`.
- How often: rare in Norway. Norwegians fall back to `o` much more than `oe` (unlike Danish/German habits). Seen mostly in older usernames and e-mail addresses.
- Importance: not needed.

### 4. `å` (U+00E5) and `aa`

- Direction: ideally both ways (`aa` matches `å`, `å` matches `aa`).
- How often: rare in app names. `aa` is the pre-1917/1938 spelling and survives in some personal names ("Aasen", "Haakon") and a few brands ("Aalesunds FK"), and some people still use `aa` as an ASCII fallback. For app search the common fallback is plain `a` (lanekassen.no, alesund.kommune.no), which the planned decomposition already covers.
- Importance: not needed.

### 5. `ø` / `æ` and Swedish/German `ö` (U+00F6) / `ä` (U+00E4)

- Direction: query `ø` matches `ö`, query `æ` matches `ä` (for Swedish brand names), or the reverse for users with a Swedish/German layout active.
- How often: rare. Some Swedish brands are present in Norway, but they usually use Norwegian spelling in their Norwegian apps or are typed with `o`/`a`, which the planned decomposition already handles for `ö`/`ä`.
- Importance: not needed.

## Effects of the planned decomposition

- `å` (U+00E5, and `Å` U+00C5) decomposes to `a` + U+030A, so query `a` will match `å`. Examples: `lan` finds "Lånekassen", `pa` finds names starting with "På..." (e.g. a reminder app localized as "Påminnelse"), `a` alone also lists "Å Energi". In the Norwegian alphabet `å` is a separate letter, not an accented `a` ("ga"/"gå", "ta"/"tå", "far"/"får" are different words), but in a launcher search this is not a problem: the extra matches are few, and it actually helps, because `a` is exactly how Norwegians write `å` in domains and ASCII contexts. Query `å` still requires `å`, which is correct.
- The real issue is inconsistency, not wrong matches: `a` will find `å`, but `o` will not find `ø` and `ae` will not find `æ`. Norwegians think of `æ`, `ø`, `å` as one group, so a user who notices that `lanekassen` finds "Lånekassen" will expect `elkjop` to find "Elkjøp". Pattern 1 fixes the most visible part of this.
- Loanword accents (`é` in "kafé", "idé"; `ô` in "fôr") behave exactly as Norwegians expect: the plain letter matches the accented one.
- If exact and prefix matches without the diacritic are ranked equal to those with it, a query like `a` may show "Å..." apps interleaved with "A..." apps. Ranking a match that needed no softening above one that did would avoid that, but it is a minor point.
- Otherwise none.

## Notes

- I am confident about the letters, the ASCII fallbacks (`o` for `ø`, `ae` for `æ`, `a` or `aa` for `å`) and the directions. I am less sure about exact current Play Store names of some apps I listed ("Øya", "Førstehjelp", "iTromsø", and whether Samsung's Reminder app is localized as "Påminnelse"); "Elkjøp", "Lånekassen", "Fædrelandsvennen", "Søstrene Grene" and "Å Energi" I am fairly sure of.
- Patterns 2 and 4 are multi-character equivalences like `ß`/`ss`. If the implementation only supports single-character rules, I would skip them rather than approximate them; pattern 1 is single-character and covers most of the practical need.
- Norwegian collation sorts `aa` as `å` in names, but not every `aa` is an `å` (compounds like "ekstraarbeid"), so a blanket `aa` = `å` rule could add rare extra matches; harmless in a partial search, but another reason to leave pattern 4 out.
- Nynorsk and Sámi are out of scope here. Nynorsk uses the same letters, so the same answer applies. Northern Sámi letters (`đ` U+0111, `ŋ` U+014B, `ŧ` U+0167) do not decompose; `á`, `č`, `š`, `ž` do. Sámi app names are rare on a typical Bokmål user's phone.
- `&` versus `og` in names is a common variation but not a character-normalization issue, so I left it out of Patterns.
