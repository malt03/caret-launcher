# Vietnamese (Tiếng Việt)

## Patterns

### 1. «đ» / «Đ» typed as «d»

- Characters: «đ» U+0111 (LATIN SMALL LETTER D WITH STROKE), «Đ» U+0110 (capital; lowercasing already maps it to U+0111), against plain «d» U+0064. U+0111 has no canonical decomposition, so the planned rule leaves it different from «d».
- Direction: one way, «d» in the query finds «đ» in the name. «đ» in the query must not find plain «d» (it is a different letter and a different sound: «Đà Nẵng» vs. «Da»).
- How often: very common, and the most important gap for Vietnamese.
  - Vietnamese users very often search "without diacritics" (không dấu): «dien thoai», «dong ho». Every other letter of such a query is covered by the planned decomposition («e» finds «ệ», «o» finds «ồ»), so «đ» would be the only letter that breaks it. The user would see «ien thoai» work but «dien thoai» fail, which feels like a bug.
  - It is also the intermediate state while typing. With Telex (the default Vietnamese input on Gboard and Laban Key) «đ» is typed as «d» + «d»; with VNI as «d» + «9». After the first key the query is «d», and only after the second key it becomes «đ». In an as-you-type search that intermediate «d» should already show the «Đ…» apps.
- Examples: system apps «Điện thoại» (Phone), «Đồng hồ» (Clock), «Đo» / «Đo lường» (Measure), «Định vị», store and service apps such as «Điện Máy Xanh», «Đọc truyện», «Sổ sức khỏe điện tử», «Hóa đơn điện tử», «Đặt xe», «Đi chợ».
- Need: must

Implementation note: mapping U+0111 to «d» + a private "stroke" mark (handled like the marks from decomposition, i.e. relaxed one way) gives exactly the wanted behaviour. U+00D0 «Ð» (Icelandic eth, sometimes used by mistake for «Đ» because it looks identical) and U+0189 «Ɖ» (African D) could be treated the same way, but I have never seen them in Vietnamese app names (not needed).

### 2. Tone mark position in «oa», «oe», «uy» (old style vs. new style)

- Characters: the five tone marks U+0300 (huyền), U+0301 (sắc), U+0303 (ngã), U+0309 (hỏi), U+0323 (nặng), placed either on the first or the second vowel of «oa», «oe», «uy» when the syllable has no final consonant:
  - «hòa» (h o U+0300 a) vs. «hoà» (h o a U+0300)
  - «khỏe» (o U+0309 e) vs. «khoẻ» (o e U+0309)
  - «thủy» (u U+0309 y) vs. «thuỷ» (u y U+0309)
  - «hóa» / «hoá», «lòe» / «loè», «túy» / «tuý», «ủy» / «uỷ»
- Direction: both ways. Both placements are accepted spellings of the same word ("old style" òa, úy and "new style" oà, uý). The planned rule makes the unaccented query («hoa», «khoe», «thuy») find both, but as soon as the user types the tone, «hòa» does not find «hoà» and «khỏe» does not find «khoẻ», because the mark sits on a different base letter.
- How often: common. The user does not choose the placement deliberately: the keyboard does. Laban Key, Unikey, EVKey and other input methods have a setting for it (e.g. "Đặt dấu oà, uý thay vì òa, úy"), and different keyboards, operating systems and translators use different defaults. App names and Google / Samsung system translations are inconsistent too (both «Sức khỏe» and «Sức khoẻ» are common). The user cannot easily see or control why one spelling fails.
- Examples: «Sổ sức khỏe điện tử» / «Sổ sức khoẻ điện tử», «Hóa đơn điện tử» / «Hoá đơn», «Khóa học» / «Khoá học», «Thủy văn» / «Thuỷ văn», «Ủy ban» / «Uỷ ban», «Hòa Bình», «Khánh Hòa» / «Khánh Hoà», «Thúy» (a common given name in contacts-like apps and in user-registered search texts).
- Need: must (only for queries that include a tone mark, but those are exactly the users who type full Vietnamese).

Implementation note: normalize both sides to one placement before comparing. Within a syllable (a run of letters), if the vowel sequence is «o»+«a», «o»+«e» or «u»+«y», it is not followed by another letter (no final consonant), and the «u» is not part of «qu» («quý», «quá» are always written with the tone on the second vowel), move a tone mark U+0300/0301/0303/0309/0323 from the first vowel to the second (or always to the first; either direction works as long as both sides use the same one). With a final consonant the tone is always on the second vowel («hoàn», «tuyết», «hoạch»), so there is nothing to do there.

### 3. «i» / «y» at the end of a syllable (spelling variation)

