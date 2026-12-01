# Search equivalences per language

Which characters or spellings users of each app language expect the app search to treat as the same, beyond what the planned normalization does. Japanese has one such rule today: katakana and hiragana match ("あ" finds "アプリ").

## Method (2026-12-01)

- The planned normalization the answers were measured against:
  - NFKC, then lowercasing, then the Japanese katakana-to-hiragana step.
  - Then canonical decomposition (NFD), with the marks split off a precomposed letter matched one way at any position: "e" finds "è" and "は" finds "ば", but "é" does not find "e".
  - Letters that do not decompose stay separate ("ø", "ł", "ß"), and marks typed as characters of their own (Thai, Devanagari vowel signs, Hangul jamo) stay plain characters.
- The question was written in Japanese ([brief.ja.md](brief.ja.md)). One subagent per language translated it into that language ([translate.md](translate.md), results in [briefs/](briefs/)). A separate subagent was then asked in its own language to answer as a native speaker. That gave 81 languages: every app language, plus English and Japanese.
- Each answer (`<qualifier>.md`, in English) lists patterns with a direction and a need (must / nice to have / not needed), the effects of the planned decomposition, and notes.
- The answers come from the models' knowledge. App labels and keyboard behavior were not checked on devices unless an answer says so (Telugu and Lao counted the SDK's and this repository's strings).

## Findings across languages

### The planned decomposition needs a narrower rule

Several scripts have precomposed vowel signs that NFD splits into two *vowel signs*, not a letter plus an accent. If the split-off part is matched one way, one vowel finds another:

- Bengali ো ৌ (bn, as), Odia ୋ ୈ ୌ (or), Tamil ொ ோ ௌ (ta), Malayalam ൊ ോ ൌ (ml), Telugu ై (te), Kannada ೀ ೇ ೈ ೊ ೋ (kn), Sinhala ේ ො ෝ ෞ (si).
- For example, "ফে" (on the way to Facebook) would find "ফোন" (Phone), and "కె" would find "కై".

In all of these the base that NFD leaves is itself a combining mark, not a letter. The answers proposed two rules:

- Loosen only marks with a non-zero combining class. This fails for Telugu U+0C56 (ccc 91) and Sinhala U+0DCA (ccc 9).
- Loosen only marks split off a letter (gc L*). This is the safer one.

Treating every combining mark (Mn) as optional is wrong too. It would make Thai and Lao vowel signs and Indic viramas optional, so "กน" would find "กิน" and "कष" would find "क्ष" (th, lo, gu, km).

The opposite gap is marks that are already separate characters, which the planned rule (marks split off a *precomposed* letter) never loosens:

- The Indic nukta: NFKC already splits क़ U+0958 and its kind (composition exclusions), so the nukta is never part of a precomposed letter (hi must, also pa, bn, as, or, ne, mr).
- Hebrew points (iw) and Arabic harakat (ar must, fa, ur): they are always typed as separate characters.

A rule that covers both sides: loosen a combining mark wherever it follows a letter, if Unicode has *some* canonical decomposition of a letter into that letter plus that mark. This takes in the nukta (क़), the Hebrew points (the presentation forms FB1D–FB4F), the accents and the voiced kana marks. It leaves out the Indic vowel signs, whose decompositions start with a vowel sign, and the Thai and Lao marks, which no letter decomposes into. Arabic harakat are not covered by it and would need a list.

Hangul syllables decompose into jamo, which are letters, so NFD would change Korean matching. Korean needs its own handling (below).

### Invisible characters

Remove these from both the query and the name:

- **ZWJ / ZWNJ** (U+200D, U+200C): must for te, kn, mr, ml, si and fa, and nice to have for hi, gu, bn, or, as, ne, ar and ur. Google's Telugu and Kannada labels put ZWNJ before plural endings, which users never type. In Telugu, 1154 of 2503 SDK strings contain it.
- **Zero-width space** (U+200B): must for lo and km. Lao and Khmer labels mark word breaks with it.
- **Bidi marks** (LRM, RLM, U+061C): nice to have for iw and ar.

### Punctuation

