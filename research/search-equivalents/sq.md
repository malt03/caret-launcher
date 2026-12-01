# Albanian (gjuha shqipe)

## Patterns

### 1. Typing a diacritic letter where the name has the plain letter (`ë` → `e`, `ç` → `c`)

- Characters:
  - U+00EB `ë` / U+00CB `Ë` (NFD: `e` + U+0308) against U+0065 `e`
  - U+00E7 `ç` / U+00C7 `Ç` (NFD: `c` + U+0327) against U+0063 `c`
- Background: `ë` and `ç` are separate letters of the 36-letter Albanian alphabet, and `ë` is the most frequent letter in written Albanian (it ends a huge number of nouns and adjectives: `Skedarët`, `Cilësimet`, `Fotografitë`, `llogaritëse`). At the same time, writing Albanian without `ë` and `ç` is extremely common on phones, in chats, on social media, and also in names that developers and businesses give to their apps and shortcuts (`Shqiperia` for `Shqipëria`, `Celesi` for `Çelësi`). This is the long-standing "ASCII Albanian" habit from the era of keyboards and SMS without those letters.
- The opposite direction (plain query finds the diacritic name, `skedaret` → `Skedarët`, `cilesimet` → `Cilësimet`, `celesi` → `Çelësi`) is already covered by the planned decomposition and is the important one.
- What the plan does not cover: a user who types the correct spelling with `ë`/`ç` does not find a name that was written without them. Example: the user types `shqipëri` and the app is called `Lajme Shqiperia`, or a user-registered search string was saved as `kuzhine` and the user later types `kuzhinë`.
- Direction: one-way, query `ë` → name `e`, query `ç` → name `c` (in addition to the planned name-side direction, this would make the pair effectively equal in both directions for Albanian).
- How often: the mismatch itself is occasional. Most users either type everything without diacritics (covered by the plan) or type a short prefix that stops before the first `ë`. It mainly bites people who type carefully, or when Gboard's Albanian suggestions/autocorrect insert `ë` into the query.
- Examples: localized system labels already use `ë`/`ç` correctly (`Cilësimet`, `Skedarët`, `Makina llogaritëse`, `Shkarkimet`), so the risk is with third-party and local apps whose names are typed in ASCII Albanian, e.g. local shop / delivery / news apps named `...Shqiperia`, `Lajme Shqiperi`, `Fjalor Shqip-Anglisht` (sometimes `Fjalori i Gjuhes Shqipe`).
- Need: nice to have. I would not break the general "an accented query only matches the same accent" rule just for this; a language-specific exception for `ë`/`ç` would be welcome but is not essential.

### 2. `q` typed for `ç` (Gheg / Kosovo informal spelling)

- Characters: U+0071 `q` against U+00E7 `ç`.
- Background: in Gheg (northern Albania, Kosovo, North Macedonia) `ç` and `q` are pronounced the same in much of the area, and informal writing often uses `q` for `ç` (`qka` for `çka`, `qaj` for `çaj`). Similarly `xh` and `gj` merge for some speakers.
- Direction: would be one-way `q` → `ç` if done at all.
- How often: common in chat, but rare in app names; Albanian app names starting with or containing `ç` are few, and mapping `q` to `ç` would add false hits for all the real `q` words (`Qytet`, `Qendra`, `Qiraja`).
- Examples: `Çmimet` searched as `qmimet`.
- Need: not needed. This is a spelling error, not a writing-system variant.

Nothing else applies:
- Albanian is written only in the Latin script today (the historical Elbasan and Vithkuqi scripts are in Unicode but nobody uses them on phones; Greek-script Arvanitika is not relevant to Android labels).
- No positional letter forms, no traditional/simplified split, only ASCII digits 0–9.
- The digraphs `dh`, `gj`, `ll`, `nj`, `rr`, `sh`, `th`, `xh`, `zh` are letters of the alphabet but are typed and stored as two ordinary characters, so they need nothing.
- No intermediate keyboard state: `ë` and `ç` are inserted as finished precomposed characters (dedicated keys on the Albanian layout or long-press on `e`/`c`).

## Effects of the planned decomposition

none

`ë` and `ç` decompose (`e` + U+0308, `c` + U+0327), so after the change `e` will find `ë` and `c` will find `ç` even though Albanians consider them separate letters. Unlike Russian `й`, this is not annoying for Albanian users; it is exactly what they want, because typing without `ë`/`ç` is the norm on phones. The extra hits are harmless: very few words start with `ë` (`ëndërr`, `ëmbël`), and `c`/`ç` minimal pairs (`cila` / `çila`-type) do not occur in app names in any way that would push the intended app down the list.

## Notes

- Pattern 1 is a deliberate deviation from the general design. I hesitated between "nice to have" and "not needed"; I chose "nice to have" because names in ASCII Albanian are genuinely common, but the cost of missing them is small since short prefixes before the first `ë` still match.
- I am not completely sure of the exact Albanian labels of every Google/Samsung system app (e.g. whether Google Photos shows `Fotografitë` or keeps `Google Photos`), but I am confident they use correct `ë`/`ç` spelling, so the planned decomposition already helps for them.
- Hyphens appear in prominent local app names (`e-Albania`, the government services app; `e-Kosova`). Typing `ealbania` will not match. This is a general punctuation issue, not Albanian-specific.
- Some Albanian text uses the apostrophe (`s'ka`, `t'i`), but it is rare in app names, so U+0027 / U+2019 mismatches are not a real concern for Albanian.
