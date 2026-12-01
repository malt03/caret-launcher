# Romansh (rm, Rumantsch Grischun)

Answered as a native Romansh-speaking Android user.

Romansh is written only in the Latin alphabet with Western Arabic digits. The letters outside basic ASCII are the accented vowels `à` `è` `é` `ì` `ò` `ù` in Rumantsch Grischun (and in Sursilvan, Sutsilvan, Surmiran), plus `ä` `ö` `ü` in the Engadine idioms (Puter, Vallader). All of them decompose under NFD, so the planned one-way rule already covers the main habit: typing `tschertga`, `mida` or `u` and finding `tschertgà`, `midà` or `ü`. There are only two small character-level issues left, both around apostrophes and accents.

## Patterns

### 1. Typographic apostrophe vs. ASCII apostrophe: `’` ↔ `'`

- Characters: U+2019 RIGHT SINGLE QUOTATION MARK `’` ↔ U+0027 APOSTROPHE `'` (NFKC does not unify them)
- Direction: both. To the user they are the same character. Gboard types U+0027 from the apostrophe key, but texts copied from the web, professionally translated strings and some keyboards' autocorrect use U+2019.
- How often: the apostrophe is very common in Romansh writing because of elision of articles and prepositions: `l'app`, `l'utilisader`, `d'ina`, `da l'entiem`, `ch'ins`, `ch'ella`, `n'è`. It matters only when a name or a user-registered search string contains the apostrophe and the two sides use different code points. In app names this is rare, because very few Android apps have Romansh names at all (see Notes).
- Examples: user-registered search strings such as `l'agenda`, `l'ura` (clock) or `d'Engiadina`; Romansh-localized labels or shortcut names that start with an elided article (`L'...`). I cannot name a Google Play app with a Romansh name containing an apostrophe with confidence.
- Need: nice to have. It is the same issue as in French, Italian and Catalan, so one rule would serve all of them.

### 2. Grave vs. acute on `e` (and `o`): `è` ↔ `é`, `ò` ↔ `ó`

- Characters: `è` U+00E8 / `é` U+00E9, `ò` U+00F2 / `ó` U+00F3 (and the capitals)
- Direction: both. Under the planned rule, a query with `é` would not find a name with `è`.
- How often: rare. Rumantsch Grischun is a written standard that most speakers learned in addition to their own idiom (Sursilvan, Vallader, etc.), and the idioms place and choose accents differently, so people are not always sure whether a word takes `è` or `é` (or any accent). But in a launcher search almost everybody leaves accents out completely, because they need a long press on the phone keyboard, and the unaccented query already works with the planned decomposition.
- Examples: words such as `è` ("is"), `pèr`, and past participles ending in `-à` / `-è` in user-registered search strings or Romansh-localized labels. I know of no real app name where this would come up.
- Need: nice to have (low priority). If it is added for Italian or French anyway, Romansh users would benefit from the same rule; it is not worth adding for Romansh alone.

Nothing else applies:

- Two scripts: no. Romansh is written only in Latin script.
- Positional letter forms: no.
- Non-decomposing letters typed as something else: no. Romansh has no `ø`, `ł`, `ß` or similar letters. `ä`, `ö`, `ü` decompose, and Romansh users do not write them as `ae`, `oe`, `ue` (in Romansh `ue` and `ie` are ordinary letter sequences, e.g. Sursilvan `bien`, `buob`, so such a mapping would be wrong).
- Variation in distinguishing similar characters: only the grave/acute issue in pattern 2.
- Digit types: only 0–9.
- Simplified/traditional characters: not applicable.
- Intermediate keyboard states: no. Accented letters come from a long press (Gboard) or from dedicated keys on the Swiss keyboard layout (`è`, `é`, `à`, `ü`, `ö`, `ä`), always as finished characters. There is no composing sequence.

## Effects of the planned decomposition

none

Romansh speakers treat `à`, `è`, `é`, `ì`, `ò`, `ù` as the plain vowel with an accent, not as separate letters. The same is true for `ä`, `ö`, `ü` in Puter and Vallader; they are understood like the German umlauts, as a vowel with a mark. Some words are distinguished only by the accent (`e` "and" / `è` "is", `per` "for" / `pèr` "pair"), but nobody would find it strange that an unaccented query finds both in an app search. That `u` finds `ü` in Vallader or Puter words is what a user expects, and the one-way rule (an accented query only finds the same accent) is fine.

## Notes

- The real-world importance of everything above is small. Android does not offer Romansh as a system language on most phones, so Romansh speakers run their phones in German (sometimes Italian), and almost all app names they search are German or English. Romansh text appears mainly in user-registered search strings and in the few apps that ship Romansh labels (for example this launcher, which has `values-rm`). I am not sure whether some phone makers offer Romansh as a system language.
- I could not verify any Google Play app with a Romansh name that contains an apostrophe or an accented letter. Apps that Romansh speakers commonly use, such as the RTR news app, have short names like `RTR` as far as I remember; I did not check the exact launcher labels.
- I am not completely sure about the accent rules of Rumantsch Grischun (which words take `è` and which take `é`). That uncertainty is itself the reason pattern 2 exists, but I may be overstating how often `é` and `ò`/`ó` appear in RG.
- The biggest practical "equivalence" for Romansh users is between the idioms and RG: the same word is spelled differently (e.g. RG `tschertgar` vs. Vallader/Puter `tschercar`, RG `chasa` vs. Sursilvan `casa`). That is a word-level difference, not a character equivalence, and the user can register their own spelling as a search string, so I did not list it as a pattern.
- Typing a word without the apostrophe (`lagenda` for `l'agenda`) would be a one-way "skip the apostrophe in the name" rule. Romansh users would usually just type the word after the apostrophe (`agenda`), which already matches partially, so I consider it not needed.
