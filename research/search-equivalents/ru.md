# Russian (ru)

## Patterns

### ё / е (U+0451 / U+0435, upper case Ё U+0401 / Е U+0415)

- Direction: both directions would be ideal. The planned decomposition already covers е → ё (ё = е + U+0308), which is the important half. The missing half is ё → е: a query with ё should also find a name written with е.
- Frequency: very common. In everyday Russian, ё is optional in writing and is usually replaced by е. Brands and app names are inconsistent: some write ё, many write е even where the word has ё. Users are also inconsistent: most type е all the time (ё is hidden on a long press of е in Gboard, or sits in a corner of the layout), but a minority types ё carefully everywhere.
- Real examples:
  - "Пятёрочка" (X5 supermarket app, spelled with ё) — users type "пятерочка". Covered by the plan (е → ё).
  - "ВсеИнструменты.ру" (spelled with е, although the word is "всё") — a user who types "всё" will not find it. Not covered (ё → е).
  - Generic words in names and in the user's own search strings: "Ещё" / "Еще", "Ёлка" / "Елка", "Самолёт" / "Самолет", "Счёт" / "Счет", "Лёгкий" / "Легкий". Either spelling may appear on either side.
- Need: must for е → ё (already planned). Nice to have for ё → е. It is a single pair, so treating ё and е as fully equal (fold ё to е on both sides) is simple and matches how Russian readers treat them; Russian search engines and most Russian apps do exactly this.

### Cyrillic and Latin spellings of the same name (transliteration)

- Direction: both directions in principle, but this is not a character-level mapping.
- Frequency: common. Many apps popular in Russia show a Latin name ("Ozon", "Wildberries", "VK", "Avito", "Tinkoff"/"T-Bank", "Yandex Go") while users think of and say them in Russian ("озон", "вайлдберриз", "вк", "авито"). Switching the keyboard layout just to type one app name is a real annoyance.
- Need: not needed as normalization. Transliteration between Cyrillic and Latin is not one-to-one (Wildberries is "вайлдберриз", not a letter-by-letter mapping), so a character table would give poor results. The user-registered search strings already cover this case well (e.g. register "озон" for Ozon). Mentioned only because it is the closest analogue of "two scripts for one language" for Russian users.

No other patterns: Russian uses only Western Arabic digits, has no positional letter forms, no simplified/traditional variants, and no intermediate composition states on the keyboard (every letter is one key press, apart from ё on a long press).

## Effects of the planned decomposition

### й (U+0439) would be found by и (U+0438)

- Cause: й decomposes to и + U+0306 (breve), so under the plan и matches й, while й still does not match и.
- Assessment: mildly undesirable but tolerable. Unlike ё, й is a fully separate letter with its own key on the ЙЦУКЕН layout (top-left key), and Russian speakers never write и in place of й. So the one-way match brings no benefit, only some extra results.
- Examples of the extra results:
  - Query "мои" (e.g. a user looking for an app or search string beginning with "Мои ...") also prefix-matches the many "Мой ..." apps: "Мой МТС", "Мой Билайн", "Мой налог", "Мой Tele2". This is the most visible case, because "Мой ..." is a very common naming pattern for Russian operator and service apps.
  - Query "и" or "ио" prefix-matches names starting with й, e.g. "Йога ..." apps, "Йошкар-Ола" city apps. Rare in practice, since few names start with й.
  - Inner matches such as "чаи" → "Чай", "таи" → "Тайм..." — also rare.
- Overall it does not cause wrong behaviour that would confuse a user (the target app is still found and exact/prefix matches still win), but if it is easy to exclude й (and Й U+0419) from decomposition, that would be slightly better. It is the only Russian letter affected.

### ё (U+0451) found by е

- Not a problem; this is desired (see Patterns).

## Notes

- Upper case Ё (U+0401) and Й (U+0419) are handled by the lower-casing step before decomposition, so they behave as ё and й.
- The stress mark (combining acute U+0301, e.g. "за́мок") sometimes appears in dictionary or education apps. With the plan, an unaccented query finds the accented name, which is correct. Not an issue.
- Pre-reform letters (і, ѣ, ѳ, ѵ, ъ at word end) appear in a few stylised brand names, but they are too rare in app names to be worth mapping.
- Russian users on phones rarely face the desktop "wrong layout" problem (typing "Jpjy" meaning "Озон"), because the on-screen keyboard shows the current letters. I did not count it as a pattern.
- I am fairly sure about ё/е, which is a well-known issue in Russian search. The examples of real app names with ё vs е reflect the Russian Play Store as I know it; exact spellings of some labels may differ by app version.
- Users of Ukrainian/Belarusian alongside Russian may care about і/ї and ў, but that belongs to the uk/be answers.
