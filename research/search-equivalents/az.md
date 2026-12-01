# Azerbaijani (az)

Context for the answers: Azerbaijani in the Republic of Azerbaijan is written in the Latin alphabet
(since 1991): A B C Ç D E Ə F G Ğ H X I İ J K Q L M N O Ö P R S Ş T U Ü V Y Z. Of the letters beyond
ASCII, Ç Ğ Ö Ş Ü and İ decompose under NFD (ç = c + U+0327, ğ = g + U+0306, ö = o + U+0308,
ş = s + U+0327, ü = u + U+0308, İ = I + U+0307). **Ə/ə and dotless ı do not decompose**, and they are
exactly the two letters people most often replace with an ASCII letter. Gboard's Azerbaijani layout
has dedicated keys for all of them, so there is no composing state.

## Patterns

### 1. `e` (U+0065) for `ə` (U+0259, uppercase `Ə` U+018F)

- Direction: one way, `e` in the query matches `ə` in the name (`ə` in the query matches only `ə`).
  This is the same shape as the planned mark rule; ə behaves like "e with a mark" for users.
- How often: very often. Ə is the most frequent letter of Azerbaijani, and writing it as `e` is the
  standard fallback when the keyboard has no ə (Russian/English layouts, people who never added the
  Azerbaijani layout, habit from SMS and social media). Many people type `e` even with ə on the
  keyboard because it is faster.
- Examples: app/shortcut names such as `ASAN Xidmət` (typed `xidmet`), `Rabitəbank` (`rabitebank`),
  `DİM` / `Dövlət İmtahan Mərkəzi` (`dovlet`, `merkezi`), `Mənim Bakcell`-style names,
  `Əmanət`, `Gəncə`, user-added search strings like `bələdiyyə`, `nəqliyyat`.
- Need: **must**.
- The reverse (`ə` in the query finding `e` in the name) would help with brands that are spelled in
  ASCII although they are Azerbaijani words (`Azercell`, `Kapital Bank`, `Yelo`), when someone types
  `azər…`. That is uncommon because people know the brand spelling: **nice to have** at most.

### 2. `i` (U+0069) for dotless `ı` (U+0131)

- Direction: one way, `i` in the query matches `ı` in the name.
- How often: very often, for the same reason as ə: `Baki` for `Bakı`, `Xalq Bankı` typed
  `banki`, `qış` typed `qis`. On non-Azerbaijani layouts there is no ı at all.
- Examples: `BakıKart`, `Bakı Metropoliteni`, `Bakı Avtobus`, `Xalq Bankı`, `Kapital Bankı`
  in Azerbaijani UI strings, `Azərbaycan Hava Yolları`.
- Need: **must**.
- The reverse (`ı` in the query matching `i` in the name) is **nice to have**, mainly because of case
  mapping, see the next item.

### 3. Case mapping of `I` / `İ` (not a new pair, but it affects pairs 2 and the planned rule)

The code lowercases with `Locale.ROOT`, which is the non-Turkic mapping:

- `I` (U+0049) → `i`, not `ı`. A name written in capitals, such as `BAKI KART` or `XALQ BANKI`,
  becomes `baki kart` / `xalq banki`. An Azerbaijani user who types the correct `bakı` will not find
  it. This is why `ı` → `i` (pair 2 in the reverse direction) has real value: names in all caps are
  common for banks and state services (`ASAN`, `PAŞA Bank`, `DİM`).
- `İ` (U+0130) → `i̇` (U+0069 U+0307) with the ROOT full case mapping. Today a query `iş` does not
  match the name `İş` (or `İNTERNET`, `DİM` → `di̇m`), because the name keeps a combining dot above.
  With the planned decomposition rule, U+0307 becomes a lenient mark and `i` matches it, so this is
  fixed by the plan. Please make sure this case is in the tests: `dim` must find `DİM`, `iş` must
  find `İşTap`.
