# Swedish (svenska)

Answered from the point of view of a native Swedish Android user.

Swedish uses the Latin alphabet plus three extra letters at the end: `å` (U+00E5), `ä` (U+00E4), `ö` (U+00F6) (uppercase `Å` U+00C5, `Ä` U+00C4, `Ö` U+00D6). All three decompose under NFD (`a` + U+030A, `a` + U+0308, `o` + U+0308). `é` (U+00E9) appears in loanwords and names ("idé", "café", "Åhléns") and also decomposes. There is one script, no positional letter forms, only Western Arabic digits, no Chinese characters, and the Swedish Gboard layout has dedicated `å`, `ä`, `ö` keys that commit the letter directly, so there are no intermediate composing states.

## Patterns

No must-have pattern. The planned decomposition already covers the usual Swedish fallback, which is to drop the ring and the dots (`a`, `o`) when the letters are not at hand: domain names ("skanetrafiken.se", "lansforsakringar.se", "forsakringskassan.se"), e-mail addresses, and typing on an English layout. So `vasttrafik` finding "Västtrafik To Go", `lansf` finding "Länsförsäkringar", `forsak` finding "Försäkringskassan", `skane` finding "Skånetrafiken" or `vader` finding "Väder" is exactly what a Swedish user expects.

Candidates considered:

### 1. `ö` (U+00F6) and `ø` (U+00F8), `ä` (U+00E4) and `æ` (U+00E6)

- Direction: one way. Query `ö` matches `ø`, query `ä` matches `æ`. The reverse is not needed (a Swede rarely types `ø` / `æ`).
- How often: rare. These are the Danish/Norwegian forms of the same letters; Swedish collation (CLDR) even sorts `æ` with `ä` and `ø` with `ö`, and Swedes read "Ø" as "Ö". It only matters when a Swede types the Swedish letter to find a Danish or Norwegian name, for example `sö` for "Søstrene Grene" (a Danish chain with shops in Sweden). Most Swedes would type `so` instead, which under the plan does not find `ø` either (`ø` does not decompose).
- App names: "Søstrene Grene" (I am not sure it has an Android app in Sweden); Norwegian/Danish brands used in Sweden mostly have ASCII names ("Vy", "Jysk", "Netto").
- Importance: nice to have (low). If the Danish/Norwegian answers lead to adding `o` → `ø`, adding `ö` → `ø` and `ä` → `æ` as well would make the Nordic letters consistent.

### 2. `ä` / `ö` and `ae` / `oe`

- Direction: would be one way (query `ae` / `oe` matches `ä` / `ö`).
- How often: very rare in Swedish. This is the German fallback; Swedes write `a` / `o`.
- Importance: not needed.

### 3. `w` (U+0077) and `v` (U+0076), `ü` (U+00FC) and `y` (U+0079)

- Direction: would be both ways.
- How often: never in search. Swedish dictionaries sorted `w` together with `v` until 2006, and Swedish collation sorts `ü` with `y`, but these are sorting conventions only. Nobody types `v` to find "Wish" or `y` to find a name with `ü`. (`u` finding `ü` is already covered by decomposition.)
- Importance: not needed.

## Effects of the planned decomposition

none (only mild noise)

`å`, `ä`, `ö` are separate letters in Swedish (they sort after `z`, and there are many minimal pairs: "far" / "får", "har" / "här", "for" / "för", "mal" / "mål"), so to a Swede they are not "a/o with an accent". Even so, `a` finding `ä` and `o` finding `ö` does not feel wrong the way Russian `и` finding `й` would, because Swedes already write `a` / `o` for `å` / `ä` / `ö` whenever the letters are missing (URLs, older systems, foreign keyboards), and the search services they use (Google, Play Store, Spotify) ignore the ring and the dots.

The cost is a few extra matches while typing the first letters. For example `ka` finds "Kamera", "Kalender" and "Kartor" but also any app starting with "Kå..."/"Kä..."; `va` finds "Väder" and "Västtrafik To Go" as well as "Valuta..."-type names; `fo` finds "Foto" and also "Försäkringskassan". With the number of apps on a phone this is harmless, and the next letter usually separates them. If the ranking can prefer the candidate that matches without ignoring a diacritic (so `fo` ranks "Foto" above "Försäkringskassan" within the same match type), that would remove even this; nice to have, not a requirement.

The one-way direction is right: a user who types `ö` or `å` means that letter and should not get o-/a-words (`för` must not find "Foto" or "Formulär"; `mål` must not find "Mail").

## Notes

- I am confident about the letters, the fallback habit and the direction. I am less sure about some exact Play Store names: "Väder" (Samsung's and other weather apps' Swedish label), "Kartor" (Google Maps is often just "Maps" on Swedish phones), "Foto" (Google Photos' Swedish label) and whether "Søstrene Grene" has an app. "Västtrafik To Go", "Skånetrafiken", "Länsförsäkringar", "Försäkringskassan" and "Åhléns" I am fairly confident about.
- I believe long-pressing `ä` / `ö` on the Swedish Gboard layout offers `æ` / `ø`, but I have not checked this; it does not change the recommendation.
- Some common Swedish variations are not character equivalences and are left out of Patterns: `&` versus `och` ("H&M"), names with or without a space ("SVT Play" / "svtplay"), and numbers versus names ("1177 Vårdguiden" typed as `1177` or `vårdguiden`). The last two are handled by the existing partial match and the user's own search texts.
- Finland-Swedish users type the same letters, so the same reasoning applies to them.
