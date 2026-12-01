# Romanian (română)

## Patterns

### 1. «ș» / «ş» and «ț» / «ţ» (comma below vs. cedilla)

- Characters:
  - «ș» U+0219 (S WITH COMMA BELOW) = «s» + U+0326, and «ş» U+015F (S WITH CEDILLA) = «s» + U+0327
  - «ț» U+021B (T WITH COMMA BELOW) = «t» + U+0326, and «ţ» U+0163 (T WITH CEDILLA) = «t» + U+0327
  - Capitals: «Ș» U+0218 / «Ş» U+015E, «Ț» U+021A / «Ţ» U+0162 (lowercasing already maps them to the small forms above)
- Direction: both ways. For a Romanian reader these are the same letter; the cedilla forms exist only because of a historical encoding mistake (ISO 8859-2, Windows-1250 and early Unicode had no comma-below letters, so the Turkish cedilla letters were used instead). Under the planned rule the two forms stay different, because the marks are different (U+0326 vs U+0327): «ș» would not find «ş» and «ţ» would not find «ț». Plain «s» / «t» already find both, which helps, but a user who types the diacritic should find either spelling.
- How often: very common. The correct comma-below forms are what current Gboard (Romanian layout, long-press on s / t) and iOS produce, but a lot of text still uses the cedilla forms: older Windows keyboard layouts ("Romanian (Legacy)"), text copied from older websites, and app names and developer strings typed on such systems. In practice, both forms appear in app names on Google Play, often mixed even inside the same developer's listing. The user cannot see the difference on screen, so a failed match would look like a bug.
- Examples: app names with «ș» / «ț» such as «Știrile ProTV», «Ghișeul.ro», «Poșta Română», «Rețete», «Vreme / Meteo România», bank and utility apps with «Plăți», «Facturi și plăți», «Bilete de tren»; the same words appear with «Ş» / «ţ» in older listings. Registered search texts typed by the user on a laptop and synced are also likely to contain the cedilla forms.
- Need: must

Implementation note: the simplest way is to map U+0327 to U+0326 (or the other way) only after «s» / «t» (and «S» / «T»), or equivalently to map «ş»→«ș» and «ţ»→«ț» before decomposition. Mapping cedilla to comma below in general is not right, because «ç» (French, Turkish) must keep its cedilla.

### 2. Diacritic typed in the query, app name written without diacritics

- Characters: «ă» U+0103 (a + U+0306), «â» U+00E2 (a + U+0302), «î» U+00EE (i + U+0302), «ș» / «ş», «ț» / «ţ» in the query, against plain «a», «i», «s», «t» in the app name.
- Direction: one way, from the marked letter in the query to the unmarked letter in the name («ș» finds «s», «ă» finds «a»). This is the reverse of the planned one-way rule.
- How often: common. Romanians write without diacritics very often (SMS habits, older software, many brands avoid them), so a lot of app names are plain ASCII where the correct spelling has diacritics: e.g. «Stiri», «Retete», «Vremea», «Romania», «Plati», «Posta». On the other side, Gboard with the Romanian layout autocorrects and suggests words with diacritics, so the query can easily end up as «știri» or «rețete» even if the user did not type the mark deliberately. Then the planned rule would fail to find «Stiri».
- Examples: user types «știri» (Gboard suggestion) and the app is listed as «Stiri ...»; user types «românia» and the app is «... Romania».
- Need: nice to have. The user can usually delete the diacritic and type the plain letter, and with the planned rule the plain letter finds both forms, so most users will learn to type without diacritics. But because the keyboard itself inserts the diacritics, treating Romanian diacritics as fully equivalent (both ways) would feel more natural to a Romanian user than the one-way rule.

### 3. «â» / «î» (same sound, spelling reform of 1993)

- Characters: «â» U+00E2 and «î» U+00EE. Both are the same vowel /ɨ/. Before 1993 (and still in the Republic of Moldova until 2010, and by some people today) it was written «î» inside words too: «pîine» vs. «pâine», «cîine» vs. «câine», «sînt» vs. «sunt», «Romînia» vs. «România».
- Direction: both ways.
- How often: rare in app names. Almost all current app names use the post-1993 spelling, and «România» was always spelled with «â». Some older users and some Moldovan users still type «î» in the middle of words.
- Examples: «Pâine», «Mâncare», «Câini și pisici» vs. «Pîine», «Mîncare». No app I know of uses the old spelling.
- Need: not needed (the plain «a» / «i» query already finds both, and full words are rarely affected).

### 4. Romanian / Moldovan in Cyrillic

- The Moldovan variety of Romanian was written in Cyrillic in the Moldavian SSR (and still is in Transnistria). Not relevant to Android app names for Romanian users today; transliteration between scripts is not expected.
- Need: not needed

### Other categories

- Final or positional letter forms: none.
- Digits: only ASCII digits are used.
- Simplified / traditional Chinese: not applicable.
- Intermediate keyboard states: none. Gboard's Romanian layout commits «ă», «â», «î», «ș», «ț» directly (long press or the dedicated keys); there is no dead-key or composing state.
- «ã» (a with tilde, U+00E3) is sometimes seen in place of «ă» in badly encoded text, but this is rare and not worth a rule.

## Effects of the planned decomposition

none

«ă», «â», «î», «ș» and «ț» are separate letters of the Romanian alphabet (they sort after «a», «i», «s», «t»), and there are minimal pairs («fata» / «fată», «peste» / «pește», «tara» / «țara»). Still, letting the plain letter find the letter with the diacritic is exactly what Romanian users expect, because writing without diacritics is so common that every Romanian reads «peste» as possibly «pește». Unlike Russian «и» / «й», nobody would be surprised or annoyed that «s» finds «ș». The only problems are the opposite ones described in Patterns 1 and 2: the diacritic in the query being too strict.

## Notes

- I am confident about Pattern 1 (cedilla vs. comma below). It is the best-known Romanian text-encoding problem, and it affects search everywhere (web search engines and phone contact search treat them as the same).
- Pattern 2 conflicts with the general design of the planned decomposition (a marked letter should not find an unmarked one). For Romanian the cost of making the marks fully symmetric seems low, but I am not sure whether you want language-specific exceptions here; if not, the planned behaviour is acceptable because typing the plain letter always works.
- I am not certain of the exact Google Play titles of the app examples (for example whether a given news or bank app is listed as «Știrile ProTV» or «Stirile ProTV», or with «ş» vs. «ș»). The examples show the kind of names involved, not verified listings.
- Users from the Republic of Moldova use the same Latin alphabet and the same issues apply; Moldovan apps may use the cedilla forms even more often because of older software.
