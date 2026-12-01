# Traditional Chinese, Hong Kong (zh-rHK)

## Patterns

### 1. Simplified and Traditional characters

- Characters: the Traditional/Simplified pairs, a few thousand of them. Common ones in app names:
  - 寶 U+5BF6 / 宝 U+5B9D, 紅 U+7D05 / 红 U+7EA2, 書 U+66F8 / 书 U+4E66
  - 網 U+7DB2 / 网 U+7F51, 雲 U+96F2 / 云 U+4E91, 樂 U+6A02 / 乐 U+4E50
  - 圖 U+5716 / 图 U+56FE, 團 U+5718 / 团 U+56E2, 東 U+6771 / 东 U+4E1C
  - 眾 U+773E / 众 U+4F17, 點 U+9EDE / 点 U+70B9, 評 U+8A55 / 评 U+8BC4
  - 魚 U+9B5A / 鱼 U+9C7C, 閒 U+9592 / 闲 U+95F2, 嗶 U+55F6 / 哔 U+54D4
  - 訊 U+8A0A / 讯 U+8BAF, 銀 U+9280 / 银 U+94F6, 行 U+884C (same in both)
- Direction: both directions. In practice the important half is Traditional query → Simplified name: a Hong Kong user types Traditional characters by habit (Cangjie, Quick/速成, handwriting, Cantonese/Jyutping keyboards all give Traditional by default) and should find an app whose label is in Simplified. The other half (Simplified query → Traditional name) matters for people who use a Pinyin keyboard set to Simplified, which is common among people who moved from the mainland and is not rare among younger users.
- Frequency: common. Many mainland apps that Hong Kong people use, especially for shopping and for trips across the border, ship no Traditional Chinese label, so on a phone set to zh-HK the launcher shows the Simplified name (or the default label, which for these apps is often Simplified Chinese). Typing the name the way a Hong Kong user writes it then finds nothing.
- Real examples on Hong Kong phones (the exact label depends on the app version and on whether it has a zh-HK/zh-TW resource):
  - 淘宝 / 淘寶 (Taobao)
  - 小红书 / 小紅書 (RED / Xiaohongshu)
  - 闲鱼 / 閒魚 (Xianyu)
  - 哔哩哔哩 / 嗶哩嗶哩 (bilibili)
  - 网易云音乐 / 網易雲音樂 (NetEase Cloud Music)
  - 高德地图 / 高德地圖 (Amap), 百度地图 / 百度地圖
  - 美团 / 美團 (Meituan), 大众点评 / 大眾點評 (Dianping)
  - 京东 / 京東 (JD), 拼多多 (same in both scripts)
  - 支付宝 / 支付寶 (Alipay; the Hong Kong wallet is labelled "AlipayHK")
  - 腾讯视频 / 騰訊視頻 (Tencent Video), 爱奇艺 / 愛奇藝 (iQIYI)
  - 中国银行 / 中國銀行 (Bank of China; the Hong Kong app is 中銀香港 / "BOCHK")
- Need: must. This is the closest thing Chinese has to hiragana/katakana: two ways to write the same word, and the user cannot tell from the outside which one the app chose.
- Implementation suggestion: fold both sides to one form character by character (for example Traditional → Simplified, which is mostly many-to-one), instead of trying to convert phrases. A character-level table keeps one character in, one character out, so match positions stay the same. The over-matching this causes (後 U+5F8C and 后 U+540E both become 后; 發 U+767C and 髮 U+9AEE both become 发; 乾 U+4E7E, 幹 U+5E79 and 干 U+5E72 all become 干; 麵 U+9EB5 and 面 U+9762 both become 面) is harmless for app search. Sources: ICU's "Traditional-Simplified" (Hant-Hans) transliterator, which is in android.icu on this minSdk, or OpenCC's TSCharacters table.

### 2. Variant forms inside Traditional Chinese (Hong Kong forms vs Taiwan forms and other 異體字)

- Characters (Hong Kong form usually listed first; all are separate code points that NFKC does not unify):
  - 裏 U+88CF / 裡 U+88E1 (both → Simplified 里 U+91CC)
  - 綫 U+7DAB / 線 U+7DDA (→ 线 U+7EBF)
  - 衞 U+885E / 衛 U+885B (→ 卫 U+536B)
  - 着 U+7740 / 著 U+8457
  - 啓 U+5553 / 啟 U+555F (→ 启 U+542F)
  - 爲 U+7232 / 為 U+70BA (→ 为 U+4E3A)
  - 僞 U+50DE / 偽 U+507D (→ 伪 U+4F2A)
  - 衆 U+8846 / 眾 U+773E (→ 众 U+4F17)
  - 峯 U+5CEF / 峰 U+5CF0
  - 麪 U+9EAA / 麵 U+9EB5 (→ 面 U+9762)
  - 滙 U+6ED9 / 匯 U+532F (→ 汇 U+6C47)
  - 恒 U+6052 / 恆 U+6046
  - 綉 U+7D89 / 繡 U+7E61, 污 U+6C61 / 汙 U+6C59, 册 U+518C / 冊 U+518A
