# Thai

## Patterns

### 1. Tone marks, mai taikhu and thanthakhat left out of the query

- Characters (all combining marks typed as separate keys, none of them produced by decomposition):
  - U+0E48 MAI EK `่`, U+0E49 MAI THO `้`, U+0E4A MAI TRI `๊`, U+0E4B MAI CHATTAWA `๋` (tone marks)
  - U+0E47 MAITAIKHU `็` (vowel shortener)
  - U+0E4C THANTHAKHAT `์` (silent-letter mark, "karan")
- Direction: one-way. A query without the mark matches a name with it (`ไลน` → `ไลน์`, `เฟซบุก` → `เฟซบุ๊ก`, `ชอป` → `ช็อป`). A query with the mark matches only the same mark (`ข่าว` must not match `ขาว`).
- How often: the main use is loanwords and brand names, whose Thai spelling is unsettled and where people genuinely do not know whether a tone mark or karan is there: `เฟซบุ๊ก` / `เฟสบุ๊ค` / `เฟซบุก`, `ไลน์` / `ไลน`, `ช้อปปี้` / `ช็อปปี้`, `อีเมล` / `อีเมล์`, `แอป` / `แอ๊ป`, `ยูทูบ` / `ยูทู้บ`. In native Thai words people normally type tone marks correctly, but they are also skipped sometimes when typing fast. Since prefix and partial matching already help (`กล` finds `กล้อง`), the problem only shows when the user types past the mark.
- Examples of real labels: `กล้อง` (Camera), `โทรศัพท์` (Phone), `นาฬิกา`, `ไลน์` / `LINE`, `ช้อปปี้` (Shopee's Thai name), `เป๋าตัง` (Krungthai's Pao Tang), `ทางรัฐ`, `ลาซาด้า`, `แกร็บ`.
- Need: nice to have. It is the Thai counterpart of "type `e` to find `è`", and the one-way rule keeps a marked query precise. It must not be extended to the vowel signs (`ั ิ ี ึ ื ุ ู`, `ำ`), which change the vowel and are never "optional" to a Thai reader (`กิน` and `กน` are different words, and nobody leaves the vowel out).

### 2. Order of an upper vowel and a tone mark

- Characters: an above vowel U+0E31 `ั`, U+0E34–U+0E37 `ิ ี ึ ื`, or U+0E47 `็`, combined with a tone mark U+0E48–U+0E4B or U+0E4C `์` on the same consonant.
- The correct encoding is consonant, then vowel, then tone mark (`กี่` = ก U+0E35 U+0E48). Typing the tone mark first (`ก่ี` = ก U+0E48 U+0E35) renders the same or nearly the same in many fonts, so the mistake is invisible. The above vowels have canonical combining class 0, so NFKC does not reorder them (the below vowels `ุ ู`, class 103, are already reordered before the tone marks, class 107, by NFKC).
- Direction: both directions (reorder to vowel-then-tone before comparing).
- How often: rare in app names (they come from translators and are usually correct). It happens in user input, mostly with third-party keyboards; Gboard's Thai layout generally lets you type it in either order. Search strings that users register themselves could contain it.
- Examples: `ที่` vs `ท่ี`, `ชื่อ` vs `ช่ือ`, `ปั๊ม` vs `ป๊ัม`.
- Need: nice to have (low priority).

### 3. SARA AE `แ` vs two SARA E `เเ`

- Characters: U+0E41 SARA AE `แ` vs U+0E40 U+0E40 `เเ`.
- They look identical. Typing `เ` twice is an old habit (and a common mistake in text from the web or from people who do not know where `แ` is on the layout).
- Direction: both directions.
- How often: rare on a phone (Gboard has a dedicated `แ` key), but it does appear in copied text and occasionally in app names from small developers.
- Examples: `แผนที่` (Maps) vs `เเผนที่`, `แกลเลอรี่` (Gallery) vs `เเกลเลอรี่`, `แอป` vs `เเอป`.
- Need: nice to have (low priority).

### 4. Thai digits vs ASCII digits

