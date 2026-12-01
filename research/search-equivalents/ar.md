# Arabic (ar)

## Patterns

Checked with Python's `unicodedata`: under NFD, أ U+0623 → ا U+0627 + U+0654, إ U+0625 → ا + U+0655, آ U+0622 → ا + U+0653, ؤ U+0624 → و U+0648 + U+0654, ئ U+0626 → ي U+064A + U+0654. ٱ U+0671, ة U+0629, ى U+0649, the harakat, tatweel, and the digits have no decomposition. NFKC already folds the presentation forms (U+FB50–U+FDFF, U+FE70–U+FEFF, e.g. ﻻ U+FEFB → ل + ا, ﷲ U+FDF2 → الله).

### 1. Hamza / madda on alef: أ إ آ ٱ ↔ ا

- Characters: ا U+0627 ALEF, أ U+0623 (hamza above), إ U+0625 (hamza below), آ U+0622 (madda), ٱ U+0671 (alef wasla, no decomposition).
- What the plan already gives: a bare ا in the query matches أ / إ / آ in the name. That is the most common case and it is good.
- What is still missing:
  - The reverse: the query has أ or إ and the name has a bare ا. Hamza on an initial alef is very often left out in app labels, Play Store titles and user-written text (`اذكار المسلم` instead of `أذكار`, `اسعار الذهب` instead of `أسعار`, `الاسهم`, `انستقرام`). A user who was taught to write it correctly types `أذكار` and finds nothing.
  - أ vs إ: they decompose to different marks (U+0654 vs U+0655), so `أعدادات` (wrong hamza, a very common mistake) does not match `الإعدادات`, and `انشاء` / `إنشاء` / `أنشاء` are all spelled in the wild.
  - ٱ U+0671 does not decompose at all, so `ا` does not match it.
- Direction: both ways. Arabic users treat all of these as "alef"; every Arabic search engine I know (Google, Play Store, most Arabic IR normalizers) folds أ إ آ ٱ to ا. The cleanest rule is to fold them to ا on both sides, which overrides the general one-way rule for these specific marks.
- Frequency: very high. The word `الإعدادات` (Settings in the Arabic Android UI), `الآلة الحاسبة` (Calculator), `أبشر` (Absher), `أنا ڤودافون`, `الأهلي`, `الإنماء` all begin with or contain hamza alef.
- Need: must (for ا in the query → أ/إ/آ in the name it is already covered; the reverse and أ↔إ are must as well). ٱ: nice to have (mostly Quranic text; rare in app names).

### 2. Teh marbuta ة ↔ heh ه

- Characters: ة U+0629 TEH MARBUTA, ه U+0647 HEH.
- Direction: both ways (fold ة to ه on both sides is the usual approach). Writing ه for a final ة is extremely common in informal writing and in many app titles, and the reverse also happens.
- Frequency: very high. ة is the feminine ending and appears in a huge number of words.
- Examples: `الساعة` (Clock) typed as `الساعه`; `الآلة الحاسبة` typed as `الحاسبه`; `مكتبة جرير` / `مكتبه جرير`; `الصحة` / `الصحه`; Play titles like `خدمه العملاء`, `القران الكريم بدون انترنت` (with ه or ة inconsistently). A user who types `الساعه` today gets no match for `الساعة` once they type past `الساع`.
- Need: must.

### 3. Alef maksura ى ↔ yeh ي (word-final)

- Characters: ى U+0649 ALEF MAKSURA, ي U+064A YEH.
- Direction: both ways. In Egypt (and in a lot of informal writing elsewhere) a final ي is written without dots as ى (`صحتى`, `الراجحى`, `على` for `علي`), and the reverse confusion is also common (`موسيقي` for `موسيقى`, `مستشفي` for `مستشفى`).
- Frequency: very high, especially for Egyptian users (the largest Arabic-speaking user base).
- Examples: `صحتي` (Sehhaty), `مدرستي` (Madrasati), `الراجحي` (Al Rajhi), `توكلنا`-style names with final ي; `موسيقى` in labels such as `موسيقى YouTube`/music players; `مستشفى`.
- Need: must.

### 4. Harakat (short-vowel and other Arabic diacritics) in the name

- Characters: U+064B–U+065F (fathatan, dammatan, kasratan, fatha, damma, kasra, shadda U+0651, sukun U+0652, etc.), U+0670 superscript (dagger) alef.
- These are already separate combining marks (category Mn), not split off from a precomposed letter, so whether the plan covers them depends on the implementation. If the "skip a mark that the query does not have" logic applies to every combining mark after NFD, they are covered; if it only applies to marks that came out of a decomposition, they are not.
- Direction: at least one way (a query without harakat matches a name with harakat). Nobody types harakat when searching. Ignoring them on both sides is also fine and is what Arabic search engines do.
- Frequency: occasional. Most labels are unvocalized, but religious apps, children's/learning apps and stylized names do carry them (a shadda especially: `حلّ`, `مُصحف`, `الرَّحمٰن`). When a name has even one haraka, a plain substring query that crosses it fails completely.
- Need: must (cheap, and the failure is silent and total).

### 5. Arabic-Indic digits ↔ ASCII digits

