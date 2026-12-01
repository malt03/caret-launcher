# Marathi (mr)

Answered from the point of view of a native Marathi speaker using Android. Marathi is written in Devanagari. Nearly all third-party app labels on a Marathi phone stay in Latin script (WhatsApp, YouTube, PhonePe), so Devanagari matters mostly for localized system apps (Google or Samsung system apps in Marathi) and for the search text that users register themselves.

## Patterns

### 1. Candra A: precomposed ॲ vs. the sequence अ + ॅ (with or without ZWJ)

- ॲ (U+0972 DEVANAGARI LETTER CANDRA A)
- अॅ (U+0905 U+0945)
- अ‍ॅ (U+0905 U+200D U+0945). The ZWJ form is very common in Marathi web and news text, for example "अ‍ॅप".
- Direction: both directions. The simplest way is to expand ॲ to अॅ (and drop ZWJ, see pattern 3) on both sides.
- Frequency: high wherever English loanwords starting with "a" as in "app" are written. ॲ is the official Marathi spelling (the 2009 Maharashtra government spelling rules), but older fonts and keyboards could not produce it, so अॅ and अ‍ॅ are at least as common in practice. Unicode lists अ + ॅ as a sequence that should not be used for ॲ. It is still widely typed.
- Example names: "ॲप्स" / "अ‍ॅप्स" (Apps), "ॲमेझॉन" / "अ‍ॅमेझॉन" (Amazon), "ॲक्सिस बँक" (Axis Bank), "ॲप स्टोअर". These spellings are common in Marathi text and in user-registered search text. Most installed apps keep a Latin label, though.
- Side effect: after expansion, "अ" also prefix-matches "ॲप". I think that is acceptable, and even welcome, because ॲ is felt to be "अ with a candra".
- Need: must

### 2. Candra O: precomposed ऑ vs. अ + ॉ and आ + ॅ

- ऑ (U+0911 DEVANAGARI LETTER CANDRA O)
- अॉ (U+0905 U+0949). This is also on Unicode's "do not use" list, but people type it.
- आॅ (U+0906 U+0945). This is a common wrong way to type ऑ. It renders almost the same in many fonts, for example "आॅफिस".
- Direction: both directions. Map all three to one form, for example ऑ → अॉ and आॅ → अॉ.
- Frequency: medium. ऑ is very common in loanwords ("ऑफिस", "ऑनलाइन", "ऑडिओ"). The keyboards that most people use (Gboard Marathi, InScript) produce U+0911 directly, so the variants come mainly from older text and from copy-pasted text.
- Example names: "ऑफिस" (Office), "ऑडिओ रेकॉर्डर", "ऑनलाइन बँकिंग".
- Need: nice to have

### 3. Ignoring ZERO WIDTH JOINER / ZERO WIDTH NON-JOINER

- ZWJ U+200D and ZWNJ U+200C. NFKC keeps them.
- Uses in Marathi:
  - अ‍ॅ (see pattern 1).
  - The eyelash ra written as र्‍ (U+0930 U+094D U+200D), as in "दऱ्या" / "दर्‍या", "वाऱ्याचा" / "वार्‍याचा".
  - Some people put ZWNJ after a virama to force a visible halant.
- Direction: remove them on both sides before comparing.
- Frequency: medium. They are invisible, so a user can never tell why "अॅप" does not match "अ‍ॅप".
- Need: must. Without this, pattern 1 cannot work for text that was pasted from the web.

### 4. Eyelash ra: ऱ vs. र् + ZWJ

- ऱ (U+0931 DEVANAGARI LETTER RRA). Its canonical decomposition is र + ़ (U+0930 U+093C).
- र्‍ (U+0930 U+094D U+200D)
- र् (U+0930 U+094D). Some people write "दर्या" without ZWJ. It renders as reph, which is technically different, but people still type it.
- In Marathi, ऱ is not a separate letter. It is the "eyelash" form of र before य or ह ("ऱ्या", "ऱ्हा"). Unicode allows both encodings, and both are in use.
- Direction: with the planned decomposition plus ZWJ removal (pattern 3), a query typed with plain र already matches all three forms. That is the direction that matters most. For a query typed with ऱ to match र्‍य in the target, you would need an extra mapping such as ऱ ↔ र + ् (+ ZWJ). That is a nice to have, both directions.
- Frequency: low in app labels and common in ordinary words ("तऱ्हा", "दुसऱ्या", "कऱ्हाड").
- Need: the र → ऱ direction is already covered by the plan. Any extra mapping is nice to have.

### 5. Devanagari digits vs. ASCII digits

- ० १ २ ३ ४ ५ ६ ७ ८ ९ (U+0966–U+096F) ↔ 0–9 (U+0030–U+0039). NFKC does not map them.
- Direction: both directions.
- Frequency: medium. Marathi uses Devanagari digits more than Hindi does (Maharashtra government documents and Marathi newspapers use them), but most app labels with digits are Latin ("TV9 मराठी", "1Password").
- Example names: "टीव्ही९ मराठी" / "TV9 मराठी", "१०० मराठी गोष्टी" as a user-registered search text.
- Need: nice to have

