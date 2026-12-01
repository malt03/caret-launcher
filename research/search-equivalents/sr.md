# Serbian, Cyrillic (sr)

## Patterns

### 1. Latin query → Cyrillic name (Serbian is written in two scripts)

- Characters: Serbian is fully digraphic. Vuk's Cyrillic and Gaj's Latin map letter for letter, and three Cyrillic letters map to two-letter Latin digraphs:
  а a, б b, в v, г g, д d, ђ U+0452 → đ U+0111, е e, ж U+0436 → ž U+017E, з z, и i, ј U+0458 → j, к k, л l, љ U+0459 → lj, м m, н n, њ U+045A → nj, о o, п p, р r, с s, т t, ћ U+045B → ć U+0107, у u, ф f, х h, ц c, ч U+0447 → č U+010D, џ U+045F → dž (d + U+017E), ш U+0448 → š U+0161 (uppercase forms are covered by the existing lowercasing step).
- Direction: one way, Latin query → Cyrillic name. A query typed in Latin should find a Cyrillic name. A Cyrillic query should keep matching the Cyrillic text as it does now.
- Frequency: very high. With the `sr` locale, Android and most OEM skins show system apps in Cyrillic ("Подешавања", "Телефон", "Поруке", "Контакти", "Календар", "Сат", "Камера", "Галерија", "Мапе", "Play продавница"). But a large share of Serbs, probably the majority, type day to day in Latin, often on an English or Serbian Latin keyboard, and often without diacritics. Someone who chose the Cyrillic system locale can still have a Latin keyboard active, and then has no way to find "Подешавања". This is the same kind of problem as hiragana/katakana in Japanese.
- Examples: "podes" → "Подешавања", "kam" → "Камера", "poruke" → "Поруке", "kalendar" → "Календар", "galerija" → "Галерија", "kontakti" → "Контакти", "Play prod" → "Play продавница".
- Combined with the planned decomposition: if the Cyrillic name is transliterated to Latin *with* diacritics (ш → š, ч → č, ћ → ć, ж → ž, џ → dž), the planned one-way NFD rule then also makes diacritic-less Latin work: "podesavanja" → "Подешавања" (ш → š ← s), "cuvar" → "Чувар", "zurnal" → "Журнал". This matters because diacritic-less Latin ("ošišana latinica") is the most common way Serbs type casually.
- Need: must.

### 2. "d" (and "dj") → "đ" / "ђ"

- Characters: query `d` U+0064 (or `dj` U+0064 U+006A) → name `đ` U+0111 (Latin) or `ђ` U+0452 (Cyrillic, through pattern 1). `đ` has no canonical decomposition, so the planned step does not link it to `d`.
- Direction: one way. `d` / `dj` in the query finds `đ` / `ђ`. A query `đ` finds only `đ` (and, through pattern 1, `ђ`).
- Frequency: medium. In diacritic-less Latin, `đ` is the only Serbian letter that the planned decomposition does not reach; `č ć š ž dž` all work. The usual substitutes are `d` in quick typing and `dj` in the traditional ASCII spelling ("Djokovic", "Djurdjevdan", "gradjani"). Few app names contain đ/ђ, so the case is rare but noticeable.
- Examples: "Пронађи мој уређај" / "Pronađi moj uređaj" (Find My Device), typed "uredj" or "ured"; "Управљање уређајем"-style device-care labels; user-registered strings and names such as "Ђорђе", "Đurđevdan".
- Need: `d` → `đ`/`ђ`: must, because without it diacritic-less typing breaks for exactly one letter. `dj` → `đ`/`ђ`: nice to have, since it changes the length (two characters against one) and `d` alone already works.

### 3. Cyrillic query → Latin name (Serbian Latin names)

