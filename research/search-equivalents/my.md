# Burmese (my)

Answered from the point of view of a native Burmese speaker using Android. Burmese has no case, no final/positional letter forms and no simplified/traditional split. The problems come from three places: the old Zawgyi font encoding, look-alike characters that people use in place of each other, and the order in which keyboards store the parts of a syllable.

## Patterns

### 1. Stacked consonant (virama U+1039) and kinzi vs. the same word typed with asat (U+103A)

- Characters: `္` U+1039 MYANMAR SIGN VIRAMA (invisible stacker) and kinzi `င်္` U+1004 U+103A U+1039, compared with `်` U+103A MYANMAR SIGN ASAT
  - `ပြက္ခဒိန်` (correct, က + ္ + ခ) vs. `ပြက်ခဒိန်` (typed with asat)
  - `မင်္ဂလာ` (kinzi) vs. `မင်ဂလာ`
  - `ဗုဒ္ဓ` vs. `ဗုဒ်ဓ`
- Direction: both ways. Simplest key on both sides: replace `U+103A U+1039` (kinzi) with `U+103A`, then replace any remaining `U+1039` with `U+103A`. Words that differ only by stacked vs. asat spelling are almost never different words.
- Frequency: common. The virama key is hidden on the shifted layer of most mobile keyboards, so many people type the asat form instead because it is pronounced the same. A query that matches for `ပြက` then stops matching as soon as the user types `ပြက်`, which feels like a bug.
- Examples: the Calendar app's label in the Burmese system locale is `ပြက္ခဒိန်`, and third-party apps have names like `မြန်မာ ပြက္ခဒိန်`. Words with kinzi such as `မင်္ဂလာ` show up in app names and in search strings users register themselves.
- Level: **must**

### 2. Order of combining marks inside a syllable

- Characters: marks with combining class 0 that keyboards can store in either order, though they usually look the same on screen:
  - `ို` U+102D U+102F (correct) vs. U+102F U+102D, e.g. `ဖိုင်` and `ကိုယ်`
  - `ုံ` U+102F U+1036 (correct) vs. U+1036 U+102F, e.g. `ဓာတ်ပုံ` and `လုံး`
  - `ွှ` U+103D U+103E (correct) vs. U+103E U+103D, e.g. `ငွေလွှဲ`
  - medial order `ျွ`, `ြွ` and so on
  - `့` U+1037 and `်` U+103A have nonzero combining classes (7 and 9), so NFKC already puts them in order. Nothing more is needed for those two.
- Direction: both ways. Sort each run of marks after a consonant into the storage order of Unicode Technical Note #11 (medials ျ ြ ွ ှ, then ေ, then upper vowels ိ ီ ဲ, then lower vowels ု ူ, then ါ ာ, then ံ, then ့ ်, then း).
- Frequency: occasional. Gboard and most current Unicode keyboards store the correct order. Older or third-party keyboards, and text copied from converters, sometimes do not. The mistake is invisible to the user, so they cannot fix it themselves.
- Examples: `ဓာတ်ပုံ` (photos), `ဖိုင်များ` (files), `ငွေလွှဲ` (money transfer, common in KBZPay / WavePay–style app names and shortcuts)
- Level: **nice to have**

### 3. Zawgyi-encoded text vs. Unicode