- Need: the `İ` case is **must** (handled by the plan); the uppercase `I` case is covered if
  `ı` → `i` is added (**nice to have**). Using the Azerbaijani/Turkish locale for lowercasing is not
  a good alternative, because it would turn `INSTAGRAM` into `ınstagram`.

### 4. Look-alike schwa characters: `ǝ` (U+01DD, uppercase `Ǝ` U+018E) and Cyrillic `ә` (U+04D9, uppercase `Ә` U+04D8) for `ə` (U+0259)

- Direction: both ways (they are meant as the same letter).
- How often: occasional. Some fonts, old keyboards and web forms produce `Ǝ` (U+018E) as the capital
  schwa; it lowercases to `ǝ` (U+01DD), not to `ə`. Cyrillic `ә` sometimes leaks in from
  Cyrillic-era input or Kazakh/Tatar keyboards. Visually identical, so users cannot tell why search
  fails.
- Examples: mostly in user-added search strings or in app names made by small local developers.
- Need: **nice to have**.

### 5. `ä` (U+00E4) for `ə`

- Direction: one way, `ä` in the name / query as an old spelling of `ə` (the 1991-1992 alphabet used
  Ä, and some Iranian Azerbaijani Latin texts still do).
- How often: rare in the Republic today.
- Need: **not needed**. (With the planned rule, `a` already matches `ä`; that is harmless.)

### 6. Multi-letter transliterations: `sh` for `ş`, `ch` for `ç`, `gh` for `ğ`, `kh`/`h` for `x`, `j` for `c`, `g` for `q`

- Direction: would be one way (ASCII digraph in the query to the Azerbaijani letter).
- How often: common in chat with English-like transliteration, but brand names are fixed (`PASHA
  Bank` in English, `PAŞA Bank` in Azerbaijani) and users type the brand as they know it.
- Need: **not needed**. It would also create many false matches.

### 7. Other scripts (Cyrillic Azerbaijani, Perso-Arabic Azerbaijani) and digits

- Cyrillic Azerbaijani (1939-1991) is no longer used for app names; cross-script transliteration is
  not expected. Iranian Azerbaijani is written in Perso-Arabic script and those users run their phones
  in Persian; their issues (ی/ي, ک/ك, Persian digits) belong to the Persian answer.
- Digits: only Western digits are used in the Republic.
- Need: **not needed**.

## Effects of the planned decomposition

none that would bother users. Under NFD, `ç ş ğ ö ü` split into `c s g o u` + mark, so `c` finds `ç`,
`s` finds `ş`, `o` finds `ö`, and so on. These are separate letters in Azerbaijani (like `й` in
Russian), but for Azerbaijani users this is a welcome change, not a problem: dropping the marks is
the most common way people type without the Azerbaijani layout (`Baki`, `Gence`, `sirket` for
`şirkət`), and typing the plain letter and also seeing the marked one is exactly what they expect.
Because the rule is one way, someone who types `ş` still gets only `ş`, so precise typing stays
precise. The only gap is that the plan does not cover `ə` and `ı`, which do not decompose but are
used by people in exactly the same way (patterns 1 and 2).

The planned rule also fixes the current miss of `İ` (U+0130) after ROOT lowercasing (pattern 3).

## Notes

- I am confident about patterns 1 and 2 (e for ə, i for ı); they are as common as dropping the
  cedillas and umlauts, and without them the decomposition plan would feel inconsistent to
  Azerbaijani users: `sirket` would find `şirkət` only if pattern 1 is added, although the plan
  already lets `s` find `ş`.
- Whether `ı` → `i` (reverse of pattern 2) should be added is a judgment call: it costs little
  (dotless ı almost never appears in non-Turkic app names, so false matches are rare) and fixes
  all-caps names. Turkish users probably need the same `i`/`ı` handling, so it may be worth deciding
  together with Turkish.
- I did not check real Play Store listings for the exact current names of the apps mentioned; they
  are examples of typical Azerbaijani names (banks, state services, transport), not verified
  package labels.
