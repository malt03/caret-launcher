# Kazakh (kk)

## Patterns

### 1. Kazakh-specific Cyrillic letters typed as their Russian base letters

- Characters (none of them decompose under NFD, so the planned change does not cover them):
  - ә U+04D9 / Ә U+04D8 ← а U+0430
  - ғ U+0493 / Ғ U+0492 ← г U+0433
  - қ U+049B / Қ U+049A ← к U+043A
  - ң U+04A3 / Ң U+04A2 ← н U+043D
  - ө U+04E9 / Ө U+04E8 ← о U+043E
  - ұ U+04B1 / Ұ U+04B0 ← у U+0443
  - ү U+04AF / Ү U+04AE ← у U+0443
  - һ U+04BB / Һ U+04BA ← х U+0445
  - і U+0456 / І U+0406 ← и U+0438 (also ← Latin i U+0069, see pattern 2)
- Direction: one-way. The plain Russian letter should find the Kazakh letter (typing «сагат» finds «Сағат»), but a Kazakh letter should only find itself (typing «қ» should not find words with plain «к»). This works the same way as the planned one-way diacritic matching.
- Frequency: very common. Many people in Kazakhstan type on a Russian layout, or on a phone where the Kazakh letters take an extra step to reach. Dropping the Kazakh letters («казак» for «қазақ», «рахмет», «кунтизбе» for «күнтізбе») is the normal informal way to write Kazakh in chats and search boxes. Even people with the Kazakh layout often skip the extra letters when typing fast.
- Examples of app names in the Kazakh Android UI (see Notes about exact strings):
  - «Сағат» (Clock), typed as «сагат»
  - «Күнтізбе» (Calendar), typed as «кунтизбе» / «күнтизбе»
  - «Қазпошта» (Kazpost), typed as «казпошта»
  - «Ойындар» / «Ойын» (Games), no special letters, so no issue
  - «Хабарлар» (Messages), no special letters, so no issue
  - «Параметрлер» (Settings), no special letters, so no issue
- Need: must. Without it, a Kazakh user on a Russian keyboard (a very common setup) finds nothing once the query reaches the first Kazakh-specific letter, and the launcher feels broken.

### 2. Cyrillic і (U+0456) and Latin i (U+0069)

- Characters: і U+0456 / І U+0406 ↔ i U+0069 / I U+0049
- Direction: one-way. Latin «i» should find Cyrillic «і». The reverse is not needed.
- Frequency: occasional. The glyphs look the same, and before Kazakh layouts were widespread people often typed Latin i in Cyrillic Kazakh text. Today it shows up mostly when switching between Latin and Russian layouts, or in text pasted from elsewhere. With pattern 1, «и» already covers most cases.
- Example: «Күнтізбе» typed with a Latin i as «кунтiзбе».
- Need: nice to have. Mixed-script queries are rarer than pattern 1, but cheap to support.

### 3. Cyrillic and Latin scripts for Kazakh (transliteration)

- Characters: the whole alphabet, e.g. қ ↔ q, ғ ↔ ğ / gh, ш ↔ ş / sh, ң ↔ ñ / ng, ә ↔ ä, ө ↔ ö, ү ↔ ü, ұ ↔ ū, ы ↔ ı / y, і ↔ i
- Direction: two-way in theory.
- Frequency: low for app names. Cyrillic is still the official script and what the Android UI and almost all app names use. There is a government plan to switch to Latin (several revisions, the latest in 2021), but it has not reached everyday use. Brand names that are already Latin (Kaspi.kz, Halyk, Kolesa.kz, Krisha.kz, eGov Mobile, 2GIS) are written in informal English-style Latin, not the official Kazakh Latin alphabet, so they would not benefit from a strict mapping.
- Latin letters with marks (ä, ğ, ñ, ö, ş, ū, ü) already work one-way with the planned NFD matching.
- Need: not needed for now. If Latin Kazakh comes into real use, consider it again. Users can register a search string (e.g. «каспи» for Kaspi.kz) for cross-script brand names.

## Effects of the planned decomposition

- й (U+0439) → и + U+0306: «и» will find words with «й», e.g. typing «ои» matches «Ойындар». Й is a separate letter in Kazakh, but this only adds a few extra matches in the prefix/partial results, and users on Russian layouts sometimes leave out the breve anyway. Acceptable; not a problem.
- ё (U+0451) → е + U+0308: «е» finds «ё». Ё appears only in Russian loanwords, and people usually write е for it anyway. This is welcome.
- None of the Kazakh-specific letters (ә ғ қ ң ө ұ ү һ і) decompose, so the planned change neither helps nor hurts them (this is why pattern 1 needs its own mapping).
- Otherwise: none.

## Notes

- I am not fully sure about the exact Kazakh strings Google and phone makers use for system apps (e.g. whether Settings is «Параметрлер» or «Баптаулар», and whether Calendar is «Күнтізбе»). They differ between vendors and Android versions. The point of the examples is only that common app names contain ғ, қ, ү, і, etc.
- ү and ұ both map to Russian у, so «у» should find both. Native speakers do not mix up ү and ұ when they use the Kazakh layout, so no mapping between ү and ұ is needed.
- In pattern 1, «и» for «і» is the most common substitution, but some people use «ы» or Latin «i» instead, depending on the word. Only «и» and Latin «i» seem worth supporting.
- Some people also write «х» for «һ», but һ appears almost only in Arabic/Persian loanwords and is rare in app names. Including it costs nothing.
- In the 2021 Latin alphabet draft, I believe ы is written as ı (U+0131, dotless, no decomposition) and і/и/й as i / İ, but I am not certain. It does not matter much while pattern 3 is "not needed".
- Pattern 1 is basically the same problem other Cyrillic languages with extra letters have (Uzbek Cyrillic ғ қ ҳ ў, Kyrgyz ң ө ү, Tatar, Bashkir, Mongolian ө ү). One shared "Cyrillic letter with extra mark → Russian base letter" table could serve all of them.
