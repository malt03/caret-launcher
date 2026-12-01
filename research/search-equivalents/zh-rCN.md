# Simplified Chinese, mainland China (zh-rCN)

Context for the answers: Simplified Chinese app names are written in Han characters (汉字), often mixed
with Latin letters and digits (`QQ音乐`, `WPS Office`, `铁路12306`). Han characters are never typed
directly: users type Latin letters into an input method (IME), mostly Hanyu Pinyin (full keyboard or
the 9-key "九宫格" layout; Sogou, Baidu, iFlytek and WeChat keyboards are far more common in China than
Gboard), and then pick a character from a candidate list. A smaller group uses Wubi or handwriting.
This is why the one big pattern below is pinyin, not anything the planned normalization can reach.

## Patterns

### 1. Pinyin (Latin letters) for Han characters

- Characters: Latin `a`–`z` in the query against CJK Unified Ideographs (U+4E00–U+9FFF, plus Extension A
  U+3400–U+4DBF) in the name. Two forms are typed:
  - Initials (首字母): the first letter of each syllable. `wx` → `微信`, `zfb` → `支付宝`, `tb` → `淘宝`,
    `dy` → `抖音`, `mt` → `美团`, `pdd` → `拼多多`, `gdtd` → `高德地图`, `sz` → `设置`, `xj` → `相机`,
    `jsq` → `计算器`, `xhs` → `小红书`, `wyyyy` → `网易云音乐`.
  - Full pinyin (全拼), without tones or spaces: `weixin` → `微信`, `zhifubao` → `支付宝`,
    `shezhi` → `设置`, `xiangji` → `相机`. Users also mix the two (`wxin`, `zhifb`) and stop part way
    through a syllable (`zhif` → `支付宝`), because the search runs on every keystroke.
- Direction: one way, the Latin query matches the Han name. A Han query should only match Han
  characters (typing `微` should not find an app named `Wei...`).
- How often: very often. Every major Chinese Android launcher (MIUI/HyperOS, Huawei EMUI/HarmonyOS,
  OPPO ColorOS, vivo OriginOS) and the T9 dialer search contacts and apps by pinyin initials, and
  Chinese users expect it. For a launcher whose whole point is typing to find an app, initials are the
  fastest route: `wx` is two keystrokes in English mode, while `微信` through the IME is at least
  `weixin` plus a candidate tap. Without pinyin matching, a Chinese user can only search with Han
  characters through the IME, which is slower than tapping an icon.
- Examples on Android: `微信`, `支付宝`, `淘宝`, `京东`, `拼多多`, `美团`, `抖音`, `快手`,
  `哔哩哔哩`, `小红书`, `高德地图`, `百度地图`, `网易云音乐`, `QQ音乐` (mixed: `qqyy`),
  `中国移动`, `招商银行`, `12306` style names, and system apps `设置`, `相机`, `相册`/`图库`, `日历`,
  `时钟`, `计算器`, `文件管理`, `应用商店`, `浏览器`, `天气`, `电话`, `信息`/`短信`.