- **Apostrophe variants** (' U+0027, ’ U+2019, ʼ U+02BC and others) should match both ways. This is must for fr, en and uz, and nice to have for af, it, ca, nl, uk, be, rm, sw, gl, fr-rCA, sk, pt-rPT, es and in.
- **Ignore apostrophes in the name**, so "quran" finds "Qur'an" and "mcdonalds" finds "McDonald's": must for en, in and uz.
- **Ignore hyphens, dots and spaces in the name**, so "mpesa" finds "M-PESA" and "efatura" finds "e-Fatura": nice to have for de, nl, pt-rPT, sw, zu, fi, fr, en and in.

### Native digits

Match native digits to ASCII 0–9: must for fa, nice to have for ar, ur, hi, gu, bn, or, te, kn, ne, th, lo, km, my, mr and pa.

### The reverse direction

Some answers want an accented query to find an unaccented name, against the one-way rule. The causes are labels written without accents (or in capitals) and keyboards that add accents. This is nice to have for es, es-rUS, fr, fr-rCA, pt, ro and sq, and must-ish for el, where capitals drop the tonos. The search field sets `TYPE_TEXT_FLAG_NO_SUGGESTIONS`, so autocorrect should not add accents.

## Per language

"Must" lists what the answer rated must. Everything else is in the answer file.

| Lang | Must | Notable nice to have | Planned decomposition |
|---|---|---|---|
| [af](af.md) | – | apostrophes | fine |
| [am](am.md) | homophone letter families ሀ/ሐ/ኀ, ሰ/ሠ, አ/ዐ, ጸ/ፀ | ሏ vs ሉዋ, ዉ/ው, in-progress syllables | no effect |
| [ar](ar.md) | alef with hamza or madda both ways, ة/ه, ى/ي, harakat one way | digits, tatweel, ی/ک | fine; too strict on hamza |
| [as](as.md) | ৰ/র both ways | ব→ৱ, apostrophe | **ো/ৌ problem** |
| [az](az.md) | e→ə, i→ı | ı↔i for capitals | fixes İ (now broken) |
| [b+sr+Latn](b+sr+Latn.md) | d/dj→đ | Latin/Cyrillic | fine |
| [be](be.md) | – | apostrophes, Cyrillic і / Latin i | fine |
| [bg](bg.md) | – | Cyrillic/Latin by transliteration | mild (и→й) |
| [bn](bn.md) | – | ZWJ/ZWNJ, ৎ, digits | **ো/ৌ problem** |
| [bs](bs.md) | d→đ | dj→đ, Latin/Cyrillic | fine |
| [ca](ca.md) | – | l·l, apostrophes | fine |
| [cs](cs.md) | – | – | fine |
| [da](da.md) | – | o→ø, aa/å, oe/ae | fine; å loosens but æ/ø don't |
| [de](de.md) | ss→ß | ß→ss, ae/oe/ue→ä/ö/ü, hyphens | fine |
| [el](el.md) | ς/σ, tonos both ways | dialytika, Greeklish | too strict on tonos |
| [en](en.md) | apostrophe variants, ignore apostrophes | ignore hyphens and spaces | fine |
| [es](es.md) | – | reverse direction, l·l | fine |
| [es-rUS](es-rUS.md) | – | reverse direction | fine |
| [et](et.md) | – | – | fine |
| [eu](eu.md) | – | – | fine |
| [fa](fa.md) | Arabic/Farsi yeh and kaf, ZWNJ, digits | harakat, tatweel, ۀ | fine |
| [fi](fi.md) | – | – | fine |
| [fr](fr.md) | apostrophes | œ/oe, hyphens, reverse direction | fine |
| [fr-rCA](fr-rCA.md) | – | œ/oe, apostrophes, hyphens | fine |
| [gl](gl.md) | – | apostrophes | fine |
| [gu](gu.md) | candra vowels ઍ ૅ ઑ ૉ / plain | short/long i,u, anusvara | no decomposition in Gujarati |
| [hi](hi.md) | nukta one way (already split by NFKC) | ँ/ं, digits, ZWJ | nukta never loosened under the planned rule |
| [hr](hr.md) | d→đ | dj→đ, č/ć | fine |
| [hu](hu.md) | – | ö/ő, ü/ű | fine |
| [hy](hy.md) | – | և/եւ/եվ, marks inside words | fine |
| [in](in.md) | ignore apostrophes (Qur'an) | apostrophes, hyphens | fine |
| [is](is.md) | – | d→ð, th→þ, ae→æ | fine |
| [it](it.md) | – | è/é, apostrophes | fine |
| [iw](iw.md) | final forms ך/כ ם/מ ן/נ ף/פ ץ/צ | niqqud one way, geresh, maqaf | points never loosened under the planned rule |
| [ja](ja.md) | full-size kana finds small (や→ゃ), trailing romaji while typing (かm) | readings of kanji names (gap), romaji | fine; ヷ–ヺ order note |
| [ka](ka.md) | Mtavruli/Mkhedruli (lowercasing already does it) | – | no effect |
| [kk](kk.md) | Russian letters for Kazakh-only letters (а→ә, к→қ, ...) | Latin i→і | mild (и→й) |
| [km](km.md) | ZWSP, ្ត/្ដ, ុ/shifters | vowel sequences, digits | no decomposition; Mn rule would break it |
| [kn](kn.md) | ZWNJ | short/long vowels, digits | **ೀ ೇ ೈ ೊ ೋ problem** |
| [ko](ko.md) | syllables being composed (jamo-level prefix) | initial consonants, spaces | Hangul NFD needs care |
| [ky](ky.md) | ө→о, ү→у, ң→н one way | – | mild (и→й) |
| [lo](lo.md) | ZWSP, ຫຼ/ຫລ | ຣ/ລ, ເເ/ແ, digits | no decomposition; Mn rule would break it |
| [lt](lt.md) | – | – | fine |
| [lv](lv.md) | – | – | fine |
| [mk](mk.md) | – | Latin query for Cyrillic names | acceptable (ѓ ќ loosen) |
| [ml](ml.md) | atomic chillus / old form, ZWJ/ZWNJ, ന്റ/ൻ്റ | ൌ/ൗ | **ൊ ോ ൌ problem** |
| [mn](mn.md) | – | о→ө, у→ү | mild |
| [mr](mr.md) | ॲ/अॅ, ZWJ/ZWNJ | ऑ, digits, short/long | fine |
| [ms](ms.md) | – | Jawi kaf/ya/ga | fine |
| [my](my.md) | stacked consonants / asat | mark order, digits, ZWSP | fixes ဦ |
| [nb](nb.md) | – | o→ø, ae→æ | fine; å loosens but æ/ø don't |
| [ne](ne.md) | – | vowel sequences, ZWJ, digits | fine |
| [nl](nl.md) | – | apostrophes, hyphens | fine |
| [or](or.md) | – | ZWJ, hasanta, digits | **ୋ ୈ ୌ problem** |
| [pa](pa.md) | vowel letters / carrier + sign | nukta both ways, addak, bindi/tippi | fine |
| [pl](pl.md) | l→ł | – | fine |
| [pt](pt.md) | – | reverse direction | fine |
| [pt-rPT](pt-rPT.md) | – | hyphens, apostrophes | fine |
| [rm](rm.md) | – | apostrophes, è/é | fine |
| [ro](ro.md) | ş/ș and ţ/ț (cedilla / comma) | reverse direction | fine |
| [ru](ru.md) | – | ё→е both ways | mild (и→й, "мои" finds "Мой ...") |
| [si](si.md) | ZWJ/ZWNJ, trailing al-lakuna while typing | short→long vowels, ණ/න | ේ ො ෝ ෞ problem (judged acceptable) |
| [sk](sk.md) | – | – | fine |
| [sl](sl.md) | – | – | fine |
| [sq](sq.md) | – | ë→e reverse | fine |
| [sr](sr.md) | Latin query for Cyrillic names, d→đ | Cyrillic query for Latin names | fine |
| [sv](sv.md) | – | ö→ø | fine |
| [sw](sw.md) | – | hyphens (M-PESA), apostrophes | fine |
| [ta](ta.md) | – | ௗ/ள, ஸ்ரீ, typing state | small (ொ ோ ௌ) |
| [te](te.md) | ZWNJ | anusvara, digits | **ై problem** |
| [th](th.md) | – | tone marks one way, mark order, digits | no decomposition; Mn rule would break it |
| [tl](tl.md) | n→ñ (already by the plan) | – | fine |
| [tr](tr.md) | i→ı | ı→i for capitals | fixes İ (now broken) |
| [uk](uk.md) | – | apostrophes, г→ґ | fine |
| [ur](ur.md) | Arabic/Urdu yeh, kaf, heh | harakat, digits | fine |
| [uz](uz.md) | apostrophe variants in oʻ gʻ ʼ, ignore them | Cyrillic Uzbek letters | no effect |
| [vi](vi.md) | d→đ, tone mark on either vowel (hòa/hoà) | i/y | fine; marks must match as a set, not in order |
| [zh-rCN](zh-rCN.md) | pinyin (wx finds 微信) | Simplified/Traditional | no effect |
| [zh-rHK](zh-rHK.md) | Simplified/Traditional | variant forms | no effect |
| [zh-rTW](zh-rTW.md) | 台/臺 | variant forms, Simplified/Traditional | no effect |
| [zu](zu.md) | – | hyphens | fine |

## Decisions (2026-12-01)

- Adopted: the narrower decomposition rule above, the invisible characters, apostrophe and hyphen handling, native digits, and the "must" patterns that a character table can do (class A), including Hangul compared by its keys. docs/spec.md 2.2 lists them.
- After the test review ([review.md](review.md), [reviews/](reviews/)): the dot of `İ` is left out on both sides (az), every Hebrew point is matched one way (iw), the nukta of every Indic script (gu, kn), direction marks and the tatweel are removed (ar, iw, fa), and the small tables that work as tables were added (ru ё, bn ৎ, ml ൌ, ta ௌ/ஶ, ar ڤ, uk ґ, fr œ, hy եւ, da/nb ø, is ð, ur ۃ, fa ۀ).
- Not adopted: Kazakh "и" finding "і" (a letter of its own in Ukrainian and Belarusian; a missing match is better than a wrong one), Serbian "dj" for "đ" (later), and everything that needs more than a table (transliteration, Simplified/Traditional Chinese, pinyin, Vietnamese tone position, the reverse direction, ignoring spaces).

## Other notes from the answers

- Lowercasing with `Locale.ROOT` turns "İ" into "i" + U+0307, so today "iş" does not find "İşCep" (tr, az). The planned decomposition fixes this, provided U+0307 is loosened.
- `Locale.ROOT` lowercasing of a capital Σ gives σ or ς depending on what follows (el), so final sigma needs folding.
- Vietnamese marks have to match as a set: "ệ" is e + U+0323 + U+0302, so the query "ê" is not a leading part of it in canonical order (vi).
- NFKC has to stay (not NFC): Lao ຳ and the Indic nukta letters rely on it (lo, ne).
