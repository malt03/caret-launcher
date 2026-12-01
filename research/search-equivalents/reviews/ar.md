# Review: Arabic (ar)

Reviewed: `arFaUrArabicScript` (shared with fa, ur) and `digitsOfEveryScriptAreAscii` in `SearchTextTest.kt`. No other row is marked `ar`.

## Verdict

ok

Every expected result is what an Arabic user wants under the rules:

- Hamza and madda on alef are folded on both sides, so `اذكار` and `أذكار` find each other as EXACT. `الاسلام` finds `الإسلام` and `القران` finds `القرآن` as EXACT too. This is the two-way treatment I asked for. Arabic users don't feel that something was left out here, so EXACT is right.
- `الساعه` finding `الساعة` (teh marbuta) and `صحتي` finding `صحتى` (alef maksura) as EXACT are right.
- For Arabic users, `كتاب` with `کتاب` (keheh) and `ي` with `ی` (Farsi yeh) as one letter is right. These forms appear in text from Persian keyboards and look the same.
- `ی` finding `ئ` as PREFIX fits Arabic as well. The hamza on yeh is left out one way, which is fine.
- `محمد` finding `مُحَمَّد` as PREFIX, and the vocalized query not finding the bare name, follow the harakat rule. Nobody types harakat into a search, so the null row is harmless.
- `ہ` = `ه` and `ه` ≠ `ھ` are Urdu decisions. They don't affect Arabic users, who never type U+06C1 or U+06BE.
- In the digit rows, `123` finds `١٢٣` (U+0661–U+0663) as EXACT. Arabic-Indic and Persian digits (`١٢` finds `۱۲۳` as PREFIX) are the same digits. Both rows are right.

I checked the code points with `unicodedata`. All are precomposed and correct:

- U+0623 / U+0625 / U+0622 for the hamza and madda alefs.
- U+0629 vs U+0647, and U+0649 vs U+064A.
- U+06A9, U+06CC, U+0626, U+06C1, U+06BE.
- The harakat in `مُحَمَّد`: damma U+064F, fatha U+064E, shadda U+0651.

The words are real and common:

- `أذكار`: dhikr apps; the hamza-less `اذكار` is very common in Play titles.
- `الإسلام` and `القرآن`.
- `الساعة`: the Clock app's Arabic label.
- `صحتي`: Sehhaty, the Saudi health app.

## Changes

none

## Additions

All of these rows are for `arFaUrArabicScript`. Code points were checked with `unicodedata`.

**Rules already in place, in a direction or letter not yet tested:**

- `("أعدادات" to "إعدادات") gives EXACT`: hamza above for hamza below. The rows test أ and إ only against a bare ا. Writing the wrong hamza is one of the commonest Arabic spelling mistakes, and أ and إ split off different marks (U+0654 vs U+0655).
- `("الساعة" to "الساعه") gives EXACT`: teh marbuta, the other way. Many labels and Play titles end in ه.
- `("موسيقي" to "موسيقى") gives EXACT`: alef maksura, the other way. This is the classic mistake `موسيقي` for `موسيقى` ("Music").
- `("مكتبه" to "مكتبة جرير") gives PREFIX`: teh marbuta in the middle of a longer name (Jarir Bookstore). It is followed by a space, as it is in most names.
- `("قاري" to "قارئ") gives PREFIX`: Arabic yeh U+064A, not Farsi yeh, finds yeh with hamza. The existing row uses only U+06CC.
- `("قارى" to "قارئ") gives PREFIX`: the Egyptian dotless spelling of the same word (`قارى`, `قارىء`). This checks that ى also reaches ئ.
- `("مسوول" to "مسؤول") gives PREFIX`: waw with hamza (U+0624) is not tested yet. `مسوول` is a common hamza-less spelling.
- `("الرحمن" to "الرحمٰن") gives PREFIX`: superscript alef U+0670 is part of the harakat. It is common in religious text and vocalized names.
- `("شكرا" to "شكراً") gives PREFIX`: tanween (fathatan U+064B) at the end of a word, the most common haraka in ordinary text.
- `("لا" to "ﻻ") gives EXACT`: the lam-alef presentation form U+FEFB. NFKC turns it into U+0644 U+0627. This checks that the presentation forms still go through NFKC before the Arabic table.

**Letters that must stay apart:**

- `("انستقرام" to "إنستغرام") gives null`: ق and غ (and ج) are regional spellings of a foreign "g". They are separate, frequent letters and must not be folded.

**Need a small rule beyond what the test now covers (I recommend them):**

- `("الرحمن" to "ٱلرحمن") gives EXACT`: alef wasla U+0671 does not decompose. If it goes in the alef table with أ, إ and آ, it is EXACT. It is mostly found in Quranic text, so nice to have.
- `("واتساب" to "‏واتساب") gives EXACT`: a right-to-left mark (U+200F) at the start of a mixed-direction label. U+200E, U+200F and U+061C (ARABIC LETTER MARK) are not typed and not visible, just like the zero-width characters, but they are not in the removal list. One at the start of a name breaks prefix matching. I suggest adding them to the zero-width removal.
- `("نون" to "نـون") gives EXACT`: tatweel U+0640 is a stretching character used in stylized names. It is never typed when searching. Removing it on both sides is cheap; nice to have.
- `("فودافون" to "ڤودافون") gives PREFIX` and `("ڤ" to "ف") gives null`: a one-way letter ف → ڤ (veh U+06A4), like "l" → "ł". It is used in Egyptian brand names such as `أنا ڤودافون`, and many Arabic layouts don't have ڤ on the main layer. Nice to have.

## Notes

- **Digits:** mixed queries work under the rules, e.g. `("office ٣٦٥" to "Office 365") gives EXACT`. A row for it is optional.
- **`ه` and `ھ`:** the null row is right for Urdu. Arabic text almost never contains U+06BE, so it costs Arabic users nothing.
- **Teh marbuta and heh goal:** I assume ة is folded to the same letter that ہ is folded to (ه). If ة and ہ end up as different letters, that doesn't matter for Arabic.
- **Hamza on alef vs hamza on waw/yeh:** they are treated differently, both ways for alef (EXACT) but one way for waw and yeh (PREFIX). That is what I asked for and feels natural. ؤ and ئ spelling variants exist (`شاطئ` / `شاطيء` / `شاطىء`), but they are rare in app names.
- **Not a rule for this review:** many Arabic labels start with the article `ال` (`الإعدادات`, `الساعة`, `الصور`). A query without it only gets a PARTIAL match. Treating the place after a leading `ال` as a word start for ranking would help Arabic users. This is a ranking idea outside these tests.
