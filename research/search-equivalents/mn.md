# Mongolian

## Patterns

### 1. `о` for `ө` and `у` for `ү` (the two Mongolian-only Cyrillic letters typed without their distinction)

- Characters:
  - U+04E9 CYRILLIC SMALL LETTER BARRED O `ө` (capital U+04E8 `Ө`) vs U+043E `о` (capital U+041E `О`)
  - U+04AF CYRILLIC SMALL LETTER STRAIGHT U `ү` (capital U+04AE `Ү`) vs U+0443 `у` (capital U+0423 `У`)
  - Neither `ө` nor `ү` has a canonical or compatibility decomposition, so the planned NFD step does not relate them to `о` / `у`.
- Why it matters: `ө` and `ү` are full letters of the Mongolian Cyrillic alphabet (front vowels, distinct from `о` / `у`), and the standard Mongolian keyboard (including Gboard's Mongolian layout) has keys for them. But they are the two letters missing from a Russian layout, and many people, especially older users or anyone who switched to a Russian/other Cyrillic layout, habitually write `о` and `у` instead. In casual writing (chat, comments) it is quite common to see `тор` for `төр`, `унэ` for `үнэ`. To the reader the substitution is obviously "the same word, typed lazily", much like dropping an accent.
- Direction: one-way. A query with `о` should match a name with `ө`, and `у` should match `ү` (the plain letter acts as the "unmarked" form). A query with `ө` / `ү` should only match `ө` / `ү`; someone who bothered to type `ө` means it. This is the same shape as the planned rule for decomposable marks.
- How often: the substitution itself is common in informal typing; in a launcher search it only matters when the user's keyboard lacks the letters or the user does not bother to switch. With a proper Mongolian keyboard most users type `ө` / `ү` correctly.
- Examples (Mongolian-localized labels or user-registered search strings): `Төрийн банк` (State Bank of Mongolia; query `тор`), `Үнэгүй` / `Үйлчилгээ`-style shortcut labels (query `унэ`), `Өдрийн тэмдэглэл`-style names, settings labels like `Тохиргоо` are unaffected (no `ө`/`ү`).
- Need: nice to have.

### 2. Legacy Windows-1251 font hack: `є` for `ө`, `ї` for `ү`

- Characters: U+0454 `є` / U+0404 `Є` (Ukrainian ie) standing for `ө` / `Ө`; U+0457 `ї` / U+0407 `Ї` (Ukrainian yi) standing for `ү` / `Ү`.
- Background: before Unicode was common, Mongolian text was often typed with Windows-1251 plus special fonts that drew `ө` / `ү` in the code positions of `є` / `ї`. Text converted from such sources keeps the wrong code points. A related variant uses Latin/other lookalikes such as U+019F `Ɵ` or U+0472 `Ѳ` for `Ө`, and Latin `Y` / U+04B0 `Ұ` for `Ү`.
- Direction: would be both directions (they are the same letter to the reader).
- How often: rare today, essentially absent from Android app labels.
- Examples: none known on Android.
- Need: not needed.

### 3. Traditional Mongolian script: invisible format characters

- Characters: U+180B–U+180D and U+180F MONGOLIAN FREE VARIATION SELECTOR ONE–FOUR (category Mn), U+180E MONGOLIAN VOWEL SEPARATOR (Cf), U+202F NARROW NO-BREAK SPACE (used before case suffixes; NFKC already turns it into U+0020, so it is handled).
- Why it matters: in the traditional (vertical, U+1800 block) script, the same word may or may not contain free variation selectors or the vowel separator depending on the input method and on whether the author needed a specific glyph form. They are invisible, so a query and a name that look identical can differ in code points.
- Direction: ideally ignored on both sides. Note that the FVS are general category Mn, so if the planned implementation treats any combining mark that follows a base letter as an optional mark (rather than only marks produced by NFD), a plain query would already match a name containing FVS in the one-way sense, which is enough.
- How often: rare for this launcher. The traditional script is used mainly in Inner Mongolia (China) and in some official/cultural contexts in Mongolia; Android support for vertical Mongolian is limited and app labels in this script are very uncommon.
- Examples: none known among common Android apps.
- Need: not needed (nice to have only if traditional-script users are a target).

### 4. Traditional Mongolian script: letters with identical shapes

- Characters: U+1823 `ᠣ` (o) vs U+1824 `ᠤ` (u); U+1825 `ᠥ` (oe) vs U+1826 `ᠦ` (ue); U+1832 `ᠲ` (ta) vs U+1833 `ᠳ` (da) in non-initial positions; also U+182D `ᠭ` (ga) vs U+182C `ᠬ` (qa) in some positions.
- Why it matters: these pairs are written with the same glyph in many or all positions, so text in the wild (and Menksoft-era converted text) often uses the "wrong" code point.
- Direction: both directions.
- How often: a real problem for traditional-script search engines, but practically irrelevant for app names on Android.
- Need: not needed.

### Categories that do not apply

- Two scripts for one language: Mongolian is written in Cyrillic (standard in Mongolia) and in the traditional script. The mapping between them is not character-to-character (traditional orthography reflects older pronunciation), so it is transliteration, not normalization. Not needed.
- Latin transliteration: Mongolians often write Mongolian in informal Latin (`Khaan bank` / `Haan bank` for `Хаан банк`, `h` or `kh` for `х`, `u` for both `у` and `ү`, `o` for both `о` and `ө`). Many Mongolian app names are already Latin brand names (`Khan Bank`, `SocialPay`, `QPay`, `monpay`, `Toki`, `E-Mongolia`). Matching a Cyrillic query to a Latin name (or the reverse) is transliteration and does not fit a character-equivalence table; the user-registered search string feature is the right tool. Not needed here.
- Positional forms: Cyrillic has none. The traditional script has positional forms but they are produced by shaping from one code point, so no normalization is needed (apart from pattern 3).
- Digits: Mongolia uses ASCII digits 0–9. Mongolian digits U+1810–U+1819 exist but are practically unused on phones (and are not folded by NFKC). Not needed.
- Simplified/traditional Chinese: not applicable.
- Intermediate input states: Cyrillic keyboards insert finished letters; nothing to handle.

## Effects of the planned decomposition

Minor, acceptable.

- `й` (U+0439) decomposes to `и` + U+0306, and `ё` (U+0451) decomposes to `е` + U+0308. In Mongolian both are separate letters of the alphabet, not "и/е with a mark". With the plan, a query `и` matches `й` and `е` matches `ё`.
- `й` is very frequent in Mongolian (genitive `-ийн`, `-ий`, `-ай`, `-ой`, `-эй`, `-уй`, `-үй`), e.g. `Төрийн банк`. The extra matches only happen in the one direction (plain `и` query finding a `й` name), so they add a few extra partial/prefix hits but never remove a correct one. In practice a user who types `ти` or `аи` hardly expects anything specific, so the noise is small. Some users do occasionally write `и` for `й` informally, so the extra hits are sometimes even helpful.
- `ё` is rare in native Mongolian words and appears mostly in loanwords and a few native words (`ёс`, `ёотон`), so the effect is negligible.
- I would accept this. It would only be a problem if exact/prefix ranking let a `й`-match outrank a true `и`-match; as long as an exact code-point match ranks at least as high as a mark-flexible match, it is fine.
- `ө` and `ү` do not decompose, so the plan does not change them (see pattern 1 for the opposite wish: a one-way match would actually be welcome there).

## Notes

- I am not sure how many Mongolian Android users run their phones in Mongolian; system and Google app labels have Mongolian translations, but a large share of users use English or Russian UI, and many local apps (banks, telecoms, government) use Latin brand names. Pattern 1 therefore matters mostly for Mongolian-localized labels and user-registered search strings.
- The exact Play Store labels of local apps are from memory (`Khan Bank`, `Төрийн банк`, `E-Mongolia`, `SocialPay`, `QPay`, `monpay`, `Toki`); some may be listed in Latin rather than Cyrillic, or have changed.
- How widespread `о`/`у` substitution still is today is my impression from informal writing; I do not have data. Treating it as one-way keeps the risk low: a query with `ө`/`ү` stays precise, and `о` / `у` queries just gain extra candidates.
- Pattern 3: whether FVS are already covered depends on whether the implementation drops all trailing Mn characters in the one-way rule or only those produced by NFD. I did not check the code.
