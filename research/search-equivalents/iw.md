# Hebrew (iw)

Answered from the point of view of a native Hebrew-speaking Android user (Israel).

## Patterns

### 1. Final letter forms and their regular forms

| Final | Regular |
|---|---|
| ך U+05DA | כ U+05DB |
| ם U+05DD | מ U+05DE |
| ן U+05DF | נ U+05E0 |
| ף U+05E3 | פ U+05E4 |
| ץ U+05E5 | צ U+05E6 |

- Direction: both ways. In practice, fold every final form to its regular form on both sides
  (like katakana to hiragana).
- Why: these are the same letter. Which form is used depends only on whether the letter ends the
  word. NFKC does not fold them. The Hebrew Gboard layout has a separate key for each final form,
  so the user picks the form, and they pick the one for the word they have in mind. That word is
  not always the one in the app name:
  - The user types a whole word, but the app name has the same word with an ending. "שעון" does
    not find "שעונים", "מחשבון" does not find "מחשבונים", and "ארנק" works only because ק has no
    final form. Words like "חשבון" in "חשבונות", "ערוץ" in "ערוצים", or "כסף" in "כספים" fail the
    same way.
  - Loanwords that end in /p/ or /ts/ are spelled both ways in everyday Hebrew: "וואטסאפ" and
    "וואטסאף", "סטארטאפ" and "סטארטאף", "צ'יפס" and so on. The Academy's rule is the final form,
    but the regular פ is very common at the end of English words.
  - Some people (and some keyboards or autocorrect) type a non-final letter at the end of a word
    by mistake, for example "שלומ". It is not common for native users, but it happens.
- How often: not every day, because most queries are prefixes typed letter by letter, and a prefix
  of a word never ends in a final form. When it happens, though, the result looks plainly broken
  ("I typed the exact word and nothing matched").
- Real examples: Hebrew-labelled apps such as "מחשבון" (Calculator), "שעון" (Clock), "מפות" (Maps),
  "קבצים" (Files), "אנשי קשר" (Contacts), "בנק הפועלים", "לאומי", "כאן" and "כללית". Most of
  them fail only when the query and the name have a different number of letters after the word
  stem.
- Justification: must. It is cheap, it never causes a wrong match (no two Hebrew words differ only
  by final versus regular form), and Hebrew speakers think of them as one letter.

### 2. Niqqud and cantillation marks (U+0591–U+05C7) that are not split off by NFD

- Characters: the vowel points U+05B0–U+05BD, U+05BF, U+05C1, U+05C2, U+05C4, U+05C5 and U+05C7
  (for example ָ U+05B8 qamats, ּ U+05BC dagesh, ׁ U+05C1 shin dot), and the cantillation marks
  U+0591–U+05AF.
- Direction: one way. A letter without a mark in the query matches the letter with the mark in
  the name ("שלום" matches "שָׁלוֹם"). A mark in the query matches only the same mark. This is the
  same rule as the planned decomposition.
- Why: Hebrew has no precomposed letters with points (only the presentation forms U+FB1D–U+FB4E,
  which NFKC and NFD already split). The points are always separate combining characters in the
  text. If the planned rule applies only to marks that "come from" a decomposition, Hebrew points
  are left out, and a pointed name breaks prefix and partial matching completely, because a point
  sits between every two letters. The rule should apply to every combining mark (General_Category
  Mn) after NFD, not only to those that a decomposition produced.
- How often: rare in app names. Everyday Hebrew is written without points. It shows up in
  children's and educational apps, prayer and Bible apps (where cantillation also appears), and
  stylized brand names.
- Real examples: apps like siddur or Tanakh apps whose names are sometimes pointed (for example
  "סִדּוּר" next to "סידור"), and children's reading apps.
- Justification: nice to have. Rare, but when it happens the app cannot be found at all, since
  almost nobody types points on a phone.

### 3. Geresh and gershayim and the ASCII quotes people type instead

| In names | Typed |
|---|---|
| ׳ U+05F3 (geresh) | ' U+0027, sometimes ’ U+2019 |
| ״ U+05F4 (gershayim) | " U+0022, sometimes ” U+201D |

- Direction: both ways (fold U+05F3 to U+0027 and U+05F4 to U+0022 on both sides). Also nice: a
  query that leaves the mark out matches a name that has it ("צהל" matches "צה״ל", "גימייל"
  matches "ג׳ימייל"), one way only. Many people skip these marks when typing.
