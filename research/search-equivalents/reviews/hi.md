# Review of the search tests: Hindi (hi)

Reviewed by the native Hindi speaker who wrote `../hi.md`. Methods: `hiNukta`, the Devanagari rows of `marksTypedAsCharactersMatchAsBefore`, and the `// hi` row of `digitsOfEveryScriptAreAscii`. I checked the code points with Python's `unicodedata`.

## Verdict

ok

Every expected result is what a Hindi user wants under the stated rules, and every code point is right:

- `hiNukta`:
  - Row 1: the name is फ U+092B + nukta U+093C + ो U+094B + न U+0928.
  - Row 2: the name starts with the precomposed फ़ U+095E.
  - Row 3: the query has the decomposed nukta and the name has none.
  - Row 4: precomposed क़ U+0958 against क U+0915 + U+093C.
- `marksTypedAsCharactersMatchAsBefore`: "किताब" is क ि त ा ब. "क्ष" is क + virama U+094D + ष U+0937.
- `digitsOfEveryScriptAreAscii`: "१२" is U+0967 U+0968.

Notes on the individual rows:

- ("फोन" to "फ़ोन") gives PREFIX, in both forms: this is the most important Hindi row. "फ़ोन" is the Hindi label of the Phone app, and most people type "फोन". PREFIX rather than EXACT is fine, because the app is still found.
- ("फ़ोन" to "फोन") gives null: it would be nicer to find it, but the rules say the reverse direction is not handled now. That is acceptable. A user who carefully types the nukta mostly searches labels that also have it.
- ("कि" to "कताब") gives null and ("क" / "कि" to "किताब"): correct. Matras are typed as their own keys, so the vowel sign is real content and must not be dropped.
- ("कष" to "क्ष") gives null: correct. Nobody types क्ष as कष. Every keyboard types क्ष either with the virama (क ् ष) or with a single key that gives the same sequence.
- ("१२" to "12") gives EXACT: correct and useful (Inscript, and Gboard with Devanagari digits).

## Changes

none

## Additions

All in Hindi. They cover cases the current rows do not pin down.

```kotlin
// hiNukta
("ड" to "\u095C") gives PREFIX,      // precomposed ड़ U+095C, a distinct letter, but ड is how people type it and its half-typed state
("बडा" to "बड़ा") gives PREFIX,       // nukta in the middle of a word, very common misspelling
("घड" to "घड़ी") gives PREFIX,        // Clock app label; half-typed state before the nukta key
("जोमैटो" to "ज़ोमैटो") gives PREFIX,  // Zomato, nukta on the first letter
("फाइल" to "फ़ाइलें") gives PREFIX,    // Files app label
("\u095E" to "फ\u093Cोन") gives PREFIX, // precomposed फ़ U+095E query, decomposed name
("फ\u093Cो" to "\u095Eोन") gives PREFIX, // decomposed query, precomposed फ़ U+095E name
("ड\u093C" to "ड") gives null,        // a letter with the nukta finds only that letter
("ज़" to "फ़ोन") gives null,          // the nukta alone does not make different letters match
```

Why: the existing rows only test the nukta on the first letter with a full word. A mid-word nukta, the in-between typing state, and ड़ / ढ़ are the cases a Hindi user hits most (बड़ा, पढ़ाई, घड़ी, सड़क).

```kotlin
// zeroWidthCharactersAreIgnored
("क्ष" to "क्\u200Dष") gives EXACT,   // hi: ZWJ to force the half form
("क्ष" to "क्\u200Cष") gives EXACT,   // hi: ZWNJ to show the visible virama
```

Why: these joiners appear in Hindi text copied from the web. They are already covered for te / kn / si, but a Devanagari row would guard the virama + joiner order.

```kotlin
// digitsOfEveryScriptAreAscii
("९९acres" to "99acres") gives EXACT,   // hi: digits mixed with Latin letters
("dream११" to "Dream11") gives EXACT,
```

Why: real Indian app names mix ASCII letters and digits ("99acres", "Dream11", "1mg"), and a Devanagari-digit keyboard puts Devanagari digits next to Latin letters.

```kotlin
// marksTypedAsCharactersMatchAsBefore (documents what is deliberately not handled)
("मां" to "माँ") gives null,           // anusvara U+0902 vs chandrabindu U+0901: not merged
("हिंदी" to "हिन्दी") gives null,       // anusvara vs half nasal: not merged
("डाक्टर" to "डॉक्टर") gives null,      // ा vs candra o ॉ: not merged in Hindi (unlike the gu table)
("कि" to "की") gives null,            // short i does not find long i
```

Why: these pin down that the rules do not merge Hindi spelling variants by accident. If you later add an anusvara / chandrabindu rule (nice to have in `../hi.md`), flip the first two.

## Notes

- `guCandraVowels` makes Gujarati candra vowels EXACT with the plain vowels both ways, but Hindi gets no such rule ("डाक्टर" does not find "डॉक्टर"). That is acceptable for Hindi: in my answer this was "nice to have (low)", and ा vs ॉ is a real contrast ("काल" / "कॉल"). Please make sure the Gujarati table is limited to Gujarati code points (U+0A80 block) and does not touch Devanagari ॉ U+0949 / ऑ U+0911.
- `mrCandraA` (ॲ U+0972 = अ + ॅ) is Devanagari but Marathi. It does no harm for Hindi, since ॲ is not used in Hindi.
- NFKC composes न + nukta into ऩ U+0929, and ऱ U+0931 and ऴ U+0934 likewise, whereas U+0958-U+095F stay split. The implementation has to decompose these again so that "न" finds "ऩ". This is rare in Hindi, so I did not add a row. It would be a cheap guard if the implementation handles the two groups differently.
- I did not run the tests. I only reviewed the expected values.
- Still the biggest gap for Hindi users, and out of scope as stated: typing in Latin letters (Hinglish) against Devanagari labels such as "कैमरा" or "घड़ी".