- Characters: same table as pattern 1, in the other direction (Latin `lj` → `љ`, `nj` → `њ`, `dž` → `џ`, etc.).
- Direction: one way, Cyrillic query → Serbian-Latin name.
- Frequency: low to medium. Many local apps and brands are written in Latin even for Cyrillic users ("KupujemProdajem", "Moj mts", "Yettel", "Halo Oglasi", "Glovo", bank apps such as "mBanking"). A Cyrillic-keyboard user who types "купујем" would like to find "KupujemProdajem". But Latin → Cyrillic transliteration is ambiguous (n+j in "konjunktura" is not њ, d+ž in "nadživeti" is not џ), and most Latin app names are English or brand names whose Cyrillic spelling is phonetic, not letter for letter ("Viber" is "Вајбер", not "Вибер"). People with a Cyrillic keyboard usually know to switch to Latin for such names.
- Need: nice to have (low priority). If done, a simple letter-for-letter mapping is enough; phonetic spellings of English names are out of scope.

### 4. "ћ" ↔ "ч" (and "ć" ↔ "č") confusion

- Characters: `ћ` U+045B / `ч` U+0447; `ć` U+0107 / `č` U+010D.
- Direction: both ways, if done at all.
- Frequency: low for Serbian. Some speakers (especially in areas where the two sounds merged) are unsure which one a word takes, but in Cyrillic writing the confusion is less common than in Croatian/Bosnian Latin writing, and an unsure user typing in Latin would type `c`, which already matches both via patterns 1 and the planned decomposition.
- Need: not needed.

Not applicable to Serbian (Cyrillic): positional letter forms (none), other digit sets (only ASCII digits are used), simplified/traditional Chinese, keyboard composition intermediate states (Gboard's Serbian Cyrillic layout has dedicated keys for ђ, ћ, ј, љ, њ, џ, so there is no intermediate state).

## Effects of the planned decomposition

none

The Serbian Cyrillic letters ђ, ћ, ј, љ, њ, џ have no canonical decomposition, so they stay separate from д, ц/т, и/i, л, н, д/ж, which is correct (they are distinct letters and do not "look like" a base letter with an accent to Serbian readers either). The Serbian alphabet contains no letter like Russian й or Macedonian ѓ/ќ that would decompose.

The only Cyrillic characters in Serbian text that do decompose are accented vowels that are occasionally used to disambiguate words (ѐ U+0450, ѝ U+045D, and vowels with combining accents such as а̑). Having plain `и` find `ѝ` is exactly what users want, since those accents are optional and never typed.

Russian or other foreign Cyrillic letters in app names (e.g. й in a Russian app name) would be found by `и`. This helps Serbian users, whose keyboard has no й key.

## Notes

- Implementation hint for pattern 1: transliterating the Cyrillic *name* into an extra Latin search key works better than transliterating the *query*. If both sides were converted to Latin, a Cyrillic query `ц` would become `c` and then, through the planned decomposition, find `ч` (č) and `ћ` (ć) in Cyrillic names, which is wrong for a Cyrillic typist (ц, ч, ћ are unrelated letters in Cyrillic). Keeping the original Cyrillic key for Cyrillic queries and adding a Latin key for Latin queries avoids this. Since љ, њ, џ become two Latin letters, the highlight of the matched range has to be mapped back to the original characters.
- Prefix matching on a transliterated key also works for partial digraphs: "l" finds "Љ…" (lj), "d" finds "Џ…" (dž), which is expected.
- I am not fully certain of the exact current Serbian Cyrillic labels of every Google and Samsung system app listed above (e.g. whether Google Photos shows "Google слике" or "Фотографије", or the exact label of Find My Device). They are representative of how system app names appear under the `sr` locale.
- Word-level variants (ekavian/ijekavian "Белешке"/"Биљешке", or "Подешавања"/"Поставке") are not character-level, so I left them out.
- Pattern 1 probably also applies to users with the Serbian Latin locale (b+sr+Latn) who have Cyrillic app names from local developers, but that is the less common direction in practice.
