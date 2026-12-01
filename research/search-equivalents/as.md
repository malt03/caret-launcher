# Assamese (as)

## Patterns

### 1. Assamese ৰ vs Bengali র

- Characters: `ৰ` U+09F0 (BENGALI LETTER RA WITH MIDDLE DIAGONAL, the Assamese "ra") and `র` U+09B0 (BENGALI LETTER RA)
- Direction: both ways
- How often: common. Assamese and Bengali share one script and differ in only a couple of letters. Many people type Assamese on a Bengali keyboard or in a Bengali-oriented input method, and many apps, websites and older fonts write Assamese with `র`. A string that says `ৰ` and a query with `র` (or the other way round) are the same word to an Assamese reader; nobody perceives them as different words.
- Examples: localized names like `কেমেৰা` (Camera), `কেলকুলেটৰ` (Calculator), `কেলেণ্ডাৰ` (Calendar), `ৰেকৰ্ডাৰ` (Recorder); Assamese news apps like `অসমীয়া প্ৰতিদিন`. Typed as `কেমেরা`, `ক্যালকুলেটর`-style spellings by Bengali-keyboard users.
- Priority: must (this is the single most important Assamese-specific pair)

### 2. Assamese ৱ vs ব (and vs the Bengali spelling with য়)

- Characters: `ৱ` U+09F1 (BENGALI LETTER RA WITH LOWER DIAGONAL, the Assamese "wa") and `ব` U+09AC (BENGALI LETTER BA)
- Direction: one way, `ব` in the query matches `ৱ` in the target. Bengali keyboards have no `ৱ`, so people substitute `ব`. The reverse (`ৱ` finding a real `ব`) is not needed.
- How often: occasional. `ৱ` is used mostly for the "w" sound in loanwords.
- Examples: `ৱাই-ফাই` (Wi-Fi), `ৱালপেপাৰ` (Wallpaper), `হোৱাটছএপ` (WhatsApp), `ৱেদাৰ` (Weather)
- Priority: nice to have
- Note: the Bengali-style spelling of such loanwords uses `য়` instead (`হোয়াটসঅ্যাপ`), which is a spelling difference, not a character equivalence; not worth handling.

### 3. The apostrophe used as a vowel marker

- Characters: `'` U+0027, `’` U+2019 (and occasionally `ʼ` U+02BC) written right after a consonant to mark an "o" sound, as in `ফ'ন`, `ম'বাইল`, `ক'ত`
- Direction: the variants should match each other both ways; in addition, a query without the apostrophe should match a target with it (one way: `ফন` finds `ফ’ন`)
- How often: common in localized system strings and in careful writing, but most people omit it when typing a search, or type whichever apostrophe the keyboard gives
- Examples: `ফ’ন` (Phone), `ফট’` (Photos), `ভিডিঅ’` (Video), `ম’বাইল ডেটা`
- Priority: nice to have (close to must for users who set the phone to Assamese, because these marks are in the middle of words and break prefix matching). This is general punctuation handling rather than an Assamese-only rule, so it may be better solved for all languages (English `Don't` has the same `'`/`’` issue).

### 4. Zero-width joiner / non-joiner

- Characters: ZWNJ U+200C, ZWJ U+200D, used to control how conjuncts render (`ক্‌ষ` vs `ক্ষ`, `ৰ‍্য` for ra + ya-phala)
- Direction: both ways (ignore them in comparison)
- How often: rare, but when it happens the user cannot see the difference at all
- Examples: transliterated brand names with ya-phala after ৰ; text copied from the web into a registered search keyword
- Priority: nice to have

### 5. Khanda ta ৎ vs ত + hasanta

- Characters: `ৎ` U+09CE and `ত্` U+09A4 U+09CD (sometimes with ZWNJ)
- Direction: both ways
- How often: rare; some keyboards and older text produce `ত্` where `ৎ` is meant
- Examples: `উৎসৱ` / `উত্‌সৱ`, `ভৱিষ্যৎ`; hardly any app names
- Priority: not needed (nice to have at most)

### 6. Assamese digits

- Characters: `০`–`৯` U+09E6–U+09EF and ASCII `0`–`9`
- Direction: both ways
- How often: occasional. App names almost always use ASCII digits, but the Assamese keyboard can give Assamese digits, and some Assamese-localized names or registered keywords may use them
- Examples: `২০৪৮` vs `2048`, `১০৮` (ambulance service) vs `108`
- Priority: nice to have

### 7. Short and long vowels

