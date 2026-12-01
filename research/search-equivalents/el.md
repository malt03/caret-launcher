# Greek (el)

## Patterns

### 1. Final sigma ς vs σ

- Characters: ς (U+03C2 GREEK SMALL LETTER FINAL SIGMA) and σ (U+03C3 GREEK SMALL LETTER SIGMA). Both are the lowercase of Σ (U+03A3). NFKC does not unify them, and lowercasing does not either. Lunate sigma ϲ (U+03F2) becomes ς under NFKC, so it falls into the same group.
- Direction: both ways. These are the same letter. ς is only the form used at the end of a word, so σ and ς should compare equal (fold ς to σ on both sides, the same thing full Unicode case folding does).
- How often: common. Many Greek words, and so many app names, end in -ς/-ες/-ις/-ος. The mismatch shows up in these cases:
  - The query stops mid-word where the name has ς, or the reverse. A user who types a whole word and keeps going types ς at the end of that word, but the name continues it with σ, e.g. the query "φως" against "Φωσφόρος". The reverse happens with a query "χαρτεσ" (sloppy σ at the end, or typed before the keyboard turns σ into ς at the end of a word) against "Χάρτες".
  - App names written in capitals, where the lowercase form depends on what comes after the Σ. I checked Java's `toLowerCase(Locale.ROOT)`: "ΧΑΡΤΕΣ" becomes "χαρτες" and "ΤΑΣ2" becomes "τας2", but "ΑΣ.gr" becomes "ασ.gr". So the lowercased name can have either form depending on punctuation and digits, and the user cannot predict it.
  - Some keyboards turn σ into ς at the end of a word on their own, others don't, so the same query can reach the launcher in either form.
- Examples (Android in Greek): "Χάρτες" (Maps), "Επαφές" (Contacts), "Ρυθμίσεις" (Settings), "Φωτογραφίες" (Photos), "Λήψεις" (Downloads), "Ειδήσεις" (News), names written in capitals such as "ΧΑΡΤΕΣ".
- Need: must. It is cheap, carries no risk of wrong matches (Greek never treats σ and ς as different letters), and without it some ordinary queries fail in ways a Greek user will see as a bug.

### 2. Tonos (and other accents) on Greek vowels: both ways, not one way

- Characters: ά έ ή ί ό ύ ώ (U+03AC, U+03AD, U+03AE, U+03AF, U+03CC, U+03CD, U+03CE) and the capitals Ά Έ Ή Ί Ό Ύ Ώ. Each decomposes into the base vowel + U+0301. The planned decomposition already lets the base vowel find the accented one ("ρυθμισεις" finds "Ρυθμίσεις"), which is the most important case.
- Direction: should be both ways for Greek, i.e. an accented query should also find the unaccented letter ("καθημερινή" finds "ΚΑΘΗΜΕΡΙΝΗ").
- Why both ways: in modern Greek spelling, words written in capitals drop the tonos ("Καθημερινή" → "ΚΑΘΗΜΕΡΙΝΗ", "Μάιος" → "ΜΑΪΟΣ"). Lowercasing such a name gives text with no tonos, while the user types the word with its tonos, as Greek is normally written. Some app names also leave out accents by mistake or for style. Also, the tonos only marks the stressed syllable. A Greek speaker does not see "ά" as a different letter from "α", so an accented query that fails to find the plain letter looks like a bug. The one-way rule makes sense for languages where an accented letter is a separate letter, but in Greek the tonos never makes a separate letter.
- How often: occasional. It happens with brand names, newspapers, public services and banks written in capitals, with names that leave out accents, and when the keyboard's suggestion bar puts the accent into the query.
- Examples: query "καθημερινή" → a name written "ΚΑΘΗΜΕΡΙΝΗ"; query "μάιος" → "ΜΑΪΟΣ" (lowercased "μαϊος"); query "ρυθμίσεις" → a name that leaves out the accent, "Ρυθμισεις".
- Need: must, or at least nice to have (strong). Suggested implementation: after NFD, drop U+0301 (and the polytonic marks U+0300, U+0342, U+0313, U+0314, U+0345) on both sides when they follow a Greek letter. Keep the general one-way rule for other scripts.

### 3. Dialytika ϊ ϋ vs ι υ

- Characters: ϊ (U+03CA) = ι + U+0308, ϋ (U+03CB) = υ + U+0308, ΐ (U+0390) = ι + U+0308 + U+0301, ΰ (U+03B0) = υ + U+0308 + U+0301, and the capitals Ϊ (U+03AA), Ϋ (U+03AB).
- Direction: one way (ι finds ϊ) is enough and is already planned. Both ways is a small nice to have. The dialytika is kept in capitals, but sometimes it appears only in the capital form ("Μάιος" → "ΜΑΪΟΣ"), so a user who types the dialytika does not find the lowercase name that lacks it. That is rare.
- How often: rare in app names ("ΣΚΑΪ", "Πρωτεΐνη").
- Need: nice to have, low priority. Already mostly covered by the planned decomposition.