- Characters: ٠–٩ U+0660–U+0669 (ARABIC-INDIC), ۰–۹ U+06F0–U+06F9 (EXTENDED ARABIC-INDIC, Persian/Urdu shapes, sometimes produced by keyboards or copied text), 0–9 U+0030–U+0039. NFKC does not fold them.
- Direction: both ways. In Egypt and the Gulf the Arabic-Indic digits are in everyday use, and the Arabic keyboard's number/symbol layer can produce them, while almost all app names use ASCII digits (and the reverse can happen in Arabic labels).
- Frequency: low to medium (digits in app names are not that common).
- Examples: `Office 365`, `1Password`, `Radio 9090`, `MBC3`-style channel apps; a user typing `٣٦٥` or `٩٠٩٠`.
- Need: nice to have (close to must for Egyptian/Gulf users who keep Arabic digits on).

### 6. Tatweel (kashida)

- Characters: ـ U+0640 ARABIC TATWEEL (a stretching character, category Lm).
- Direction: ignore it on the name side (and on the query side; nobody intentionally searches for it).
- Frequency: low in Android labels, more common in stylized brand names and copy-pasted text (`نـون`, `تـطبيق`).
- Need: nice to have (cheap; when it appears, a query that spans it fails entirely).

### 7. Persian/Urdu letter forms used in Arabic text: ی ↔ ي/ى, ک ↔ ك

- Characters: ی U+06CC FARSI YEH ↔ ي U+064A / ى U+0649; ک U+06A9 KEHEH ↔ ك U+0643; ە U+06D5 / ہ U+06C1 ↔ ه U+0647 less often.
- Direction: both ways. They look identical (or nearly) to an Arabic reader; they come from Persian keyboards, Windows Arabic text, or names written by Persian/Urdu-speaking developers.
- Frequency: low for Arabic users.
- Need: nice to have.

### 8. Letters for foreign sounds: ڤ پ چ گ ڨ typed as the nearest Arabic letter

- Characters: ڤ U+06A4 (v), پ U+067E (p), چ U+0686 (ch / g in Egypt), گ U+06AF (g), ڨ U+06A8 (g in the Maghreb). None decompose.
- Direction: one way: the base letter in the query matches the extended letter in the name: ف → ڤ, ب → پ, ج → چ, ك → گ, ق → ڨ. Not the reverse.
- Frequency: low, but ڤ is used in real brand names and many Arabic keyboards do not have it on the main layer, so users type ف.
- Examples: `أنا ڤودافون` (Vodafone Egypt), `ڤيديو`, brand names written with `ڤ` in Egypt.
- Need: nice to have (ف → ڤ is the most useful one).

### Not applicable / not needed

- Positional letter forms (initial/medial/final/isolated): these are rendering only; keyboards produce the base letters. The legacy presentation-form code points are already folded by NFKC. Not needed.
- Intermediate keyboard states: Arabic keyboards commit finished letters directly; there is no composition state. The `لا` key inserts U+0644 U+0627 (two characters), and the ligature code point U+FEFB, if it ever appears, is folded by NFKC. none.
- Two scripts: Arabizi (Latin with digits, `3arabi`, `7abibi`) and English names (`WhatsApp` vs `واتساب`) are transliteration, not character equivalence. Not needed; user-registered search strings are the right tool.
- Spelling variants of foreign g (`إنستغرام` / `انستقرام` / `انستجرام`, غ / ق / ج by region) must NOT be folded: غ, ق, ج are distinct, very frequent letters, and folding them would add a lot of noise. Not needed.
- Simplified/traditional Chinese: not applicable.

## Effects of the planned decomposition

none

The letters that decompose (أ إ آ ؤ ئ) are, for an Arabic reader, the base letter plus a hamza or madda that is routinely omitted, not separate letters of the alphabet. `ا` finding `الإعدادات` or `أبشر`, `و` finding `مؤشر`, and `ي` finding `قارئ` are all exactly what users expect. The problem with the plan for Arabic is the opposite: it is too strict for the hamza on alef (see Patterns 1), because the query often has a hamza that the name lacks, or a different one.

## Notes

- The one-way rule fits European accents, but for hamza on alef I strongly recommend both directions (fold أ إ آ ٱ → ا everywhere). Arabic speakers are taught to write the hamza but app developers and Play Store titles very often drop it, so "the user typed the mark, so they want the mark" does not hold.
- I'm less sure about ؤ / ئ in the reverse direction (query `ئ`, name `ي` or `ىء`, e.g. `شاطئ` / `شاطيء` / `شاطىء`). These spelling variants exist but are rare in app names; I left them out.
- Gboard's Arabic layout and digit behavior differ by region and settings; I'm not certain whether its default number layer produces Arabic-Indic or ASCII digits in every locale, so the frequency of pattern 5 is an estimate.
- Invisible direction/joiner characters (U+200E LRM, U+200F RLM, U+200C ZWNJ, U+200D ZWJ, U+061C ARABIC LETTER MARK) sometimes appear in mixed Arabic/Latin labels to fix bidi display. They are not removed by NFKC; if one sits at the start of a label it would break prefix matching. Ignoring default-ignorable characters on both sides seems safe; I don't know how often they actually occur in Android app labels.
- Not a character issue, but relevant to ranking: many Arabic app names start with the definite article `ال` (`الإعدادات`, `الساعة`, `الصور`, `الرسائل`). Users often type the word without it (`اعدادات`, `صور`), which only gives a partial (mid-name) match and ranks lower than a prefix match. Treating the position right after a leading `ال` as a word start for prefix ranking would help.