- Inclusion: **must** (initials and full pinyin both; the mix of the two is nice to have).
- Implementation notes:
  - Needs a reading table. Android has `android.icu.text.Transliterator` (`Han-Latin`, then
    `Latin-ASCII` or `NFD` + remove marks to drop tones) from API 29; on older versions a bundled table
    is needed (for example a small char → pinyin list covering the GB2312 level 1 and 2 characters).
  - Polyphones (多音字) matter in app names: `银行` is `yinhang` (行 háng, not xíng), `音乐` is `yinyue`
    (乐 yuè, not lè), `重庆` is `chongqing` (重 chóng), `长沙`/`长城` `chang`, `高德地图` `gaode ditu`
    (地 dì, 得/德 dé), `和平精英` `heping`. A per-character table that keeps only the most common reading
    gets some of these wrong. The safest approach is to accept any reading of a polyphone (`zsyh` and
    `zsyx` both find `招商银行`). An extra hit is harmless; a miss is not.
  - The match should be per syllable: an initial matches the start of a syllable, a full syllable
    matches the whole syllable, and the last typed syllable may be incomplete. Matching the query
    against one concatenated pinyin string (`zhifubao`) works for full pinyin but not for initials, so
    two derived strings (initials, full) or a syllable-aware matcher is needed.
  - `ü`: in pinyin input `ü` is typed as `v` (`lv` for 绿/旅 lǜ/lǚ, `nv` for 女 nǚ). ICU gives `lü`;
    after the planned decomposition `u` would match it, but `v` would not. Treat `v` in the query as
    matching `ü` in the pinyin (one way). Examples: `旅行`, `绿洲` (Weibo's `绿洲` app), `女装`-type shop
    names. Nice to have, but cheap once pinyin exists.
  - Prefix/partial ranking: `wx` should prefer `微信` (initials at the start) over a name where `w` and
    `x` appear in the middle. The existing exact/prefix/partial order maps onto this naturally if
    "prefix" means "starts at the first syllable".

### 2. Mixed Latin text and pinyin in one name

- Characters: names like `QQ音乐`, `QQ浏览器`, `WPS Office`, `UC浏览器`, `B站`(user string),
  `ofo`, `Keep`, `Soul`.
- Direction: one way (Latin query against a name that has both Latin and Han parts).
- How often: common. `qqyy` → `QQ音乐` and `qqllq` → `QQ浏览器` are natural queries; `qq` alone hits
  several Tencent apps and the user then adds the initials of the rest.
- Inclusion: **must**, as part of pattern 1: the pinyin form of a name should keep the Latin letters
  and digits as they are (`QQ音乐` → initials `qqyy`, full `qqyinyue`).

### 3. Simplified and Traditional characters (简体 / 繁體)

- Characters: pairs such as `设`/`設` (U+8BBE/U+8A2D), `图`/`圖`, `书`/`書`, `乐`/`樂`, `机`/`機`,
  `银`/`銀`, `网`/`網`, `云`/`雲`; one-to-many cases like `发` ↔ `發`/`髮`, `里` ↔ `裡`/`裏`,
  `后` ↔ `后`/`後`.
- Direction: one way, a Simplified query matches a Traditional name (mainland users type Simplified;
  their IME outputs Simplified). The reverse is harmless but rarely needed.
- How often: rare for a mainland user. Almost all apps they install have Simplified labels. Traditional
  names appear for apps from Hong Kong/Taiwan or games distributed there (`臉書`-style names are not
  what mainland users see; they see `Facebook`), and for apps whose Simplified translation is missing
  and that fall back to `zh-rTW`.
- Examples: a Hong Kong bank app such as `中銀香港` / `BOCHK`, Taiwan-distributed games, `八達通`
  (Octopus). Mainland users who travel or live in Guangdong/Hong Kong see a few of these.
- Inclusion: **nice to have**. If pinyin matching is added and its reading table covers Traditional
  characters (ICU `Han-Latin` does), a pinyin query finds Traditional names anyway, which covers most
  of the need. A Han-to-Han Simplified/Traditional table is not needed for zh-CN.

### 4. Chinese numerals and Arabic digits

- Characters: `一二三四五六七八九十` / `〇` (U+3007) / `零` against `0`–`9`.
- Direction: would be one way (digit query → Chinese numeral), but see inclusion.
- How often: rare in app names in a way that matters. Names with numbers use Arabic digits
  (`360手机卫士`, `58同城`, `铁路12306`, `115`); names with Chinese numerals use them as words
  (`三国志`, `一点资讯`, `十点读书`), and nobody types `3国志` for them. With pinyin, `sgz` finds
  `三国志` anyway.
- Inclusion: **not needed**.
- Already handled: circled and parenthesized numbers (`①`, `㈠`) and full-width digits are folded
  by NFKC.

### 5. Intermediate IME state (composing text)

- What happens: while composing, the pinyin (`weixin`, `wei'xin` with U+0027 as the syllable
  separator, or the 9-key digits/letter groups) is either shown only in the IME's own strip, or set as
  underlined composing text in the field, depending on the IME. When it is in the field, the launcher
  sees Latin letters (sometimes with `'` or spaces) on every keystroke, then the committed Han text
  replaces them.
- Direction: one way (composing Latin → Han name).
- Inclusion: **nice to have**, and only as a side effect of pattern 1: if pinyin matching ignores
  `'` (U+0027) and spaces between syllables in the query, composing text that reaches the field gives
  useful results while the user is still typing. Nothing extra is needed beyond that.

## Effects of the planned decomposition

none

- CJK Unified Ideographs have no canonical decompositions (checked with Python's `unicodedata` over
  U+3400–U+9FFF: zero characters change under NFD). CJK Compatibility Ideographs (U+F900–U+FAFF) and
  Kangxi radicals (U+2F00–U+2FDF) are already folded to unified ideographs by the existing NFKC step.
- The only decomposable letters a Chinese user meets are pinyin with tone marks (`ā á ǎ à`, `ü ǘ ǚ ǜ`),
  which appear in a few dictionary or learning app names. Under the plan, `u` finds `ü` and `a` finds
  `ǎ`. That is the desired behavior: nobody types tone marks on a phone.

## Notes

- Pattern 1 is by far the most important item for zh-CN; the others are small. Without pinyin search,
  I would expect most Chinese users to find the launcher's search slower than the icons.
- Input mode: the search field uses `TYPE_CLASS_TEXT | TYPE_TEXT_FLAG_NO_SUGGESTIONS`, so Chinese IMEs
  open in Chinese mode and the user has to switch to English (中/英 key, or Shift on Sogou/Baidu) to
  type `wx` directly. Chinese users are used to this from other launchers and the dialer. I am not sure
  whether it is better to keep it this way (users can still type Han characters) or to hint English
  mode; I would keep the current input type.
- I am not certain how each IME exposes composing pinyin to the editor. My understanding is that Sogou,
  Baidu and iFlytek keep the pinyin in their own strip by default (the field stays empty until a
  candidate is chosen), and Gboard's Pinyin keyboard behaves similarly; some IMEs or settings put it
  in the field. This should be checked on a device before relying on pattern 5.
- I am not sure how well ICU's `Han-Latin` handles polyphones in context; I believe it picks one
  reading per character, so `银行` may come out as `yinxing`. That is why I suggest accepting all
  readings rather than trusting one.
- Fuzzy pinyin (模糊音: `z`/`zh`, `c`/`ch`, `s`/`sh`, `n`/`l`, `an`/`ang`, `en`/`eng`, `in`/`ing`) is
  a common IME option for speakers of southern dialects, but for app search initials already cover most
  of the need. Not needed.
- Shuangpin (双拼) and Wubi (五笔) codes as queries: niche, not needed. Those users commit Han
  characters, which the current matching already handles.
- Users also often register aliases for apps (`B站` for `哔哩哔哩`, `红书` for `小红书`); the existing
  user-registered search strings cover this.
- Punctuation like the middle dot (`·` U+00B7 vs `・` U+30FB vs `•` U+2022) appears in a few names
  (`腾讯视频·...`-style titles), but users do not type it in a search. Not needed.
