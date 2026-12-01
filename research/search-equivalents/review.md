# Reviewing the search tests

Thank you for your answer about search equivalences. Based on all the languages' answers, the app will now implement the following (see the class comment of the test file for the full rules):

- Both sides: NFKC, lowercasing, removing zero-width characters (U+200B, U+200C, U+200D, U+2060, U+FEFF), treating apostrophe variants as one apostrophe, turning every script's digits into ASCII digits, and small per-language tables (katakana to hiragana, "ß" to "ss", Hebrew final forms, Arabic letter forms, and so on).
- One-way marks: a mark that Unicode splits off a *letter* by canonical decomposition, plus the Arabic harakat, may be left out of the query. Vowel signs that decompose into two vowel signs (Bengali ো, Kannada ೋ and so on) stay whole. Marks that no letter decomposes into (Thai, Lao, Devanagari vowel signs, the virama) stay plain characters.
- One-way letters: a few letters that do not decompose are found from the letter typed in their place ("l" finds "ł", "d" finds "đ", "i" finds "ı", "e" finds "ə", Kazakh/Kyrgyz letters from Russian ones, "や" finds "ゃ").
- The name's apostrophes and hyphens may be left out of the query.
- Hangul is compared by the keys that type it (2-beolsik), and a match starts at a syllable.
- Exact only when nothing was left out; otherwise a prefix match.
- Not handled now: transliteration between scripts, Simplified/Traditional Chinese, pinyin, Vietnamese tone-mark position, the reverse direction (a marked query finding an unmarked name), and ignoring spaces.

The tests are in `/Users/malt03/Documents/projects/TextLauncher/app/src/test/java/com/malt03/caretlauncher/search/SearchTextTest.kt`. Each row is (query, name) and the expected result: `EXACT`, `PREFIX`, `PARTIAL` (found inside the name) or `null` (not found).

Please review, as the same native speaker, the test methods named in your message, and any other rows marked with your language's code:

1. Is each expected result what a user of your language wants, given the rules above? If a rule above gives a bad result for your language, say so.
2. Are the characters and words correct and realistic (right code points, real spellings, plausible app names)? Check code points with Python's `unicodedata` where it matters.
3. Which important cases for your language are missing? Give them as rows.

Write the review in English to `/Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/reviews/<your qualifier>.md` with these sections:

- `## Verdict`: "ok" or "changes needed"
- `## Changes`: each row to change, with the new expected result or text and why
- `## Additions`: new rows, in the test's `("query" to "name") gives RESULT` form, with why
- `## Notes`: anything else, including what you are unsure of

Do not edit the test file or any other file.
