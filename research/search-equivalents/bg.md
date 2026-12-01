# Bulgarian (bg)

Answered from the point of view of a native Bulgarian Android user.

## Patterns

### 1. Cyrillic ⇔ Latin (transliteration, including "shlyokavitsa")

Bulgarian is written only in Cyrillic, but most app names a Bulgarian user has are in Latin script. Some are global apps (Viber, Messenger, Facebook, Instagram, TikTok, YouTube, Gmail, Revolut, Glovo). Many are also Bulgarian brands that brand themselves in Latin script: eMAG, OLX.bg, Bazar.bg, DSK Smart, Fibank, UBB Mobile, Postbank, Yettel, A1, Vivacom, Econt, Speedy, Kaufland, Lidl Plus, BILLA. On a phone whose UI is in Bulgarian, the system and Google apps show Cyrillic labels instead: Настройки, Камера, Телефон, Съобщения, Контакти, Часовник, Календар, Галерия, Файлове, Калкулатор, Карти, Снимки, Диск, Google Play Магазин.

Almost every Bulgarian has two layouts (Bulgarian + English) and switches with the globe key or a space-bar swipe. Because the keyboard is always open in this launcher, it often comes up in the "wrong" layout for the app the user wants. There are two common cases:

- The user is in the Bulgarian layout and types the start of a Latin-named app in Cyrillic: "ви" for Viber, "ин" / "инста" for Instagram, "те" for Telegram, "ре" for Revolut. The most common case is "А1": the Bulgarian layout gives Cyrillic А (U+0410), so the Latin "A1" (U+0041) is not found, even though it looks identical.
- The user is in the English layout and types a Cyrillic-named app in Latin (shlyokavitsa): "nastroiki" / "nastroyki" for Настройки, "kamera" for Камера, "saobshteniya" / "suob6tenia" for Съобщения, "chasovnik" / "4asovnik" for Часовник.

The official transliteration (Streamlined System, law of 2009) is letter by letter and is a reasonable base. Code points are U+0430–U+044F (lowercase; uppercase is handled by lowercasing):

| Cyrillic | Official | Common informal alternatives |
|---|---|---|
| а б в г д е з и к л м н о п р с т у ф | a b v g d e z i k l m n o p r s t u f | в → w |
| ж (U+0436) | zh | j |
| й (U+0439) | y | i, j |
| х (U+0445) | h | x |
| ц (U+0446) | ts | c |
| ч (U+0447) | ch | 4 |
| ш (U+0448) | sh | 6 |
| щ (U+0449) | sht | 6t, sht |
| ъ (U+044A) | a | u, y, 1 |
| ь (U+044C) | y | (only in "ьо" → yo) |
| ю (U+044E) | yu | iu, ju |
| я (U+044F) | ya | ia, ja, q |

- Direction: ideally both directions (Cyrillic query → Latin name, Latin query → Cyrillic name). The practical way to get both is to fold both sides to Latin with the official table, as is done with katakana → hiragana. Cyrillic query → Latin name is the more valuable direction, because most app names are Latin and the "А1" case is very common.
- Limits: letter-by-letter transliteration only helps when the name is spelled phonetically. "ин" → Instagram, "тикток" → TikTok, "ви" → Viber, "а1" → A1 and "ре" → Revolut work. The usual Bulgarian spellings of English names do not work: "вайбър" (vaybar ≠ viber), "ютуб" (yutub ≠ youtube), "гугъл" (gugal ≠ google), "фейсбук" (feysbuk ≠ facebook). Short prefixes usually work; whole words often do not. Whole-word cases like these are better handled by the user's own search strings.
- How often: very often. Switching layouts is part of daily typing for Bulgarians.
- Necessity: **nice to have** (strong nice to have). The single most useful piece is the Cyrillic query → Latin name direction with the official table, which fixes "А1", "ви", "ин", "те" and similar. Informal shlyokavitsa variants (4, 6, q, w, j) are lower priority.

### 2. Cyrillic / Latin look-alike letters (homoglyphs)

а/a, е/e, о/o, р/p, с/c, у/y, х/x, к/k and the uppercase В/B, Н/H, М/M, Т/T look the same but are different code points. The real problem case is "А1" vs "A1" (above). Matching by shape is **not needed** as a separate rule. Shape and sound disagree (Cyrillic р sounds like "r" but looks like "p"; с sounds like "s" but looks like "c"), so a shape-based mapping would conflict with transliteration. Transliteration (pattern 1) already covers the realistic cases (а, е, о, к, м, т).

### 3. Ѝ / ѝ (U+040D / U+045D)

The pronoun "ѝ" ("her") is written with a grave accent to tell it apart from the conjunction "и". It decomposes to и + U+0300, so the planned rule already makes "и" find "ѝ". It almost never appears in app names. Nothing extra is **needed**.

### Not applicable to Bulgarian

- Positional letter forms: none.
- Digits: only Western Arabic digits 0–9 are used. Not needed.
- Simplified/traditional characters: not applicable. The pre-1945 spelling (ѣ, ѫ, final ъ) is not used in app names. Not needed.
- Keyboard intermediate states: Cyrillic input on Gboard has no composition step, and й, щ, ю, я are typed as single keys. Not needed.

## Effects of the planned decomposition

None that would really hurt. Details:

- й (U+0439) → и + U+0306. With the planned one-sided rule, "и" will also find names with "й" (for example "мои" also matches "Мой …", and "краи" matches "Край …"). In Bulgarian, й is a separate letter. Still, the extra matches are few, and partial matching already brings in many unrelated names. Bulgarians always type й with its own key, so the leniency rarely helps either, but it does not hurt. Ranking matches with the exact letter above matches through the dropped diacritic is enough. The reverse ("й" does not find "и") is correct.
- ѐ (U+0450, е + grave) and ѝ (U+045D) are used only to mark stress or tell words apart. Matching them from plain е / и is what a user would expect.
- No other Bulgarian letter decomposes.

## Notes

- If transliteration (pattern 1) is added, apply it to precomposed letters **before** NFD. Otherwise й becomes и + breve, which then becomes "i" instead of the official "y".
- Multi-letter outputs (ж → zh, щ → sht, ю → yu, я → ya, ц → ts) interact with prefix matching. A query ending in "ж" becomes "zh", so it needs "zh" in the name and will not match a name with just "z". That is fine, but a query letter must not be cut in the middle of its output.
- Folding everything to Latin also means that a single Cyrillic "с" now lists Latin "s…" apps (Spotify, Speedy). I consider that desirable, but it adds results for one-letter queries.
- I am unsure what share of Bulgarian users run the phone UI in English (in which case system apps have Latin names and the Latin → Cyrillic direction matters less). My impression is that it is a sizeable minority, especially among younger users.
- Spelling confusion from vowel reduction (unstressed а/ъ, о/у, е/и, and я/е) is common in casual writing, but it is a spelling mistake, not a script equivalence. It should not be folded.
- I was not able to check the exact current Play Store labels of every Bulgarian brand app listed above (for example whether the A1 app is shown as "A1", "Моят А1" or "My A1"). The general point that Bulgarian brands use Latin names holds.