### 4. Greeklish: Latin input for Greek app names

- Characters: the Greek alphabet vs informal Latin spelling ("Greeklish"). It has no single standard and is many-to-many: η→i/h, υ→y/i/u, ω→o/w, θ→th/8/u, χ→x/h/ch, ξ→ks/x/j, ψ→ps/4, β→v/b, φ→f/ph, γ→g/gh, ει/οι→i/ei/oi, ου→ou/u, αι→ai/e, μπ→b/mp, ντ→d/nt, γκ→g/gk.
- Direction: one way, a Latin query finding a Greek name ("kamera" finds "Κάμερα"). The reverse (Greek query finding Latin names, e.g. "σκρουτζ" for "Skroutz") is not needed: Greek users type Latin brand names in Latin.
- How often: common. Many Greeks keep the English layout active and chat in Greeklish. On a phone set to Greek, the system and Google apps get Greek names, so a user on the English layout who types "kamera" or "rythmiseis" finds nothing until they switch layouts. The keyboard is always shown here, so the layout last used is the one the user starts typing in.
- Examples: "kamera" → "Κάμερα", "xartes" / "hartes" → "Χάρτες", "epafes" → "Επαφές", "rythmiseis" / "rithmisis" → "Ρυθμίσεις", "minimata" / "mhnymata" → "Μηνύματα", "tilefono" / "thlefwno" → "Τηλέφωνο", "imerologio" → "Ημερολόγιο", "roloi" → "Ρολόι".
- Need: nice to have. Like romaji for Japanese, the mapping is ambiguous, and users can register their own search strings as a workaround. If done, generate several lenient Latin keys from the Greek name (e.g. a key where η/ι/υ/ει/οι all become "i" and ω/ο become "o", plus a more literal key), not convert the Latin query into Greek.

### Not applicable to Greek

- Two writing systems apart from Greeklish (pattern 4): none in practice. Polytonic spelling (ἀ U+1F00, ᾳ U+1FB3, etc.) decomposes under NFD, so the planned decomposition (plus pattern 2) already covers it. It is almost never used in app names (only some church or classics apps).
- Letter forms that change by position: only final sigma (pattern 1).
- Variant letter symbols ϐ ϑ ϕ ϖ ϱ ϵ: NFKC already maps them to β θ φ π ρ ε.
- Digits: Greek uses ASCII digits. Greek numerals (letters with the numeral sign ʹ U+0374) are not used in app names.
- Simplified/traditional: not applicable.
- Greek and Latin letters that look alike (Α/A, Ο/O, Ρ/P, Ε/E, Η/H, Κ/K, Τ/T, Χ/X…): users don't mix them when typing on one layout. Not needed.

## Effects of the planned decomposition

none. Greek has no letter that decomposes into another letter plus a mark and is still counted as a separate letter, as Russian й is. The tonos, dialytika and polytonic marks are all accents on the same letter, so plain-vowel queries finding accented names is exactly what Greek users expect. For Greek, the planned rule is too strict in one direction rather than too loose (pattern 2).

## Notes

- Tonos dead key: some Greek keyboards (the standard physical layout, the Samsung keyboard) enter the tonos as a separate dead key (΄) before the vowel, while Gboard uses long-press. I'm not sure whether any keyboard commits the bare tonos to the field during that in-between state, instead of holding it as composing text. If one does, the query would hold U+0384 GREEK TONOS (or U+00B4 / U+0385), which NFKC turns into a space + U+0301, so the query would suddenly match nothing for that one keystroke. Ignoring a trailing spacing accent (U+0384, U+0385, U+00B4, U+00A8) in the query may be worth it; please check on a device.
- Final sigma: Android's own `String.toLowerCase` follows the same context-dependent final sigma rule as the JDK I tested. Folding ς→σ after lowercasing makes the result independent of that rule.
- I rated pattern 2 "must" with some hesitation. The planned one-way rule already covers the common case (typing without accents). The bidirectional need comes mainly from all-caps names and accents that show up in the query, and I don't have exact counts for how many real Greek app names are written in capitals. The Greek strings for the system apps above are from memory. Please check them on a device set to Greek (e.g. Downloads may be "Λήψεις" or the app may be called "Files by Google").
- Greeklish (pattern 4) is a recognized habit, but how much people want it in a launcher is uncertain. It overlaps with the per-app search strings users can already add.
