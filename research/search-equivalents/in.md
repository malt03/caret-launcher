# Indonesian (in)

Indonesian is written only in the Latin script with plain ASCII letters. Standard spelling (EYD) uses no
diacritics or special letters, and there is no letter-case trap like Turkish dotted/dotless i. Digits are
always ASCII 0-9. Almost everything in the brief's list therefore does not apply. The only things I would
actually miss come from punctuation inside app names, mostly in Arabic loanwords (very common because of the
many Islamic apps) and in brand names.

## Patterns

### 1. Apostrophe variants: ' (U+0027) and ’ (U+2019), also ʼ (U+02BC), ` (U+0060), ´ (U+00B4)

- Direction: both ways (treat them as one character).
- How often: the apostrophe appears in Arabic loanwords written with hamzah/ain: "Qur'an", "Jum'at", "do'a",
  "Ma'had", and in some brand names ("Livin' by Mandiri"). Gboard types U+0027, but app names copied from
  typeset text often use U+2019. A mismatch here is rare but invisible to the user, so it feels like a bug.
- Examples: "Al-Qur'an", "Qur'an Kemenag" (the Ministry of Religious Affairs app; I am not sure which apostrophe
  its label uses), "Livin' by Mandiri".
- Need: nice to have.

### 2. Apostrophe ignored: "quran" should find "Qur'an", "jumat" should find "Jum'at"

- Direction: query without the apostrophe finds names with it. Simplest is to drop apostrophes from both the query
  and the name, which also lets "qur'an" find an app labelled "Quran". Both ways is fine for Indonesian.
- How often: very common. Most people type "quran", "doa", "jumat" without the apostrophe, and both spellings
  are used in app names ("Al Quran Indonesia" vs "Al-Qur'an"). With the current matching, "quran" does not find
  "Al-Qur'an" at all (not even as a partial match), because the apostrophe sits in the middle of the word.
- Examples: "Al-Qur'an ...", "Qur'an Kemenag", "Do'a Harian", "Livin' by Mandiri" (prefix "livin" already works,
  but "livin by" does not).
- Need: must (for Indonesian Muslim users, Quran and prayer apps are among the most frequently opened apps).

### 3. Hyphen, space and nothing: "Al-Quran" / "Al Quran" / "Alquran", "e-KTP" / "eKTP", "m-Banking" / "mBanking"

- Characters: - (U+002D), and the dash-like characters that NFKC does not fold to it: ‐ (U+2010), – (U+2013),
  — (U+2014), − (U+2212); space (U+0020).
- Direction: ideally both ways: a query without the separator finds names with a hyphen or a space ("alquran"
  finds "Al-Quran" and "Al Quran"), and hyphen and space are the same ("al quran" finds "Al-Quran").
- How often: common. The same word is written three ways in app names and by users, especially "Al-Quran", the
  e- / m- prefixes of government and banking services ("e-KTP", "e-Samsat", "m-Banking", "m-BCA"), and
  reduplicated words ("kupu-kupu", "Kata-Kata Bijak").
- Examples: "Al Quran Indonesia" vs "Al-Qur'an" vs "Alquran", "e-Samsat", "m-Banking", "BCA mobile" (in-app
  "m-BCA").
- Need: nice to have. Partial matching already covers "quran" -> "Al-Quran" and "banking" -> "m-Banking"; the
  failures are mainly the joined forms ("alquran", "ebanking", "mbca").

### 4. Old spelling (pre-1972) vs modern spelling: oe/u, dj/j, tj/c, j/y, nj/ny, sj/sy, ch/kh

- Direction: would be modern query -> old spelling in the name ("surabaya" finding "Soerabaja").
- How often: rare in app names. It survives in some brand names ("Djarum", "Tjap ...") and especially in
  personal names (Soekarno, Soeharto), but people know the brand's spelling and type it as written.
- Need: not needed. These are multi-letter rules that would cause false matches if applied generally
  (for example "j" is a normal modern letter too).

### 5. Transliteration variants of Arabic loanwords: sholat/shalat/salat, adzan/azan/adhan, hadits/hadis/hadith,
dzikir/zikir, ramadhan/ramadan

- Direction: both ways would be wanted.
- How often: very common in Islamic app names ("Jadwal Sholat", "Adzan", "Hadits"), and users are inconsistent.
- Need: not needed as a character rule. These are word-level spelling variants (sh->s, dz->z, ts->s, dh->d);
  a general rule would cause many false matches in other words. The user-registered search keywords are the
  right tool for this.

### Not applicable

- Two scripts for the same language: regional scripts (Javanese, Sundanese, Balinese aksara) and Jawi/Pegon
  (Arabic script) are not used for Indonesian app names or typed on phones.
- Positional letter forms, simplified/traditional, number systems, keyboard intermediate states: none.
- Reduplication written with "2" ("kupu2" for "kupu-kupu") exists in casual chat but not in app names.

## Effects of the planned decomposition

none

Standard Indonesian has no letters with diacritics, so nothing that is a separate letter in Indonesian becomes
matchable by a plain letter. The only accented letters an Indonesian user meets are é/è in dictionary
pronunciation guides, in some regional words and names (Javanese/Sundanese, for example "Sérang", "Énjing"),
and in foreign names such as "Pokémon" or "Café". In all of those an unaccented "e" finding the accented one is
exactly what we want, because Indonesian keyboards are used without accents.

## Notes

- I am not certain of the exact Play Store labels of every example (for instance whether "Qur'an Kemenag" uses
  U+0027 or U+2019, or whether it is labelled "Quran Kemenag"); the general pattern of "Quran / Qur'an /
  Al-Quran / Alquran" all being used for app names is certain.
- Ignoring apostrophes and hyphens is a language-independent punctuation rule rather than an Indonesian letter
  equivalence. It may also help other languages (English "Don't", French "l'", Malay, which shares all of the
  above). Whether to also ignore spaces ("alquran" vs "Al Quran") is a bigger change; I would want it, but it
  makes partial matches across word boundaries possible, which may produce more noise.
- Malay (ms) shares the same answers except that Jawi (Arabic script) is still used in some contexts in
  Malaysia and Brunei; that is outside this answer.
