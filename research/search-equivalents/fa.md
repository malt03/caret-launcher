# Persian (fa)

Context for the answers: Persian is written in the Arabic script, extended with پ چ ژ گ and with its
own forms of yeh and kaf: Farsi yeh `ی` (U+06CC) and keheh `ک` (U+06A9). The Arabic letters `ي`
(U+064A) and `ك` (U+0643) look almost the same (in the middle of a word they look identical) but are
different code points, and neither NFKC nor NFD maps one to the other. Words often contain a
zero-width non-joiner (ZWNJ, U+200C, نیم‌فاصله) between parts, as in `دیجی‌کالا`. Short vowels
(harakat) are normally not written. Gboard's Persian layout has keys for ی ک پ چ ژ گ and ZWNJ, and
types letters directly with no composing state. Presentation forms (initial/medial/final shapes,
U+FB50–U+FEFF) are folded to base letters by NFKC already, so position-dependent shapes are not a
problem in themselves.

## Patterns

### 1. Arabic yeh `ي` (U+064A) and alef maksura `ى` (U+0649) vs Farsi yeh `ی` (U+06CC)

- Direction: **both ways**. Map U+064A and U+0649 to U+06CC on both sides.
- How often: very often. Text written with an Arabic keyboard layout, older Windows layouts,
  copy-pasted text, and some OEM or app translations use `ي`. People with Arabic layouts also type
  `ى` for a final yeh, because the final `ی` and `ى` look the same. Users can't see the difference,
  so a failed search looks like a bug.
- Examples: `دیوار` (Divar), `دیجی‌کالا` (Digikala), `روبیکا` (Rubika), `تپسی` (Tap30), `ایتا`
  (Eitaa), `ایرانسل من` (MyIrancell), `فیلیمو` (Filimo), `نماوا` (Namava), `تنظیمات` (Settings).
  The query may contain `ي` (Arabic keyboard), or the name may (Arabic-yeh translation or label).
- Need: **must**.
- Order matters: `ئ` (U+0626) decomposes under NFD to `ي` (U+064A) + U+0654, not to `ی`. Do the yeh
  folding *after* NFD, otherwise `پاییز` typed with Farsi yeh will not find `پائیز`. See
  "Effects" below.

### 2. Arabic kaf `ك` (U+0643) vs keheh `ک` (U+06A9)

- Direction: **both ways**. Map U+0643 to U+06A9 on both sides.
- How often: very often, for the same reasons as yeh. In the middle and at the start of a word they
  look nearly the same.
- Examples: `بانک ملت` / `بانك ملت` (Bank Mellat), `دیجی‌کالا`, `کافه بازار` / `بازار`
  (Cafe Bazaar), `روبیکا`, Arabic-language religious apps such as `القرآن الكريم`, which a Persian
  user types as `قرآن کریم`.
- Need: **must**.

### 3. Zero-width non-joiner U+200C (نیم‌فاصله) vs nothing / space

- Direction: ZWNJ should be **ignored on both sides** (removed before comparing). In addition, a space
  in the query matching a ZWNJ in the name would be nice.
- How often: very often. Correct spelling uses ZWNJ inside many words and brand names, but a large
  share of users never type it: they write the parts joined (`دیجیکالا`) or with a space
  (`دیجی کالا`). Some apps put ZWNJ in their label and others don't, so it also differs between
  the name and what the user registered as a search string.
- Examples: `دیجی‌کالا` (Digikala), `اسنپ‌فود` (Snappfood), `به‌پرداخت`, Persian UI names like
  `پیام‌ها` (Messages), `مخاطبین`, `دفترچه‌ یادداشت`, `ضبط‌ صدا`.
- Need: **must** for ignoring ZWNJ (typing `دیجیکالا` or `پیامها` must find the name).
  **Nice to have** for space in the query ↔ ZWNJ in the name (`دیجی کالا`, `پیام ها`).
- ZWJ (U+200D) can be ignored the same way; it is rare.

### 4. Persian digits `۰–۹` (U+06F0–U+06F9), Arabic-Indic digits `٠–٩` (U+0660–U+0669) vs ASCII `0–9`

- Direction: **both ways**. Fold all three digit sets to ASCII.
- How often: often. The Persian layout on phones types Persian digits by default (I'm not sure if
  Gboard can be set to type Latin digits on its Persian layout), and app names nearly always use
  ASCII digits. Arabic-Indic digits come from Arabic keyboards. Their glyphs for 4, 5 and 6 differ
  from the Persian ones (`٤٥٦` vs `۴۵۶`), but users treat them as the same digits.
- Examples: `Tap30` (Latin label of تپسی), `Microsoft 365`, `1Password`, `Snapp! Box`-style names with
  numbers, and user-registered search strings that contain digits.
- Need: **must**.

### 5. Short vowel marks and other separately typed marks (harakat)

- Characters: fatha U+064E, damma U+064F, kasra U+0650, tanwin U+064B–U+064D, shadda U+0651,
  sukun U+0652, superscript alef U+0670, hamza above/below typed on their own (U+0654, U+0655).
- Direction: **one way**, the same shape as the planned mark rule: a query without the mark matches a
  name with the mark. These marks are never precomposed, so the planned "marks split off by NFD"
  rule does not cover them unless it is applied to every Arabic combining mark (category Mn).
