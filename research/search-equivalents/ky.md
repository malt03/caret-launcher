# Kyrgyz (ky)

Answered from the point of view of a native Kyrgyz-speaking Android user. Kyrgyz on Android (locale `ky`) is written in Cyrillic: the Russian alphabet plus three extra letters, ң, ө, ү.

## Patterns

### 1. Kyrgyz-specific letters typed as their plain Russian look-alikes (ө→о, ү→у, ң→н)

| Kyrgyz letter | Typed instead | Code points |
|---|---|---|
| ө / Ө | о / О | U+04E9 / U+04E8 → U+043E / U+041E |
| ү / Ү | у / У | U+04AF / U+04AE → U+0443 / U+0423 |
| ң / Ң | н / Н | U+04A3 / U+04A2 → U+043D / U+041D |

- None of the three letters decomposes under NFD (checked: ң, ө and ү are atomic code points), so the planned decomposition does nothing for them. They stay separate characters, just as ø, ł and ß do.
- **Direction:** one-way. A plain letter in the query (о, у, н) should match the Kyrgyz letter in the name (ө, ү, ң). A Kyrgyz letter in the query should match only itself, because someone who bothered to type ө means ө. This is the same rule as the planned "unmarked matches marked" behaviour, extended to these three pairs.
- **How common:** very common. Many Kyrgyz speakers use a Russian keyboard layout, or a Kyrgyz layout where these letters sit on long-press or on a crowded extra row. Leaving them out and writing о/у/н is the normal way to type Kyrgyz informally (chats, search, social media). Typing "ондоо", "сурот" or "тундук" for "өңдөө", "сүрөт" or "Түндүк" is completely ordinary.
- **Examples of real app names** (Kyrgyz UI strings; exact wording may vary by app version):
  - Google Photos in Kyrgyz: "Сүрөттөр". The user types "сурот…" and today gets no hit.
  - System Settings: "Жөндөөлөр". The user types "жондоо…".
  - Kyrgyz banking and government apps whose Cyrillic names contain these letters, e.g. "Түндүк" (state e-services). Many local apps use Latin names (MBank, Elsom, O!Bank), so they are not affected.
  - A user's own search strings may also contain these letters.
- **Need:** **must**. Without it, a large share of Kyrgyz users simply cannot find system and Google apps by typing the way they normally type. The prefix-only nature of the launcher makes it worse: "Сүр…" fails at the very second letter if the user typed "у".

### 2. Reverse direction: names written with the plain letter, query with the Kyrgyz letter

- Same code points as above, reversed (ө→о, ү→у, ң→н in the *name*).
- Some apps and user-made shortcuts are themselves written without the Kyrgyz letters, e.g. "Тундук" instead of "Түндүк". A user typing correctly ("Түн…") would then miss it.
- **Direction:** this would make the pairs fully two-way.
- **How common:** uncommon. App names are usually either correctly spelled Kyrgyz (official translations) or Russian/Latin.
- **Need:** **nice to have**, at most. The one-way rule in pattern 1 covers the realistic case. Making it two-way adds little and blurs the rule that "the marked letter matches only itself".

### 3. Non-standard code points used for the same three letters

| Standard | Variant seen in older fonts and keyboards | Code points |
|---|---|---|
| ң | ӊ (en with tail), ҥ (en-ghe ligature) | U+04A3 vs U+04CA, U+04A5 |
| ө | ɵ (Latin barred o), sometimes Latin ö | U+04E9 vs U+0275, U+00F6 |
| ү | ұ (Kazakh straight u with stroke), sometimes Latin ü | U+04AF vs U+04B1, U+00FC |

- These came from the time before proper Kyrgyz keyboards and fonts existed. Today they turn up only in old web texts.
- **Direction:** variant → standard, if done at all.
- **How common:** rare in app names and in typing on modern Android (Gboard and Samsung Kyrgyz layouts produce the standard code points).
- **Need:** **not needed**.

### Other categories in the brief

- **Two scripts for one language:** Kyrgyz in Kyrgyzstan is Cyrillic. Arabic-script Kyrgyz exists in China and an informal Latin transliteration is sometimes used, but neither matters for Android app names. Typing Cyrillic phonetically to find a Latin-named app ("ватсап" for WhatsApp) is transliteration, not character equivalence. **Not needed** at this level.
- **Positional forms, simplified/traditional, number forms:** none. Kyrgyz uses ordinary digits 0–9.
- **Intermediate keyboard states:** none beyond pattern 1 (the long-press letters simply get skipped).
- **Look-alike Latin/Cyrillic letters (а/a, о/o, с/c, р/p, е/e):** these mix up only by accident with a wrong layout, and app names don't mix scripts. **Not needed.**

## Effects of the planned decomposition

Two Kyrgyz alphabet letters do decompose:

- **й** U+0439 → и U+0438 + U+0306
- **ё** U+0451 → е U+0435 + U+0308

Effects for Kyrgyz users:

- **ё → matched by е:** helpful, not inconvenient. Writing е for ё is the norm in both Russian and Kyrgyz (ё occurs mainly in Russian loanwords).
- **й → matched by и:** acceptable, with no real inconvenience. й is a separate letter, but in native Kyrgyz words it never starts a word. It appears at the end or in the middle ("үй", "кой", "айыл"), so a prefix query "и" will not pull in й-initial Kyrgyz words. It does pull in Russian loanwords starting with й ("йогурт"), and mid-word cases such as "аи…" matching "ай…". In incremental search this is minor extra noise, and nobody types и on purpose to mean "not й". If exact matches still rank above the softened ones, I see no problem.

So: none that would be a real problem. The bigger issue is the opposite: the plan does **not** cover ө/ү/ң, which matter far more to Kyrgyz users than й/ё (see pattern 1).

## Notes

- The Kyrgyz labels for Google and system apps ("Сүрөттөр", "Жөндөөлөр") are from memory of Android's Kyrgyz localization. They are very likely right in spirit (both words contain ө/ү), but the exact current strings should be checked on a device set to Kyrgyz.
- How Gboard's Kyrgyz layout places ң/ө/ү (main row vs long-press) varies by version. I am not certain of the current arrangement. The main reason people skip these letters is that they use a Russian layout, which is certain.
- "Түндүк" is cited as an example of a local service name with ү. I am not sure of the exact label of the current official app on Google Play.
- If ө/ү/ң → о/у/н is implemented, it would naturally serve other Turkic Cyrillic languages too (Kazakh ө/ү/ұ/ң/қ/ғ/һ/ә/і, Tatar, Bashkir, etc.). The mapping table there is larger, but the principle (Russian-keyboard fallback) is the same.
