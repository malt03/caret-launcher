# Tamil (ta)

Tamil is written in the Tamil script only (no second script for the language in everyday use; romanized
"Tanglish" exists but is a word-level transliteration, not a letter equivalence). There are no case forms, no
final/positional letter forms in the encoding, and no simplified/traditional split. Most app labels a Tamil user
sees are in English, and many Tamil users type app names in Latin letters; Tamil-script labels mostly come from
system and Google apps when the phone language is Tamil ("அமைப்புகள்" Settings, "தொடர்புகள்" Contacts,
"கடிகாரம்" Clock, "கேமரா" Camera, "ஃபோன்" Phone), plus news, calendar and devotional apps.

The things that matter are a few vowel signs that are built from two parts, one very common look-alike typing
habit, and one keyboard intermediate state.

## Patterns

### 1. Two-part vowel signs typed as two code points: ொ = ெ + ா, ோ = ே + ா, ௌ = ெ + ௗ, ஔ = ஒ + ௗ

- Characters: ொ U+0BCA = U+0BC6 U+0BBE, ோ U+0BCB = U+0BC7 U+0BBE, ௌ U+0BCC = U+0BC6 U+0BD7,
  ஔ U+0B94 = U+0B92 U+0BD7.
- Direction: both ways (they are canonically equivalent).
- How often: common. These vowel signs are drawn on both sides of the consonant (கொ = ெ, க, ா), and some
  keyboards and some typed text produce the two parts as separate code points.
- Examples: "தொடர்புகள்" (Contacts), "கோப்புகள்" (Files), "ஃபோன்" (Phone), "மௌனம்".
- Need: already covered. NFKC composes ெ + ா into ொ, ே + ா into ோ, ெ + ௗ into ௌ and ஒ + ௗ into ஔ, so
  nothing more is needed. (I checked: NFKC of U+0B95 U+0BC6 U+0BBE is U+0B95 U+0BCA.)

### 2. ௗ (au length mark, U+0BD7) typed as ள (letter LLA, U+0BB3): கௌ written as கெள, ஔ written as ஒள

- Characters: ௌ U+0BCC (= U+0BC6 U+0BD7) and the look-alike sequence U+0BC6 U+0BB3 (ெ + ள);
  ஔ U+0B94 (= U+0B92 U+0BD7) and U+0B92 U+0BB3 (ஒ + ள).
- Direction: both ways. Labels and queries are written either way, and the user cannot see the difference: in
  almost all fonts ௗ and ள are the same shape. It is enough to treat ௗ and ள as the same letter right after
  ெ or ஒ.
- How often: ௌ is the rarest vowel sign, but when it appears, the ெ + ள spelling is extremely common (many
  people, and many older typing habits and keyboards, never use U+0BD7). Common words: "கௌரவம்" / "கெளரவம்",
  "மௌனம்" / "மெளனம்", "பௌர்ணமி" / "பெளர்ணமி", "ஔவையார்" / "ஒளவையார்", "சௌந்தர்யா" / "செளந்தர்யா",
  names like "கௌதம்" / "கெளதம்". Real Tamil words with ெ followed by a bare ள (ள with no vowel sign and no
  pulli) are rare, so false matches would be rare.
- Examples: a devotional or literature app such as "ஔவையார் ஆத்திசூடி" (often labelled "ஒளவையார் ..."),
  "பௌர்ணமி" in calendar/panchangam apps.
- Need: nice to have. It is a real, invisible mismatch, but Tamil-script app labels containing ௌ/ஔ are few.

### 3. ஸ்ரீ (Sri) in two encodings: ஸ U+0BB8 or ஶ U+0BB6

- Characters: ஸ்ரீ = U+0BB8 U+0BCD U+0BB0 U+0BC0, and ஶ்ரீ = U+0BB6 U+0BCD U+0BB0 U+0BC0.
- Direction: both ways. Both render as the same ஸ்ரீ ligature in most fonts, so the user cannot tell which one a
  label uses or which one the keyboard produced. Only ஸ (U+0BB8) and ஶ (U+0BB6), and only in ஸ்ரீ /
  ஶ்ரீ, need to be unified; outside "ஶ்ரீ" the letter ஶ is almost never used.
- How often: ஸ்ரீ is very common in names of temples, businesses, devotional and astrology apps, and personal
  names. Most keyboards (Tamil99, Gboard) produce the ஸ form; the ஶ form appears in text that follows the
  Unicode recommendation.
- Examples: "ஸ்ரீ ராமஜெயம்", "ஸ்ரீ வைஷ்ணவம்", temple apps ("ஸ்ரீ ரங்கம்"), jewellery shop apps.
- Need: nice to have.

### 4. Keyboard intermediate state: a trailing pulli (் U+0BCD) before the vowel is typed

