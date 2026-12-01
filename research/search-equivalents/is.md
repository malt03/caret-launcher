# Icelandic (is)

## Patterns

Icelandic has one script (Latin), no positional letter forms, no alternative digits and no keyboard composition stage that differs from the final letter. The only relevant category is "letters that do not decompose, and the spelling typed instead". Icelanders routinely fall back to an ASCII spelling when they are on a keyboard without Icelandic letters (English/foreign layouts, many people keep an English Gboard layout) and in every domain name (vedur.is, rsk.is, island.is, ruv.is), so the ASCII form is something users actually type and expect to work. The accented vowels (á é í ó ú ý, ö) already fall back to a/e/i/o/u/y/o through the planned NFD step; the three letters below do not.

### ð / Ð (U+00F0 / U+00D0) ← d (U+0064)

- Direction: one-way. "d" finds "ð"; "ð" should not find "d" (someone who typed ð means ð).
- Frequency: very common. ð is one of the most frequent letters in Icelandic, but it never begins a word, so it matters mostly for "contains" matches and for prefixes longer than one letter ("vedu" → "Veður").
- Examples: Veður / vedur.is (Veðurstofa Íslands weather), Vegagerðin / Umferðin, Auðkenni (the electronic ID app), Heiðrún, Fréttablaðið, Vínbúðin.
- Importance: nice to have (close to must for people on non-Icelandic keyboards).

### þ / Þ (U+00FE / U+00DE) ← th (U+0074 U+0068)

- Direction: one-way. "th" finds "þ"; "þ" should not find "th". This is a one-to-two character mapping, so "t" alone should still find a word starting with "þ" only if you allow a partial match of the mapping (e.g. "t" as a prefix of "th"); that part is optional.
- Frequency: common. þ only appears at the start of words or compound parts, so it directly affects "starts with" matches.
- Examples: Þjóðskrá, Þjóðleikhúsið, Þjónustugátt, "þýðing" (translation; people search "Þýðandi" / translation apps), Þjóðkirkjan. Domain spelling: thjodskra.is, thjodleikhusid.is.
- Importance: nice to have.

### æ / Æ (U+00E6 / U+00C6) ← ae (U+0061 U+0065)

- Direction: one-way. "ae" finds "æ"; "æ" should not find "ae".
- Frequency: moderate.
- Examples: words common in names such as "æfing" (workout), "Ægir", "bær"/"bæjar" (town, as in municipal apps), "Sæferðir"; domain spelling "aefing", "saeferdir.is".
- Importance: nice to have.

## Effects of the planned decomposition

none

In the Icelandic alphabet á, é, í, ó, ú, ý and ö are separate letters (they sort separately, and pairs like "a" / "á" or "for" / "fór" are different words). Still, having the unaccented letter find the accented one is welcome rather than annoying: it is exactly how Icelanders type when they lack the accents (and how domain names are written), and typing the accented letter still gives the precise result. For short app-name searches the extra hits are not a problem. The equivalent of the Russian "й" case (a separate letter becoming findable without its mark) feels fine here.

## Notes

- I am not completely sure every example app name exists on Google Play under exactly that name (Auðkenni, Veður, Umferðin, Vínbúðin are the ones I am most confident about; Þjóðskrá and Þjóðleikhúsið are well known institutions, but whether they ship Android apps with those names I am less sure of). The pattern itself (people typing d / th / ae for ð / þ / æ) is certain.
- ö (U+00F6) decomposes to o + U+0308, so "o" → "ö" is already covered by the plan. Some people on Danish/Norwegian keyboards may type "ø" (U+00F8) for "ö"; this is rare and not needed.
- Gboard's Icelandic layout has dedicated keys for ð, þ, æ, ö and gets the accented vowels by long-press, so it has no intermediate composing state. A hardware keyboard with a dead acute key composes before committing, so it also should not reach the search field as a separate mark. I have not verified this on every keyboard app.
- The ð → d fallback adds matches in "contains" mode for any query with "d"; since ð never starts a word, prefix matching is barely affected. If ranking can distinguish, a literal match should rank above a fallback match, but that is a preference, not a requirement.
