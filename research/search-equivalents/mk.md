# Macedonian (mk)

## Patterns

### 1. Latin input for Cyrillic app names (romanization)

- Characters: the Macedonian Cyrillic alphabet (U+0400–U+045F range: а б в г д ѓ е ж з ѕ и ј к л љ м н њ о п р с т ќ у ф х ц ч џ ш) vs. Latin letters, often as digraphs.
  Common correspondences (official romanization first, informal variants after the slash):
  - а→a, б→b, в→v, г→g, д→d, е→e, з→z, и→i, ј (U+0458)→j, к→k, л→l, м→m, н→n, о→o, п→p, р→r, с→s, т→t, у→u, ф→f, х→h, ц→c
  - ѓ (U+0453)→gj / g / dj
  - ж (U+0436)→zh / z / x
  - ѕ (U+0455)→dz
  - ќ (U+045C)→kj / k / c / ch
  - љ (U+0459)→lj / l
  - њ (U+045A)→nj / n
  - ч (U+0447)→ch / c
  - џ (U+045F)→dj / dzh / dz
  - ш (U+0448)→sh / s / x
- Direction: one way. Latin input finds a Cyrillic name ("kamera" finds "Камера"). The other way (Cyrillic input finding Latin names, e.g. "вибер" finding "Viber") is not needed: brand names are transliterated inconsistently (Facebook → Фејсбук / Фејзбук) and users who want "Viber" just type "viber".
- How often: very common. Many Macedonians keep an English (QWERTY) keyboard as the default on the phone and write in Latin ("шљокавица"/"латиница" habit) in chats, even though they read Cyrillic. With a Macedonian-localized phone, system and Google apps get Cyrillic names, so the user types Latin and gets nothing.
- Examples (Android/Google apps in Macedonian locale; see Notes on exact strings):
  - "poraki" → "Пораки" (Messages)
  - "kamera" → "Камера" (Camera)
  - "kontakti" → "Контакти" (Contacts)
  - "telefon" → "Телефон" (Phone)
  - "kalendar" → "Календар" (Calendar)
  - "chasovnik" / "casovnik" → "Часовник" (Clock)
  - "postavki" → "Поставки" (Settings)
  - "fotografii" → "Фотографии" (Photos)
  - "kalkulator" → "Калкулатор" (Calculator)
  - "datoteki" → "Датотеки" (Files)
  - Local apps with Cyrillic names, e.g. banking or news apps.
- Need: nice to have (strong). Most third-party apps already have Latin names, so it mainly affects system/Google apps; but for those it is exactly the hiragana/katakana-like situation: the same word, two scripts, and the user does not think of them as different. Since users can also register their own search strings, a workaround exists, which is why I don't say "must".
- Implementation hint: it is safer to generate Latin keys from the Cyrillic name (Cyrillic → Latin, possibly several variants) and match the Latin query against them, than to convert the Latin query into Cyrillic (digraphs like "zh", "nj", "dz" are ambiguous in that direction).

### 2. ѐ / ѝ (grave accent on е / и)

- Characters: ѐ (U+0450) = е (U+0435) + U+0300, ѝ (U+045D) = и (U+0438) + U+0300 (and capitals Ѐ U+0400, Ѝ U+040D).
- Direction: one way, е finds ѐ, и finds ѝ. This is exactly what the planned decomposition already does.
- How often: rare in app names. ѝ is the pronoun "her" (vs. "и" = "and"), ѐ is used to disambiguate words like "сѐ". Users usually type plain е/и.
- Examples: no real app names I know of; possibly app descriptions/long names like "Сѐ за ...".
- Need: already covered by the planned decomposition; nothing extra needed.

### Not applicable to Macedonian

- Position-dependent letter forms: none.
- Digit types: only ASCII digits are used.
- Simplified/traditional: not applicable.
- Keyboard intermediate states: none. The standard Macedonian keyboard (including Gboard) has dedicated keys for ѓ, ќ, ѕ, ј, љ, њ, џ; there is no composition step. ѐ/ѝ are reached by long-press but the result is the finished character.
- Look-alike Latin/Cyrillic letters (Cyrillic ј/ѕ/а/о/е/с/р vs Latin j/s/a/o/e/c/p): users don't mix them when typing on one keyboard layout, so no special handling needed beyond pattern 1.

## Effects of the planned decomposition

- ѓ (U+0453) decomposes to г (U+0433) + U+0301, and ќ (U+045C) to к (U+043A) + U+0301 (also Ѓ U+0403, Ќ U+040C). In Macedonian ѓ and ќ are separate letters of the alphabet, not "г/к with an accent", so this is the same case as Russian "й".
  - Effect: "г" will also find names containing "ѓ", "к" will also find "ќ" (e.g. "кук" would match "куќа", "ке" would match "...ќе...").
  - My opinion: acceptable, not harmful. The app list on a phone is small, so a few extra hits don't hurt, and it actually helps people who habitually drop the diacritic (very common when writing in Latin: "k" for "ќ", "g" for "ѓ"). The reverse (typing "ќ" and getting "к") does not happen, which is correct.
- The other Macedonian-specific letters (ј U+0458, љ U+0459, њ U+045A, џ U+045F, ѕ U+0455) have no canonical decomposition, so they stay distinct, which is fine.
- No other unwanted examples.

## Notes

- I'm not 100% sure of the exact Macedonian strings Google/AOSP uses for every system app (e.g. Settings might be "Поставки" or "Подесувања", Files might be "Датотеки" or "Files by Google"); please verify on a device set to Macedonian. The romanization point holds regardless of the exact word.
- Informal Latin spelling is not standardized (ч as "c" or "ch", ш as "s" or "sh", ж as "z", "zh" or "x", ќ as "k", "kj" or "c"). If romanization is implemented, generating several variants (or using a lenient scheme where diacritic-type letters map to the base Latin letter as well as to the digraph) would cover most real typing.
- The romanization need is the same in Serbian (where Latin is even official), so a shared Cyrillic → Latin mechanism for Serbian/Macedonian could be considered; the mappings differ only in a few letters (Macedonian ѓ/ќ/ѕ vs Serbian ђ/ћ).
