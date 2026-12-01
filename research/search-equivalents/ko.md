# Korean (한국어)

## Patterns

### 1. Syllables still being composed by the keyboard (must)

- **Characters**: Hangul syllables U+AC00..U+D7A3, and the lone jamo the keyboard shows before a syllable is complete: Hangul compatibility jamo U+3131..U+318E (for example «ㅋ» U+314B). NFKC turns the lone ones into conjoining jamo (U+1100..U+11FF; «ㅋ» becomes U+110F), which never appear in a normalized app name, because names keep their precomposed syllables.
- **Direction**: one way, query to target. An unfinished last syllable in the query should find a finished syllable (or syllables) in the target. The target is always complete text and needs no loosening.
- **How often**: on nearly every keystroke of every Korean search. With the standard 2-beolsik (두벌식) layout in Gboard or Samsung Keyboard, the field holds the composing syllable as ordinary text, and it changes shape as you type. Taking «카카오톡» as the target, the field holds, key by key:

  | keys so far | field | matches now? |
  |---|---|---|
  | ㅋ | ㅋ | no |
  | ㅋㅏ | 카 | yes |
  | ㅋㅏㅋ | 캌 (ㅋ is taken as the final consonant) | no |
  | ㅋㅏㅋㅏ | 카카 (ㅋ moves to the next syllable) | yes |
  | ...ㅇ | 카캉 | no |
  | ...ㅗ | 카카오 | yes |
  | ...ㅌ | 카카옽 | no |
  | ...ㅗ | 카카오토 | yes |
  | ...ㄱ | 카카오톡 | yes |

  So the results disappear on about every other key, and the first key never finds anything. Other cases:
  - «당근» (the Daangn market app): «다» does not find «당», and «당ㄱ» and «당그» do not find «당근». Only «당» and «당근» match.
  - «멜론» (Melon): «메», «멜ㄹ» and «멜로» all fail.
  - Compound vowels typed as two keys: «으» before «의» («배달의민족»), «우» / «웨» before «웹» («네이버 웹툰»), «고» before «과».
  - Compound final consonants typed as two keys: «달» before «닭», «안» before «앉». These are rare in app names.
- **Suggested rule**: compare Hangul as a sequence of keystrokes (jamo):
  - Split each syllable into initial, vowel and final (this is what NFD does for Hangul, but the final jamo has its own code points (U+11A8..), so map each final to the matching initial consonant: «ᆨ» U+11A8 to «ᄀ» U+1100, and so on).
  - Split compound vowels into the two keys that make them on 2-beolsik: ㅘ=ㅗㅏ, ㅙ=ㅗㅐ, ㅚ=ㅗㅣ, ㅝ=ㅜㅓ, ㅞ=ㅜㅔ, ㅟ=ㅜㅣ, ㅢ=ㅡㅣ. Keep ㅐ ㅔ ㅒ ㅖ as one key each.
  - Split compound finals: ㄳ=ㄱㅅ, ㄵ=ㄴㅈ, ㄶ=ㄴㅎ, ㄺ=ㄹㄱ, ㄻ=ㄹㅁ, ㄼ=ㄹㅂ, ㄽ=ㄹㅅ, ㄾ=ㄹㅌ, ㄿ=ㄹㅍ, ㅀ=ㄹㅎ, ㅄ=ㅂㅅ. Keep the double consonants ㄲ ㄸ ㅃ ㅆ ㅉ as one key each (Shift on 2-beolsik).
  - Map the compatibility jamo (U+3131..U+318E, which NFKC turns into either initial or final conjoining jamo) into the same set.
  - Then «ㅋ» = ㅋ, «캌» = ㅋㅏㅋ, «카카오톡» = ㅋㅏㅋㅏㅇㅗㅌㅗㄱ, and every state in the table above is a plain prefix of the target.
  - A match should start only at the start of a target syllable, so that a lone «ㄱ» does not find the final ㄱ of «박», and a lone «ㅏ» finds nothing in the middle of a syllable.
  - Exact match can stay as it is: an unfinished query is never equal to the whole name.
- **Must**. Without it, Korean search feels broken while you type, the same way Japanese would if 「か」 could not find 「カ」.

### 2. Searching by initial consonants (초성 검색) (nice to have)

- **Characters**: a query made only of lone consonants, for example «ㅋㅋㅇㅌ» (U+314B U+314B U+3147 U+314C) for «카카오톡», or «ㄴㅇㅂ» for «네이버».
- **Direction**: one way, initials in the query find the syllables in the target that start with them. The match should start at a syllable boundary, like pattern 1.
- **How often**: common habit. Korean users know it from contact search, Samsung's search, and many Korean apps, and they try it in any search box that has app or contact names. It is less needed than pattern 1, because typing one or two full syllables is usually enough to find an app.
- **Examples**: «ㅋㅋㅇㅌ» = 카카오톡, «ㅂㄷㅇㅁㅈ» = 배달의민족, «ㅅㅈ» = 설정, «ㄱㅅㄱ» = 계산기.
- **Nice to have**. Pattern 1 already covers the first initial («ㅋ» finds «카카오톡»). This extends it so that each lone consonant in the query can stand for a whole syllable. Users who want it for one app can also register «ㅋㅋㅇㅌ» as a search string today.

### 3. Spaces (띄어쓰기) inside names (nice to have)

