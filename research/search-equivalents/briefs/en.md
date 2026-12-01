Please answer as an Android user whose native language is English.

## Background

Caret Launcher is an Android home app that always shows the keyboard. It searches for apps every time you type a character in the search field. What it searches is the app name and the search strings that the user registers themselves. There are three kinds of match: exact match, prefix match (matches from the beginning), and partial match (matches somewhere in the middle).

Currently, before comparing, the following normalization is applied to both the query and the app name.

1. Unicode NFKC (full-width alphanumerics become half-width, half-width katakana becomes full-width)
2. Lowercasing
3. A special treatment for Japanese only: katakana is converted to hiragana. In Japanese the same word can be written in either hiragana or katakana, so typing "あ" finds "アプリ", and typing "ア" finds "あぷり".

In addition to this, we plan to do the following.

- Apply Unicode canonical decomposition (NFD) to each character, and treat the combining marks (accents, dakuten and so on) that split off from precomposed characters leniently in one direction only.
  - A character without a mark also matches a character with a mark ("e" matches "è", "は" matches "ば", "resu" matches "Résumé")
  - A character with a mark matches only characters with the same mark ("é" does not match "e")
  - Position does not matter ("はあ" matches "ばあ")
- Characters that do not decompose remain different characters, as they are now ("ø" and "o", "ł" and "l", "ß" and "ss", and so on).
- Characters that are typed as separate characters in the first place, such as Hangul syllables, Thai vowel and tone marks, and Devanagari vowel signs, continue to be compared as ordinary characters, as they are now.

## What we want to ask

1. In English, are there pairs of characters or ways of writing that, like hiragana and katakana in Japanese, do not become the same under the normalization and decomposition above, but that users would want treated as the same in a search? Possible examples are listed below (only those that apply to English are needed).
   - Two writing systems for the same language
   - Letter forms that change by position, such as word-final forms
   - Characters that do not decompose, and the spellings commonly typed in their place
   - Variation in how similar characters are typed
   - Kinds of digits
   - Simplified and Traditional Chinese
   - States reached while typing on a keyboard that differ from the finished character
2. For each of them, should the match go in both directions, or in one direction only (and from which to which)?
3. Could the planned decomposition produce results that are troublesome for users of English? For example, the Russian "й" decomposes into "и" and a mark, so typing "и" would now match "йогурт". How would you feel about characters that are treated as separate letters in that language starting to match input without the mark?

## How to answer

Write your answer in /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/en.md in the following form. Write in English, but keep the example characters and words in English.

- `## Patterns`: for each pair, the characters (with code points), the direction (both directions, or from which to which), how often it occurs, examples such as real app names on Android, and how strongly it should be included (must / nice to have / not needed)
- `## Effects of the planned decomposition`: if there are troublesome cases, the examples and the reasons. If there are none, write "none"
- `## Notes`: points you were unsure about or are not confident of

If nothing applies, write "none" in `## Patterns`. Do not force an answer.
