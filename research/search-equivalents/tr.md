# Turkish (tr)

Context for the answers: Turkish is written in the Latin alphabet: A B C Ç D E F G Ğ H I İ J K L M N
O Ö P R S Ş T U Ü V Y Z (29 letters). Of the letters beyond ASCII, Ç Ğ Ö Ş Ü and İ decompose under
NFD (ç = c + U+0327, ğ = g + U+0306, ö = o + U+0308, ş = s + U+0327, ü = u + U+0308,
İ = I + U+0307). **Dotless `ı` (U+0131) does not decompose**, and it is the one letter people
replace with an ASCII letter just as often as they drop the cedillas and umlauts. The circumflex
letters `â î û` (in some loanwords: `kâğıt`, `hâlâ`) also decompose and are almost never typed.
Gboard's Turkish Q layout has dedicated keys for all letters (`ı` sits where English `i` is, and `i`
is a separate key next to `ş`), so there is no composing state. Only Western digits are used.

## Patterns

### 1. `i` (U+0069) for dotless `ı` (U+0131)

- Direction: one way, `i` in the query matches `ı` in the name. (The reverse is pattern 2.)
- How often: very often. Writing Turkish without Turkish letters ("Türkçe karakter kullanmadan") is
  a common habit: on English layouts, in old SMS habits, and simply because it is faster. People who
  type `kisiler` for `Kişiler` also type `hatirlatici` for `Hatırlatıcı`. The planned decomposition
  already lets `s` find `ş`, `g` find `ğ`, `c` find `ç`, `o` find `ö`, `u` find `ü`; without this pair
  `ı` would be the only Turkish letter that does not get the same treatment, which would feel like a
  bug (`hatirlatici` finds nothing, while `kisiler` works).
- Examples (Turkish labels as shown on Android): `Hatırlatıcı` (Samsung Reminder), `Dosyalarım`
  (Samsung My Files), `Yapı Kredi`, `VakıfBank`, `Akıllı Ev`-style names, `Hesabım`, user-added
  search strings like `kapı`, `yazıcı`, `alışveriş`, `sınav`.
- Need: **must**.

### 2. `ı` (U+0131) for `i` (U+0069) (reverse of pattern 1)

- Direction: one way, `ı` in the query matches `i` in the name. Together with pattern 1 this makes
  `i` and `ı` equivalent in both directions.
- How often: occasional, but with two concrete causes:
  - Case mapping. The code lowercases with `Locale.ROOT`, so a capital `I` in a name becomes `i`,
    not `ı`. Turkish names written in capitals use `I` for `ı` (`ARTI`, `YAPI KREDİ`, `HALKBANK
    MOBİL ŞUBE`-style labels, all-caps shortcut names). After lowercasing they read `arti`,
    `yapi`, and a user who types the correct `artı` / `yapı` does not find them.
  - Typos on the Turkish Q layout: the `ı` key is where `i` is on English keyboards, so people who
    switch between layouts (or type English brand names on the Turkish layout) produce `ınstagram`,
    `whatsapı`.
- False matches: very few, because `ı` almost never appears in non-Turkic app names.
- Need: **nice to have** (I would add it; it is cheap and fixes the all-caps case).

### 3. `İ` (U+0130) after ROOT lowercasing (not a new pair; check that the plan covers it)

- `İ` lowercases with `Locale.ROOT` to `i̇` (U+0069 U+0307), i.e. `i` plus a combining dot. Today a
  query `iş` does not match `İşCep` (Türkiye İş Bankası's app), and `bim` does not match `BİM`,
  because the name keeps U+0307. With the planned rule, U+0307 is a lenient mark and plain `i` in
  the query matches it, so this is fixed by the plan.
- Direction: one way is enough (`i` in the query matches `i̇` in the name). The query side gets
  U+0307 only if the user types a capital `İ` (e.g. shift on the Turkish layout); then, under the
  one-way rule, `İ` would find only names containing `İ`, not `instagram`. That is rare in a search
  field and acceptable.
- Examples: `İşCep`, `BİM`, `e-Devlet Kapısı` in all caps, `İNG Mobil`-style labels,
  `Türk Telekom Online İşlemler`, contacts or shortcuts named `İstanbulkart`.
- Need: **must** (handled by the plan; please add tests: `is` finds `İşCep`, `bim` finds `BİM`,
  `istanbul` finds `İstanbulkart`).
- Using the Turkish locale for lowercasing is not a good fix: it maps `I` to `ı`, so `INSTAGRAM`
  would become `ınstagram` and `instagram` would stop matching it unless pattern 2 is also present.
  ROOT lowercasing plus patterns 1 and 2 gives the right result for both Turkish and English names.

### 4. Marked letter in the query for an unmarked brand spelling (`ü` → `u`, `ş` → `s`, ...)

- Direction: would be one way, `ü ö ç ş ğ` in the query matching `u o c s g` in the name (the
  opposite of the planned rule).
- How often: rare. Some Turkish brands deliberately drop the marks: `Turkcell` (from Türk),
  some shops spell their names in ASCII. A user who types `türk…` will not find `Turkcell`. But
  people know brand spellings and usually type `turk`, which already matches both.
- Need: **not needed** (at most nice to have; it would weaken the precision the one-way rule gives).

### 5. Other categories from the brief

- Two scripts for the language: none (Ottoman Turkish in Arabic script is not used on phones).
- Positional letter forms: none.
- Digits: Western digits only. none.
- Simplified/Traditional Chinese: not applicable.
- Keyboard intermediate states: none; every letter has its own key on the Turkish Q and F layouts.
- Multi-letter ASCII spellings (`sh` for `ş`, `ch` for `ç`): Turks do not write this way (it is a
  foreigner's transliteration); dropping the mark (`s`, `c`) is what people do. **not needed**.

## Effects of the planned decomposition

none. `ç ş ğ ö ü` are separate letters of the Turkish alphabet (like `й` in Russian), but for
Turkish users seeing `Şikayetvar` when typing `s`, or `Öğrenci` when typing `ogr`, is expected and
welcome, because typing without Turkish characters is so common. A query like `su` also matching
`Şu…` or `o` also matching `Ödeme…` does not bother anyone in an app launcher. Because the rule is
one way, typing `ş` still gives only `ş`, so precise typing stays precise. The only gap is dotless
`ı`, which does not decompose but is used by people in exactly the same way (patterns 1 and 2).

The plan also fixes the current miss of `İ` (U+0130) after ROOT lowercasing (pattern 3).

## Notes

- I am confident about pattern 1 (`i` for `ı`); without it the decomposition plan would feel
  inconsistent to Turkish users.
- Pattern 2 (`ı` for `i`) is a judgment call. I lean towards adding it, because all-caps labels with
  `I` meaning `ı` are common for banks and state services, and false matches are negligible.
  Azerbaijani (and other Turkic languages with `ı`, such as Crimean Tatar and Gagauz) need the same
  handling, so it is probably best decided as one rule for all locales rather than per language.
- Look-alike variants: `ş` (U+015F, s + cedilla U+0327) and Romanian `ș` (U+0219, s + comma below
  U+0326) decompose to different marks, so a name typed with the wrong one (it happens with some
  fonts and copy-pasted text) would not match a query `ş`. A plain `s` matches both, so the impact is
  small; not needed for Turkish.
- I did not verify the current Play Store labels of the apps mentioned (`İşCep`, `Hatırlatıcı`,
  `Dosyalarım`, `Turkcell`, etc.); they are typical Turkish labels from memory, not checked package
  labels.