- Why: geresh marks foreign sounds (ג׳ ז׳ צ׳ for j, zh, ch) and abbreviations, and gershayim
  marks acronyms. Typeset text and some app stores use the Hebrew characters. The phone keyboard
  gives ASCII ' and " (the Hebrew Gboard layout has ' as a main key). NFKC does not fold them.
- How often: occasional. Acronyms and loanwords with ch/j are common in Israeli brand and
  institution names.
- Real examples: "צה״ל" / "צה\"ל" (IDF apps), "מד״א" (Magen David Adom), "דו״ח", "בע״מ" in
  company names, "צ׳יפס", "ג׳וב", "צ׳ק".
- Justification: nice to have.

### 4. Maqaf and hyphen

- Characters: ־ U+05BE (maqaf) and - U+002D (hyphen-minus).
- Direction: both ways (fold U+05BE to U+002D). If spaces and punctuation are ever ignored when
  matching, a query without the hyphen should also match.
- Why: careful Hebrew text uses the maqaf, but no phone keyboard offers it, so users type "-" or
  a space, or nothing.
- How often: rare in app names. Most apps already use "-".
- Real examples: "רב־קו" / "רב-קו" / "רבקו" (Rav-Kav), "אל־על" / "אל על".
- Justification: nice to have (low).

### 5. Bidirectional control characters

- Characters: U+200E (LRM), U+200F (RLM), U+202A–U+202E, U+2066–U+2069, U+061C.
- Direction: not a pair. They should be removed from both sides.
- Why: labels that mix Hebrew with Latin letters or digits are sometimes saved with invisible
  direction marks, for example around "Play" in "חנות Play" or around a number in "כאן 11".
  NFKC keeps them, so a mark between two characters breaks prefix and partial matching, and the
  user cannot see why.
- How often: I am not sure how many real app labels contain them. Probably uncommon.
- Justification: nice to have (low, but harmless to strip).

### Not needed

- Two scripts: Hebrew is written only in the Hebrew script. Many app labels are in Latin letters
  even in Hebrew (WhatsApp, Waze, bit, PayBox, Moovit), and people type them in Hebrew
  ("וייז", "וואטסאפ", "ביט"). That is transliteration with many possible spellings, not a
  character pair. The user's own search strings cover it better. not needed as a character rule.
- Spelling with or without extra vav and yod (ktiv male and ktiv haser: "תוכנה" and "תכנה",
  "ווטסאפ" and "וואטסאפ"): a spelling difference, not a character difference. not needed.
- Digits: Hebrew uses the usual 0–9. Letter numerals (א׳, ב׳, …) are used only for things like
  dates and chapters and should not match digits. not needed.
- Simplified and traditional forms: not applicable.
- Intermediate states while typing: the Hebrew keyboard has no composition. Each key gives the
  final character. not needed.
- Typing on the wrong layout (English words typed with the Hebrew layout on, "waze" coming out as
  "'שזק"): very common on physical keyboards, much less on a phone, where the key labels are
  visible. It is a layout mapping, not an equivalence. not needed here.

## Effects of the planned decomposition

none

Hebrew base letters do not decompose. The only marks that decomposition reaches are niqqud (from
the presentation forms U+FB1D–U+FB4E, which NFKC already splits). Matching a letter without a
point to the letter with a point is exactly what a Hebrew reader expects: dagesh (בּ / ב, כּ / כ,
פּ / פ) and the shin and sin dots (שׁ / שׂ) do change the sound, but everyday text leaves them
out and readers see the letter as the same letter. Unlike Russian "й", no Hebrew letter that
people think of as separate is written as a base letter plus a mark.

## Notes

- Final forms (1) are my strongest suggestion. Folding them never creates a false match that I can
  think of, and failing on them looks like a bug to a Hebrew user.
- For niqqud (2), what matters is how the planned rule is implemented. If it handles every
  combining mark after NFD, Hebrew points are covered automatically and nothing extra is needed. If
  it only handles marks that came out of a precomposed character, Hebrew points are missed.
- I am not sure how the Hebrew Gboard handles the apostrophe key on every device version. Other
  keyboards (Samsung Keyboard) may give ’ U+2019 for the same key, so I listed both.
- The Yiddish ligatures װ U+05F0, ױ U+05F1 and ײ U+05F2 (for "וו", "וי", "יי") do not decompose.
  Israeli Hebrew users essentially never see them in app names, so I left them out. A Yiddish
  user might want them folded to the two-letter spellings.
- Whether punctuation and spaces should be ignored in general (so "צהל" finds "צה״ל" and "רבקו"
  finds "רב-קו") is a bigger question than Hebrew, but Hebrew acronyms make it come up more often
  than in many languages.
