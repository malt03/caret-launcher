# Chinese, Traditional, Taiwan (zh-rTW)

## Patterns

### 台 / 臺 (U+53F0 / U+81FA)

- Direction: both directions. Fold 臺 to 台 on both sides.
- Frequency: very common. 臺 is the standard form in Taiwan's official character list, so government and public-sector apps and many banks write 臺. In everyday writing nearly everyone writes 台. Zhuyin IMEs (ㄊㄞˊ) give 台 as the first candidate, so users almost always type 台. Both forms are also used for the same place names: 臺北 / 台北, 臺灣 / 台灣, 臺中 / 台中, 臺南 / 台南.
- Real examples:
  - Public apps that use 臺: 「臺北通 TaipeiPass」, 「臺灣銀行」 (Bank of Taiwan), 「臺灣企銀」, apps from 臺北市政府 / 臺中市政府.
  - Apps that use 台: 「台灣大哥大」, 「台新銀行 Richart」, 「台灣大車隊 55688」, 「台灣Pay」, 「台北捷運Go」.
  - A user types 「台北」 and expects 「臺北通」. Today it is not found.
- Need: must. This is the single most important pair for Taiwan users, and the closest thing to hiragana/katakana in Chinese: two accepted spellings that users treat as the same character.

### Other variant characters within Traditional Chinese (異體字)

- Pairs (Taiwan standard form first):
  - 裡 U+88E1 / 裏 U+88CF
  - 為 U+70BA / 爲 U+7232
  - 啟 U+555F / 啓 U+5553
  - 眾 U+773E / 衆 U+8846
  - 溫 U+6EAB / 温 U+6E29
  - 說 U+8AAA / 説 U+8AAC
  - 線 U+7DDA / 綫 U+7DAB
  - 峰 U+5CF0 / 峯 U+5CEF
  - 著 U+8457 / 着 U+7740