- Direction: both directions.
- Frequency: occasional, but it hits well-known Hong Kong names. Hong Kong's official and corporate writing often uses the forms on the left, while many keyboards (and anything written in Taiwan) offer the forms on the right first. Users do not notice which form they typed, because the two look almost the same.
- Real examples:
  - 滙豐 (HSBC; the bank writes 滙 U+6ED9), often typed as 匯豐
  - 恒生 (Hang Seng Bank; the bank writes 恒 U+6052), often typed as 恆生
  - 衞生署 (Department of Health) apps and Hong Kong government apps that use 衞 / 綫 / 裏; typed with 衛 / 線 / 裡
  - "上綫" / "上線", "線上" / "綫上" in shop and service names
- Need: nice to have. If pattern 1 is done with a table that also folds these variants (most Traditional → Simplified tables do, because both variants map to the same Simplified character, as shown in the list), this comes for free and needs no separate table. Pairs that do not share a Simplified form (恒/恆, 峯/峰, 着/著 depending on the table, 册/冊) may need a few extra entries.

### 3. Romanised reading typed instead of characters (Jyutping / Pinyin initials)

- Characters: not a character mapping. For example "wx" or "weixin" for 微信 (Pinyin), "wfs" or "mtr" style initials, or Jyutping "gong tit" for 港鐵.
- Direction: one-way (Latin query → Chinese name).
- Frequency: low for Hong Kong. Mainland launchers support Pinyin-initial search, but most Hong Kong users type with Cangjie, Quick, handwriting or voice, and those who use a romanised keyboard use Jyutping, which has no single agreed spelling in daily use (people write their own ad-hoc Cantonese romanisation). Also, most apps that Hong Kong users care about have an English name, and many Hong Kong users keep the phone UI in English, so they search in English anyway.
- Need: not needed. It would need a large reading dictionary, Cantonese readings are ambiguous, and the user-registered search strings already cover the few cases where someone wants a short Latin keyword for a Chinese-named app.

### Items checked and not applicable

- Two scripts for one language: only Traditional vs Simplified (pattern 1). English vs Chinese app names (MTR Mobile / 港鐵, Octopus / 八達通, MyObservatory / 我的天文台) are a translation, not a script mapping, so they are not a normalization case.
- Positional letter forms: none in Chinese.
- Characters that cannot be typed: Cantonese colloquial characters (咗, 嘅, 啲, 冇, 嘢) are sometimes replaced by look-alikes or English letters (左, 既, D, 無) when an input method lacks them, but they are different characters with different meanings and almost never appear in app names. Not needed.
- Digit types: Hong Kong uses ASCII digits. Full-width digits ０-９ (U+FF10-FF19) are already handled by NFKC. Chinese numerals (一, 二, 三, 十) and Arabic digits are not interchangeable in names (八達通 is not "8達通"). Not needed.
- Intermediate states while typing: Chinese input methods produce an input code (Cangjie radicals, Quick codes, Jyutping, Pinyin, strokes) and the user picks a character from candidates. The code has no relation to the final character's shape that could be matched character by character. See Notes for how this affects the search box.

## Effects of the planned decomposition

none

Han characters have no canonical decomposition, so NFD leaves them alone, and the CJK compatibility ideographs (U+F900-FAFF) that do decompose are already unified by NFKC. Hong Kong app names in Latin letters rarely carry diacritics, and when they do (for example a café name), matching "cafe" to "Café" is what a Hong Kong user expects.

## Notes

- Pattern 1 as "must" is my judgment from how often Hong Kong users install mainland apps (shopping, maps and payments for trips to Shenzhen and the Greater Bay Area). If the launcher's audience in Hong Kong is mostly people who use English app names, it is less urgent, but it is still the only real gap for Chinese text.
- I did not run ICU's Hant-Hans transliterator to confirm which variant pairs in pattern 2 it folds. In particular 着/著, 恒/恆, 峯/峰 and 册/冊 may stay separate depending on the table. Worth checking on a device before relying on it. OpenCC's HKVariants and TWVariants tables list most of these pairs if extra entries are needed.
- Simplified/Traditional folding should probably be applied for every locale, not only zh-HK, since the app label language and the keyboard language are independent, and the same issue applies to zh-TW and zh-CN users in the other direction. The folding does not affect text in other scripts.
- Japanese kanji share code points with Chinese characters, and a few Japanese shinjitai look like Simplified or variant forms (for example 図 U+56F3, which is neither 圖 nor 图). Folding Traditional → Simplified would not touch Japanese-only forms, and would only very rarely make a Japanese query match an unrelated Chinese name. I do not think this is a problem, but I am not sure how a Japanese user would feel about it.
- Composing text: some Chinese keyboards show the input code (Latin letters for Jyutping or Pinyin, or Cangjie radical characters such as 竹手戈) in the editor as composing text before a candidate is chosen, while others (Gboard's Chinese keyboards in my experience) keep it in their own strip above the keyboard. If a keyboard puts the code in the editor, the launcher searches for strings like "hqi" or 竹手戈 and shows unrelated or empty results until the user commits. Ignoring the composing span for Chinese keyboards might be worth considering, but I am not sure how each keyboard behaves today.
- Middle dots in transliterated foreign names (· U+00B7, ‧ U+2027, ・ U+30FB, • U+2022) vary between sources, but they are very rare in app names and users seldom type them in a search. I did not list them as a pattern.
