# Slovenian (sl)

## Patterns

The only Slovenian-specific letters are č, š, ž (and their capitals). They all
decompose under NFD (c/s/z + U+030C COMBINING CARON), so the most important
habit of Slovenian users, typing c/s/z instead of č/š/ž, is already covered by
the planned decomposition. What is left beyond that is minor:

### đ / Đ (U+0111 / U+0110) vs d and dj

- Direction: one-way. "d" (and possibly "dj") finds "đ"; "đ" finds only "đ".
- Frequency: rare in app names. đ is not part of the Slovenian alphabet. It
  appears only in names of Croatian, Serbian or Bosnian origin (Đoković, Đurđa),
  and Slovenes almost always write it as "dj" or "d" (Djokovic). On Gboard's
  Slovenian layout it is only available by long-pressing d.
- Examples: no widely used Android app in Slovenia has đ in its name, as far as
  I know. It would matter mostly for user-registered search strings or contacts,
  which this launcher does not search.
- Need: not needed. (If it is ever added, "d" → "đ" one-way is enough. "dj" →
  "đ" would be a multi-character mapping and is not worth the complexity.)

Nothing else applies to Slovenian:

- one script only (Latin); no positional letter forms
- digits are ordinary 0–9
- no simplified/traditional split
- typing state: Gboard's Slovenian layout (QWERTZ) has dedicated č, š, ž keys
  that insert precomposed characters, so there are no intermediate states
- old ASCII spellings like "ch", "sh", "zh" for č, š, ž are very rare today and
  not worth supporting; people just drop the caron ("c", "s", "z")

## Effects of the planned decomposition

none

Notes on why it is fine:

- Even though č, š, ž are separate letters in the Slovenian alphabet (they sort
  separately: c, č, d …), Slovenes are very used to writing without carons
  ("brez šumnikov"). Old phones, SMS, e-mail addresses, URLs and English
  keyboards all made this common, and web search, Bolha.com, Google Maps and the
  Android contacts search all accept it. So "c" finding "č", "s" finding "š" and
  "z" finding "ž" is expected and welcome, not surprising.
- Examples that benefit: "sporo" → "Sporočila" (Google Messages in Slovenian),
  "posta" → "Pošta Slovenije", "nepremic" → "Nepremičnine.net",
  "zurnal" → "Žurnal24".
- The only side effect is a few more hits for short queries, e.g. "s" also
  matching "Šah" or "Šport…" apps, and "c" matching "Čarovnik…". Minimal pairs
  that differ only by the caron (kos/koš, sal/šal, cas/čas) almost never come up
  as app names. Users will not mind this, as long as ranking puts the exact
  (same-letter) match first when one exists.
- Accented vowels used only in dictionaries to mark stress and tone (á, à, ê,
  ô, ȃ, ȓ …) decompose to plain vowels. Nobody types them in a launcher, so they
  have no effect.

## Notes

- Reverse direction (č/š/ž finding c/s/z): some labels and brand names are
  written without carons (e.g. website-style names like "zurnal24", or
  half-translated app labels). A user who types "č" on the Slovenian keyboard
  would then not find a label spelled with "c". I think this is rare enough to
  leave as designed (marked finds only marked), because users usually type the
  name as they see it on the icon. But if any language gets a two-way option,
  Slovenian users would not object to č/š/ž ↔ c/s/z being two-way.
- I am not completely sure of the exact Slovenian labels of every Google app
  (e.g. whether Photos is shown as "Fotografije" or "Google Foto"). "Sporočila"
  for Messages and "Zemljevidi" for Maps are the ones I am confident about. The
  examples above are only there to illustrate typical names with č/š/ž.
- ć (U+0107), used in names of Croatian origin, decomposes (c + U+0301), so "c"
  already finds it. Only đ is left out, as described above.
