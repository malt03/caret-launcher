# Japanese (ja)

## Patterns

### 1. Small kana ↔ full-size kana

- Characters: the small kana and their full-size forms, in hiragana (and in katakana, which the current rule already turns into hiragana):
  - `ぁ` U+3041 / `あ` U+3042, `ぃ` U+3043 / `い` U+3044, `ぅ` U+3045 / `う` U+3046, `ぇ` U+3047 / `え` U+3048, `ぉ` U+3049 / `お` U+304A
  - `っ` U+3063 / `つ` U+3064
  - `ゃ` U+3083 / `や` U+3084, `ゅ` U+3085 / `ゆ` U+3086, `ょ` U+3087 / `よ` U+3088
  - `ゎ` U+308E / `わ` U+308F
  - `ゕ` U+3095 / `か` U+304B, `ゖ` U+3096 / `け` U+3051 (from katakana `ヵ` U+30F5, `ヶ` U+30F6)
  - Katakana `ァ` U+30A1 … `ヮ` U+30EE map to the above through the existing katakana → hiragana step. Neither NFKC nor NFD links small and full-size kana.
- Direction:
  - Full-size in the query → small in the name: **must**. It works the same way as the planned dakuten rule (the "plain" form matches the "marked" form).
  - Small in the query → full-size in the name: nice to have. It helps with brand names that use full-size kana where the pronunciation has a small one (see the examples below).
- Frequency: high for the first direction. On the 12-key kana keyboard (flick input, the most common way to type Japanese on a phone), you get a small kana by typing the full-size one and then pressing the `小゛゜` key. For a moment the field holds `や` before it becomes `ゃ`, or `つ` before `っ`. The launcher searches on every change, including composing text, so typing `きゃ` for `キャンペーン`, or `しょ` for `ショッピング`, passes through `きや` / `しよ`. Without this rule the results disappear and then come back. Words with small kana (ャュョッ, and ァィゥェォ in loanwords) are very common in katakana app names.
- Examples of Android app names: `ショッピング` (Amazon ショッピング), `キャッシュレス`, `チャット`, `ミュージック` (YouTube Music is "YouTube Music", but many Japanese apps use `ミュージック`), `ファイル` (Files by Google is called `ファイル` in Japanese), `フォト` (Google Photos), `マップ` (Google Maps), `メッセージ`, `ウォレット` (Google ウォレット), `ジョルダン乗換案内`. For the reverse direction, some company names use full-size kana where the pronunciation has a small one: `キヤノン` (Canon, read "kyanon"), `キユーピー` (Kewpie, e.g. the `キユーピー3分クッキング` app), `富士フイルム` (Fujifilm). People type `きゃのん` or `きゅーぴー`.
- Need: must for full-size → small; nice to have for small → full-size.

### 2. Romaji still being typed (the end of the query is Latin letters after kana)

- Characters: ASCII `a`–`z` (U+0061–U+007A; full-width `ａ`–`ｚ` U+FF41–U+FF5A become ASCII through NFKC) at the end of the query, after kana. Examples: `かm`, `しょ` → `sy` / `sh`, `かっt`, `かn`.
- Direction: one-way. A query of kana followed by trailing Latin letters should match as if the trailing letters were not there (or, more precisely, as if they were the start of a kana in that row). Names do not need to change.
- Frequency: high for anyone who uses the QWERTY romaji layout (common, and the default on tablets and foldables). While you type `kamera`, the composing text goes `k` → `か` → `かm` → `かめ` → `かめr` → `かめら`. Every second keystroke leaves a Latin consonant at the end, and nothing matches it. On the current rules the list would empty and refill on every consonant, which looks broken for a launcher that wants you to launch after a few keys.
- Simple version: if there are no matches, or always as a lower-ranked fallback, drop trailing ASCII letters that follow a kana character and match the rest. A more precise version maps the consonant(s) to the kana row (`k` → か行, `sh` → `し`, `n` → `ん` or な行), but just dropping them already fixes the flicker. Only drop letters that come right after kana, so `ぽけもんg` still works for `ポケモンGO` and `dば` still works for `d払い`. The literal match should rank first.
- Examples of Android app names: any kana name typed on the romaji keyboard: `カメラ`, `カレンダー`, `メッセージ`, `ポケモンGO` (`ぽけもん`), `メルカリ`, `ヤフオク!`, `ぐるなび`.
- Need: must (if you can treat it as a matching rule; it is not a pair of characters).