- How often: rare in app names, but they appear in religious apps, poetry and dictionary apps, and
  sometimes in stylised brand names. Nobody types harakat in a search box.
- Examples: `قُرآن`, `مَفاتیحُ الجِنان`, `حافِظ`, names with shadda such as `مُدرّس`; ezafe written
  with a separate hamza, `خانهٔ` (heh + U+0654).
- Need: **nice to have**.

### 6. Tatweel / kashida `ـ` (U+0640)

- Direction: **ignore on both sides**.
- How often: rare. It is only used to stretch letters for looks in logos and stylised names. NFKC does
  not remove it.
- Examples: stylised labels like `بـانک` or `مـلت` (I have no confirmed real app label with it).
- Need: **nice to have**.

### 7. `ۀ` (U+06C0) and `ە` (U+06D5) vs `ه` (U+0647)

- Direction: one way, `ه` in the query matches `ۀ` in the name. Simplest: after NFD, map U+06D5 to
  U+0647 on both sides (U+06D5 is otherwise used for Kurdish, not Persian).
- Why: `ۀ` (heh with the ezafe hamza) decomposes under NFD to `ە` U+06D5 + U+0654, not to the
  ordinary `ه` U+0647. Without this mapping, `خانه` would not find `خانۀ`, although the same
  word written as `ه` + U+0654 would be found.
- How often: rare in app names (ezafe is usually not marked, or written as `ه‌ی` or `هٔ`).
- Examples: `خانۀ من`, `دانشنامۀ ...`-style names.
- Need: **nice to have**.

### 8. Teh marbuta `ة` (U+0629) vs `ه` (U+0647)

- Direction: one way, `ه` in the query matches `ة` in the name.
- How often: rare. Persian writes these Arabic loanwords with `ه` (or `ت`), but Arabic titles kept in
  Arabic spelling use `ة`, and some religious or Arabic-origin app names have it.
- Examples: `مفاتیح الجنان` collections and prayer apps with titles like `الصحيفة السجادية`
  (Persian users would type `صحیفه سجادیه`), `رسالة`.
- Need: **nice to have**.

### Not needed

- Two writing systems: Persian is sometimes written in Latin letters (Finglish, `salam`), and many
  Iranian apps have both a Latin and a Persian label (`Digikala` / `دیجی‌کالا`, `Divar` / `دیوار`,
  `Snapp` / `اسنپ`). Transliteration between them is too irregular to do by rule; the user's own
  search strings are the right tool. **Not needed.**
- Typing with the wrong keyboard layout (Latin letters at the Persian key positions): **not needed**.
- Spelling variants like `موسسه` / `مؤسسه` and `آیین` / `آئین` / `پاییز` / `پائیز` are mostly
  covered by the planned decomposition plus pattern 1 (one way, from the form without hamza). Variants
  that change letters (`اجزاء` / `اجزا`, `ه‌ی` / `هٔ`) are not needed.
- Keyboard intermediate states: none; Persian keyboards type final letters directly.
- Simplified/traditional Chinese: not applicable.

## Effects of the planned decomposition

none

The letters that decompose are all welcome as one-way matches:

- `آ` (U+0622) = `ا` + madda U+0653. Typing `ا` for `آ` is very common because `آ` is on a long-press
  or shift on most layouts, so `اپارات` finding `آپارات` (Aparat) and `اپ` finding `آپ` is an
  improvement. Persian school alphabets sometimes list `آ` separately, but nobody would be bothered
  that `ا` finds it.
- `أ` `إ` (U+0623, U+0625) = `ا` + hamza: these only appear in Arabic words; Persian users type `ا`.
- `ؤ` (U+0624) = `و` + hamza: `موسسه` finding `مؤسسه` is what users want.
- `ئ` (U+0626) = `ي` (Arabic yeh) + hamza: good, but only together with pattern 1 (yeh folding after
  NFD), so that `ی` finds `ئ` (`پاییز` → `پائیز`, `آیین` → `آئین`).
- `ۀ` (U+06C0): see pattern 7.

The Persian-only letters `پ` `چ` `ژ` `گ` have no decomposition, so they stay separate from `ب` `ج`
`ز` `ک`, which is correct; there is no `й`-like case.

## Notes

- I'm not certain how many current Android app labels use Arabic `ي`/`ك` in Persian names. It used to
  be common in OEM translations and older apps; today it is mostly the user's side (Arabic layout,
  text copied from elsewhere) that has them. Either way, both directions should be folded.
- I'm not sure whether Gboard's Persian layout can be set to type Latin digits; on the layouts I know,
  the number row and the symbols page show Persian digits.
- For pattern 3 (space ↔ ZWNJ), if spaces are already handled specially by the matcher (for
  example word-start matching), ZWNJ should be removed rather than turned into a space, because it
  separates parts of one word, not words.
- Applying the planned one-way mark rule to all Arabic combining marks (pattern 5) is simpler than
  listing them; a query that contains a mark is very unusual anyway.
- Examples of real app names are from memory (Iranian apps on Cafe Bazaar / Google Play and stock
  Persian UI strings); exact labels may differ by version or OEM.
