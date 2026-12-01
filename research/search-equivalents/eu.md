# Basque (euskara)

## Patterns

none

Basque is written only in the Latin alphabet: the 26 basic letters plus «ñ» (U+00F1). It has no second script, no contextual or final forms, no native numeral system other than ASCII digits, and Gboard's Basque layout has no composing state (letters are committed directly; «ñ» comes from a long press or its own key). The only letters outside ASCII that a Basque user normally types are «ñ» and, rarely, «ü» and «ç», and all of them decompose, so the planned NFD handling already covers them:

- «ñ» (U+00F1) = «n» + U+0303. Typing «n» finds «ñ» («inaki» finds «Iñaki», «andereno» finds «Andereño»). This matches what people actually do, because «ñ» is often left out when typing quickly or on keyboards without it.
- «ü» (U+00FC) = «u» + U+0308, used only in Souletin (Zuberoa dialect) spelling, never in standard Batua. Typing «u» finds it.
- «ç» (U+00E7) = «c» + U+0327, appears only in some French-side names and old spellings, not in Batua. Typing «c» finds it.

The one-way rule (typing «ñ» does not find «n») is acceptable. Basque app names that contain the sound are normally spelled with «ñ», and a user who bothers to type «ñ» expects «ñ».

## Effects of the planned decomposition

none

«ñ» is a separate letter of the Basque alphabet (it sorts after «n»), but there are almost no word pairs that differ only by «n» / «ñ», and «ñ» is mostly used for palatalized, diminutive or affectionate forms («andereño», «txikiño», «Iñaki»). Having «n» find «ñ» is helpful, not harmful. Unlike Russian «й», no Basque user would see this as matching a different letter.

## Notes

- Many Basque words and place names have an older or Spanish/French spelling besides the standard Batua spelling: «tx» / «ch» («Txakoli» / «Chacolí»), «k» / «c» / «qu», «b» / «v», «s» / «z» («Bizkaia» / «Vizcaya», «Gipuzkoa» / «Guipúzcoa», «Euskadi» / «Euzkadi»), «x» / «sh» / «ch». Users might want «bizkaia» to find an app named with «Vizcaya». These are spelling differences across whole words and do not map one-to-one to characters. Making «b» = «v» or «k» = «c» for every search would add a lot of false matches. Better to leave them to the user's registered search texts and not add character rules.
- Bilingual place names («Vitoria-Gasteiz», «Donostia / San Sebastián», «Iruñea / Pamplona») are aliases, not character equivalents. The decomposition already lets «iruñea» be found by «iruna» and «san sebastian» find «San Sebastián».
- Apps used in the Basque Country are mostly named in Basque or Spanish with plain ASCII letters (e.g. EITB, Euskalmet, Euskotren, Bizkaibus, Kutxabank, Osakidetza, Elhuyar), so in practice character normalization matters very little for Basque. I am not sure of any widely installed app whose name itself contains «ñ», «ü» or «ç».
- Hyphens and spaces in names like «Euskal Herria» / «Euskal-Herria» or «Vitoria-Gasteiz» could matter, but that is about punctuation, not characters, and the question doesn't cover it.