- Direction: both directions.
- Frequency: low to moderate. Taiwan Zhuyin and Cangjie IMEs produce the Taiwan standard forms (left column). The right-hand forms come from apps localized in Hong Kong, from Japanese-origin apps (which sometimes use the Japanese form, e.g. 説, 温), and from older or careless conversions. So a user types the left form and the app name has the right form. Within Taiwan-made apps this is rare.
- Real examples: Hong Kong bank or government apps that use 「啓」 or 「綫」 (e.g. 「網上」 / 「熱綫」 style wording), and game titles localized in Hong Kong that use 「爲」 or 「衆」. I cannot name a specific label that I am sure of today, so treat these as typical rather than verified.
- Need: nice to have. Note that if Traditional-to-Simplified folding (next section) is done, all of these pairs collapse to one Simplified character too (裡/裏→里, 為/爲→为, 啟/啓→启, 眾/衆→众, 溫/温→温, 說/説→说, 線/綫→线), so no separate table is needed. If Simplified folding is not done, a small variant table (or the reverse of OpenCC's TWVariants / HKVariants data) covers this.

### Simplified and Traditional characters

- Example pairs: 網 U+7DB2 / 网 U+7F51, 寶 U+5BF6 / 宝 U+5B9D, 書 U+66F8 / 书 U+4E66, 紅 U+7D05 / 红 U+7EA2, 視 U+8996 / 视 U+89C6, 頻 U+983B / 频 U+9891, 嗶 U+55F6 / 哔 U+54D4.
- Direction: both directions. The practical way is to fold Traditional to Simplified on both sides (many-to-one), e.g. with ICU's "Traditional-Simplified" (Hant-Hans) transliterator.
- Frequency: low to moderate. Most apps on a zh-TW device show a Traditional label. But some apps from mainland China, and some small apps, only ship a Simplified label (or fall back to the default label), and some users in Taiwan read Simplified sources and type a name in Simplified. A Taiwan user types with a Traditional IME almost always, so the main case is a Traditional query against a Simplified app name.
- Real examples:
  - Mainland apps whose label may appear in Simplified on a zh-TW device depending on the app's resources: 「百度网盘」, 「淘宝」 (shown as 「淘寶」 when localized), 「支付宝」, 「小红书」 (shown as 「小紅書」 when localized), 「哔哩哔哩」 (shown as 「嗶哩嗶哩」 when localized). A user types 「網盤」 or 「小紅」 and expects the app.
  - The reverse: a user who is used to Simplified types 「淘宝」 and the label is 「淘寶」.
- Need: nice to have. It is clearly useful but less frequent than 台/臺 for Taiwan users.
- Side effect to accept: Traditional-to-Simplified is many-to-one, so some distinct Traditional characters collapse: 發 U+767C and 髮 U+9AEE → 发 U+53D1; 後 U+5F8C and 后 U+540E → 后; 麵 U+9EB5 and 面 U+9762 → 面; 乾 U+4E7E, 幹 U+5E79 and 干 U+5E72 → 干; 裡 and 里 U+91CC → 里. In search this only adds a few extra partial matches (e.g. 「面」 also finds 「麵包」), and exact and prefix matches still rank first, so I think it is acceptable. Use single-character mapping only, not OpenCC's phrase-level conversion; phrase conversion (e.g. 软件 → 軟體) changes the length of the string and is not needed for app search.

### Zhuyin (Bopomofo) composition and reading-based search

- Characters: Bopomofo U+3105–U+312F (e.g. ㄊ U+310A, ㄞ U+311E) and tone marks ˊ U+02CA, ˇ U+02C7, ˋ U+02CB, ˙ U+02D9.
- What happens: Zhuyin is the dominant input method in Taiwan. While composing, the IME puts the Bopomofo in the text field as composing text (e.g. 「ㄊㄞˊ」 before the user picks 「台」), so the launcher searches for Bopomofo on every keystroke and finds nothing until a character is chosen. This is the Chinese counterpart of the "intermediate state differs from the final character" case.
- Direction: one-way, Bopomofo query → Han characters in the name (matched through the character's reading).
- Frequency: happens on every Chinese query typed with Zhuyin, i.e. most queries by Taiwan users.
- Real example: a user types 「ㄊㄞˊ」 (or only 「ㄊ」) and would like 「台灣大哥大」 or 「臺北通」 to appear before even choosing the character.
- Need: not needed as part of this normalization. Matching Bopomofo to Han characters needs a reading dictionary (one character has several readings, e.g. 行 ㄒㄧㄥˊ / ㄏㄤˊ), so it is a separate feature, not a character fold. It would be a nice to have feature later (Taiwan phone makers' dialers and contact searches used to offer Zhuyin initial search). Hanyu Pinyin initials (e.g. 「zfb」 for 支付寶), which mainland launchers offer, are much less useful in Taiwan, because few Taiwan users type pinyin.

### Chinese and Latin names of the same app

- Direction: both, but not character-level.
- Frequency: common. Many apps in Taiwan show an English or mixed name (「Shopee 蝦皮購物」, 「foodpanda」, 「Uber Eats」, 「LINE」, 「Dcard」, 「momo購物」), and users may type either 「蝦皮」 or 「shopee」, or call foodpanda 「熊貓」.
- Need: not needed as normalization. There is no character mapping; the user-registered search strings already cover this (e.g. register 「熊貓」 for foodpanda).

### Digits

- Chinese numerals (一 U+4E00, 二, 三, 〇 U+3007, financial forms 壹 貳 參) vs Western digits.
- Direction / need: not needed. App names with numbers use Western digits (「104人力銀行」, 「591房屋交易」, 「1111人力銀行」, 「8591寶物交易」, 「7-ELEVEN」), and users type Western digits. Mapping 一 to 1 would break normal words (「一起」, 「統一」). Full-width digits are already handled by NFKC.

## Effects of the planned decomposition

none

Han characters and Bopomofo do not decompose under NFD (CJK compatibility ideographs are already mapped to unified ideographs by NFKC), so Chinese text is unaffected. Latin text in mixed names (e.g. 「Café」-style brand words, Hanyu Pinyin with tone marks such as 「Tái」, Taiwanese Hokkien Tâi-lô romanization such as 「Tâi-gí」) benefits from the plan: users type plain letters and expect a match.

## Notes

- 台/臺 is the one pattern I am confident is a must. Everything else is a convenience.
- One fold (Traditional to Simplified, single characters, both sides) would cover the 台/臺 pair (both map to 台), all the variant pairs, and the Simplified/Traditional case at once. If you prefer not to bring in a full Traditional-Simplified table, a small hand-made table for 臺→台 plus the variant pairs above is enough for Taiwan users. I believe ICU's "Traditional-Simplified" transliterator is available as `android.icu.text.Transliterator` on API 29+, but I have not checked which Android versions include its data.
- The Zhuyin neutral-tone mark ˙ U+02D9 becomes U+0020 U+0307 (a space followed by a combining dot above) under NFKC. It only appears while composing (e.g. 「ㄇㄜ˙」 before choosing 「麼」), so it does not matter for matching, but if the implementation splits on spaces or handles a lone combining mark specially, this is a place where it shows up.
- Cangjie (倉頡) and Quick (速成) input also show an intermediate state: the composing text is radicals that are themselves Han characters (e.g. typing for 「明」 shows 「日月」). These can briefly produce unrelated matches (「日」 finds 「日曆」), which is harmless. I am not fully sure how each IME exposes the composing text to the field (inline vs only in the candidate bar); Gboard's Zhuyin keyboard shows it inline as far as I know.
- I left out punctuation differences (full-width 「：」 vs ASCII 「:」 is handled by NFKC; middle dots ‧ U+2027, · U+00B7, ・ U+30FB in transliterated foreign names are rarely typed in a search) and Taiwan/mainland vocabulary differences (軟體 / 软件, 影片 / 视频), which are word-level, not character-level.
- The specific app labels are as I know them from the Taiwan Play Store; exact current labels (especially whether a mainland app shows a Traditional label on a zh-TW device) may differ by version.