- Characters: query ending in consonant + ் (for example "க்" U+0B95 U+0BCD) while the label has the
  consonant followed by a vowel sign or nothing ("க", "கா", "கொ").
- Direction: one way, and only at the end of the query: a final ் in the query should also accept the same
  consonant with any vowel sign (or with none) in the label. A ் in the middle of the query must still match
  only ்.
- How often: depends on the keyboard. Phonetic (Latin-to-Tamil, per keystroke) keyboards such as the
  Anjal-style layouts commit "க்" when "k" is typed and replace it with "க", "கா", "கொ" when the vowel comes,
  so after every consonant the results would empty and then come back. Tamil99 and Gboard's Tamil layout type
  the consonant with its inherent "a" ("க") and then append the vowel sign, which already works as a prefix.
- Examples: typing "kadikaaram" on a phonetic keyboard to find "கடிகாரம்" (Clock) passes through "க்", "கட்",
  "கடிக்" ...; typing "thodarbu..." for "தொடர்புகள்" passes through "த்".
- Need: nice to have.

### 5. Optional ஃ (aytham, U+0B83) before ப/ஜ in loanwords: "ஃபோன்" / "போன்", "ஃபேஸ்புக்" / "பேஸ்புக்"

- Direction: would be one way (a query without ஃ finds the label with it).
- How often: very common spelling variation for "f" sounds.
- Need: not needed. A partial match already finds "ஃபோன்" from "போன்"; only the match type (partial instead
  of prefix/exact) differs.

### 6. Spelling-level variants that should NOT become letter rules

- Grantha letters and their native substitutes: ஜ/ச, ஸ/ச, ஷ/ட, ஹ/க/அ ("ஜோதிடம்" / "சோதிடம்"), க்ஷ / ட்ச
  ("லக்ஷ்மி" / "லட்சுமி").
- The commonly confused letters ந/ண/ன, ல/ள/ழ, ர/ற ("தமிழ்" misspelled "தமில்").
- Tamil digits ௦–௯ (U+0BE6–U+0BEF) and numerals ௰ ௱ ௲: practically unused; everybody uses 0–9.
- ௐ (U+0BD0) vs "ஓம்".
- Need: not needed. These are word-level spellings or distinctions Tamil speakers consider meaningful; a
  character fold would produce false matches. The user-registered search strings are the right tool.

## Effects of the planned decomposition

Small, and acceptable. The only Tamil characters with canonical decompositions are ொ, ோ, ௌ and ஔ (all
listed in pattern 1). With the planned rule, the split-off part (ா U+0BBE or ௗ U+0BD7) becomes optional in the
label:

- "கெ" (ke) finds "கொ" (ko) and "கௌ" (kau); "கே" (kē) finds "கோ" (kō); "ஒ" finds "ஔ". For example "தெ" finds
  "தொடர்புகள்", "ஃபே" finds "ஃபோன்", "கே" finds "கோப்புகள்".
- In Tamil these are different syllables, so strictly this is like и finding й. But it does not feel wrong to
  me: the letters are visibly drawn as ெ/ே plus ா (children learn them as "kombu + kaal"), and while typing
  கொ on a keyboard that builds it in two steps the query really is "கெ" for one keystroke. The rule actually
  removes a flicker there (today "கெ" is not a prefix of "கொ" after NFKC, so the result disappears for one
  keystroke).
- The reverse direction stays correct: "கா" does not find "கொ", and "கொ" does not find "கெ".

No case where a meaningful Tamil letter starts to match something surprising.

## Notes

- All four Tamil decomposable vowels split into code points of general category Mc with combining class 0
  (ெ U+0BC6, ே U+0BC7, ா U+0BBE, ௗ U+0BD7). If the implementation decides what is a "mark" by combining class
  or by category Mn, Tamil will not get the one-way rule at all. That is also fine for Tamil (results equal to
  today's); I only mention it so that the behavior above is not assumed.
- Which ஸ்ரீ encoding is "correct" is something I am not fully sure of: as far as I remember the Unicode
  Standard has recommended ஶ (U+0BB6) for Sri since U+0BB6 was added in 4.1, while most keyboards and most
  existing text use ஸ (U+0BB8). Either way both occur, which is the point of pattern 3.
- I am not certain how each current Android keyboard commits text: whether a given phonetic keyboard commits
  "க்" or keeps it as composing text, and whether Gboard's Tamil layout outputs ொ as one code point or as ெ + ா.
  Gboard's transliteration mode keeps the Latin letters as composing text until a candidate is chosen; if the
  launcher searches the composing text, the query is Latin during typing, which is outside these rules.
- The example labels are how I remember them on a phone set to Tamil; exact Google translations may differ
  slightly (for instance "கோப்புகள்" vs "Files"), but the letters involved are typical.
- Sri Lankan and Malaysian/Singaporean Tamil use the same script and the same habits; nothing above differs for
  them.
