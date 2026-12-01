# Uzbek, Latin script (uz)

Context for the answers: Uzbek in Uzbekistan is officially written in the Latin alphabet (1995
version): A B D E F G H I J K L M N O P Q R S T U V X Y Z Oʻ Gʻ Sh Ch Ng and the apostrophe ʼ
(tutuq belgisi). Every letter is plain ASCII except the two marks:

- `ʻ` U+02BB MODIFIER LETTER TURNED COMMA, the official mark in `oʻ` and `gʻ`
  (`Oʻzbekiston`, `soʻz`, `koʻrish`, `togʻ`). Caret Launcher's own `values-uz` strings use this one.
- `ʼ` U+02BC MODIFIER LETTER APOSTROPHE, the official tutuq belgisi (glottal stop / syllable
  separator: `maʼlumot`, `taʼlim`, `sanʼat`, `eʼlon`).

Neither of them is a combining character, so NFKC and the planned NFD rule do nothing with them.
In practice almost nobody types U+02BB or U+02BC: they type whatever apostrophe-like key is at hand,
or drop the mark. This is the Uzbek counterpart of the Japanese kana problem.

Cyrillic Uzbek (official 1940-1995) is still read and written by many people, mostly older users,
but phones, app names and Android's own Uzbek UI are Latin.

## Patterns

### 1. Apostrophe variants in `oʻ`, `gʻ` and the tutuq belgisi

Characters that people use for the same mark:

| Character | Code point | Where it comes from |
|---|---|---|
| `ʻ` | U+02BB | official for oʻ/gʻ; Android/Google Uzbek UI strings, gov.uz texts |
| `ʼ` | U+02BC | official tutuq belgisi; often also used (wrongly) for oʻ/gʻ |
| `'` | U+0027 | the ASCII apostrophe key; by far the most common thing people type |
| `‘` | U+2018 | very common in news sites and Word documents (`O‘zbekiston`, `G‘afur G‘ulom`) |
| `’` | U+2019 | common through autocorrect / smart quotes, and copied text |
| `` ` `` | U+0060 | common; the backtick key is easy to reach on PC-style layouts, many people use it for oʻ/gʻ |
| `´` | U+00B4 | occasional |

- Direction: **both ways**. All of these should be treated as one character, in the query and in the
  name. Users cannot see the difference, and app developers are as inconsistent as users (one app
  label uses `‘`, another `ʻ`, a user-added search string `'`).
- How often: very often. Every Uzbek word with oʻ/gʻ/ʼ is affected, and these letters are frequent
  (`koʻp`, `boʻlim`, `toʻlov`, `oʻyin`, `yoʻl`, `bogʻ`, `soʻrov`, `maʼlumot`).
- Examples: `Oʻzbekiston Temir Yoʻllari` (railway tickets), `Play Oʻyinlar` or other Google app
  names in the Uzbek UI, payment-related labels such as `Toʻlovlar`, user-added search strings like
  `oʻyin`, `yoʻl`, `toʻlov`, `soʻzlik`, `maʼlumot`.
- Need: **must**.
- Note on U+00B4: NFKC turns `´` into U+0020 U+0301 (space + combining acute), so `o´zbek` becomes
  `o ́zbek` with a space inside the word. If `´` is folded to the common apostrophe, it should be done
  before NFKC.

### 2. `o`, `g` without the mark for `oʻ`, `gʻ`, and words without the tutuq belgisi

- Direction: **one way**. A query without the mark matches a name with the mark (`ozbek` finds
  `Oʻzbekiston`, `togri` finds `Toʻgʻri`, `malumot` finds `Maʼlumot`). A query with the mark matches
  only a name with the mark. This is the same shape as the planned rule for combining marks: for
  users `oʻ` is "o with a mark". In practice: apostrophe-like characters (pattern 1) in the name may
  be skipped when the query does not have one at that position.
- How often: very often. Dropping the apostrophe is the normal way to type quickly in chats and
  searches (`ozbekiston`, `korish`, `yol`, `talim`), especially on Russian or English keyboards, and
  in the middle of typing the apostrophe is the extra key people skip first.
- Examples: same as pattern 1; `toy` should find `Toʻy`, `yol` should find `Yoʻl`, `qongiroq`
  should find `Qoʻngʻiroq`.
- Need: **must** (should come together with the planned mark rule; otherwise `resu` finds `Résumé`
  but `ozbek` does not find `Oʻzbek`, which would feel inconsistent to Uzbek users).
- The reverse (a query `oʻ` finding a name `o` written without the mark by the developer) is
  **not needed**.

### 3. Cyrillic Uzbek vs Latin Uzbek (two scripts for one language)