### 6. Candrabindu ँ vs. candra-E sign + anusvara (ॅं), and ॅ vs. ँ confusion

- ँ (U+0901 DEVANAGARI SIGN CANDRABINDU)
- ॅं (U+0945 U+0902)
- ॅ (U+0945 DEVANAGARI VOWEL SIGN CANDRA E)
- ँ and ॅं look almost the same, and Marathi uses both for the same thing, for example "बँक" vs. "बॅंक" (bank). ँ and ॅ alone also get confused ("कॅमेरा" vs. "कँमेरा"), because the only visible difference is the dot.
- Direction: ँ ↔ ॅं both directions (expand ँ to ॅं). The ॅ → ँ direction is a one-way loosening: a query with ॅ would also match a target with ँ. It is optional.
- Frequency: medium for "बँक" / "बॅंक" and low elsewhere.
- Example names: "बँक" / "बॅंक" in bank app names written in Devanagari ("ॲक्सिस बँक", "महाराष्ट्र बँक" in user search text).
- Need: nice to have

### 7. Short vs. long i/u (ि/ी, ु/ू, इ/ई, उ/ऊ)

- ि (U+093F) / ी (U+0940), ु (U+0941) / ू (U+0942), इ (U+0907) / ई (U+0908), उ (U+0909) / ऊ (U+090A)
- These are separate letters, not glyph variants. Still, Marathi spelling of short and long vowels is famously hard, and loanwords in particular are spelled both ways: "फाइल" / "फाईल" (file), "सेटिंग्ज" / "सेटींग्ज" (settings), "म्युझिक" / "म्यूझिक" (music), "व्हिडिओ" / "व्हिडीओ" (video).
- Direction: both directions, if implemented at all.
- Frequency: high as a spelling variation in loanwords.
- Example names: "फाइल्स" (Files), "व्हिडिओ प्लेअर", "म्युझिक", "सेटिंग्ज".
- Need: nice to have. This is closer to fuzzy spelling than to character equivalence, so the risk of over-matching is higher than for patterns 1–6, but app names are short and the benefit is real.

### Not needed

- Two scripts: Marathi is written only in Devanagari today. Modi script is historical and is not used on phones. Romanized Marathi ("Marathi in English letters") is common in chats, but matching it against Devanagari would need transliteration, not normalization.
- Position-dependent forms: none. Conjuncts and half forms are made by fonts from the same code points.
- Nukta letters (क़ ख़ ग़ ज़ ड़ ढ़ फ़ य़, U+0958–U+095F): NFKC already decomposes them, and the planned decomposition lets the plain letter match them. Marathi seldom uses the nukta. It writes English "z" as झ ("झूम" for Zoom, Hindi "ज़ूम"). That is a spelling difference, not a character equivalence, so I do not think it should be mapped.
- Simplified and traditional Chinese: not applicable.

## Effects of the planned decomposition

none

The only Devanagari letters that canonical decomposition affects beyond NFKC are ऩ (U+0929), ऱ (U+0931) and ऴ (U+0934). ऩ and ऴ are not used in Marathi. For ऱ, a query with plain र now matches ऱ, which is what a Marathi user wants, because ऱ is only a form of र. ॲ, ऑ, ँ and the Marathi-specific ळ (U+0933) do not decompose, so they stay distinct. For ळ that is correct, because ळ and ल are different letters. Unlike Russian "й", nothing Marathi users see as a separate letter becomes matchable by a "bare" letter.

## Notes

- The localized labels I quote ("कॅमेरा", "गॅलरी", "फाइल्स", "सेटिंग्ज", "ॲप्स") are what I expect from Google and Samsung Marathi localization. I did not check them on a device, and the exact spellings, especially ॲ vs. अॅ and इ vs. ई, may differ between vendors and OS versions.
- I am not sure whether Gboard's Marathi keyboard has a key for ॲ (U+0972) or produces अ + ॅ. If it produces the sequence, pattern 1 matters even more.
- Pattern 1 needs pattern 3 (ZWJ removal) to work on pasted text.
- Keyboard intermediate states: on the Devanagari layouts (InScript-like layouts and Gboard Marathi), letters are committed in logical order (consonant, then virama, then the next consonant; consonant, then matra), so each intermediate string is a prefix of the final string and prefix matching works as is. With Gboard's transliteration mode (typing Latin letters and getting Marathi), I believe the field may hold Latin composing text until a candidate is committed, so the search would briefly run on Latin text. I could not confirm this, and normalization cannot fix it anyway.
- Pattern 7 (short and long vowels) is a judgment call. Some users would find "फाईल" matching "फाइल" natural, while purists would call the merged result over-matching.
- Order of operations: expanding ँ → ॅं (pattern 6) and ॲ → अॅ (pattern 1) should happen after ZWJ/ZWNJ removal (pattern 3) and should be applied the same way to query and target.
