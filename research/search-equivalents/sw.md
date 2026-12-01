# Swahili (sw)

Standard Swahili (Kiswahili sanifu) is written only in the Latin script with plain ASCII letters. The alphabet has
no diacritics and no special letters (no c-cedilla, no ñ, no dotless i); `q` and `x` are simply unused. Digits are
always ASCII 0-9. Most of the brief's list therefore does not apply. The things a Swahili user would actually miss
come from two punctuation marks that sit inside words: the apostrophe of the `ng'` sound, and the hyphen in East
African mobile-money and e-government brand names.

## Patterns

### 1. Apostrophe variants: ' (U+0027), ’ (U+2019), ʼ (U+02BC)

- Characters: U+0027 APOSTROPHE (what Gboard and SwiftKey insert), U+2019 RIGHT SINGLE QUOTATION MARK (typical in
  professionally translated or typeset strings), U+02BC MODIFIER LETTER APOSTROPHE (occasionally used by
  linguists and some fonts/keyboards for the `ng'` letter).
- Why it matters in Swahili: the apostrophe is part of ordinary spelling. `ng'` (velar nasal, as in English
  "singer") is written with it and is distinct from `ng` (as in "finger"): `ng'ombe` (cow), `ng'ambo` (abroad),
  `ng'aa` (shine), `ng'oa` (uproot), `ng'ang'ania`, `Ng'ong'o`, and many personal and place names.
- Direction: both ways (the user does not consciously choose one apostrophe over another).
- How often: the `ng'` letter is common in running text but uncommon in app names; a mismatch needs a label that
  uses U+2019/U+02BC and a user who types U+0027, so it is rare. But when it happens it looks like a bug.
- Examples: user-registered search words such as `ng'ombe` for a livestock/farming app, apps or shortcuts named
  after places or people (`Ng'ambo`, `Ng'ang'a`), Swahili dictionary/news app labels.
- Need: nice to have.

### 2. Apostrophe omitted in the query: `ngombe` should find `Ng'ombe`

- Characters: U+0027 (or U+2019/U+02BC) present in the name, absent in the query.
- Direction: one-way. A query without the apostrophe should match a name with it (`ngombe` -> `Ng'ombe`). A query
  with the apostrophe need not match a name without it, though in practice that would also be harmless because
  many people spell `ng'` words as plain `ng` anyway.
- How often: common for anyone who types `ng'` words. On phone keyboards the apostrophe is on the symbol layer,
  and in SMS/WhatsApp-style writing the apostrophe is very often dropped (`ngombe`, `ngambo`). Prefix search
  already handles `ng` -> `Ng'ombe`, but typing `ngo...` fails because the apostrophe sits right after `ng`.
- Examples: `ngombe` -> `Ng'ombe`, `ngambo` -> `Ng'ambo`.
- Need: nice to have. This is "the name side may skip an apostrophe", i.e. it could be treated like a skippable
  combining mark (one-way).

### 3. Hyphen, space or nothing: `M-Pesa` / `M Pesa` / `Mpesa`, `eCitizen` / `e-Citizen`

- Characters: - (U+002D) and dash-like characters that NFKC does not fold to it: ‐ (U+2010), ‑ (U+2011),
  – (U+2013), — (U+2014), − (U+2212); space (U+0020).
- Direction: ideally a query without a separator finds a name with a hyphen or space (`mpesa` -> `M-PESA`), and a
  hyphen in the query matches a space in the name and vice versa (`m pesa` <-> `M-Pesa`).
- How often: common, and it hits some of the most-opened apps in East Africa. Mobile money is written with an
  `M-` prefix in brands but users (and ads, and SMS) write `mpesa`, `Mpesa`, `M Pesa` interchangeably.
- Examples: `M-PESA` (Safaricom, Kenya; Vodacom M-Pesa, Tanzania), `M-Shwari`, `M-Pawa`, `M-Kopa`,
  `eCitizen` (Kenya e-government, often written `e-Citizen`), `T-Kash`. Partial matching already makes `pesa` find
  `M-PESA`; what fails is the joined form `mpesa`, which is exactly what most users type.
- Need: nice to have (close to must for Kenyan/Tanzanian users, because `mpesa` is the natural query for one of
  their most-used apps). This is a language-independent punctuation rule rather than a Swahili letter
  equivalence.

### Not applicable

- Two scripts: Swahili was historically written in Arabic script (Ajami), but it is not used for app names or
  typed on phones today.
- Positional letter forms, undecomposable letters with a common substitute, confusable mixes, other digit
  systems, simplified/traditional Chinese, keyboard intermediate states (no compose/dead keys are needed for
  Swahili): none.
- Spelling variants of loanwords (`Kurani` / `Qurani` / `Qur'ani`, `simu janja` / `simujanja`, `intaneti` /
  `intanet`): word-level, not character rules. User-registered search words are the right tool.

## Effects of the planned decomposition

none

Swahili has no letters with diacritics, so nothing that is a separate letter in Swahili becomes matchable by a
plain letter. The accented letters a Swahili user meets are in foreign names (`Pokémon`, `Café`, French names
in the eastern DRC), and there an unaccented query finding them is what the user wants.

## Notes

- I am not certain which apostrophe Swahili app labels actually use; most Android string resources use straight
  U+0027, in which case pattern 1 rarely triggers. Pattern 2 (dropping the apostrophe) matters more.
- Android's Swahili translations of system apps (`Picha`, `Kamera`, `Mipangilio`, `Ujumbe`, `Simu`, `Anwani`,
  `Saa`, `Kalenda`, `Faili`) contain no apostrophes or hyphens, so patterns 1 and 2 mainly affect third-party
  apps and user-registered search words.
- Many Swahili speakers keep the phone in English, so many searched names are English; pattern 3 (`mpesa`)
  applies regardless of the phone language.
- Ignoring hyphens/spaces can create matches across word boundaries; I would still want it for `mpesa`, but
  whether to also ignore spaces is a broader design decision for all languages.
- I treat the `M-PESA` label as uppercase with a hyphen based on the brand's usual styling; the exact launcher
  label may be `M-PESA`, `M-Pesa`, or `MPESA` depending on country and app version.
