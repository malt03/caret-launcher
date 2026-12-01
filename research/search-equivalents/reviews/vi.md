# Review: Vietnamese (vi)

## Verdict

ok

All expected results in `aQuerysMarksNeedOnlyBeAmongTheTexts` and in the Vietnamese rows of `hrBsSrViStrokeD` are what a Vietnamese user wants. The rules give no bad result for Vietnamese. The additions below are worth having, but none of the current rows is wrong.

Checked code points: every Vietnamese letter in these rows is precomposed and correct. «ệ» is U+1EC7 (NFD e + U+0323 + U+0302), «ê» is U+00EA, «ẹ» is U+1EB9, «ế» is U+1EBF (NFD e + U+0302 + U+0301), «ạ» is U+1EA1, «đ»/«Đ» are U+0111/U+0110. «Điện thoại» (Phone) is the real system app label. «Tiếng Việt» works as a name (it is part of names such as «Từ điển Tiếng Việt» and «Bàn phím Tiếng Việt»).

## Changes

none

## Additions

For `aQuerysMarksNeedOnlyBeAmongTheTexts` (a letter with two marks):

- `("tié" to "Tiếng Việt") gives PREFIX`: with Telex the user can type the tone before the vowel mark («t i e s e n g»), so the query goes through «tié» before «tiế». «é» is e + U+0301 and «ế» is e + U+0302 + U+0301, so «é» is not a leading part of the name's marks. This is the subset rule's other case (two ccc-230 marks, not the dot below), and it does not appear in the tests yet.
- `("dă" to "Đặt lịch") gives PREFIX`: «ặ» is a + U+0323 + U+0306, so the query «ă» depends on the subset rule. Together with d → đ, this is a common in-between state.
- `("â" to "ặ") gives null`: «ă» and «â» are different letters. A query with the circumflex must not find a letter with the breve. Similarly `("ơ" to "ô") gives null`.
- `("tư" to "Từ điển") gives PREFIX` and `("tu" to "Từ điển") gives PREFIX`: the horn (U+031B, ccc 216) together with a tone. Both should already pass; they cover «ư»/«ơ», which are as frequent as «ê».

For `hrBsSrViStrokeD`:

- `("d" to "Đồng hồ") gives PREFIX`: what is typed after the first key of Telex «dd» or VNI «d9». The search should already show the «Đ…» apps at this point.
- `("điện thoại" to "Điện thoại") gives EXACT`: the fully typed name is exact. «đ» in the query equals «Đ» in the name after lowercasing, and nothing is left out.
- `("dong ho" to "Đồng hồ") gives PREFIX`: a second common app (Clock), searched without diacritics.

Documenting a case that isn't handled yet (optional, like the `artı`/`ARTI` row):

- `("hoa" to "Hoà Bình") gives PREFIX` and `("hòa" to "Hoà Bình") gives null // tone-mark position; not handled`: the unmarked query already finds both spellings. The marked query with the other tone placement does not.

## Notes

- Tone-mark position («hòa»/«hoà», «khỏe»/«khoẻ», «thủy»/«thuỷ») is the main Vietnamese gap that remains. As I said in my answer, I would rate it "must" for users who type full Vietnamese, because the keyboard setting decides the placement, not the user. It only affects queries that include the tone mark on these vowel pairs, though. Users who type without diacritics, or who stop before the tone, still find the app. So leaving it for later is acceptable.
- The «i»/«y» variation («Quản lý»/«Quản lí») is also not handled. That is fine, since it was "nice to have".
- The reverse direction (a marked query finding an unmarked name) matters little for Vietnamese. Vietnamese app names on Android almost always carry full diacritics, and names without them are usually brand names in ASCII (e.g. «Vietcombank», «Zalo»), which users type in ASCII anyway.
- I did not run the tests. This review only checks the expected results.
