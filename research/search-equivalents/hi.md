# Hindi (hi)

Answered as a native Hindi speaker who uses Android.

## Patterns

### 1. Nukta (U+093C ़) present or absent

- Characters: क़ U+0958, ख़ U+0959, ग़ U+095A, ज़ U+095B, ड़ U+095C, ढ़ U+095D, फ़ U+095E, य़ U+095F, each of which NFKC already turns into base consonant + U+093C (they are composition exclusions). Keyboards produce both the precomposed and the base + U+093C forms, and NFKC unifies those two already.
- Direction:
  - Query without nukta -> name with nukta: must. The planned one-way rule covers this, as long as U+093C is treated as one of the lenient marks (see Notes).
  - Query with nukta -> name without nukta: nice to have. Nukta use is inconsistent in both directions: many labels and most casual typing drop it, but some people type it carefully, and then a label written without it would not be found.
- Frequency: very common. Most people type फोन, जूम, बडा instead of फ़ोन, ज़ूम, बड़ा, especially on phonetic or transliteration keyboards. The nukta on English loanwords (फ़, ज़) is especially optional.
- Examples: "फ़ोन" (Phone app label in Hindi), "फ़ाइलें" / "फ़ाइल" (Files), "ज़ोमैटो" vs "जोमैटो" (Zomato), "ऑफ़लाइन", "घड़ी" (Clock), "बड़ा".
- Level: must (one-way, query without nukta matches name with it); nice to have (the other direction).

### 2. Chandrabindu (U+0901 ँ) and anusvara (U+0902 ं)

- Direction: both ways.
- Frequency: very common. In modern writing, and especially in typing, anusvara is used where chandrabindu is "correct", e.g. "माँ" / "मां", "यहाँ" / "यहां", "हँसी" / "हंसी", "पाँच" / "पांच". Both spellings appear in published text too.
- Examples: "कहाँ" / "कहां", "गाँव" / "गांव" (common in app names for village or agriculture services), "माँ".
- Level: nice to have.

### 3. Anusvara (U+0902 ं) and a nasal consonant + virama (न्, म्, ङ्, ञ्, ण्) before a consonant

- Characters: ं U+0902 versus न U+0928 / म U+092E / ङ U+0919 / ञ U+091E / ण U+0923 followed by virama U+094D.
- Direction: both ways. Which nasal is right depends on the following consonant (ं before क-group = ङ्, before च-group = ञ्, before ट-group = ण्, before त-group = न्, before प-group = म्), but ं + consonant <-> न् + consonant and ं + consonant <-> म् + consonant cover nearly all real cases.
- Frequency: very common. Both spellings are standard. Modern government style uses ं, but older and Sanskrit-leaning text uses the half nasal.
- Examples: "हिंदी" / "हिन्दी" (keyboard and news apps), "संपर्क" / "सम्पर्क" (Contacts label), "पंजाब" / "पञ्जाब", "गंगा" / "गङ्गा", "हिंदुस्तान" / "हिन्दुस्तान", "संदेश" / "सन्देश" (Messages label in some translations).
- Level: nice to have. Users do expect "हिंदी" to find "हिन्दी", but this needs context-dependent rules, not a plain character mapping.

### 4. Devanagari digits (U+0966-U+096F ०-९) and ASCII digits 0-9

- Direction: both ways.
- Frequency: low. Most people and most labels use ASCII digits. Some Hindi keyboard layouts (Inscript, or Gboard with Devanagari numerals turned on) output ०-९.
- Examples: "1mg", "99acres", "Dream11", "4G" typed as "१mg", "९९acres".
- Level: nice to have.

### 5. Zero width joiner / non-joiner (U+200D, U+200C) inside Devanagari words

- Direction: both ways (ignore them on both sides).
- Frequency: rare, but they show up in text copied from the web and in some labels, where they control half forms (e.g. "क्‍ष" with ZWJ). NFKC keeps them, so a name or query that has one silently fails to match.
- Level: nice to have (cheap to strip).