- Direction: would be both ways (transliteration), but it is not 1:1 (`ш` = `sh`, `ч` = `ch`,
  `ё` = `yo`, `ю` = `yu`, `я` = `ya`, `ц` = `s`/`ts`, `е` = `e`/`ye`, `ў` = `oʻ`, `ғ` = `gʻ`,
  `ъ` = `ʼ`, `ь` dropped).
- How often: rare for app search. App names and the Android UI are Latin (or Russian); someone with
  a Russian keyboard who types Cyrillic is usually typing a Russian name, not Cyrillic Uzbek.
- Examples: `Хабарлар` vs `Xabarlar`, `Соат` vs `Soat`; mainly in user-added search strings.
- Need: **not needed**.

### 4. Within Cyrillic Uzbek: Russian-keyboard substitutes `к`, `г`, `х` for `қ`, `ғ`, `ҳ`

- `к` U+043A for `қ` U+049B, `г` U+0433 for `ғ` U+0493, `х` U+0445 for `ҳ` U+04B3 (these three do
  not decompose). `у` for `ў` U+045E is already covered by the planned NFD rule (`ў` = `у` + U+0306).
- Direction: one way (plain letter in the query matches the Uzbek letter in the name).
- How often: common among people who write Cyrillic Uzbek on a Russian keyboard, but Cyrillic Uzbek
  app names are rare.
- Need: **nice to have** at most (it belongs more to a Cyrillic Uzbek concern than to uz-Latn).

### 5. Similar letters: `x` / `h`, `q` / `k`, and `o` / `a` from Russian-style spelling

- Some people confuse `x` and `h` (`Xalq` / `Halq`, `Humo` / `Xumo`) and `q` and `k`, and the
  Russian / English transliteration uses `a` where Uzbek has `o` (`Tashkent` vs `Toshkent`).
- Direction: would be both ways.
- How often: occasional; brand names have a fixed spelling that users know (`Hamkorbank`,
  `Xalq banki`, `Kapitalbank`, `HUMO`, `Uzcard`).
- Need: **not needed**. These are distinct letters, and folding them would cause many false matches.

### 6. Old 1993 Latin letters and Turkish-style spellings (`ö`, `ğ`, `ç`, `ş`, `ñ`)

- The first Latin alphabet (1993) used Ç, Ğ, Ş, Ñ, Ö; a few people still write `ö`/`ğ` for
  `oʻ`/`gʻ`, or use Turkish keyboards.
- Direction: one way would be enough. With the planned rule, `o` already finds `ö`, `g` finds `ğ`.
- How often: rare.
- Need: **not needed** beyond what the planned rule already does.

### Digits and other items

Uzbekistan uses Western digits only. There is no position-dependent letter shape and no composing
input state (oʻ is typed as `o` then an apostrophe; the intermediate `o` is a normal prefix, which
works with patterns 1 and 2).

## Effects of the planned decomposition

none. No letter of the Uzbek Latin alphabet decomposes, so nothing that Uzbek users see as a separate
letter starts matching a plain letter. The plan simply does not reach `oʻ`/`gʻ`/`ʼ`, which is why
patterns 1 and 2 are needed in addition.

For Cyrillic Uzbek, `ў` (`у` + breve) and `й` (`и` + breve) and `ё` (`е` + diaeresis) split; `у`
finding `ў` is welcome, because Russian keyboards have no `ў` and people type `у` for it. Users would
accept `и` finding `й` in the same way as Russian users do.

## Notes

- I am confident about patterns 1 and 2. Inconsistent apostrophes are the best-known problem of
  Uzbek Latin text in general (search engines, spell checkers and databases all have to fold them).
- I am not sure which character each keyboard produces: Gboard's and Samsung Keyboard's Uzbek layouts
  may offer `ʻ` (U+02BB) directly (as a key or a long-press on `o`/`g`), but many users never add the
  Uzbek layout and use the English or Russian one, which gives `'` (U+0027) or, through smart
  punctuation, `’` (U+2019).
- For pattern 2, a simple implementation is to treat all characters of pattern 1 as skippable in the
  name, like the combining marks of the planned rule. This also lets English names with apostrophes
  (`Don't Starve`) be found with `dont`, which seems harmless. But mapping U+0027 itself as "lenient"
  affects all languages, so the decision may be wider than Uzbek.
- U+02BB and U+02BC are Unicode letters (category Lm), while U+0027, U+2018 and U+2019 are
  punctuation. The current matcher compares plain strings, so this does not matter now, but it would
  if word boundaries or punctuation stripping are added later.
- The app names above are typical Uzbek names (railway, banks, payment systems, Google apps in the
  Uzbek UI), not verified against current Play Store labels.
