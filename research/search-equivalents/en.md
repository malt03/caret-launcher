# English (en)

## Patterns

English has one script, no letter forms that change by position, only ASCII digits, no Chinese characters, and no composition while typing on Gboard (each key commits a finished character). So most of the categories in the brief do not apply. Where English users do get stuck is **punctuation and spaces inside app names**, which they almost never type in a quick search. Those are not letter pairs, but they behave like the hiragana/katakana case: two ways of writing the same name that users treat as the same.

### 1. Apostrophes: U+2019 RIGHT SINGLE QUOTATION MARK ’ (and U+2018 ‘, U+02BC ʼ) vs U+0027 APOSTROPHE '

- NFKC does not unify them (checked with Python's `unicodedata`).
- Gboard's English layout types U+0027. Brand names and store listings are written with either, and you cannot tell which by looking. Users who copy a name into a user search string can also bring in ’.
- Direction: both directions (map ’ ‘ ʼ to ').
- Frequency: common. Many US chains have one in the name: "Domino's", "McDonald's", "Wendy's", "Lowe's", "Kohl's", "Macy's", "Sam's Club", "Papa Johns" (no apostrophe in the app, but people type one), "Dunkin'".
- Strength: **must**, unless item 2 below (dropping apostrophes altogether) is done, which covers it.

### 2. Apostrophe left out: name with ' or ’, query without it

- Most people type "dominos", "mcdonalds", "lowes", "sams club". With the current rules, "mcdonald" prefix-matches "McDonald's", but the next character "s" breaks the match, so the result disappears just as the user finishes the word. That feels like a bug.
- Direction: in practice the query lacks the apostrophe and the name has it. The simplest implementation is to delete apostrophes from both sides before comparing, which is harmless in English (an apostrophe never separates two things the user wants kept apart).
- Frequency: common (same apps as item 1).
- Strength: **must**.

### 3. Hyphens, dots and other in-word punctuation left out: - . & * + ! : etc.

- The same problem as item 2 with other punctuation: "tmobile" for "T-Mobile", "chickfila" for "Chick-fil-A", "7eleven" for "7-Eleven", "wifi" for "Wi-Fi ...", "cocacola" for "Coca-Cola", "usbank" for "U.S. Bank", "drweb" for "Dr.Web", "att" for "AT&T" / "myAT&T", "hm" for "H&M", "etrade" for "E*TRADE". On Gboard, & * + are on the symbols page, so people skip them.
- Direction: query without the punctuation should match the name with it. Deleting the punctuation from both sides gives that and is simplest. (A user who does type "t-mobile" still matches.)
- Frequency: occasional to common. Hyphenated brand names are frequent in the US.
- Strength: **nice to have** (strong nice to have; hyphens are the most important of these).
- Related: the typographic dashes U+2010 HYPHEN, U+2011 NON-BREAKING HYPHEN (NFKC turns it into U+2010, not into U+002D), U+2013 EN DASH, U+2014 EM DASH, U+2212 MINUS SIGN vs U+002D HYPHEN-MINUS. If punctuation is deleted, these should be deleted too; if not, they should at least be mapped to U+002D (both directions). Rare in app names, **nice to have**.

### 4. Spaces left out (or added): "playstore" vs "Play Store"

- Many people type multi-word names as one word, partly because Play Store and web search accept it: "playstore", "ubereats", "cashapp", "primevideo", "googlemaps". The current rules find "Play Store" from "play", but "plays" makes it disappear.
- The reverse also happens, less often: "you tube" for "YouTube", "door dash" for "DoorDash", "face book".
- Direction: both directions (delete spaces from both sides, or match with spaces ignored).
- Frequency: common for "playstore"; occasional for the others.
- Strength: **nice to have**. It is the one I would add after the apostrophe. See Notes about noise.

### 5. "&" vs "and", "+" vs "plus"

- "Barnes and Noble" for "Barnes & Noble", "Ben and Jerry's", "disney plus" for "Disney+", "paramount plus" for "Paramount+".
- Direction: query word to symbol in the name.
- Frequency: occasional.
- Strength: **not needed**. The prefix ("disney", "barnes") already finds them, and the user can register a search string. Item 3 (dropping the symbol) is the more useful fix.

### 6. Ligatures and letters that do not decompose: æ U+00E6, œ U+0153 vs "ae", "oe"

- They appear in a handful of English words ("encyclopædia", "œuvre"), almost never in app names.
- Direction: query "ae"/"oe" to name with æ/œ.
- Frequency: very rare.
- Strength: **not needed** for English. (ø, ł, ß and so on are a question for the languages that use them.)

### Not applicable to English

- Two writing systems, positional letter forms, kinds of digits, Simplified/Traditional Chinese: none.
- Intermediate keyboard states: none on Gboard. On a hardware US-International layout, dead keys (' then e = é) do not put anything in the field until the letter is typed, and the result is a precomposed character, which the plan handles.
- Accented letters in loanwords and brand names ("Pokémon GO", "Résumé ...", "Nescafé", "Café ...", "Häagen-Dazs", "Citroën"): English users type these without accents ("pokemon"). They all decompose under NFD, so the planned one-way rule covers them, and this is the main thing English users need from the new normalization.

## Effects of the planned decomposition

none

English does not treat accented letters as separate letters; accents are seen as decoration on loanwords and brand names. "e" finding "é" is exactly what an English speaker expects, and it fixes a real annoyance today ("pokemon" not finding "Pokémon GO"). The one-way rule ("é" not finding "e") almost never matters, because English users rarely type an accent at all.

## Notes

- Noise from ignoring spaces (item 4): with spaces removed, partial matches can cross word boundaries, so for example "ema" would match "Google Maps" ("googlemaps") and "mev" would match "Prime Video" ("primevideo"). In practice the extra hits are low in the ranking because they are partial matches. If that is a concern, a fallback works: compare with spaces kept first, and only if there is no match, compare with spaces removed.
- I could not check whether specific Play Store labels use ’ or '; I am only confident that both occur in brand names in general and that Gboard types '.
- The search field uses `TYPE_TEXT_FLAG_NO_SUGGESTIONS`, so Gboard's autocorrect should not turn "cafe" into "café" or add a trailing space after a suggestion. If that flag ever changes, autocorrect inserting an accent (which then would not match an unaccented name, by the one-way rule) and the trailing space would become issues.
- An existing NFKC effect, not part of the plan: U+2122 ™ becomes "TM", so a label like "UNO™" normalizes to "unotm". Prefix matching still works, but typing the full name "uno" is only a prefix match, not an exact match. U+00AE ® is left as is. Deleting ™/® (or all symbols, as in item 3) before comparing would avoid that. Minor.
- U+00A0 NO-BREAK SPACE becomes an ordinary space under NFKC, so that is already handled. Zero-width characters such as U+200B are not changed by NFKC; they are rare in labels, but if punctuation is deleted, deleting format characters (category Cf) at the same time would be cheap.
- Items 2 to 4 are not specific to English; they probably apply to every language written with Latin letters and spaces.
