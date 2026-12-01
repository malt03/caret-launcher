# Latvian (lv)

Context: the Latvian alphabet adds 11 letters to the basic Latin ones: ā ē ī ū (macron), č š ž (caron), ģ ķ ļ ņ (cedilla/comma below). All of them decompose canonically under NFD (e.g. ā U+0101 = a + U+0304, š U+0161 = s + U+030C, ķ U+0137 = k + U+0327, ģ U+0123 = g + U+0327). The archaic ŗ (U+0157) and the Latgalian ō (U+014D) decompose too. So the most common real-world behaviour, typing without diacritics ("talrunis" for "Tālrunis", "iestatijumi" for "Iestatījumi", "lejupielades" for "Lejupielādes"), is already covered by the planned one-way decomposition. That is the important case and the plan handles it well.

## Patterns

1. "Duck language" (pīļu valoda) digraphs for diacritic letters
   - Characters: `sh` → š (U+0161), `ch` → č (U+010D), `zh` → ž (U+017E); doubled vowels `aa` `ee` `ii` `uu` → ā ē ī ū (U+0101, U+0113, U+012B, U+016B); `gj` `kj` `lj` `nj` → ģ ķ ļ ņ (U+0123, U+0137, U+013C, U+0146). Some people put the marker after the letter in other ways (`s'`, `a-`), but that is rarer.
   - Direction: one way only. The digraph in the query finds the diacritic letter in the name ("shoko" → "Šokolāde", "taalrunis" → "Tālrunis"). The reverse (š finding "sh") is not wanted.
   - Frequency: common in SMS and chat in the 1990s and 2000s, when phones and PCs had no Latvian layout. Today it is uncommon, and mostly older users or jokes use it. On a modern Android keyboard people who do not want to bother with diacritics just leave them out ("sokolade"), which the planned decomposition already handles.
   - Real examples: system apps such as "Tālrunis", "Ziņojumi", "Pulkstenis", "Iestatījumi", "Lejupielādes", "Laikapstākļi". Someone typing "zinj" or "taa" would expect "Ziņojumi" / "Tālrunis", but few people would type that in a search box.
   - Inclusion: not needed (nice to have at most). Because the launcher searches on every character, a user who types "s" already sees "Š…" apps, and the false-positive risk of rewriting `ch`, `ee`, `nj` etc. in loanwords and brand names (e.g. "Chrome", "Netflix", "Steam", "Spotify" → "ee"…) is real.

No other categories apply:
- Two writing systems for the same language: no. Latvian uses only the Latin script. (Latgalian, a related written standard, uses the same Latin script plus ō and y; ō decomposes, and y is a separate letter that users would not expect to match i.)
- Position-dependent letter forms: none.
- Non-decomposing letters with a common substitute: none in Latvian. All Latvian special letters decompose.
- Variation between similar characters: none specific to Latvian, beyond the general apostrophe/hyphen variation that is not language-specific ("e-Paraksts" vs "eParaksts").
- Digit variants: only Western Arabic digits are used.
- Simplified/traditional Chinese: not applicable.
- Intermediate keyboard states: none visible to the app. Gboard's Latvian layout gives the special letters by long-press, so nothing intermediate is committed. The desktop "Latvian (apostrophe)" layout uses a dead key (' then a → ā), but dead keys are combined before the text is committed, both on desktop and with Android hardware-keyboard layouts.

## Effects of the planned decomposition

none.

Latvians do treat ā č ē ģ ī ķ ļ ņ š ū ž as separate letters of the alphabet, and there are minimal pairs ("kazas" goats / "kāzas" wedding, "pile" drop / "pīle" duck, "lapa" leaf / "lāpa" torch). But typing Latvian without diacritics is so widespread (fast typing, foreign keyboards, URLs and e-mail addresses) that a plain letter finding the letter with a diacritic is exactly what users expect from search. Google, phone contact search and most shop/bank apps used in Latvia already behave this way. The one-way rule keeps the important property: a user who bothers to type "š" or "ā" gets only names with that letter. In an app list the minimal pairs practically never collide, so the extra hits are harmless.

## Notes

- Reverse direction (diacritic query, plain name): some app or brand names are published without diacritics even when the Latvian word has them, typically English or international names ("Riga Airport", "airBaltic", domain-style names such as "latvija.lv"). A user typing "Rīg" would not find "Riga Airport" under the one-way rule. I think this is rare and acceptable (the user would type "rig" in the first place), so I would not make macrons/carons two-way, but it is the one case where two-way could help. Not sure how often it really comes up.
- If ICU collation with the `lv` locale at primary strength were used instead, it would be worse for Latvian: CLDR's Latvian tailoring makes č ģ ķ ļ ņ ŗ š ž (and y) separate primary letters, so "s" would not find "š", while ā ē ī ū would match a e i u in both directions. The planned one-way NFD rule fits Latvian users better than that.
- Many people in Latvia are Russian speakers and use Cyrillic app names or keyboards. Latin↔Cyrillic transliteration is a cross-language question rather than a Latvian one, so it is left out here; from their side, "и" finding "й" would be seen as normal search leniency, not a problem.
- The "duck language" frequency estimate is from general experience, not from data.
