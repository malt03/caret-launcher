# Review: Kazakh (kk)

Reviewed `kkKyCyrillicLetters` in `SearchTextTest.kt`, plus every row marked `kk` (all of them are in that method). I checked the code points with Python `unicodedata`. Every Kazakh letter in the rows is the right Cyrillic code point (ғ U+0493, ү U+04AF, і U+0456, Қ U+049A, Ә U+04D8, ұ U+04B1, Һ U+04BA). There are no Latin lookalikes, and the queries use plain Russian letters as intended.

## Verdict

changes needed

## Changes

1. `("кунтизбе" to "Күнтізбе") gives null`: I recommend making it `PREFIX`, i.e. letting и (U+0438) find і (U+0456).
   - How much leaving it out hurts Kazakh users: noticeably. і is one of the most frequent Kazakh letters. It appears in common suffixes (-лік/-дік/-тік, -сі/-і, -нің/-дің) and in many app names, often within the first few letters:
     - «Кітаптар» (Books, Play Books), with і as the 2nd letter
     - «Іздеу» (Search), with і as the 1st letter
     - «Менің файлдарым» (My Files), with і as the 4th letter
     - «Күнтізбе» (Calendar), with і as the 5th letter
     - «Біздің», «Сілтеме», «Түсіру», «Іскер»
   - Someone on a Russian layout (the common setup, see my first answer) gets nothing as soon as the query reaches і. For «Кітаптар» or «Іздеу», this happens on the 1st or 2nd letter, so a prefix search barely works for those names. Partial matching after the і («тап», «здеу») and registered search strings are only workarounds. Of the Kazakh-specific letters, і is the one Russian-layout users need most, together with қ and ғ.
   - Why the conflict is small: the mapping only adds matches, and only for a query that contains и.
     - Belarusian has no и at all, so a Belarusian typing и is on a Russian layout and is helped by this, not hurt.
     - Ukrainian has both и and і on its own layout. A Ukrainian typing и would also get names with і (e.g. «ми» finds «Мій …»). That is extra prefix or partial noise, but Ukrainians on a Russian layout also gain from it.
     - Ukrainian also has ї (U+0457), which decomposes to і + U+0308. With и→і, «и» would find ї as well, which is the same kind of noise.
   - If the per-language tables can be applied only for the device or app language (or only when the name contains Kazakh-specific letters), apply и→і for kk (and be, uk) only. If it must be global, I still think the gain for kk (and be) outweighs the noise for uk. If the team decides against it, keep the row as `null`, but the comment should say that this is a known gap for Kazakh, not a deliberate choice that suits Kazakh.
2. `("хат" to "Һат") gives PREFIX`: «Һат» is not a Kazakh word, and «хат» (letter, message) is a real word spelled with х. Use a real word with һ instead: `("жихаз" to "Жиһаз") gives PREFIX` (жиһаз, "furniture", is the standard spelling and is used in shop and classifieds app names). Another option is `("шахар" to "Шаһар") gives PREFIX` (шаһар, "city").

## Additions

Kazakh letters not covered yet (ң, ө, ұ in kk words), and checks that the direction is one-way:

- `("жаналыктар" to "Жаңалықтар") gives PREFIX`: News; ң and қ; a very common app or section name
- `("улттык" to "Ұлттық") gives PREFIX`: ұ; «Ұлттық …» (National …) begins many government and bank app names
- `("онер" to "Өнер") gives PREFIX`: ө (Art)
- `("ануран" to "Әнұран") gives PREFIX`: ә and ұ in one word; у finds ұ in the middle of a word
- `("у" to "Үй") gives PREFIX` and `("у" to "Ұя") gives PREFIX`: у finds both ү and ұ
- `("ү" to "ұ") gives null` and `("ұ" to "ү") gives null`: ү and ұ are different letters and must not find each other
- `("к" to "қ") gives PREFIX` and `("қ" to "к") gives null`: one way only
- `("сағат" to "Сағат") gives EXACT`: a fully Kazakh query is exact
- `("қала" to "ҚАЛА") gives EXACT`: Kazakh capitals lowercase correctly
- `("алыктар" to "Жаңалықтар") gives PARTIAL`: a substitution inside a partial match
- `("ойын" to "Ойындар") gives PREFIX` and `("оин" to "Ойындар") gives PREFIX`: Games; й decomposes to и + U+0306 (verified), so и finds й. This is acceptable for Kazakh.
- If change 1 is accepted:
  - `("ки" to "Кітаптар") gives PREFIX`
  - `("изд" to "Іздеу") gives PREFIX`
  - `("і" to "и") gives null`

## Notes

- All the "a Russian letter finds the Kazakh letter" rows (ғ, қ, ә, ү, һ) give the results a Kazakh user wants. Making a match with any substituted letter a PREFIX rather than EXACT is fine.
- In my first answer I listed Latin «i» (U+0069) finding Cyrillic «і» as nice to have. It is not in the rules and I do not insist on it. и→і matters much more.
- Not handling transliteration between Cyrillic and Latin Kazakh is fine for now.
- I am not certain of the exact Kazakh strings vendors use (e.g. whether Play Books is «Play Кітаптар», and Samsung's «Менің файлдарым»). The words themselves are correct Kazakh.
- The ky rows (Сүрөттөр, Жөндөөлөр) look right to me as a Kazakh speaker who reads Kyrgyz. «Мең» is a real Kyrgyz word (a birthmark), but it is not an app name. A Kyrgyz reviewer should confirm.