- Characters: `ি` U+09BF / `ী` U+09C0, `ু` U+09C1 / `ূ` U+09C2, `ই` U+0987 / `ঈ` U+0988, `উ` U+0989 / `ঊ` U+098A
- Direction: both ways
- How often: very common as a spelling variation. Assamese pronunciation does not distinguish short and long i/u, so people are often unsure which one a word uses, especially in loanwords
- Examples: `ঘড়ী` / `ঘড়ি` (Clock), `চিনেমা` / `চীনেমা`, `কেলকুলেটৰ` written with different vowels
- Priority: nice to have. It is a spelling equivalence rather than a character equivalence, so I would understand if it is left out; it would add some false matches.

### Considered and not needed

- Consonants that sound the same in Assamese (`শ`/`ষ`/`স`, `চ`/`ছ`, `জ`/`য`, `ন`/`ণ`): very common spelling variation in loanwords (`ছেটিংছ` / `চেটিংচ` for Settings), but treating them as equal is fuzzy phonetic matching and would cause many false matches. Not needed; users can register search keywords.
- Romanized Assamese (`ghori` for `ঘড়ী`): many people type Assamese in Latin letters, but this needs transliteration, not normalization. Not needed.
- Position-dependent letter forms: Assamese has none.

## Effects of the planned decomposition

1. Two-part vowel signs (important). `ো` U+09CB decomposes to `ে` U+09C7 + `া` U+09BE, and `ৌ` U+09CC to `ে` U+09C7 + `ৗ` U+09D7. These are ordinary vowel signs (general category Mc), exactly like the Devanagari vowel signs that the plan says to keep as ordinary characters. If the two parts are treated as loose marks, then:
   - `ো` and `ৌ` become optional while `া`, `ি`, `ে` and the others stay required. `কম` would find `কোম্পানী`, and `ফন` would find `ফোন`, but `ফন` would not find `ফেন`. This inconsistency would look like a bug.
   - Depending on how "same marks" is checked, `কে` or `কা` could find `কো`, which are different vowels.

   Recommendation: exclude these (or more generally, only treat nonspacing marks, category Mn, as loose). Comparing them in decomposed form as ordinary characters is actually good: on keyboards that type `ো` as `ে` then `া`, the intermediate query `কে` would then prefix-match `কো`, which it does not today because NFKC composes the target into `ো`.

2. Nukta letters (acceptable). `য়` U+09DF = `য` + `়` U+09BC, `ড়` U+09DC = `ড` + `়`, `ঢ়` U+09DD = `ঢ` + `়`. These are separate letters of the Assamese alphabet, like Russian `й`, so `য` finding `য়` (as in `অসমীয়া`, `সময়`) is technically a match of a different letter. I do not mind it: `য`/`য়` and `ড`/`ড়` are often mixed up anyway, the extra results are few, and some keyboards type the nukta as a separate key, so the bare letter is a natural intermediate state. The reverse (`য়` finding `য`) must not happen, and under the plan it does not.

   Note that NFKC already turns these three letters into the base + nukta sequence (they are composition exclusions), so the planned decomposition has nothing left to "split off" after NFKC. If the loose rule only applies to marks that came out of decomposing a precomposed character, the nukta would never be loose and behavior stays as today, which is also acceptable. Either way is fine, but it would be good to decide explicitly.

3. `ৰ` U+09F0, `ৱ` U+09F1 and `ৎ` U+09CE have no decomposition, so they are unaffected (and pattern 1 is not solved by the decomposition).

## Notes

- I am not certain of the exact Assamese strings Android and Google apps use (for example whether "Phone" is `ফ’ন` with U+2019 or `ফ'ন` with U+0027, or whether "Clock" is `ঘড়ী` or `ঘড়ি`). The examples are typical spellings, not verified against the actual resources; it would be worth checking an Assamese-locale device.
- In practice most Assamese users keep the phone in English and search app names in Latin letters, so all of the above matters mostly for users with the device in Assamese or with Assamese-named apps (news, government, religious apps) and registered keywords.
- Gboard's Assamese transliteration layout keeps Latin letters in the composing text until a candidate is chosen, so while typing, the query is Latin (`ghor`) rather than Assamese. Nothing in normalization can fix that; it is just a limitation of searching on every keystroke with that layout.
- For pattern 7, I am unsure whether the benefit outweighs the extra matches; I lean toward including it, but it is the least certain item.
- The "o" apostrophe (pattern 3) partly overlaps with the decomposition question: Bengali-keyboard users write the same sound with `ো` (`ফোন`), while Assamese spelling uses `ফ’ন`. Matching those two is a spelling difference and not needed.
