# German (de)

## Patterns

### 1. Umlaut digraphs: „ae“ / „oe“ / „ue“ → „ä“ / „ö“ / „ü“

- Characters: `ae` (U+0061 U+0065) → `ä` (U+00E4), `oe` (U+006F U+0065) → `ö` (U+00F6), `ue` (U+0075 U+0065) → `ü` (U+00FC), plus the uppercase forms `Ä` (U+00C4), `Ö` (U+00D6), `Ü` (U+00DC), which lowercasing already folds.
- Direction: one-way. A digraph in the query should match an umlaut in the app name („tuev“ finds „TÜV“). An umlaut in the query should not match a digraph in the name, or „ä“ would hit things like „Michael“ or „Aero…“.
- Frequency: medium. The German keyboard on Android (Gboard's QWERTZ, Samsung Keyboard) has ä/ö/ü keys or long-press entries, so most users type the umlaut or just the plain vowel, which the planned decomposition already covers („mull“ finds „Müll…“). The digraph is the standard fallback spelling when there is no umlaut, though: in URLs, e-mail addresses and domain names, and for anyone using an English layout. Many people learned it as "the" correct ASCII spelling. A typical case is someone with an English or multilingual keyboard (common among expats and people who switch layouts) typing „muenchen“ or „gruen“.
- Mid-typing: someone typing „mue…“ sees „Müller…“ match at „mu“ (through decomposition), then loses it at „mue“ unless this rule exists. That flicker is the strongest reason for the rule.
- Examples of Android app names: „MÜNCHEN NAVIGATOR“ (MVG) / „MVG Fahrinfo München“, „TÜV“ apps, „Bürgerservice“ / city apps such as „Köln“, „Düsseldorf“, „Nürnberg“, „Lösungen“, „Grün…“, „Bücher“, „Zähler“, „Wörterbuch“ (dictionary apps), „Öffi“ (public transport app), „ÖBB“ (Austrian railways), „Ärztekammer“, „Ö3“ (Austrian radio), „Hörbücher“.
- Need: nice to have (close to must for a minority of users).

### 2. „ss“ ↔ „ß“

- Characters: `ß` (U+00DF), its capital `ẞ` (U+1E9E, lowercases to ß), and `ss` (U+0073 U+0073). NFKC and simple lowercasing leave ß alone; only full case folding turns it into „ss“.
- Direction: both ways, but for different reasons.
  - `ss` in the query → `ß` in the name: essential. On phone keyboards ß is only a long-press on „s“, so many people just type „ss“. Swiss German writing does not use ß at all („Strasse“, „Fussball“), so Swiss users will never type it.
  - `ß` in the query → `ss` in the name: useful because app names in all caps write ß as „SS“ („FUSSBALL.DE“, „STRASSE“), and Swiss apps spell these words with „ss“. Someone who types „fußball“ expects „FUSSBALL.DE“.
  - The second direction carries a small risk of false positives: „ß“ would also hit words that really contain „ss“ („Messenger“, „Wasser“). That seems harmless, because typing ß in a query nearly always means the word is German.
- Frequency: ß is rare in app names overall, but common in everyday words that show up in app and shortcut names: „Fußball“, „Straße“ / „Straßenbahn“, „Grüße“, „Maß“, „groß“, „heiß“, „Gießen“, „Weißwurst“.
- Examples of Android app names: „FUSSBALL.DE“ (DFB's official amateur football app, written in caps with SS), „Fußball Bundesliga“-type apps, „kicker“ (no ß, but users search „fussball“ / „fußball“ for these), „Straßenbahn“ / tram timetable apps, „Großer Preis“ / „Großstadt…“ titles. Note that ß is never decomposed by NFD, so neither direction works right now.
- Need: must for `ss` → `ß` (Swiss users, and anyone who skips the long-press); nice to have for `ß` → `ss`.

### 3. Hyphens, dots and spaces inside names (nice to have, not strictly a character pair)

- Characters: `-` (U+002D) and also `‐` (U+2010) / `‑` (U+2011), `.` (U+002E), and space (U+0020).
- Direction: one-way. A query without punctuation or spaces should match a name with them („email“ → „E-Mail“, „webde“ → „WEB.DE“, „wetteronline“ → „Wetter Online“). The reverse matters less.
- Frequency: high in German. Official German spelling hyphenates many compounds and abbreviations: „E-Mail“, „E-Book“, „S-Bahn“, „U-Bahn“, „DB-Navigator“ (often written that way by users), „Post-App“.
- Examples of Android app names: Samsung's mail app is called „E-Mail“ in German, along with „WEB.DE Mail“, „GMX Mail“, „S-Bahn München“, „wetter.com“, „Mein O2“, „E-Rezept“ (the official gematik app „Das E-Rezept“), „ID Wallet“.
- Need: nice to have. Typing „e-m“ is easy enough, but „email“ failing to find „E-Mail“ will feel broken to many users.

### Not applicable to German

- Two scripts for one language: no (Latin only; Fraktur and long s „ſ“ U+017F are historical, and NFKC already maps ſ → s).
- Position-dependent letter forms: no (apart from ſ/s, already handled).
- Digit variants: no, German uses only ASCII digits.
- Simplified/traditional Chinese: not applicable.
- Intermediate keyboard states: no. Gboard and Samsung Keyboard insert precomposed ä/ö/ü/ß directly. Hardware dead keys (´ then e) also produce the finished character.

## Effects of the planned decomposition

None that bother me. A German speaker treats ä/ö/ü as a/o/u with an umlaut rather than as letters of their own; dictionary sorting (DIN 5007-1) even files „ä“ under „a“. So „schon“ also finding „schön“, or „bar“ also finding „Bär“, matches expectations and is welcome when the umlaut is skipped. The one-way rule (typing „ü“ does not match „u“) is also what I would expect.

Small caveat on ranking: when the query has no umlaut, a name that matches exactly without umlauts should rank above one that matches only through decomposition (e.g. „Bar…“ before „Bär…“ for the query „bar“). This is a ranking preference, not a correctness problem.

## Notes

- I am not fully certain of the exact current Play Store titles of every example app above (titles change often). The spelling patterns themselves („E-Mail“, „FUSSBALL.DE“ in caps, „ÖBB“, „S-Bahn …“) are very common in German app names.
- For the „ae/oe/ue“ rule, matching a two-character query sequence against one character in the name makes prefix and substring position bookkeeping harder. If only one variant is feasible, I would make it work at least for prefix matches.
- „ae/oe/ue“ must stay one-way (query digraph → name umlaut). Many ordinary words contain these letter pairs without being umlauts („Michael“, „Aero“, „Steuer“, „neue“, „Quelle“, „Poesie“), so treating „ü“ in a query as equal to „ue“ in a name would give odd hits.
- „ss“ → „ß“ is the item I am most confident about, especially for Swiss users (de-CH), who never write ß.
- Swiss and Austrian users have no extra pairs beyond the ones above. Swiss German texts sometimes use French accents („Café“, „Crème“), which the planned decomposition already handles.
