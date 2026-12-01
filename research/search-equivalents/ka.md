# Georgian (ka)

## Patterns

Modern Georgian is written in one script, Mkhedruli (U+10D0..U+10FA), with no diacritics, no positional letter forms, no ligatures that matter for search, and Western Arabic digits. So there is very little to add. What I checked (Python `unicodedata`, Unicode 16.0): no letter in the Georgian blocks (U+10A0..U+10FF, U+1C90..U+1CBF, U+2D00..U+2D2F) has a canonical decomposition. The only NFKC change is U+10FC MODIFIER LETTER GEORGIAN NAR (ჼ) -> U+10DC ნ, which the current normalization already does.

1. **Mtavruli (U+1C90..U+1CBF) vs Mkhedruli (U+10D0..U+10FF)**: Mtavruli is the "all caps" form of the same letters, for example ᲡᲐᲥᲐᲠᲗᲕᲔᲚᲝ (U+1CA1 U+1C90 ...) vs საქართველო (U+10E1 U+10D0 ...). Georgian has no real upper/lower case in running text; Mtavruli is used only for emphasis, headings, signs and logos, always for the whole word. A user always types Mkhedruli (Gboard's Georgian layout has no Mtavruli), so a label written in Mtavruli must still be found.
   - Direction: both ways. It is a plain case pair: Unicode 11 added case mappings, and lowercasing Mtavruli gives Mkhedruli. The existing lowercase step already makes `"ᲡᲐᲥᲐᲠᲗᲕᲔᲚᲝ".lowercase(Locale.ROOT) == "საქართველო"` (checked in Python; Android's ICU at minSdk 37 has the same data).
   - Frequency: rare in app labels. Most labels are Mkhedruli or Latin. I cannot name a specific Play Store app whose launcher label is in Mtavruli, but it is plausible for a brand that uses an all-caps logo.
   - Inclusion: **must**, but it is **already covered** by step 2 (lower case). Nothing new is needed; maybe add a test.

2. **Typing Georgian words in Latin letters (transliteration / the wrong keyboard layout)**: many Georgians, especially before Georgian keyboards were common on phones, write Georgian in Latin letters ("gamarjoba" for გამარჯობა). The standard Georgian keyboard layout is phonetic and follows the English QWERTY keys (a->ა, b->ბ, k->კ, t->ტ, Shift+T->თ, Shift+S->შ, Shift+C->ჩ, Shift+W->ჭ, Shift+R->ღ, Shift+J->ჟ, Shift+Z->ძ, and so on), so "kalkulatori" typed on the English layout is letter for letter what the Georgian layout would give as კალკულატორი. Informal transliteration also uses digraphs and digits ("sh", "ch", "dz", "gh", "kh", "ts", "4" for ჩ, etc.), and these are not consistent between people.
   - Direction: one way, a Latin query finding a Georgian label (Latin "kalkulatori" -> კალკულატორი "Calculator", "parametrebi" -> პარამეტრები "Settings", "kamera" -> კამერა "Camera"). Never the other way.
   - Frequency: occasional. It happens when the keyboard is still on English after typing something else. It is not a character equivalence, though: one Latin letter maps to several Georgian letters (t -> ტ or თ, k -> კ or ქ, c -> ც or ჩ, s -> ს or შ), and the lowercase step already loses the Shift information that the keyboard layout uses.
   - Inclusion: **nice to have at most, and as a separate feature, not as part of normalization**. Most third-party apps that Georgians use already have Latin labels (TBC Bank, Bank of Georgia, Bolt, Wolt, Glovo), so the problem is mainly the system and Google apps when the phone language is Georgian. The user-defined search strings already let a user add "kalkulatori" by hand.

Not applicable or **not needed**:

- **Asomtavruli (U+10A0..U+10C5) and Nuskhuri (U+2D00..U+2D25)**: the two old ecclesiastical scripts (together Khutsuri). Lowercasing maps Asomtavruli to Nuskhuri, not to Mkhedruli, and nobody types them. They do not appear in app names. Not needed.
- **Archaic letters** ჱ (U+10F1), ჲ (U+10F2), ჳ (U+10F3), ჴ (U+10F4), ჵ (U+10F5), ჶ (U+10F6), and the letters used for Mingrelian/Svan such as ჷ (U+10F7) and ჸ (U+10F8): separate letters, not variants of modern ones, and not in app names. Not needed.
- **Similar-sounding letters** ტ/თ, კ/ქ, პ/ფ, ც/წ, ჩ/ჭ, ქ/ყ (plain/aspirated/ejective consonants): native speakers do not mix them up in writing (only learners do), and treating them as equal would add many false hits. Not needed.
- **Position-dependent forms**: none in Georgian.
- **Digits**: Western Arabic digits only. Letters had numeric values historically, but that is never used in app names. Not needed.
- **Simplified/traditional characters**: not applicable.
- **Intermediate keyboard states**: Georgian keyboards (Gboard and hardware) commit finished letters directly, with no composition and no dead keys. Not applicable.

## Effects of the planned decomposition

none

No Georgian letter has a canonical decomposition and Georgian does not use combining marks, so the planned NFD step changes nothing for Georgian text. The Latin parts of mixed labels behave as for any other language.

## Notes

- The Mtavruli case depends on Unicode 11+ case data. It is fine on Android at minSdk 37 and on recent JDKs for the unit tests, but would break on an old Unicode table (Android 9 and older did not lowercase Mtavruli). Note also that the reverse is not symmetric in title case: Mkhedruli's title case is itself, not Mtavruli. This does not matter as long as the code compares in lower case.
- The Georgian system app names I used as examples (პარამეტრები, კამერა, კალკულატორი) are the usual Georgian words. I did not check the exact strings shipped by each Google app on a device.
- On the transliteration item, I am unsure how much the always-visible keyboard changes things. If the user's Gboard has both English and Georgian, wrong-layout typing will happen sometimes. Handling it properly would need a keyboard-layout-aware mapping applied before lowercasing (to keep the Shift letters), which is out of scope for normalization.
