# Search equivalents: Spanish (Spain)

Answered as a native speaker of European Spanish using Android.

Short version: Spanish has no second script, no positional letter forms, no alternative digits and
no simplified/traditional split. Almost everything a Spain-based user would want (typing `camara`
for `Cámara`, `espana` for `España`, `pinguino` for `Pingüino`) is already covered by the planned
NFD one-way leniency. What remains is small.

## Patterns

### 1. Accented query vs. unaccented name (reverse direction of the planned leniency)

- Characters: á U+00E1, é U+00E9, í U+00ED, ó U+00F3, ú U+00FA, ü U+00FC, ñ U+00F1 in the query,
  against a, e, i, o, u, u, n in the name.
- Direction: accented query -> unaccented name (the direction the plan deliberately rejects).
- How often: occasional. Most people in Spain type app searches without accents, because the
  Gboard Spanish layout needs a long-press for á/é/í/ó/ú. But some users do type them carefully
  (or Gboard's autocorrect/suggestion strip inserts the accented word, e.g. picking «cámara» from
  the suggestions), and app names are not always accented correctly: brand names and capitalised
  names often drop the accent ("CAMARA" style OEM labels, English-named apps the user thinks of in
  Spanish, user-registered search strings typed without accents).
- Examples: query «cámara» vs. a label written «Camara»; query «música» vs. «Musica»; query
  «teléfono» vs. a search string the user registered as «telefono»; query «españa» vs. an app
  called «Espana Radio» or similar ASCII-only labels.
- Degree: nice to have. If it is added, it only needs to apply when the query has the accent and
  the name does not; the planned one-way rule (plain letter matches accented letter) is the one
  that really matters and must stay.

### 2. Catalan «l·l» (middle dot) vs. «ll» / «l.l»

- Characters: · U+00B7 MIDDLE DOT (also ŀ U+0140 / Ŀ U+013F, which NFKC already turns into
  l + U+00B7), against nothing (query «ll») or . U+002E (query «l.l»).
- Direction: query without the dot (or with a period) -> name with the middle dot. Ignoring U+00B7
  on both sides would be simplest.
- How often: rare. This is Catalan, a co-official language in Spain, not Castilian; many Spanish
  phones in Catalonia, Valencia and the Balearic Islands have Catalan app names or Catalan
  user-registered strings. The middle dot is awkward to type on a phone (long-press on «l» or the
  symbols page), so people type «ll» or «l.l».
- Examples: «Intel·ligència artificial», «Col·legi», «Il·lustració» in app or shortcut names;
  query «intelligencia» / «intel.ligencia». Few real Play Store app names contain it.
- Degree: nice to have (low). Not needed for Castilian itself.

### 3. Ordinal indicators º / ª

- Characters: º U+00BA, ª U+00AA vs. o, a.
- Already handled: NFKC maps them to «o» and «a». Listed only so it is not re-examined.
- Degree: not needed (no change).

## Effects of the planned decomposition

none

The obvious candidate is «ñ» (U+00F1 -> n + U+0303). In Spanish «ñ» is a separate letter of the
alphabet, not an «n» with an accent, so in principle «n» matching «ñ» is like the Russian «и» /
«й» case. In practice this is welcome, not annoying: people in Spain routinely write without ñ and
accents when typing fast (chat, URLs, hashtags, web search), and Google search, contacts search
and most Android apps already treat «espana» as finding «España». Typing «pena» and also seeing an
app with «Peña» in the name, or «ano» matching «año», is harmless in an app launcher. The one-way
rule (typing «ñ» does not match «n») is also what I would expect.

The same goes for «ü» (U+00FC, «pingüino»), the acute vowels, and Catalan/Galician «ç», «à», «è»,
«ò», «ï»: matching them from the plain letter is exactly what users want.

## Notes

- Pattern 1 contradicts the plan's explicit one-way rule. I still list it because the failure
  case (user typed the correct accent, label lacks it, nothing is found) feels like a bug to a
  Spanish user, whereas the case the one-way rule protects (typing «é» to exclude names with «e»)
  basically never happens in Spanish. I am not sure how often autocorrect actually inserts accents
  into a launcher search field; it depends on whether the field allows suggestions.
- Phonetic spelling confusions (b/v, ll/y «yeísmo», silent h, c/z/s «seseo») and texting
  abbreviations («k» for «qu», «x» for «ch» / «por») are common in Spain but are spelling errors,
  not character equivalences. I would not add them: not needed.
- Not specific to Spanish, but common on Spanish phones: typographic apostrophe ’ U+2019 in names
  like «McDonald’s» or «Domino’s» vs. the keyboard's ' U+0027 (and Catalan «L’Hospitalet»,
  «d’Andorra»). NFKC does not unify them. Treating U+2019 and U+0027 as the same would be nice to
  have, but it belongs to a language-independent punctuation rule.
- Keyboard intermediate states: the Gboard Spanish layout uses long-press, not dead keys, so
  there is no intermediate state. With a hardware keyboard, a dead acute followed by a space
  produces a lone ´ U+00B4, which NFKC turns into space + U+0301; this is an edge case and not
  worth handling.
- Inverted punctuation ¿ ¡ and the digraphs «ch», «ll», «rr» do not affect app search.
- Digits: Spain uses ASCII digits only. Not needed.
