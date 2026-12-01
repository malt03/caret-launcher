# Latin American Spanish (es-rUS)

## Patterns

Almost everything a Latin American Spanish user needs is already covered by NFKC, lowercasing, and the planned one-way NFD tolerance. Users drop accent marks all the time when they type (`camara` for «Cámara», `configuracion` for «Configuración», `galeria` for «Galería», `musica` for «Música»), and they often type `n` for `ñ` (`senal` for «Señal», `pequeno`). The planned rule handles both: á/é/í/ó/ú/ü/ñ all decompose under NFD. The ordinal indicators ª (U+00AA) and º (U+00BA), as in «Nº», already become a/o under NFKC.

The one pattern left over goes the other way:

- **Accented query letter → the same letter without the mark in the app name**
  - Characters: á U+00E1 → a U+0061, é U+00E9 → e U+0065, í U+00ED → i U+0069, ó U+00F3 → o U+006F, ú U+00FA → u U+0075, ü U+00FC → u U+0075, ñ U+00F1 → n U+006E
  - Direction: the accented query would also find the unaccented name (`cámara` finds «Camara», `teléfono` finds «Telefono»). The planned unaccented → accented direction stays as it is, so in practice this makes the rule two-way for Spanish vowels and ñ.
  - Frequency: low. Most people leave the accents out when searching. It still happens in two ways:
    1. The user types the word correctly with its accent out of habit, or the keyboard puts the accent in: Gboard's Spanish suggestions and autocorrect insert accents. In a field that keeps autocorrect on, `telefono` can become «teléfono».
    2. The app name leaves the accent out. Brands, all-caps labels and apps that were not localized carefully often drop accents (for example, an app labeled «Camara» or «Musica», or a bank app that writes «Credito» for «Crédito»). The system apps localized by Google and Samsung (Teléfono, Cámara, Configuración, Galería, Calculadora) do have accents.
  - Real app names: the system apps above always have accents. Unaccented third-party labels exist, but I can't name a specific current Play Store app that is sure to have one (see Notes).
  - Inclusion: **nice to have**. Google Search, Play Store search and Android's own Settings search all treat accents as the same in both directions, so Spanish speakers expect it. Missing it is not a serious problem, because few people type the accent in a launcher search.

Considered and not needed:

- b/v, s/c/z (seseo), ll/y (yeísmo), silent h (`ola` vs «Hola»): these are spelling mistakes, not alternative spellings of the same thing. Matching them would add noise. **Not needed.**
- Other digits: Latin American Spanish uses only ASCII digits. **Not needed.**
- Keyboard intermediate states: on Gboard, SwiftKey and Samsung Keyboard (Spanish/LatAm layouts), ñ has its own key and accented vowels come from long-pressing, so no half-finished character reaches the field. **Not needed** (see Notes about hardware keyboards).
- Inverted punctuation ¿ ¡ and the digraphs ch/ll: these don't appear in app names in any way that matters for search. **Not needed.**

## Effects of the planned decomposition

none

Officially, ñ is a separate letter of the Spanish alphabet (it sorts after n, and ICU's Spanish collation treats it as a separate primary letter). Even so, `n` finding «ñ» is what users want, not a problem. People routinely write n for ñ when it is missing (URLs, email addresses, usernames, old systems), and every major search box they use matches n to ñ. Some spurious matches will appear, for example `ano` finding «año» or `una` finding «Uña…». App names are few and short, so these won't matter in practice. The other direction stays strict (`ñ` does not find «n»), which is also fine.

ü (as in «pingüino», «Güero») finding with plain u is likewise wanted.

## Notes

- I'm not sure how often real Latin American app labels leave accents out. It is common in brand names and in older or less carefully localized apps, but I couldn't confirm specific current Play Store labels, so I left out concrete names rather than guess.
- The «nice to have» two-way accent rule may matter less than I think if the search field turns off autocorrect and suggestions (`TYPE_TEXT_FLAG_NO_SUGGESTIONS` / `VISIBLE_PASSWORD`). In that case accented queries only come from users typing the accent on purpose.
- Hardware keyboards with the Latin American layout use dead keys (´ ¨ ` ^). As far as I know, Android combines them in `KeyCharacterMap` before the text reaches the field, so a lone «´» (U+00B4) should never end up in the query. I haven't checked this on a device. If a lone spacing accent could ever be committed, ignoring U+00B4 / U+00A8 in queries would be a cheap safeguard.
- Spaces and hyphens inside brand names (`mercadopago` vs «Mercado Pago», `wifi` vs «Wi-Fi») cause real mismatches, but they are not specific to Spanish and fall outside character equivalence, so I didn't list them as patterns.