- Characters: «i» U+0069 and «y» U+0079 (with tones: «í» U+00ED / «ý» U+00FD, «ì» U+00EC / «ỳ» U+1EF3, «ỉ» U+1EC9 / «ỷ» U+1EF7, «ĩ» U+0129 / «ỹ» U+1EF9, «ị» U+1ECB / «ỵ» U+1EF5) when they are the only vowel after a consonant at the end of a syllable.
- Direction: both ways. «kỹ» and «kĩ», «lý» and «lí», «Mỹ» and «Mĩ», «sĩ» and «sỹ» are the same word; school textbooks use «i», while most people, newspapers and brands use «y» in many of these words.
- How often: moderate. It only affects some words, but some of them are frequent in app names.
- Examples: «Kỹ năng» / «Kĩ năng», «Lý thuyết lái xe» / «Lí thuyết», «Bác sĩ» / «Bác sỹ» (health and booking apps), «Mỹ phẩm» / «Mĩ phẩm» (shopping), «Quản lý» / «Quản lí» (many management apps: «Quản lý chi tiêu», «Quản lý bán hàng»).
- Need: nice to have. The user usually finds the app with the first syllable alone («quan», «bac»), so the failure only shows when the user types the whole word.

Implementation note: do not make «i» and «y» equal everywhere. «y» as its own syllable («y tế», «ý kiến»), «y» after «u» («tuy», «quy», «khuya») and «i» in other vowel clusters («mai», «tuổi») are not interchangeable. Restrict it to a single «i»/«y» directly after a consonant (b c d đ g h k l m n p r s t v x, but not after «qu» or as part of «gi») at the end of the syllable.

### 4. Typing states that are already covered (for reference)

- Telex / VNI intermediate states other than «đ» are covered by the planned decomposition, as long as the marks are compared as a set (see the note in "Effects" below): «a» → «â» (Telex «aa», VNI «a6»), «a» → «ă» («aw» / «a8»), «o» → «ô» / «ơ», «u» → «ư» («uw», or a bare «w» on Gboard), «e» → «ê»; then the tone key adds a second mark.
- Precomposed vs. combining tone marks (text from Windows-1258 / VNI-era tools stores «ê» + U+0301 instead of «ế»): already unified by NFKC.
- Vietnamese uses only ASCII digits, and has no second script in current use (Chữ Nôm / Hán characters do not appear in app names), no final forms, and no simplified/traditional split: none.

## Effects of the planned decomposition

None that is annoying. Vietnamese treats «ă», «â», «ê», «ô», «ơ», «ư» and «đ» as separate letters of the alphabet, but searching without diacritics is the normal habit (Google search, contacts, Zalo, shopping apps all match «dien thoai» to «Điện thoại»), so «a» finding «ă»/«â» and «o» finding «ô»/«ơ» is exactly what users expect. The one-way rule is also right: a user who typed «ơ» does not want «o».

One technical point that would make the decomposition miss matches (not wrong matches): Vietnamese has many letters with two marks (a vowel mark plus a tone), and canonical ordering does not keep the order in which they are typed:

- «ệ» U+1EC7 = «e» + U+0323 (dot below, ccc 220) + U+0302 (circumflex, ccc 230), while the query «ê» = «e» + U+0302. The same for «ậ» (a + U+0323 + U+0302), «ặ» (a + U+0323 + U+0306), «ộ» (o + U+0323 + U+0302).
- Telex lets the user type the tone before the vowel mark: «e», «s», «e» goes «é» → «ế». The query «é» = «e» + U+0301 and «ế» = «e» + U+0302 + U+0301.

If the rule is implemented as "the query's marks must be a prefix of the name's marks", the intermediate queries «diê» (toward «điện»), «nă» (toward «nặng»), «tié» (toward «tiếng») would fail even though they are on the way to the right word. The rule should be "the marks on the query letter are a subset of the marks on the name letter, in any order" (the brief's "position-independent" may already mean this). With that, all intermediate states of Telex and VNI typing match.

## Notes

- I am not sure which tone placement Gboard's Vietnamese keyboard uses by default, or whether it is configurable; I know the setting exists in Laban Key, Unikey and EVKey. Either way, app names use both styles, so pattern 2 is needed regardless of the keyboard.
- Pattern 2 during typing: with Telex the keyboard may move the tone mark when the next vowel is typed («hof» → «hò», then «a» → «hoà» on a new-style keyboard). An intermediate query «hò» would not prefix-match a name normalized to «hoà». This is a short, transient state and probably not worth handling.
- Some users type syllables without spaces («dienthoai» for «Điện thoại») or search by initials («dt»). These are not character equivalences and are not Vietnamese-specific, so I did not list them; in a launcher the first syllable usually finds the app anyway.
- Common misspellings such as tone on the «u» of «qu» («qủa» for «quả») or dialect confusions («d» / «gi» / «r», «s» / «x», «ch» / «tr») are spelling errors, not variants, and should not be normalized.
- The «i» / «y» rule (pattern 3) has exceptions that depend on the word (e.g. «tuy» vs. «tui», «quy» vs. «qui» where the old spelling «qui» is still seen), so a simple rule will occasionally make two different words equal. Because it only adds results, the cost is low.