### 6. Candra O / candra E for English loanwords: ॉ U+0949, ऑ U+0911, ॅ U+0945, ऍ U+090D

- Pairs: ॉ <-> ा U+093E / ो U+094B; ऑ <-> आ U+0906 / ओ U+0913; ॅ <-> े U+0947 / ै U+0948.
- Direction: probably query ा / ो -> name ॉ (one way), and the same for the independent vowels. The other direction is less important.
- Frequency: common in loanwords. People write "डॉक्टर" / "डाक्टर" / "डोक्टर", "ऑफ़िस" / "आफिस" / "ओफिस", "कॉल" / "काल". Many labels use ॉ ("कॉल", "ऑफ़लाइन", "कॉन्टैक्ट").
- Level: nice to have (low). ा vs ॉ is also a real distinction ("काल" = time/death, "कॉल" = call).

### 7. Hindi typed in Latin letters (Hinglish) versus Devanagari labels

- Direction: n/a. This is transliteration, not a character mapping.
- Frequency: extremely common. Most Hindi speakers type in Latin script even on a Hindi-language phone, while a phone set to Hindi shows some system app labels in Devanagari ("कैमरा", "घड़ी", "सेटिंग", "संपर्क"). Typing "camera" or "ghadi" then finds nothing.
- Level: not needed as a normalization rule (romanization is too irregular: "ghadi", "ghari", "gadi"). The user-registered search text covers it. Also matching the English label next to the localized one would help a lot (outside the scope of this question).

## Effects of the planned decomposition

none.

In Hindi, the only marks that canonical decomposition splits off are the nukta (U+093C, from क़ ख़ ग़ ज़ ड़ ढ़ फ़ य़, plus the rare ऩ U+0929, ऱ U+0931, ऴ U+0934). Matras, anusvara, chandrabindu and virama are separate characters already and stay as they are.

The one case similar to Russian "и" -> "й" is ड / ड़ and ढ / ढ़, which are distinct sounds and letters in Hindi ("बडा" is simply a misspelling of "बड़ा"). Even so, letting ड find ड़ is welcome, not annoying: people constantly drop the nukta on these, and many keyboards type ड़ as ड followed by ़, so ड is also the in-between typing state. The same holds for ज / ज़ and फ / फ़. The only thing users may miss is the reverse direction (see Pattern 1).

## Notes

- Implementation detail that matters for Hindi: NFKC already splits U+0958-U+095F into base + U+093C (they are composition exclusions), so after step 1 there is no "precomposed character" left to decompose. If the one-way leniency only applies to marks that come out of NFD of a still-composed character, the nukta would never be lenient. It should apply to U+093C wherever it is, whether it came out of decomposition or was typed on its own. (ऩ ऱ ऴ are the opposite: NFKC composes them, and NFD splits them again.)
- Short / long vowel confusion (ि / ी U+093F / U+0940, ु / ू U+0941 / U+0942, इ / ई, उ / ऊ) and ऋ / ृ versus रि / ्रि ("कृषि" / "क्रिषि", "ऋषि" / "रिषि") are frequent spelling mistakes, especially from transliteration keyboards. I left them out because they are distinct letters and merging them would make results noisy. A fuzzy match could handle them better than normalization could.
- I am not sure about the direction for Pattern 6. Some people would also want ॉ in the query to find ा or ो in the name, but that seems less common.
- Exact Hindi app labels vary by OEM and Android version (for example "सेटिंग" / "सेटिंग्स", "फ़ोन" / "फोन"), so the label examples above are typical, not guaranteed.
- With phonetic or transliteration keyboards (Gboard "हिन्दी (abc -> क)"), the half-typed state is Latin composing text that keeps changing into Devanagari. This only matters if the launcher searches the composing text. With Inscript-style typing, the half-typed states (consonant + virama, consonant before its nukta or matra) are already prefixes of the finished text, so they match without anything special.
- Urdu script (the other script for Hindustani) is a separate locale (ur) and not relevant to Hindi users.