- Characters: Zawgyi is a font hack that reuses code points in the Myanmar block (U+1000–U+109F) with different meanings and a visual storage order. For example, `ေ` is stored before the consonant, and Zawgyi uses U+103B for the medial that Unicode writes as U+103C. The same word is a different code point sequence in each encoding.
- Direction: one way, Zawgyi → Unicode, and only on the label / registered search-string side. Detect Zawgyi on the label (for example with Google's myanmar-tools detector) and convert it with ICU's `Zawgyi-my` transliterator. Do not try to detect or convert queries: they are 1–3 characters long, too short to detect reliably, and a wrong guess would garble a correct query.
- Frequency: declining. Myanmar moved to Unicode in 2019 and current phones ship Unicode fonts. Some old apps on Play still have Zawgyi-encoded Burmese labels, and some users on old phones still type Zawgyi.
- Examples: older locally made apps (dictionaries, horoscope `ဗေဒင်` apps, song-lyric apps) whose Burmese label was written in Zawgyi
- Level: **nice to have** (low priority; the detection is probabilistic)

### 4. `ဥ` U+1025 (letter U) vs. `ဉ` U+1009 (letter NYA)

- The two glyphs are nearly identical and people mix them up.
  - `ဉာဏ်` (correct, U+1009) is often typed `ဥာဏ်`
  - `ဥယျာဉ်`: the final `ဉ်` should be U+1009 U+103A but is often typed `ဥ်` (U+1025 U+103A)
- Direction: both ways
- Frequency: common in typed text; rare in app names
- Examples: quiz and education apps with `ဉာဏ်` in the name; user-registered search strings
- Level: **nice to have**

### 5. `ဝ` U+101D (letter WA) vs. `၀` U+1040 (digit zero)

- The glyphs are identical in most fonts. Typing `၀` where `ဝ` is meant is a well-known habit from the Zawgyi era.
  - `ဝယ်ယူ`, `ဝန်ဆောင်မှု` typed with `၀`
- Direction: both ways, but only when `၀` sits next to Myanmar letters or marks. If it sits next to other digits (`၁၀၀`), it is a real zero and must stay a digit (see pattern 7).
- Frequency: fairly common in user-typed text; rare in app labels
- Examples: user-registered search strings, Burmese labels of shopping and service apps containing `ဝယ်` or `ဝန်ဆောင်မှု`
- Level: **nice to have**

### 6. `ဩ` U+1029 vs. `သြ` U+101E U+103C, and `ဪ` U+102A vs. `သြော်` U+101E U+103C U+1031 U+102C U+103A

- They look the same, and most keyboards make the precomposed letters hard to find, so people build them from သ + ြ (+ ော်).
  - `ဩဂုတ်` (August), `ဩစတြေးလျ` (Australia)
- Direction: both ways
- Frequency: common for these words, but the words are rare in app names
- Level: **nice to have**

### 7. Myanmar digits `၀`–`၉` U+1040–U+1049 vs. ASCII `0`–`9`

- Direction: both ways
- Frequency: occasional. On the Burmese keyboard layout the number row produces Myanmar digits, while app names almost always use ASCII digits.
- Examples: `MPT4U` (typed as `MPT၄U` without switching layouts), `1.1.1.1`, apps with a year in the name
- Interaction: if `၀` → `0`, `၀` must not also become `ဝ` in the same context (pattern 5), or `0` and `ဝ` would end up equal through the chain. Fold `၀` to the letter only next to Myanmar letters or marks, and to `0` otherwise.
- Level: **nice to have**

### 8. Invisible characters and spaces

- Characters: U+200B ZERO WIDTH SPACE, U+200C ZWNJ, U+200D ZWJ, U+FEFF, and ordinary spaces
- Burmese is written without spaces between words. Writers put U+200B into text for line breaking, and some keyboards and converters insert it too. Spaces between phrases are used inconsistently (`မြန်မာ ပြက္ခဒိန်` vs. `မြန်မာပြက္ခဒိန်`).
- Direction: both ways. Remove the zero-width characters on both sides. Ignoring spaces for Burmese text would also help.
- Frequency: occasional (zero-width), common (spaces)
- Level: **nice to have** (zero-width removal is close to must, because the user cannot see the character)

### 9. Keyboard intermediate state: pre-base `ေ` U+1031 (and medial `ြ` U+103C) typed before the consonant

- `ေ` and `ြ` are drawn to the left of the consonant, but Unicode stores them after it. Keyboards that let you type them in visual order either hold a dangling `ေ` (sometimes `U+200B U+1031`) until the consonant comes and then reorder, or on some older keyboards just commit `ေ` + consonant in the wrong order.
  - Typing `မက်ဆေ့ချ်` in visual order gives the intermediate `မက်ေ`, which matches nothing. The results go empty and then come back on the next key.
- Direction: query side only
  - If the query ends with `ေ` or `ြ` that has no consonant after it yet, ignore it (and a U+200B in front of it) when matching.
  - If the query has `ေ`/`ြ` directly before a consonant, move it to after that consonant and its medials.
- Frequency: depends on the keyboard. Gboard's Burmese layout mostly hides this; some third-party keyboards do not.
- Level: **nice to have**

### Not needed (listed for completeness)

- `၎` U+104E vs. `၄` U+1044 in `၎င်း` / `၄င်း`: very common in prose, but the word does not appear in app names.
- `ဿ` U+103F vs. `သ္သ` in `ပြဿနာ`: same reason. Pattern 1 does not cover it.
- `ရ` U+101B vs. `၇` U+1047: look-alikes, but people rarely confuse them in practice.

## Effects of the planned decomposition

none

The only canonical decomposition in the Myanmar block is `ဦ` U+1026 → `ဥ` U+1025 + `ီ` U+102E. After the planned change, `ဥ` matches `ဦ` (for example in `ဦး`). Burmese users do not see this as a problem, and it actually fixes a current bug. Keyboards have no `ဦ` key; people type `ဥ` and then `ီ`, and NFKC composes the two into U+1026. Today, the intermediate query `ဥ` therefore does not prefix-match a label containing `ဦ`. Burmese vowel signs are separate keystrokes anyway (`က` already prefix-matches `ကီး`), so a bare letter matching the same letter plus a vowel sign is exactly what a Burmese user expects. Nothing like the Russian `й` problem exists for Burmese.

## Notes

- I am not certain of every Android system-app label in the Burmese locale. `ပြက္ခဒိန်` (Calendar), `ဆက်တင်များ` (Settings), `ကင်မရာ` (Camera) and `နာရီ` (Clock) are what I expect, but they should be checked on a device. Many Burmese users keep the phone in English and search for apps by their English names, so the Burmese-specific patterns matter mostly to users of the Burmese locale and to search strings users register themselves.
- Pattern 1 (virama ↔ asat) is the one I am most confident is worth doing. It is cheap, the trigger is very common, and it affects a system app label.
- I am unsure how many people still use Zawgyi in 2026. It may already be rare enough to skip. If it is added, detect it only on labels; detection on short queries would do more harm than good.
- I am unsure of the exact intermediate state that each keyboard writes into the text field for a pre-base `ေ` (bare U+1031, U+200B + U+1031, or a placeholder). It should be checked with Gboard's Burmese layout and one or two popular third-party keyboards before implementing pattern 9.
- I deliberately did not suggest homophone spellings, even though native speakers often confuse them. Examples are medial `ျ` U+103B vs. `ြ` U+103C (`ကျ`/`ကြ` sound the same in modern Burmese), the nasal finals `န်` / `မ်` / `ံ`, and `ါ` U+102B vs. `ာ` U+102C. They are separate letters and many real word pairs differ only in them (`ကျောင်း` school vs. `ကြောင်း` reason), so merging them would produce wrong hits.
- Pattern 5 (`ဝ`/`၀`) and pattern 7 (Myanmar digits) interact; see the note under pattern 7. If only one of them is done, I would pick pattern 5.
- The Myanmar script is also used for Shan, Mon, Karen and other languages, with their own letters in U+1050–U+109F and the Myanmar Extended blocks. These notes cover Burmese only. In particular, pattern 2's sort order must not be applied blindly to those letters.
