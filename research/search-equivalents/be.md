# Belarusian (be)

## Patterns

Belarusian Cyrillic has three letters that decompose under NFD (checked with Python's `unicodedata`). The plan covers them in the right direction:

| Letter | Code point | NFD |
|---|---|---|
| ў | U+045E | у (U+0443) + U+0306 (breve) |
| ё | U+0451 | е (U+0435) + U+0308 (diaeresis) |
| й | U+0439 | и (U+0438) + U+0306 (breve) |

"у" finding "ў" and "е" finding "ё" is what I want. People who type on a Russian layout (common in Belarus) have no ў key and type "у". Some people type "е" for "ё" out of habit from Russian. Belarusian spelling always writes ё, so app names have it. The и in й doesn't matter for Belarusian text, because Belarusian has no letter и (see Effects).

Remaining candidates, which the plan doesn't make equal:

1. **Apostrophe variants: ' (U+0027), ’ (U+2019), ʼ (U+02BC)**. Belarusian uses the apostrophe as a letter-like separator where Russian uses ъ: "сям'я", "аб'ява", "п'еса", "з'езд", "Аб'явы". App names and Play titles mix the ASCII apostrophe and the typographic ’ (also ʼ, the "correct" letter apostrophe). Gboard's Belarusian layout has an apostrophe key. Depending on autocorrect and the keyboard, what it inserts doesn't always match the name. Direction: both ways (the three characters should just be one character for matching). Frequency: only for names that contain an apostrophe, which isn't often in app names. When it happens, though, the search stops at the apostrophe for no visible reason. Many users also leave the apostrophe out ("сямя"). I wouldn't go further than unifying the variants. **nice to have** (this also applies to Ukrainian.)

2. **Cyrillic і (U+0456) vs Latin i (U+0069)**. They look identical. On computers people without a Belarusian layout often typed Latin "i" in Belarusian words, and that text sometimes ends up in names (app names published by small developers, shortcuts, the user's own search strings copied from the web). With Gboard's Belarusian layout the user types the Cyrillic і, and a name containing a Latin i would fail at that letter. Direction: both ways, but only for this one pair. Frequency: rare in real app names. **nice to have**, low priority. I wouldn't fold Cyrillic and Latin look-alikes in general (а/a, о/o, с/c, е/e…). An example that comes up: the operator app "Мой A1" uses a Latin A. A Belarusian on a Cyrillic keyboard who types "а1" won't find it, but "мой" works and folding all homoglyphs is risky. **not needed**.

3. **Belarusian і (U+0456) vs Russian и (U+0438)** (and, more loosely, Belarusian шч ↔ Russian щ, ' ↔ ъ, э ↔ е). This isn't one language written two ways. Strictly, it's two languages. In practice, though, most app names in Belarus are in Russian ("Приорбанк", "Белинвестбанк", "Беларусбанк", "Евроопт", "Белпочта", "Яндекс Go"), while a user with the Belarusian keyboard has no и key. Typing "Пріор" or "Белінвест" fails at the і/и letter. The reverse also happens: someone on a Russian keyboard can't type і and types и (or Latin i) for Belarusian names like "Белінвестбанк" or "Банк Дабрабыт" (no і there, but e.g. "Бібліятэка"). Direction would be both ways. But Ukrainian has both і and и as separate letters, so this can't be a global rule. It would have to be limited to Belarusian (by keyboard/locale), and it's still a language mapping rather than a character equivalence. Typing the start of the name ("пр", "бел") already works in most cases. **not needed** (at most nice to have, limited to the be locale).

4. **Łacinka (Belarusian Latin alphabet) vs Cyrillic**. This really is a second script for the same language ("Biełaruś" = "Беларусь"), but the mapping is not letter-for-letter (я → ja/ia, е → je/ie, л → l/ł depending on the following letter, ць → ć, etc.). It's used by a small group (some media, enthusiasts), and I don't know of any Android app names written in it. Typing Latin to find Cyrillic names is general transliteration, not something specific to Belarusian. **not needed**. Within Łacinka, the plan already lets "c s z n u" find "č/ć š/ś ž/ź ń ŭ". Only ł (U+0142) vs l stays distinct, which would matter if Łacinka names existed.

5. **Two orthographies (narkamaŭka, the official one, vs taraškievica, the classical one)**. They differ word by word, not by character: "снег"/"сьнег", "Еўропа"/"Эўропа", "план"/"плян", "свет"/"сьвет". Folding them would mean ignoring ь or mapping э ↔ е, which breaks normal words. Users search with whichever spelling they use and match the start of the name. **not needed**.

The other categories don't apply to Belarusian: no positional letter forms, only Western Arabic digits, no Chinese characters, and no intermediate states while typing (ў, ё, і are typed directly as precomposed letters, or by long-press on у/е, which inserts the finished letter).

## Effects of the planned decomposition

none

- ў and ё are separate letters in the Belarusian alphabet, but "у" finding "ў" and "е" finding "ё" feels natural. ў alternates with у anyway ("у Мінску" / "ва ўніверсітэце"), and people who can't type ў write у. Typing "ў" not finding "у" is also fine. Someone who types ў means ў.
- й → и + breve: Belarusian has no и, and the Belarusian keyboard can't type it, so "и" finding "й" can't happen in Belarusian searches. It only affects Russian app names on the same phone (e.g. "и" finding "Мой МТС" in a partial match), which is a question for the Russian answer. To me, as a Belarusian who also reads Russian names, it is a minor extra hit, not a problem.
- і (U+0456) doesn't decompose, so nothing changes for it. (ї U+0457 decomposes to і + diaeresis, so "і" will find Ukrainian names with ї. For a Belarusian user that's harmless, even helpful.)

## Notes

- I'm unsure how often Gboard's Belarusian layout inserts U+0027 vs U+2019 for the apostrophe in practice, and whether it offers и/щ/ъ on long-press. If it does offer и on long-press, pattern 3 matters less.
- Pattern 3 (і ↔ и) is the one I'd actually notice most day to day, because so many app names in Belarus are in Russian. But it is a Belarusian/Russian language bridge, not a character equivalence, and it conflicts with Ukrainian, so I left it as not needed.
- I'm not sure how many real app names contain a Latin i in place of Cyrillic і. My impression is very few. It is more common in web text and user-written strings.
