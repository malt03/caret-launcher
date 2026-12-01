# Ukrainian (uk)

## Patterns

For reference, the Ukrainian alphabet letters that decompose under NFD (checked with Python's `unicodedata`):

| Letter | Code point | NFD |
|---|---|---|
| й | U+0439 (Й U+0419) | и (U+0438) + U+0306 (breve) |
| ї | U+0457 (Ї U+0407) | і (U+0456) + U+0308 (diaeresis) |

є (U+0454), і (U+0456) and ґ (U+0491) don't decompose. NFKC doesn't change any of them.

### 1. Apostrophe variants: ' (U+0027), ’ (U+2019), ʼ (U+02BC)

- Direction: both directions. For matching, the three should be one character.
- Frequency: the apostrophe is part of Ukrainian spelling (it takes the place of Russian ъ), and very common words have it: "п'ять", "м'ясо", "сім'я", "пам'ять", "здоров'я", "об'єкт", "інтер'єр", "В'ячеслав". In app names it is less common, but it does appear (health, family, memory/notes, real estate, shop names, the user's own search strings). Names mix the ASCII ' and the typographic ’, and the "correct" letter apostrophe ʼ (U+02BC, which Unicode recommends for Ukrainian) is also used, mostly in official and government texts. What the keyboard inserts depends on the keyboard and autocorrect, so it often doesn't match the name. When it doesn't match, the search stops at the apostrophe for no visible reason, even though the user typed the word correctly.
- Example: a name "Здоров’я ..." (with U+2019) isn't found by "здоров'я" typed with U+0027. The prefix before the apostrophe ("здоров") still works.
- Need: nice to have (close to must for names that have an apostrophe, but they are a minority). Many people also leave the apostrophe out entirely ("мясо", "пять"). Ignoring the apostrophe would help them too, but I'm less sure that is a good idea, and unifying the three variants is enough.

### 2. ґ (U+0491) and г (U+0433)

- Direction: г → ґ (a query with г finds a name with ґ). ґ → г is not needed, though allowing it would cause little harm.
- Frequency: rare, but real. ґ is a separate letter, but it was removed from the alphabet from 1933 to 1990, and many people still type г in its place out of habit or because ґ is less convenient to reach (on Gboard it is, as far as I know, on a long press of г; on many desktop layouts it needs AltGr). Brands and words with ґ: "ґанок", "ґудзик", "ґрунт", "ґава", "Ґорґани", and loanwords where both spellings are in use ("ґаджет"/"гаджет", "Ґете"/"Гете", the 2019 orthography allows ґ in some foreign names). The reverse (the name has г, the user types ґ) happens only with these loanwords.
- It is the same situation as the planned "letter without a mark finds the letter with a mark", only ґ doesn't decompose.
- Need: nice to have.

### 3. Cyrillic і (U+0456) and Latin i (U+0069) (also Ї / Latin Ï, rare)

- Direction: both directions, only for this one pair.
- Frequency: rare in real app names. They look identical, and people without a Ukrainian layout on a computer often typed Latin i in Ukrainian words, so the result sometimes ends up in names from small developers, in shortcut labels, and in search strings copied from the web. A user on Gboard's Ukrainian layout types Cyrillic і, so the match fails at that letter.
- Need: nice to have, low priority. I wouldn't fold other Cyrillic/Latin look-alikes (а/a, о/o, с/c, е/e, р/p...). That is risky and not specific to Ukrainian.

### 4. Ukrainian and Russian letters (і/и/ы, е/є/э, ї/ё, apostrophe/ъ)

- Not one language in two writing systems, but it's worth mentioning. Many app names in Ukraine used to be in Russian, and some still are, while the Ukrainian keyboard has no ы, э, ё, ъ. Since 2022 most Ukrainian apps use Ukrainian names, and the start of the name usually matches anyway ("приват", "моно", "нова").
- Need: not needed. It is a language mapping, not a character equivalence, and it conflicts with Ukrainian и and і being two different letters.

### 5. Latin and Cyrillic spellings of the same name (transliteration)

- Many popular apps show a Latin name while people say it in Ukrainian: "Diia" ("Дія"), "monobank" ("монобанк"), "Privat24" ("Приват24"), "Kyivstar" ("Київстар"), "Rozetka" ("Розетка"), "Nova Post" ("Нова пошта"), "OLX".
- Need: not needed as normalization. The transliteration isn't one-to-one, and the user-registered search strings already handle it (e.g. register "дія" for Diia).

The other categories don't apply to Ukrainian: no positional letter forms, only Western Arabic digits, no Chinese characters, and no intermediate states while typing (every letter, including й, ї, є, ґ, is entered as a finished character).

## Effects of the planned decomposition

none that are a real problem. Details:

- й (U+0439) → и + breve, so "и" finds "й". й is a separate letter with its own key, and Ukrainians don't write и in place of й, so this match gives no benefit. In practice it also gives very few extra results, because Ukrainian и and й rarely appear in the same place in a word: few words start with й or и, and "мій", "новий", "київський" already prefix-match from "мі", "нови", "київськ". An unwanted hit would need a query like "мии" or "краи", which nobody types in Ukrainian. The visible cases come from Russian-language names and Russian-style queries (e.g. "мои" finding "Мой ..."), which belong to the Russian answer. Acceptable as is.
- ї (U+0457) → і + diaeresis, so "і" finds "ї". ї is a separate letter, but this feels natural: people who type quickly, or who type Ukrainian on a Russian or Latin layout, often write і (or Latin i) in place of ї ("Киів", "Kiiv"). It is helpful, e.g. "киі" will find "Київстар". "ї" not finding "і" is also correct: whoever types ї means ї.
- Russian ё (U+0451) → е + diaeresis: "е" finds ё in Russian names. Harmless, and helpful for Ukrainians, whose keyboard has no ё.
- A combining acute stress mark (U+0301) in dictionary or learning apps ("за́мок") will be found by an unaccented query, which is correct.

## Notes

- I'm not sure which apostrophe character Gboard's Ukrainian layout inserts by default (U+0027 or U+2019), or whether autocorrect changes it. That's why I can't say how often pattern 1 fails in practice. I'm confident that names in the wild mix all three.
- I'm not fully sure where ґ is on Gboard's Ukrainian layout (I believe it's a long press of г). If it's hard to reach, pattern 2 matters a bit more.
- I couldn't name a specific popular Android app whose title contains an apostrophe or ґ without checking the Play Store. The examples in patterns 1 and 2 are words that commonly appear in names, not verified app titles.
- Upper case Й, Ї, Ґ, Є, І are handled by the lower-casing step, so they behave like the lower case letters above.
