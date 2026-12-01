# Review: Russian (ru)

Reviewed `decomposableLettersOfOtherLanguages` and `kkKyCyrillicLetters` in `SearchTextTest.kt`. No other rows are marked `ru`.

## Verdict

ok

## Changes

None. Every expected result follows the rules and is acceptable for Russian users:

- `("е" to "ёлка") gives PREFIX`: correct and important. Most Russians type е for ё.
- `("и" to "йогурт") gives PREFIX`: not useful, because Russians never type и for й, which has its own key. It does no real harm either: it only adds a few extra prefix or partial results, and й still finds only й. Acceptable, as in my answer.
- `("ё" to "елка") gives null`: follows the rule that "the reverse direction is not handled". For Russian this is mildly unfortunate (see Notes), but it is a nice-to-have, not a must.
- `("a" to "åka")`, `("o" to "öl")`: not Russian, but the words and code points are correct.
- `kkKyCyrillicLetters`: the one-way Kazakh/Kyrgyz letters do not hurt Russian.
  - The table only adds matches: a Russian letter in the query still finds itself, and also finds ә ғ қ ң ө ұ ү һ in a name. Names in Russian never contain those letters, so a Russian query against Russian names gives exactly the same results as before.
  - The only visible effect for a Russian user is that Kazakh- or Kyrgyz-named apps start to appear, and only when such apps are installed. That mostly happens to Russian speakers living in Kazakhstan or Kyrgyzstan, and for them it is helpful.
  - `("кунтизбе" to "Күнтізбе") gives null`: good from the Russian side. и is not mapped to і, so Russian и does not start finding Ukrainian or Belarusian і.
  - `("ө" to "о") gives null`: correct.

Code points checked with `unicodedata`. Every Cyrillic row uses Cyrillic letters, with no Latin look-alikes:

| Letter | Code point |
|---|---|
| е | U+0435 |
| ё | U+0451 (NFD: U+0435 U+0308) |
| и | U+0438 |
| й | U+0439 (NFD: U+0438 U+0306) |
| ғ | U+0493 |
| ү | U+04AF |
| і | U+0456 |
| Қ | U+049A |
| Ә | U+04D8 |
| ұ | U+04B1 |
| Һ | U+04BA |
| ө | U+04E9 |
| ң | U+04A3 |

## Additions

- `("пятерочка" to "Пятёрочка") gives PREFIX`: the most common real case. "Пятёрочка" is the X5 supermarket app, spelled with ё in the middle of the word, and users type е.
- `("пятёрочка" to "Пятёрочка") gives EXACT`: a user who types ё gets an exact match.
- `("е" to "Ёлка") gives PREFIX`: capital Ё (U+0401) must lowercase to ё and then decompose. ё is often at the start of a word, so a capital Ё is common.
- `("й" to "иогурт") gives null`: й stays a letter of its own when typed. This is the Russian counterpart of `("ё" to "елка") gives null`.
- `("мои" to "Мой МТС") gives PREFIX`: records the extra matches that и → й gives. "Мой ..." is a very common naming pattern for Russian operator and service apps (Мой МТС, Мой Билайн, Мой налог). The result is acceptable.
- `("альфабанк" to "Альфа-Банк") gives PREFIX`: the hyphen rule with a common Russian bank app name ("Альфа-Банк"; Russian brand names often have hyphens).

## Notes

- **ё → е (the reverse direction).** A minority of Russian users type ё carefully. For them, a name written with е where the word has ё will not be found: "всё" does not find "ВсеИнструменты.ру", and "ещё" does not find a name written "Еще". Some brands also drop the dots on purpose (the clothing brand "твоё" is written "ТВОЕ").
  - Russian spelling treats ё as optional, so treating ё and е as one letter on both sides would be correct for Russian. It would be a small per-language table like "ß" to "ss": ё → е, with no other effect.
  - If you add it, these rows would change: `("ё" to "елка")` becomes PREFIX, and `("елка" to "ёлка")` would be EXACT instead of PREFIX.
  - This is nice to have. Leaving it out, as now, is acceptable.
- **Spaces vs hyphens.** Russian users often type a space where a name has a hyphen: "альфа банк" for "Альфа-Банк". Under the current rules, typing "альфа" finds the app, but the space that follows makes it disappear (the same as `("google maps" to "Google-Maps") gives null`). Losing a result while typing is a worse experience than an extra result. Letting a space in the query match a hyphen in the name (one way) would help Russian users. I know ignoring spaces is out of scope for now.
- `("хат" to "Һат")`: "Һат" does not look like a real Kazakh word to me. The usual spelling of "letter" is "хат", and һ appears mostly in Arabic or Persian loanwords. It works fine as a test of the mapping, but whether it is realistic is for the kk reviewer to decide.
- I did not run the tests. `SearchText.kt` still has the TODO for the one-way matching, so I reviewed the expected values only.
