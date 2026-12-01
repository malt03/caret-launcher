# Lao (lo)

Answered from the point of view of a native Lao-speaking Android user. Lao is written in the Lao script (U+0E80–U+0EFF). It has no spaces between words and no case. Vowels and tone marks are separate characters typed one by one, as in Thai.

Before answering I checked the Lao strings in this repository (`app/src/main/res/values-lo/strings.xml` and `third_party/launcher3/**/values-lo/*.xml`, which come from Google's own translations). Three of the patterns below show up there, so Google's own Lao UI text has them too.

## Patterns

### 1. Zero-width space (U+200B) between words — must

- **Characters:** ZERO WIDTH SPACE U+200B (and, more rarely, other invisible joiners such as ZWNJ U+200C, ZWJ U+200D, WORD JOINER U+2060, SOFT HYPHEN U+00AD).
- **What happens:** Lao has no spaces between words. Google's Lao translations, and many other Lao texts, put an invisible U+200B at each word boundary so that lines can wrap. Neither the user nor the keyboard ever types it. NFKC keeps it, so a label like "ເຄື່ອງ​ຄິດ​ເລກ" (stored as ເຄື່ອງ U+200B ຄິດ U+200B ເລກ) does not match the query "ເຄື່ອງຄິດ". Prefix matching fails right after the first word.
- **Evidence:** the Launcher3 Lao strings in this repo have 255 U+200B characters, e.g. "ແອັບຯ​ທີ່​ດາວ​ໂຫລດ​ແລ້ວ…". This app's own `values-lo/strings.xml` has one too: "ເອົາ​ອອກ" (Remove).
- **Direction:** both ways, in the sense that the character is simply removed from both the query and the target. Nothing is lost by removing it.
- **How common:** very common in Google- and Android-translated Lao labels. Whether it is in a particular app label depends on the translator, so it is unpredictable. That is exactly why it should be removed.
- **Examples:** system and Google app labels in Lao with more than one word, e.g. Calculator "ເຄື່ອງຄິດເລກ", Contacts "ລາຍຊື່ຜູ້ຕິດຕໍ່", Settings "ການຕັ້ງຄ່າ" (any of these may carry U+200B; see Notes). User-registered search strings copied from such labels would carry it too.
- **Need:** **must**. This also helps Thai, Khmer, Burmese and other languages written without spaces.

### 2. ຫຼ (with subscript lo) vs ຫລ (with full lo) — must

- **Characters:** LAO SEMIVOWEL SIGN LO ຼ U+0EBC vs LAO LETTER LO LOOT ລ U+0EA5, almost always after ຫ U+0EAB: ຫຼ (U+0EAB U+0EBC) vs ຫລ (U+0EAB U+0EA5).
- **What happens:** the standard spelling is ຫຼ (ຫຼາຍ "many", ຫຼັກ "main", ຫຼື "or", ຫຼິ້ນ "play", ເຫຼືອງ "yellow"). Very many people write ຫລ, out of habit, from older spelling, or because the ຼ key is harder to reach. Both are fully readable and mean the same thing. Neither NFKC nor NFD unifies them: ຼ has no decomposition.
- **Evidence:** Google's own Launcher3 Lao strings mix both. ຼ is used 37 times (ຫຼື, ຫຼຸດ, ໜ້າຈໍຫຼັກ, ຮູບພື້ນຫຼັງ), and the same set of files also writes "ດາວໂຫລດ" (download) with ຫລ.
- **Direction:** both ways. The name may use either spelling, and the user may type either. Treat ຼ U+0EBC and ລ U+0EA5 as the same (e.g. map ຼ → ລ on both sides). This is safe because ຫ is never a final consonant, so ຫ followed by ລ is always the cluster and never two syllables.
- **How common:** very common. It concerns some of the most frequent Lao words.
- **Examples:** "ດາວໂຫຼດ" / "ດາວໂຫລດ" (Downloads), "ໜ້າຈໍຫຼັກ" (home screen), "ຫຼວງພະບາງ" / "ຫລວງພະບາງ" in local apps (tourism, news, maps), and user search strings such as "ເກມຫຼິ້ນ".
- **Need:** **must**.

### 3. ໜ / ໝ vs ຫນ / ຫມ — already covered by NFKC (must keep)

- **Characters:** LAO HO NO ໜ U+0EDC vs ຫ U+0EAB + ນ U+0E99; LAO HO MO ໝ U+0EDD vs ຫ U+0EAB + ມ U+0EA1.
- **What happens:** both forms are in everyday use (ໜ້າ / ຫນ້າ "page, face", ໝາ / ຫມາ "dog", ໃໝ່ / ໃຫມ່ "new"). Both have compatibility decompositions, so the NFKC step already maps ໜ → ຫນ and ໝ → ຫມ on both sides. I checked: "ໜ້າ" becomes U+0EAB U+0E99 U+0EC9 U+0EB2.
- **Direction:** both ways (already the case).
- **How common:** very common. The Launcher3 Lao strings use ໜ 65 times, and this app's own strings use it ("ແອັບໜ້າຫຼັກ", "ແອັບໃດໜຶ່ງ").
- **Need:** **must**, and already satisfied. Keep NFKC as the first step and don't replace it with NFC.

### 4. ຳ vs ໍ + າ — already covered by NFKC (must keep)

- **Characters:** LAO VOWEL SIGN AM ຳ U+0EB3 vs LAO NIGGAHITA ໍ U+0ECD + LAO VOWEL SIGN AA າ U+0EB2.
- **What happens:** the two look identical. Keyboards normally produce U+0EB3, but many texts store the two-character form. This app's own `values-lo/strings.xml` uses only ໍ+າ ("ຄໍາສໍາຄັນ", 12 times), while the Launcher3 strings use only U+0EB3 (57 times). NFKC maps U+0EB3 → U+0ECD U+0EB2 on both sides, so they already match.
- **Direction:** both ways (already the case).
- **How common:** very common (ຳ is in ຄຳ, ນ້ຳ, ສຳຄັນ, ນຳໃຊ້, ທຳອິດ…).
- **Need:** **must**, and already satisfied, as long as NFKC stays.

### 5. ຣ vs ລ — nice to have

- **Characters:** LAO LETTER LO LING ຣ U+0EA3 vs LAO LETTER LO LOOT ລ U+0EA5.
- **What happens:** in modern Lao both are normally pronounced /l/. ຣ was cut back after 1975, but it is still used in many loanwords and some proper nouns, and the spelling varies from writer to writer: "ໂຮມສະກຣີນ" / "ໂຮມສະກລີນ" (home screen), "ແບັດເຕີຣີ" / "ແບັດເຕີລີ" (battery), "ໂປຣແກຣມ" / "ໂປລແກລມ" (program), "ອາເມຣິກາ" / "ອາເມລິກາ". Users who write the word the other way don't find it.
- **Evidence:** the Launcher3 Lao strings use ຣ 31 times, all in English loanwords (ສະກຣີນ, ແບັດເຕີຣີ).
- **Direction:** both ways. Either side may use either letter, and ordinary readers do not hear a difference.
- **How common:** common in loanwords, which are a large share of tech vocabulary. It is less common in actual app labels, because many Lao-market apps have Latin names (BCEL One, LDB, M-Money, U-Money, Lao Telecom, Unitel), but it does come up in Lao-script labels and in user-registered search strings.
- **Need:** **nice to have**. The cost is low: very few word pairs differ only by ຣ/ລ, and in search context such a clash would almost never matter.

### 6. ເເ (two E vowels) vs ແ — nice to have

- **Characters:** LAO VOWEL SIGN E ເ U+0EC0 twice vs LAO VOWEL SIGN EI ແ U+0EC1.
- **What happens:** ເເ and ແ look almost the same. Some people type two ເ instead of ແ, as is well known in Thai (เเ vs แ). This happens more in copied or hastily typed text than with a normal Lao keyboard, which has a direct key for ແ.
- **Direction:** both ways (fold ເເ → ແ on both sides). ເເ never occurs legitimately, so this is safe.
- **How common:** occasional.
- **Examples:** "ແອັບ" (app) and "ແຜນທີ່" (Maps) typed as "ເເອັບ" or "ເເຜນທີ່", or user-registered search strings pasted from social media.
- **Need:** **nice to have**.

### 7. Lao digits ໐–໙ vs ASCII digits 0–9 — nice to have (low)

- **Characters:** LAO DIGIT ZERO–NINE U+0ED0–U+0ED9 vs U+0030–U+0039. NFKC does not fold them.
- **What happens:** Lao digits appear in formal or traditional text (dates, government documents). In everyday typing and on phones people almost always use ASCII digits.
- **Direction:** both ways (map ໐–໙ to 0–9).
- **How common:** rare in app names.
- **Need:** **nice to have**, low priority.

### 8. Query without the cancellation mark ໌ — nice to have (low)

- **Characters:** LAO CANCELLATION MARK ໌ U+0ECC (marks a silent consonant in loanwords).
- **What happens:** ໌ is often left out when typing: "ໄຟລ໌" / "ໄຟລ", "ອີເມລ໌" / "ອີເມລ". Because it usually comes at the end of a word, prefix matching already works when the query stops at that word. It fails only when the query continues past it, e.g. "ໄຟລຂອງ…".
- **Direction:** one way. A query without ໌ should match a name with it. A query with ໌ should match only names with ໌. This is the same rule the planned decomposition uses for accents. ໌ is not produced by decomposition, though, so it would need explicit handling.
- **Examples:** Files "ໄຟລ໌", and loanword labels or search strings with a silent final consonant.
- **Need:** **nice to have**, low priority.

### Categories from the brief that do not apply (not needed)

- **Two scripts for one language:** Lao is written only in the Lao script. Informal romanized Lao ("sabaidee") exists in chat, and many Lao users can read Thai. Finding a Lao-script label by typing romanized Lao, or Thai, would be transliteration, not character equivalence. **Not needed.**
- **Positional or final forms:** none. Lao letters do not change shape by position.
- **Simplified / traditional:** none.
- **Intermediate keyboard states:** none. Lao keyboards (Gboard, Samsung, etc.) commit each character directly, with no composition stage.
- **Tone marks left out:** tone marks distinguish words (ໃກ້ "near" vs ໄກ "far"; ຂ້າ "kill" vs ຂ່າ "galangal" vs ຂາ "leg"). When people type a search query they normally type them. Ignoring them would cause more wrong hits than it fixes. **Not needed.**
- **Order of an upper vowel and a tone mark typed the other way** (e.g. ກ + ້ + ີ instead of ກ + ີ + ້), or of a tone mark and ຳ (ນຳ້ instead of ນ້ຳ): this does happen with careless typing, and some fonts render both orders the same. NFKC's canonical reordering already fixes the ຸ / ູ (ccc 118) vs tone mark (ccc 122) case, but not the above-vowel or ໍ cases (ccc 0). This is rare in practice, so it is **not needed**. It is at most a very low-priority nice to have.

## Effects of the planned decomposition

none for Lao text itself. No character in the Lao block has a canonical decomposition, so NFD changes nothing in Lao.

One condition must hold in the implementation so that Lao is not hurt. Only marks that NFD splits off a precomposed character should be relaxed. Lao's own combining marks are separate characters that the user types, and they must stay ordinary characters. These are the vowel signs ັ ິ ີ ຶ ື ຸ ູ ົ, the subscript ຼ, the tone marks ່ ້ ໊ ໋, the cancellation mark ໌ and the niggahita ໍ (all general category Mn). In particular, the ໍ that NFKC produces from ຳ must not be relaxed. If the relaxation were applied to every Mn character after decomposition, Lao would break badly:

- "ຄາ" would match "ຄຳ" (gold or word), because ຄຳ becomes ຄ + ໍ + າ after NFKC.
- "ກາ" would match "ກີ້", "ກ້າ", "ກັ…" and so on: base consonants would match any vowel or tone, so even a two-letter Lao query would return far too many results.

That would feel like the Russian "и matches й" case, but much worse, because Lao vowels and tones are not decorations: they change the word completely. As long as the relaxation is limited to canonical-decomposition marks, as the brief describes, there is no effect.

## Notes

- The Lao labels of Android and Google apps (ການຕັ້ງຄ່າ, ເຄື່ອງຄິດເລກ, ລາຍຊື່ຜູ້ຕິດຕໍ່, ໄຟລ໌, ດາວໂຫຼດ) are from my memory of the Lao localization. They should be checked on a device set to Lao, including whether a given label contains U+200B. U+200B appearing in Google's Lao translations, and Google mixing ຫຼ and ຫລ, are certain: both are in the strings in this repository.
- Many Lao users keep their phone in English (or Thai), and many popular Lao-market apps have Latin-script names. The Lao-specific patterns matter most for system and Google app labels shown in Lao, and for user-registered search strings.
- For ຼ vs ລ, I suggested folding ຼ → ລ everywhere rather than only after ຫ. Outside ຫຼ, the subscript ຼ appears only in old or Pali-style spellings (e.g. ປຼ, ກຼ clusters), where folding to ລ is also what a reader would expect. This is a judgment call.
- There are some old spellings of the "ia" vowel, such as ເຮັຽນ / ເຮຍນ for ຮຽນ, with ຽ U+0EBD vs ຍ U+0E8D. They exist in pre-1975 text but are too rare in app names to be worth handling. I left them out.
- ຯ (LAO ELLIPSIS U+0EAF) is used as an abbreviation mark, e.g. "ແອັບຯ" for ແອັບພລິເຄຊັນ, in 10 Launcher3 strings. Prefix matching already handles a query of "ແອັບ", so I did not list it as a pattern.
- Removing U+200B (pattern 1) and the other default-ignorable format characters would help every language written without spaces (Thai, Khmer, Burmese) and also Persian or Indic text that contains ZWNJ/ZWJ. For languages where ZWNJ/ZWJ carry meaning, check with those languages before removing those two characters as well. U+200B itself is always safe to remove.
