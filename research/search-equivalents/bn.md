# Bengali (bn)

## Patterns

### 1. Bengali digits vs ASCII digits

- Characters: `০ ১ ২ ৩ ৪ ৫ ৬ ৭ ৮ ৯` U+09E6–U+09EF (gc=Nd) vs `0`–`9`. NFKC does not fold them (`NFKC("১২")` stays `১২`).
- Direction: both ways (fold every Nd digit to its ASCII value on both the query and the name).
- Frequency: Bengali keyboards (Gboard's Bengali layouts, Ridmik, Avro) put Bengali digits on the number row and the symbols page, so a user who stays on the Bengali layout types `২৪`, not `24`. Most Bangladeshi and Indian Bengali apps with digits in the name use Latin labels with ASCII digits: `bdnews24`, `Jagonews24`, `Channel 24`, `Somoy TV`-style news apps, `Ekattor TV` (one written `৭১` in branding). Bengali-script labels with Bengali digits exist but are rarer (news portals that label themselves e.g. `জাগোনিউজ২৪`).
- Inclusion: nice to have.

### 2. Khanda ta `ৎ` vs `ত্` (+ ZWJ)

- Characters:
  - `ৎ` U+09CE BENGALI LETTER KHANDA TA (the current standard encoding, a key on Gboard's Bengali layouts)
  - `ত্‍` U+09A4 U+09CD U+200D (the pre-Unicode-4.1 encoding; still found in older text and produced by some older keyboards)
  - `ত্` U+09A4 U+09CD (what people type when they do not find the `ৎ` key, or the intermediate state on some keyboards)
  - `ত` U+09A4 (the common variant spelling: `বিদ্যুত` for `বিদ্যুৎ`, `ভবিষ্যত` for `ভবিষ্যৎ`)
- Current state: none of these match each other.
- Direction: `ৎ` ≡ `ত্‍` ≡ `ত্` both ways. A simple way: after removing ZWJ/ZWNJ (pattern 3), rewrite `ৎ` to `ত্` on both sides. That also gives the variant spelling for free in prefix/partial matching (`বিদ্যুত` is a prefix of `বিদ্যুত্`), i.e. one-way `ত` → `ৎ` at the end of what was typed.
- Frequency: common in ordinary words (`উৎসব`, `বিদ্যুৎ`, `ভবিষ্যৎ`, `মৎস্য`, `সৎ`, `হঠাৎ`), uncommon in app names: mainly electricity/prepaid-meter, fisheries (`মৎস্য`) and festival/event apps with Bengali labels. I cannot name a specific Play Store app with confidence.
- Inclusion: nice to have.

### 3. ZWJ / ZWNJ inside words

- Characters: U+200D ZERO WIDTH JOINER, U+200C ZERO WIDTH NON-JOINER (gc=Cf; NFKC keeps them).
- Where they appear: `র‍্য` (ra + ZWJ + hasanta + ya) is the standard way to write ra with ya-phala instead of reph, used in many English loanwords: `র‍্যাব`, `র‍্যাম`, `র‍্যাংকিং`, `র‍্যাপ`. Avro phonetic inserts the ZWJ automatically; Gboard does not (typing `র ্ য` gives `র্য`, which looks slightly different but is what most people type). ZWNJ is used to block a conjunct (`ক্‌ষ`) and in the old khanda ta encoding (pattern 2).
- Direction: both ways (ignore U+200C/U+200D on both sides).
- Frequency: rare in app names, common in loanword-heavy text. When it happens, the whole match fails on an invisible character, so a user cannot tell why.
- Inclusion: nice to have (cheap and without side effects). If the Bengali block gets special handling anyway, I would include it.

### 4. Chandrabindu `ঁ` omitted in the query

- Characters: `ঁ` U+0981 BENGALI SIGN CANDRABINDU (gc=Mn, ccc=0). It is typed as a separate key, not produced by decomposition, so the planned rule does not cover it.
- Direction: one way: a query without `ঁ` matches a name with it (`চাদ` → `চাঁদ`, `বাশি` → `বাঁশি`). A query with `ঁ` matches only names with it.
- Frequency: people often skip `ঁ` in casual typing, but it is rare in app names (words like `চাঁদ`, `বাঁশি`, `হাঁস`, `কাঁচা`, `আঁকা`, `পাঁচ`).
- Inclusion: nice to have (low priority).

### 5. Latin (Banglish) vs Bengali script

- Bengali is written informally in Latin letters (`ami valo achi`), and many of the most-used Bangladeshi apps have Latin labels (`bKash`, `Nagad`, `Rocket`, `Pathao`, `Daraz`, `Chaldal`, `Hoichoi`, `Chorki`, `Toffee`, `Prothom Alo`, `Rokomari`). Conversely, with the system language set to Bengali, built-in apps get Bengali labels (`সেটিংস`, `ক্যামেরা`, `ঘড়ি`, `ক্যালেন্ডার`, `ফোন`, `মেসেজ`, `পরিচিতি`), and a user on the English layout might type `settings` or `ghori`.
- Direction: would be both ways, but transliteration is ambiguous (`sh` = `শ`/`ষ`/`স`, `o` = inherent vowel or `ো`, `j` = `জ`/`য`, aspirated pairs, `ri`/`ড়ি`), so it is not a character-level equivalence.
- Inclusion: not needed as a normalization rule. The user-registered search strings already cover the few apps where it matters. (Most Bengali users type app searches with the English layout anyway, and most app labels they look for are Latin.)

### 6. Short/long vowel spelling variants (`ি`/`ী`, `ু`/`ূ`, `ই`/`ঈ`, `উ`/`ঊ`)

- Bangla Academy's reformed spelling replaced many `ী` with `ি` (`সরকারী` → `সরকারি`, `ইসলামী` → `ইসলামি`, `জানুয়ারী` → `জানুয়ারি`), but older forms remain in official names (`ইসলামী ব্যাংক`), and casual typists mix them up all the time.
- Direction: would be both ways.
- Inclusion: not needed. This is spelling, not encoding; folding it would also merge genuinely different words. Prefix matching usually reaches the app before the differing vowel. The same applies to `শ`/`ষ`/`স`, `ন`/`ণ`, `জ`/`য`.

### Not applicable or already handled

- Two scripts for the same language: only Bengali script in practice (Latin, see 5). Sylheti Nagri is negligible on phones.
- Position-dependent letter forms: none. Conjunct and reph shapes are rendering only; the code points stay the same.
- Encoding inconsistencies already fixed by NFKC: `ড়`/`ঢ়`/`য়` precomposed (U+09DC/U+09DD/U+09DF) vs letter + nukta (they are composition exclusions, so NFKC always yields the decomposed form); `ো` typed as `ে` + `া` and `ৌ` as `ে` + `ৗ` (NFKC composes them to U+09CB/U+09CC).
- Simplified/traditional Chinese, letter case: not applicable.
- Keyboard intermediate states: Gboard's Bengali layouts commit code points in logical order, and a half-typed conjunct (`ক্` before `ষ`) is a prefix of the finished one (`ক্ষ`), so prefix matching already works. See Notes for keyboards that type pre-base vowel signs first.

## Effects of the planned decomposition

Two things in the Bengali block decompose under NFD, with different outcomes.

1. `ো` U+09CB → `ে` U+09C7 + `া` U+09BE, and `ৌ` U+09CC → `ে` U+09C7 + `ৗ` U+09D7. **Harmful if the split-off part is treated as a loose mark.** These are single vowel signs (o-kar, ou-kar), not a vowel plus a diacritic; `ে` (e-kar) and `ো` (o-kar) are as different as `e` and `o`. If `া`/`ৗ` became optional, a query ending in e-kar would match o-kar and ou-kar names. With a Bengali system language:
   - `ফে` (start of `ফেসবুক`) would also match `ফোন` (Phone) as a prefix.
   - `মে` (start of `মেসেজ`, Messages) would also match `মোবাইল ...` names.
   - `সে` (start of `সেটিংস`) would also match `সোনালী ...`, `সোশ্যাল ...`.
   I would find this confusing, like typing "fe" and getting "Phone". Suggestion: only loosen marks with a non-zero canonical combining class. `ে`, `া`, `ৗ` all have ccc=0 (gc=Mc), so they would stay strict, while accents (ccc 230), dakuten (ccc 8) and the Bengali nukta (ccc 7) would still be loosened. Alternatively, keep U+09CB/U+09CC composed.
2. Nukta U+09BC (ccc 7) split off `ড়`, `ঢ়`, `য়`: `ড` would match `ড়`, `ঢ` → `ঢ়`, `য` → `য়`. **Acceptable, slightly helpful.** They are separate letters with separate keys, but people often type `ড` for `ড়` in casual writing, so `ঘড` finding `ঘড়ি` (Clock) is welcome. These three letters never start a native word, so prefix matching at the start of a name is unaffected; only partial matches widen a little (`যা` would also hit the middle of `মায়া`, `নয়া`). I would not mind.

## Notes

- I am not sure how the implementation will pick the "mark" in a decomposition. If it uses "everything after the first code point of the NFD of a precomposed character", effect 1 happens; if it uses gc=Mn or ccc>0, it does not. Worth a test with `ফে` vs `ফোন`.
- Some keyboards based on the Bijoy layout (and Ridmik's Bijoy mode) let you type a pre-base vowel sign before the consonant (`ে` then `ক`) and reorder it, and build `ো` from `ে` + consonant + `া`. The intermediate query can then be a lone `ে`, or `কে` on the way to `কো`. With effect 1 avoided, `কে` briefly matches nothing for `কো` names until `া` is typed; I think that flicker is acceptable and better than the false positives.
- Gboard's Bengali transliteration mode (type Latin, get Bengali) may keep Latin letters in the composing text until a candidate is chosen. I did not verify what text the launcher receives in that state.
- App names listed above are from general familiarity with Bangladeshi apps and Android's Bengali UI; I did not check the Play Store or a device, so the exact Bengali labels of built-in apps (e.g. whether Messages is `মেসেজ` or `মেসেজেস`) may differ.
- I rated digits as only "nice to have" because the apps where digits matter mostly have Latin labels and many Bengali users search with the English layout; for users who live on the Bengali layout it would be closer to "must".
