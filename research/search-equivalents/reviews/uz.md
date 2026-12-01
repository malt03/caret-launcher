# Review: Uzbek, Latin script (uz)

Methods reviewed: `apostrophesAreOneCharacter`, `apostrophesAndHyphensMayBeLeftOut` (the rows marked
`uz` and the other rows, as far as they bear on Uzbek).

## Verdict

ok

The three `uz` rows are correct and realistic, and the rules give Uzbek users what they want:

- `("o'zbekiston" to "Oʻzbekiston") gives EXACT`: the name uses U+02BB MODIFIER LETTER TURNED COMMA
  (checked with `unicodedata`), the official character for oʻ/gʻ; the query uses U+0027, which is
  what people actually type. EXACT is right: nothing is left out, the user typed the whole word.
- `("ma'lumot" to "Maʼlumot") gives EXACT`: the name uses U+02BC MODIFIER LETTER APOSTROPHE, the
  official tutuq belgisi. Real word ("information"), correct spelling.
- `("ozbekiston" to "Oʻzbekiston") gives PREFIX`: dropping the mark is the most common way to type
  it. PREFIX instead of EXACT does not bother Uzbek users; the important thing is that it is found.

The non-`uz` rows also behave the way an Uzbek user expects: a query with an apostrophe does not find
a name without one (`("foto's" to "Fotos") gives null`), which is the same one-way rule as for
accents, and spaces are not hyphens.

## Changes

none

## Additions

Rows for `apostrophesAreOneCharacter`:

- `` ("o`zbekiston" to "Oʻzbekiston") gives EXACT // uz: U+0060 ``
  The backtick is one of the most common substitutes for ʻ in Uzbek (easy to reach on PC-style
  layouts, widely used in chats and forms). If U+0060 is not in the apostrophe set yet, it should be.
- `("o'zbekiston" to "O‘zbekiston") gives EXACT // uz: U+2018`
  U+2018 LEFT SINGLE QUOTATION MARK is what most Uzbek news sites, Word documents and many app
  developers use for oʻ/gʻ (it looks closest to ʻ). Names copied from the web often have it.
- `("qo'ng'iroqlar" to "Qoʻngʻiroqlar") gives EXACT // uz: two marks in one word`
  "Calls"; a word with both oʻ and gʻ, typical of Android UI labels.

Rows for `apostrophesAndHyphensMayBeLeftOut`:

- `("qongiroq" to "Qoʻngʻiroqlar") gives PREFIX // uz: both marks left out`
- `("qo'ngiroq" to "Qoʻngʻiroqlar") gives PREFIX // uz: one typed, one left out`
  People are inconsistent within one word; each mark should be optional on its own.
- `("malumot" to "Maʼlumot") gives PREFIX // uz: tutuq belgisi left out`
  Dropping the tutuq belgisi (malumot, talim, sanat) is even more common than dropping ʻ.
- `("yoli" to "Ipak Yoʻli Banki") gives PARTIAL // uz`
  A real bank name (Ipak Yoʻli Bank); checks that the leaving-out also works inside the name.
- `("o'zbek" to "Ozbekiston") gives null // uz: not the other way`
  Same as `("foto's" to "Fotos")`, but in Uzbek: a developer's unmarked spelling is not found from the
  marked query. Acceptable; it is the reverse direction the rules exclude.
- `("o'" to "Oʻzbekiston") gives PREFIX // uz: typing state after the apostrophe key`
  The moment between typing `o'` and the next letter; must not drop the result.

## Notes

- `´` U+00B4 ACUTE ACCENT is sometimes used for ʻ (`O´zbekiston`). NFKC turns it into U+0020 U+0301
  (space + combining acute), so if it is folded to the apostrophe, that has to happen before NFKC;
  after NFKC the name would contain a space inside the word. This is rare, so I do not ask for a row,
  but if U+00B4 is added to the apostrophe set, a row `("o'zbekiston" to "O´zbekiston") gives EXACT`
  would guard the order of the steps.
- I could not see the list of apostrophe variants in the implementation (the current `Normalizer.kt`
  does not fold apostrophes yet), so the U+0060 and U+2018 rows are there to make sure they are in
  the set. U+2019 is already covered by the `foto's`/`McDonald’s` rows.
- U+02BB and U+02BC are letters (Lm), not punctuation. That is fine as long as they are treated
  exactly like U+0027 everywhere (also for the leaving-out rule), which the existing rows imply.
- `Qoʻngʻiroqlar` and `Ipak Yoʻli Banki` are real Uzbek words/names, but I did not check the exact
  current label of any app on the Play Store.