- **Characters**: U+0020 SPACE.
- **Direction**: both ways. Ignore spaces on both sides.
- **How often**: frequent. Korean word spacing is unstable, and the same brand is written both with and without a space. Users usually type the name without the space.
- **Examples**: «네이버 지도» typed «네이버지도», «카카오 T» typed «카카오t», «신한 SOL뱅크» typed «신한sol», «네이버 웹툰» typed «네이버웹툰». The other way, «카카오맵» and «쿠팡이츠» are written without a space, but a user may type «카카오 맵» or «쿠팡 이츠».
- **Nice to have**. This is not a character equivalence, but it is the most common notation variant that blocks a partial match in Korean. Prefix matching on the first word already works, so it only fails when the user keeps typing past the space.

### 4. Korean typed on the Latin layout (한/영 mistake) (nice to have, low)

- **Characters**: Latin letters a-z that sit on the same keys as the 2-beolsik jamo (r=ㄱ, k=ㅏ, z=ㅋ, d=ㅇ, h=ㅗ, x=ㅌ, ...).
- **Direction**: one way, a Latin query finds a Hangul target through the 2-beolsik key positions («zkzkdhxhr» finds «카카오톡»).
- **How often**: very common on PCs (Naver and Google Korea fix it), less on phones, where switching languages is a visible key. It still happens after typing an English app name.
- **Nice to have, low**. Short Latin queries would find many unrelated Korean names («dk» = «아»), so it would have to rank below every real Latin match. It may not be worth the complexity.

### 5. Hangul vs. Latin brand names (not needed as a character rule)

- **Examples**: «YouTube» / «유튜브», «Netflix» / «넷플릭스», «Instagram» / «인스타그램», «Chrome» / «크롬», «TMAP» / «티맵».
- **Direction**: users want both ways, but this is transliteration of whole words, not a character mapping.
- **How often**: very frequent. Many global apps keep a Latin label on a Korean device, and Korean users often type the Hangul spelling.
- **Not needed** as a normalization rule. It belongs to user-registered search strings (or a future alias list), like kanji readings in Japanese.

### 6. ㅐ / ㅔ confusion and similar spelling slips (not needed)

- **Characters**: vowels ㅐ (U+1162) / ㅔ (U+1166), ㅙ / ㅚ / ㅞ, and common misspellings such as «메세지» for «메시지».
- **Direction**: would be both ways.
- **How often**: ㅐ and ㅔ sound the same for most speakers, so misspellings are common in free text, but app names are short, well known, and mostly typed by prefix.
- **Not needed**. Treating ㅐ = ㅔ as equal would merge many real words and is closer to fuzzy search than normalization.

### Not applicable to Korean

- **Hanja (한자)**: app names on Android are practically never written in Hanja. Not needed.
- **Position-dependent forms**: none in Hangul.
- **Digits**: Korean uses ASCII digits in names («11번가», «G마켓»). Native and Sino-Korean number words are not substitutes for digits in app names. Not needed.
- **Half-width Hangul** (U+FFA0..U+FFDC) and **enclosed Hangul** («㉠», «㈜»): NFKC already handles them.

## Effects of the planned decomposition

none

Korean has no diacritics, and the brief keeps Hangul syllables as ordinary characters, so nothing like Russian «й» happens. Two cautions for the implementation:

- `java.text.Normalizer` NFD does decompose Hangul syllables (algorithmically, «카» into U+110F U+1161). If the new code takes "the base character plus what NFD splits off" without excluding Hangul, the vowel and final jamo would become "marks". The result would be close to pattern 1 and mostly harmless: «ㄱ» would find «가», and «가» would find «각». But it is not the same rule: «캌» would still not find «카카오», the final jamo would not line up with initials, and because the brief says marks match regardless of position, «가방» would also find «강방». Better to exclude U+AC00..U+D7A3 from the mark rule and implement pattern 1 on purpose.
- NFKC turns a lone «ㄱ» into the initial jamo U+1100, but a lone «ㄳ» into the final jamo U+11AA (there is no initial form). A query of lone jamo can also be composed back into a syllable by the composition step of NFKC. Code that handles Hangul should accept compatibility, initial and final jamo for the same consonant.

## Notes

- I am confident about the 2-beolsik composing sequence above. Gboard and Samsung Keyboard both put the composing syllable in the field, and a `TextWatcher` sees it, so the launcher gets those states. I have not checked on a device that Caret Launcher receives every intermediate state (for example whether «캌» really reaches the search before «카카»).
- The 천지인 (Cheonjiin) layout, common on Samsung Keyboard and also in Gboard, has other intermediate states: vowels are built from «ㅣ», «ㆍ» (U+318D) and «ㅡ», so «기» appears on the way to «가», and «ㄱㆍ» on the way to «거». Consonants cycle on one key (ㄱ, ㅋ, ㄲ). Pattern 1 does not cover these. Each one lasts a single tap, so I would not handle them, but a 천지인 user will still see the list change for one tap. I am not sure exactly which character each keyboard uses for the dot (U+318D, U+119E or U+00B7).
- For pattern 2, I am not sure whether Gboard shows two lone consonants typed in a row («ㄱ», «ㅅ») as «ㄱㅅ» or combines them into «ㄳ». Samsung Keyboard may combine them. If initial-consonant search is added, split «ㄳ»-type clusters into two initials in the query.
- App names in the examples («카카오톡», «배달의민족», «당근», «멜론», «네이버 지도», «카카오 T», «신한 SOL뱅크», «네이버 웹툰», «11번가», «G마켓», «설정», «계산기») are well-known Korean apps or Korean system labels. The exact launcher label (especially the spacing) may differ by version.
- Pattern 3 (spaces) and pattern 5 (Latin brand names) are not about characters, so they may be outside what this question covers. I included them because they are what Korean users run into most after pattern 1.
