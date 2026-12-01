# Urdu

## Patterns

### 1. Yeh: Urdu `ی` U+06CC vs Arabic `ي` U+064A and `ى` U+0649

- Characters:
  - U+06CC ARABIC LETTER FARSI YEH `ی` (the correct Urdu letter; what Gboard's Urdu keyboard and the standard Pakistani Urdu layouts produce)
  - U+064A ARABIC LETTER YEH `ي` (what Arabic keyboards produce, and what a lot of older Urdu text, websites and developer-typed strings contain)
  - U+0649 ARABIC LETTER ALEF MAKSURA `ى` (what some Arabic keyboards and older Urdu text use for a word-final `ی`, because in Arabic fonts it has no dots at the end of a word, which is how Urdu `ی` looks)
- Why it matters: to an Urdu reader these are the same letter. In Nastaliq or Naskh Urdu fonts they usually look identical or nearly so. A user who types `ترتیبات` on Gboard's Urdu keyboard gets U+06CC, but an app name or a user-registered search text written on an Arabic or older keyboard may contain U+064A, and then nothing matches. This is the most common Urdu "same letter, different code point" problem in real text.
- Extra reason: NFD decomposes `ئ` U+0626 (yeh with hamza, very common in Urdu: `آئیے`, `نئی`, `کوئی`) into U+064A + U+0654, i.e. into the *Arabic* yeh, not the Urdu one. Text typed as U+06CC + U+0654 (which some Urdu keyboards produce) will therefore not match U+0626 after NFD unless U+064A and U+06CC are treated as the same letter.
- Direction: both directions. Fold U+064A and U+0649 to U+06CC.
- How often: very common in Urdu text on the web and in apps made by Pakistani developers; less common in Google's own Urdu translations, which are generally correct.
- Examples: `ترتیبات` (Settings), `پیغامات` (Messages), `گھڑی` (Clock), `کیلنڈر` (Calendar), `تصاویر`, `ایزی پیسہ`-style local app names, any registered search text like `بینک`.
- Need: must

### 2. Kaf: Urdu `ک` U+06A9 vs Arabic `ك` U+0643

- Characters: U+06A9 ARABIC LETTER KEHEH `ک` (Urdu) and U+0643 ARABIC LETTER KAF `ك` (Arabic).
- Why it matters: same situation as yeh. Same letter to the reader, different code point depending on the keyboard. Arabic and some older keyboards produce U+0643.
- Direction: both directions. Fold U+0643 to U+06A9.
- How often: common, for the same reasons as pattern 1. These two patterns usually appear together in "Arabic-coded" Urdu text.
- Examples: `کیمرا` (Camera), `کیلنڈر` (Calendar), `کیلکولیٹر` (Calculator), `رابطے` is unaffected but `کتاب`, `ٹک ٹاک` (TikTok written in Urdu), `بینک` are affected.
- Need: must

### 3. Heh: Urdu `ہ` U+06C1 (gol he) vs Arabic `ه` U+0647, and `ھ` U+06BE (do-chashmi he)

- Characters:
  - U+06C1 ARABIC LETTER HEH GOAL `ہ` (the normal Urdu "he")
  - U+0647 ARABIC LETTER HEH `ه` (Arabic and Persian keyboards; older Urdu text often uses it for `ہ`)
  - U+06BE ARABIC LETTER HEH DOACHASHMEE `ھ` (Urdu aspiration letter used in `کھ`, `گھ`, `پھ`, `بھ`, `ٹھ` ...)
- Why it matters: `ہ` and `ه` are the same letter to an Urdu reader, typed differently depending on the keyboard (the Persian keyboard, which otherwise matches Urdu for `ی` and `ک`, also gives U+0647). `ھ` is a separate letter in Urdu and is typed correctly on an Urdu keyboard, but someone on an Arabic or Persian keyboard has no `ھ` key and types `ه` instead (e.g. `گهڑی` for `گھڑی`).
- Direction:
  - `ه` U+0647 and `ہ` U+06C1: both directions (fold U+0647 to U+06C1).
  - `ه` U+0647 query → `ھ` U+06BE name: one-way would be ideal, but a simple fold of U+0647 to U+06C1 is enough for most cases. Do not make `ہ` and `ھ` equal to each other; an Urdu keyboard user types them correctly.
- How often: `ہ`/`ه` is common in older or Arabic-coded text. `ه` for `ھ` is occasional.
- Examples: `ترتیبات` is unaffected, but `گھڑی` (Clock), `پیسہ`, `ہم`, `جاز کیش`-style local names, `صفحہ`, `ہاٹ اسپاٹ`.
- Need: must for `ه` ↔ `ہ`; nice to have for `ه` → `ھ`.

### 4. Arabic harakat and other marks typed as separate characters (zer, zabar, pesh, shadd, tanween, khari zabar)

- Characters: U+064B–U+0652 (fathatan, dammatan, kasratan, fatha/zabar, damma/pesh, kasra/zer, shadda, sukun), U+0670 ARABIC LETTER SUPERSCRIPT ALEF `ٰ` (khari zabar, as in `اعلیٰ`, `زکوٰۃ`), U+0656/U+0657 etc.
- Why it matters: these are not produced by decomposing precomposed letters, so the planned NFD rule does not cover them; they are separate code points that the planned scheme compares as ordinary characters. Urdu normally omits them, so users never type them in a search, but a name or label may contain them (Islamic apps, names written "properly", `اُردو`, `مُحمّد`).
- Direction: one-way. A query without the mark should match a name with it (`اردو` → `اُردو`). A query that does contain a mark can require it.
- How often: rare in app names, occasional in religious app names and user-registered text.
- Examples: `قرآنِ پاک`, `صلوٰۃ`, `اُردو لغت`.
- Need: nice to have. It would be natural to treat these exactly like the combining marks split off by NFD.

### 5. Tatweel and invisible joiners

- Characters: U+0640 ARABIC TATWEEL `ـ` (kashida, used to stretch words in titles), U+200C ZERO WIDTH NON-JOINER, U+200D ZERO WIDTH JOINER.
- Why it matters: they do not change the letters. ZWNJ is used in Urdu to stop letters joining (abbreviations, some word compounds, after `ہ` in some styles), and ZWJ is sometimes used to force a final `ہ` shape. A user never types them.
- Direction: one-way: ignore them in the name (the query never contains them in practice; ignoring them on both sides is also fine).
- How often: rare in app names, occasional in copied text.
- Need: nice to have

### 6. Digits: Extended Arabic-Indic `۰۱۲۳۴۵۶۷۸۹` U+06F0–U+06F9, Arabic-Indic `٠١٢٣٤٥٦٧٨٩` U+0660–U+0669, ASCII `0-9`

- Why it matters: Urdu has its own digit forms (U+06F0–U+06F9; `۴`, `۵`, `۷` look different from the Arabic ones). Some keyboards put these on the symbol page, Arabic keyboards give U+0660–U+0669, but most Pakistani users type ASCII digits, and most app names use ASCII digits. NFKC does not fold any of them.
- Direction: both directions (all three sets mean the same digits).
- How often: uncommon; few app names contain digits.
- Examples: `Rescue 1122` / `ریسکیو ۱۱۲۲`, `786`-style names, a registered search text typed with Urdu digits.
- Need: nice to have

### 7. Teh marbuta: `ۃ` U+06C3 vs `ة` U+0629

- Why it matters: Arabic loanwords ending in teh marbuta (`صلوٰۃ`, `زکوٰۃ`) are written with U+06C3 in correct Urdu, but Arabic keyboards produce U+0629. Same letter to the reader.
- Direction: both directions.
- How often: rare; mostly in religious app names.
- Need: nice to have

### 8. Noon ghunna `ں` U+06BA typed as `ن` U+0646

- Why it matters: `ں` is a separate key on Urdu keyboards and Urdu users type it correctly, but people on Arabic or Persian keyboards have no `ں` and type `ن` (`میں` → `مین`).
- Direction: one-way, `ن` query → `ں` name.
- How often: occasional, only for users without an Urdu keyboard.
- Need: nice to have (borderline; see Notes)

Not applicable to Urdu:

- Two scripts for the same language: Urdu is written only in Perso-Arabic script. Roman Urdu (Latin) is very common in chats, and Hindi in Devanagari is mutually intelligible, but these are transliterations, not character equivalences. Not needed.
- Positional letter forms: Arabic-script letters change shape by position, but text stores the base letter; the presentation-form code points (U+FB50–U+FDFF, U+FE70–U+FEFF, including the Urdu-specific `ہ`/`ے`/`ں` forms) are already folded to base letters by NFKC. Nothing extra needed.
- Simplified/traditional Chinese: not applicable.
- Keyboard intermediate states: the Urdu keyboards type complete letters directly (hamza and madda come as precomposed or as base + combining mark, both handled by NFD). Not needed.

## Effects of the planned decomposition

none

The decomposable Urdu letters are `آ` (U+0622 → `ا` + madda U+0653), `أ` (U+0623 → `ا` + hamza), `ؤ` (U+0624 → `و` + hamza), `ئ` (U+0626 → `ي` + hamza), `ۂ` (U+06C2 → `ہ` + hamza) and `ۓ` (U+06D3 → `ے` + hamza). With the one-way rule, `ا` finds `آپ`, `و` finds `گاؤں`, and `ہ` finds `ۂ`. This is fine and even helpful. Alif madda `آ` is sometimes listed as a separate entry in the Urdu alphabet, but Urdu speakers think of it as alif with a madda, and people often leave the madda out when typing quickly. Nobody would be surprised that `اپ` finds `آپ`. Hamza-carrying letters are likewise felt to be the base letter plus hamza.

The only issue is the side effect described in pattern 1: `ئ` decomposes to the *Arabic* yeh U+064A, so without folding U+064A to U+06CC, a query typed with the Urdu `ی` will not reach names containing `ئ` through the decomposition. This is a missing match, not an unpleasant match, and pattern 1 fixes it.

## Notes

- Google's own Urdu translations (Settings, Messages, Camera and so on) mostly use the correct Urdu code points (U+06CC, U+06A9, U+06C1), so patterns 1–3 mostly matter for third-party Pakistani apps, older text, user-registered search text typed on a different keyboard, and users who type Urdu with an Arabic or Persian keyboard. I am fairly confident patterns 1–3 are still the most important ones for Urdu, because the mixing is very widespread on the web.
- I am not certain of the exact Urdu labels Google uses for every app (for example whether Photos is `تصاویر` or `فوٹوز`). The examples are typical forms; the point is that they contain `ی`, `ک` and `ہ`/`ھ`.
- Heh is the trickiest group. If the implementation folds characters to one canonical form, it cannot express "`ه` matches both `ہ` and `ھ`, but `ہ` does not match `ھ`" without query-side expansion. If only a simple fold is possible, fold U+0647 to U+06C1 and leave `ھ` separate. Do not merge `ہ` and `ھ`.
- Some Urdu text uses U+06D5 ARABIC LETTER AE `ە` or U+06C1 + ZWJ for a word-final `ہ`. I have seen this occasionally but I am not sure it is common enough to matter.
- Do not merge `ی` U+06CC with `ے` U+06D2 (bari ye). They are different letters in Urdu, and an Urdu keyboard user types them correctly. A user on an Arabic keyboard has no `ے`, but adding a one-way `ی`/`ي` → `ے` rule would make many queries too loose.
- Pattern 8 (noon ghunna) is borderline. Correct Urdu typists never need it, and it could make `ن` prefix queries a bit looser. Since the direction is one-way and `ں` almost only occurs at the end of a word, the downside is small.
- Many Urdu speakers, especially in Pakistan, keep their phones in English and search English app names in Latin letters. The patterns above matter for Urdu-localized labels and Urdu search texts that users register themselves.
- I am not sure what Gboard's Urdu transliteration mode (typing Latin letters to get Urdu) puts into the text field while a word is being composed. If the composing text is Latin until the word is committed, incremental search would see Latin letters for a moment. That would be a keyboard intermediate state, but I could not confirm it.
