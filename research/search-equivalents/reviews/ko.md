# Review: Korean (ko)

Reviewed `koSyllablesBeingTyped` in `app/src/test/java/com/malt03/caretlauncher/search/SearchTextTest.kt`. No other rows are marked ko.

## Verdict

ok

Every existing row gives what a Korean user wants. All Hangul in the rows is precomposed syllables (U+AC00..U+D7A3) or compatibility jamo (U+3131..U+318E), which is what Gboard and Samsung Keyboard put in the field (checked with `unicodedata`). The rows are realistic states of 2-beolsik typing:

- «캌» and «카캉» on the way to «카카오톡»
- «닭» on the way to «달걀» (ㄷㅏㄹㄱ is shown as «닭» before ㅑ arrives)
- «앉» on the way to «안주»

The rows below are additions. They cover typing states the current rows miss, and they guard against Hangul being caught by the general mark rule.

## Changes

none

Optional: «와이파이» in `("오" to "와이파이")` is a real word but not an app label. A real app such as `("오" to "왓챠") gives PREFIX` (Watcha) would be closer to real use. The rule being tested is the same, so this change isn't needed.

## Additions

States a user really passes through while typing a real app name:

- `("다" to "당근") gives PREFIX`: the first syllable before its final consonant. «당근» is the Daangn market app.
- `("당ㄱ" to "당근") gives PREFIX`: ㅇ+ㄱ cannot form a final cluster, so the keyboard shows a lone «ㄱ» after a finished syllable. The current rows have a lone jamo only as the whole query, never after a syllable. NFKC gives U+B2F9 U+1100 here: a finished syllable followed by a lone initial jamo.
- `("당그" to "당근") gives PREFIX`: the next syllable before its final consonant.
- `("멜ㄹ" to "멜론") gives PREFIX` and `("멜로" to "멜론") gives PREFIX`: the same two states with ㄹㄹ, which is not a cluster either. «멜론» is the Melon music app.
- `("배달으" to "배달의민족") gives PREFIX`: ㅢ is typed ㅡ, ㅣ, so «으» shows before «의». «배달의민족» is a top food-delivery app.
- `("네이버 우" to "네이버 웹툰") gives PREFIX`: ㅞ is typed ㅜ, ㅔ, after a space. The space is kept on both sides, and the syllable after the space is a match start.
- `("민ㅈ" to "배달의민족") gives PARTIAL`: a lone jamo after a syllable, in a partial match.

Hangul next to Latin letters (common in Korean app names):

- `("kb스" to "KB스타뱅킹") gives PREFIX`
- `("kbㅅ" to "KB스타뱅킹") gives PREFIX`: the user types «kb», switches to Korean, and the field shows a lone «ㅅ».
- `("ㅅ" to "KB스타뱅킹") gives PARTIAL`: a syllable right after Latin letters is a match start.

Compound vowels in both directions:

- `("고" to "과일") gives PREFIX`: ㅘ = ㅗ ㅏ.
- `("괴" to "과일") gives null`: ㅗㅣ is not a prefix of ㅗㅏ.

Guards that Hangul is compared by keys and not by the general mark rule. Java's NFD splits «강» into ᄀ ᅡ ᆼ. If the vowel and final jamo were treated as marks that can be left out "at any position", these rows would wrongly match:

- `("가방" to "강방") gives null`: the query's «가» is not a finished «강». Only the last syllable of the query may run on into the name.
- `("가게" to "각에") gives null`: ㄱㅏㄱㅔ is not a prefix of ㄱㅏㄱㅇㅔ, because ㅇ is a real key.

Decisions the brief already makes ("not handled now"), recorded as rows:

- `("ㅋㅋ" to "카카오톡") gives null`: initial-consonant search (초성 검색) is not handled. Users would like PREFIX here, so change this row if that search is added later. Two lone consonants are what Gboard shows for ㅋ, ㅋ.
- `("ㄱ" to "까치") gives null`: ㄲ is its own key (Shift+ㄱ) on 2-beolsik, so «ㄲ» never passes through «ㄱ» while typing, and it is a separate letter of the alphabet.

## Notes

- NFKC composes a lone initial and a lone vowel into a syllable: «ㄱㅏ» (U+3131 U+314F) becomes «가» (U+AC00). Neither Gboard nor Samsung Keyboard produces two lone jamo like that, so this doesn't matter in practice. Comparing by keys gives the same result anyway.
- A lone compound final such as «ㄳ» turns into a final jamo (U+11AA) under NFKC, but a lone «ㄱ» turns into an initial jamo (U+1100). The implementation has to treat both as the same keys (ㄳ = ㄱ, ㅅ). No row tests a lone «ㄳ» because a 2-beolsik user rarely sees one in a query. I'm not sure whether Samsung Keyboard shows ㄱ, ㅅ typed without a vowel as «ㄳ» or «ㄱㅅ».
- For `("ㄱ" to "까치") gives null`, I'm fairly but not fully sure. Some initial-consonant searches let «ㄱ» find «ㄲ», but for this rule (keys typed) null is right.
- The app labels («당근», «멜론», «배달의민족», «네이버 웹툰», «KB스타뱅킹») are from memory. The exact label and spacing may differ by app version.
- The 천지인 layout's in-between states («기» on the way to «가») are still not covered. That matches my earlier answer: each state lasts one tap.