- Characters: U+0E50–U+0E59 `๐ ๑ ๒ ๓ ๔ ๕ ๖ ๗ ๘ ๙` vs U+0030–U+0039 `0`–`9`. NFKC does not map them.
- Direction: both directions (in practice the query is ASCII, because that is what the keyboard's number row gives; Thai digits are on a secondary layer).
- How often: rare. Thai digits are used in government documents and some formal contexts, but almost never in app labels. They might appear in a user-registered search string or in a name like a TV channel (`ช่อง ๓`).
- Need: nice to have (low priority).

### 5. Not needed

- SARA AM `ำ` (U+0E33) vs NIKHAHIT + SARA AA `ํา` (U+0E4D U+0E32): already unified by NFKC (U+0E33 has a compatibility decomposition to these two). The legacy spelling with the tone mark between them, `นํ้า` (น U+0E4D U+0E49 U+0E32) for `น้ำ`, is very rare today. Not needed.
- LAKKHANGYAO `ๅ` (U+0E45) vs SARA AA `า` (U+0E32), obsolete `ฃ`/`ข` and `ฅ`/`ค`, `ฤ`/`รึ`: look-alike or historical, but they do not occur in app names. Not needed.
- Positional forms: Thai has none in Unicode (the shapes of `ญ` and `ฐ` with a below vowel are font-level). Not needed.
- Keyboard intermediate state: none. Every key on a Thai keyboard commits one final character, and Thai is stored in visual order (leading vowels `เ แ โ ใ ไ` come first), so every partially typed query is a real prefix of the name (`เ` → `เพ` → `เพล` → `เพลง`).
- Second script: Thai is written only in Thai script. Romanized Thai (`kamera`, `nalika`) is not used to search for Thai names.

## Effects of the planned decomposition

none

No character in the Thai block (U+0E00–U+0E7F) has a canonical decomposition, so NFD changes nothing in Thai text, and Thai vowel signs and tone marks stay ordinary characters, as the plan says.

## Notes

- The plan only relaxes marks "split off by canonical decomposition". If the implementation instead relaxes every combining mark (General Category Mn), all Thai vowel signs and tone marks would become skippable, and `กน` would match `กิน`. That would be harmful for vowels. Similarly, U+0E4D NIKHAHIT appears in normalized text only because NFKC splits `ำ`; if it became skippable, `ทา` would match `ทำ`, which is wrong. Please make sure the relaxation is tied to canonical decomposition, not to the character category. Pattern 1 above, if adopted, should be an explicit list of Thai marks (`่ ้ ๊ ๋ ็ ์`), not "all Mn".
- I am unsure how strongly to rate pattern 1. Thai users do not have a convention of omitting tone marks the way Spanish users omit accents, but the spelling of loanwords is genuinely unstable (official Royal Institute spellings like `เฟซบุ๊ก`, `อีเมล` differ from popular ones like `เฟสบุ๊ค`, `อีเมล์`), and the tone mark is often the part people are unsure about. Since a launcher has few candidates, an extra hit costs little.
- Many loanword variants differ in consonants, not marks (`ซ`/`ส` in `เฟซ`/`เฟส`, `ก`/`ค` in `บุ๊ก`/`บุ๊ค`, `ป`/`พ` in `แอป`/`แอพ`). These are spelling variants, not character equivalences, and should not be merged; a user-registered search string is the right tool.
- The biggest practical Thai annoyance is typing with the wrong layout active (`line` typed with the Thai Kedmanee layout active gives `สรืำ`; `asdf` gives `ฟหกด`). On a touch keyboard the visible letters make this less common than on a PC, and fixing it would mean mapping keyboard layouts, which is outside character equivalence. I mention it only for completeness.
- Many Thai users run their phones in Thai but most third-party app names stay in English (`LINE`, `Facebook`, `Shopee`), so they switch to the English layout to search them. Thai matters mostly for system apps (`การตั้งค่า`, `กล้อง`, `รูปภาพ`, `ปฏิทิน`, `เครื่องคิดเลข`, `ข้อความ`) and Thai-only apps (`เป๋าตัง`, `ทางรัฐ`, `หมอพร้อม`).