### 3. Kana reading ↔ kanji (and kana reading ↔ Latin brand names)

- Characters: a hiragana reading and the word written in kanji, e.g. `でんわ` ↔ `電話`, `せってい` ↔ `設定`, `とけい` ↔ `時計`, `でんたく` ↔ `電卓`, `れんらくちょう` ↔ `連絡帳`, `らくてん` ↔ `楽天`. Also katakana / hiragana readings of Latin brand names: `らいん` ↔ `LINE`, `ゆーちゅーぶ` ↔ `YouTube`, `くろーむ` ↔ `Chrome`, `じーめーる` ↔ `Gmail`, `あまぞん` ↔ `Amazon`.
- Direction: one-way, reading in the query → kanji / Latin in the name.
- Frequency: very high. This is the biggest gap for Japanese users. With a Japanese keyboard, the text is always kana before you convert it, so the query you have after one or two keys is `で` or `でん`, which never matches `電話`. Many standard app names on a Japanese Android phone are kanji: `設定`, `電話`, `時計`, `電卓`, `連絡帳`, `天気`, `乗換案内`, `楽天市場`, `楽天ペイ`, `三井住友銀行`, `d払い`. Many others are Latin (LINE, YouTube, Instagram, X, Gmail, Chrome, PayPay, Netflix), and someone in kana mode types the reading. Today you have to pick a conversion candidate (Gboard usually suggests `電話` or `YouTube` early) or switch to the alphabet keyboard.
- This cannot be done by normalization. It needs reading data, which Android does not give for app labels, and ICU's `Han-Latin` uses Chinese readings, so it does not help either. The user-registered search strings already cover it. Ideas that would help: ship default readings for the system and very common apps' Japanese labels (設定 → せってい, 電話 → でんわ, …), or suggest registering a reading when a Japanese user opens a kanji-named app.
- Examples of Android app names: `設定`, `電話`, `時計`, `電卓`, `連絡帳`, `楽天市場`, `乗換案内`, `LINE`, `YouTube`, `Instagram`.
- Need: must from the user's point of view, but out of scope for the planned normalization (it needs reading data or aliases).

### 4. Romaji typed in alphabet mode → kana names

- Characters: ASCII romaji (`kamera`, `mappu`, `meruakri`…) and kana (`かめら`).
- Direction: one-way, Latin in the query → kana in the name.
- Frequency: low to medium. It happens when the keyboard is left in English / alphabet mode, which the launcher's always-on keyboard makes a bit more likely. Romaji has several spellings (`shi`/`si`, `tsu`/`tu`, `fu`/`hu`, `ji`/`zi`, `n`/`nn`), so a converter would need to accept all of them.
- Examples of Android app names: `カメラ` (`kamera`), `マップ` (`mappu`), `メルカリ` (`merukari`), `ぐるなび` (`gurunabi`).
- Need: nice to have.

### 5. Toggle (multi-tap) and dakuten cycling intermediates

- Characters: on the 12-key keyboard in toggle mode, `う` is typed as `あ` → `い` → `う`; with the `小゛゜` key, `ぱ` is typed as `は` → `ば` → `ぱ`, and `づ` as `つ` → `っ` → `づ`.
- Direction: none really; these are short-lived states.
- Frequency: toggle mode is less common than flick but still used. The `ば` → `ぱ` step means that while you type `ぱずる` the field briefly holds `ば`, which with the planned one-way rule does not match `パズル` (it would only match `ば`). The `は` and `つ` steps are already covered by the planned dakuten rule and pattern 1.
- Need: not needed. The results flicker for one keystroke and come back. Do not make `ば` match `ぱ` for this.

### 6. Variant spellings of loanwords

