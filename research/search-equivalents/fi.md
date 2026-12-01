# Finnish (suomi)

## Patterns

none

Finnish is written only in the Latin alphabet. Every non-ASCII letter a Finnish user types or sees in app names decomposes under NFD (checked with Python's `unicodedata`), so the planned one-way rule already covers them:

| Letter | Code point | NFD | Use |
|---|---|---|---|
| ä | U+00E4 | a + U+0308 | native, very common |
| ö | U+00F6 | o + U+0308 | native, very common |
| å | U+00E5 | a + U+030A | Swedish-origin names (Åland, Åbo Akademi) |
| š, ž | U+0161, U+017E | s / z + U+030C | loanwords (šakki, Tšekki), rare |
| ü | U+00FC | u + U+0308 | German/Swedish names only |

Replacing ä with a and ö with o is the standard Finnish fallback when the letters are unavailable: domain names and e-mail addresses ("jyvaskyla.fi", "hameenlinna.fi"), usernames, and typing on an English keyboard. So "kaantaja" finding "Kääntäjä" (Google Translate's Finnish name), "saastopankki" finding "Säästöpankki", "foli" finding "Föli" (Turku transit) or "lahitapiola" finding "LähiTapiola" is exactly what a Finnish user would expect, and the plan does that.

The other categories in the brief do not apply: one script only, no positional letter forms, only Western Arabic digits, no Chinese characters. Gboard's Finnish layout has dedicated ä and ö keys (å on long-press) and commits letters directly, and the Finnish hardware layout's dead keys (¨ ´ ` ^ ~) commit nothing until the letter is typed, so there is no intermediate state to handle.

Candidates I considered and do not recommend:

1. **š / ž (U+0161 / U+017E) vs "sh" / "zh"**: the official spelling of loanwords uses š and ž, but people usually type "sh" or just "s" ("shakki", "Tshekki"). "s" already finds "š" under the plan. "sh" → "š" is a multi-letter rule and almost never matters for app names. **not needed**.
2. **w vs v**: Finnish used to sort w together with v, and old names keep w ("Wärtsilä", "Waltti", "Wolt" is foreign). Nobody types "v" to look for a w-name. **not needed**.
3. **ä / ö vs "ae" / "oe"** (German-style substitution): not a Finnish habit. **not needed**.

## Effects of the planned decomposition

none (only mild noise)

ä and ö are separate letters in Finnish (they sort after z, and many words differ only by them: "saa" / "sää", "kasi" / "käsi", "saari" / "sääri"), so they are not "a with an accent" to a Finn. Even so, "a" finding "ä" does not feel wrong, unlike Russian "и" finding "й", because Finns already write ä as a and ö as o whenever the letters are missing, and nearly all search services they use (Google, Play Store) ignore the dots.

The cost is a few extra matches while typing the first letters. For example "ka" finds "Kamera" and "Kalenteri" but also "Kääntäjä"; "po" finds "Posti" and also "Pörssisähkö"-type apps. With the small number of apps on a phone this is harmless, and the next letter usually separates them. If the ranking can prefer the candidate that matches without ignoring a diacritic (so "ka" ranks "Kamera" above "Kääntäjä" within the same match type), that would remove even this, but it is a nice to have, not a requirement.

The one-way direction is right: a user who types "ä" means ä and should not get a-words ("sää" must not find "Saa..." or "Salkku").

## Notes

- I'm not sure every app name I gave is spelled exactly as listed in the Play Store (in particular "Pörssisähkö" as an app name, and LähiTapiola's exact capitalization). "Kääntäjä" for Google Translate and "Föli" for the Turku transit app I'm fairly confident about.
- Finnish brand names often use a hyphenated letter prefix: "K-Ruoka", "S-mobiili", "OP-mobiili", "K-Citymarket", "Ilta-Sanomat". A user may type "kruoka" or "smobiili" without the hyphen. That is about ignoring punctuation, not a character equivalence, and not specific to Finnish, but it comes up more often than anything in the Patterns section. If punctuation handling is ever considered, I would call it nice to have for Finnish.
- Swedish is the second official language of Finland, and Finland-Swedish users also type å, ä, ö; the same reasoning applies (all decompose, one-way is fine). Place names have Finnish and Swedish forms ("Turku" / "Åbo", "Helsinki" / "Helsingfors"), but those are aliases, not character equivalents, and belong in the user's own search texts.