- Characters: `ヴ` U+30F4 vs `ブ` / `バ` / `ビ` (`ヴァイオリン` / `バイオリン`), trailing long-vowel mark `ー` U+30FC present or absent (`コンピューター` / `コンピュータ`, `プリンター` / `プリンタ`, `ユーザー` / `ユーザ`), `ヴ` vs `ウ゛`.
- Direction: both.
- Frequency: low in app names.
- Need: not needed. A prefix match already finds the longer form in most cases (`ぷりんた` finds `プリンター`), and adding these would cause false matches.

### 7. Old and variant kanji forms, iteration marks

- Characters: `髙` U+9AD9 / `高` U+9AD8, `﨑` U+FA11 / `崎` U+5D0E (U+FA11 is one of the CJK compatibility ideographs that NFKC does not change), `國` / `国`, `々` U+3005 (`佐々木` / `佐佐木`), `ゝ` U+309D / `ゞ` U+309E.
- Direction: both.
- Frequency: very low in app names; these turn up in surnames and place names.
- Need: not needed.

### Not applicable or already covered

- Half-width katakana (`ｶﾒﾗ`, `ｶﾞ`): NFKC already turns these into full-width katakana and composes the dakuten.
- Full-width digits and letters, circled numbers (`①`): NFKC already handles them.
- Kanji numerals (`一`, `二`, `三`) vs Arabic numerals: not needed. App names use Arabic numerals.
- Simplified / traditional Chinese: not applicable to Japanese.
- Position-dependent letter forms: none in Japanese.

## Effects of the planned decomposition

None that bother me. The decomposition splits `が` into `か` + U+3099, `ぱ` into `は` + U+309A, `ゔ` into `う` + U+3099, and so on, so `か` finds `ガイド` and `は` finds `バス` / `パズル`.

- Japanese speakers see `が` as `か` with dakuten, not as an unrelated letter. Dictionaries sort `か` and `が` together in gojūon order, and ICU's Japanese collation treats them as the same at the primary level. So a query without dakuten also finding names with it feels natural.
- It actively helps flick input: you type `は` and then press `゛`, so `は` is briefly in the query before `ば`. The one-way rule keeps the results stable.
- One-way is right: `が` in the query should not match `か`.
- Ranking: for the same match type, a literal match should come before one that only works through decomposition. With one kana as a query, `か` would otherwise list `ガイド` next to `カメラ`, `カレンダー`.
- Order of operations: if the kana-to-hiragana step runs before NFD, then `ヷ` U+30F7, `ヸ` U+30F8, `ヹ` U+30F9, `ヺ` U+30FA (outside the current U+30A1–U+30F6 range) decompose into katakana `ワ` / `ヰ` / `ヱ` / `ヲ` + U+3099 and stay katakana, so `わ` would not find them. Running the kana-to-hiragana step after decomposition (or on the base characters) avoids this. These characters almost never appear in app names, so this is cosmetic. Don't widen the current range to U+30FA: subtracting 0x60 from U+30F9 / U+30FA would give U+3099 / U+309A, the combining marks.

## Notes

- My statements about intermediate states assume the launcher sees Gboard's composing text (the underlined, not yet committed text). The search listens with a `TextWatcher` on the `EditText`, which does see it. If the search only ran on committed text, patterns 1, 2 and 5 would not matter.
- I am not sure whether Gboard's romaji layout puts the half-width `k` or the full-width `ｋ` into the composing text while you type. NFKC makes them the same, so pattern 2 works either way.
- Pattern 3 (kanji readings) is clearly the most important thing for Japanese users, but it is a data problem, not a normalization one. Within normalization, the most valuable additions are pattern 1 (full-size → small kana) and pattern 2 (trailing romaji).
- I am confident about `キヤノン` and `キユーピー` using full-size kana. I am less sure which current Play Store titles contain them. Canon's apps are mostly titled in Latin letters ("Canon PRINT").
- The spacing dakuten / handakuten `゛` U+309B and `゜` U+309C become a space + combining mark under NFKC and do not combine with the kana before them. People do not type these in searches, so I left them out.
