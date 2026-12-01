# Polish (pl)

## Patterns

### 1. „l” → „ł” (letter that does not decompose, typed without its stroke)

- Characters: `ł` U+0142 LATIN SMALL LETTER L WITH STROKE (`Ł` U+0141 lowercases to it). Query side: `l` U+006C.
- Direction: one-way, `l` in the query matches `ł` in the name. `ł` in the query should still match only `ł`.
- Frequency: very common. Typing Polish "bez polskich znaków" (without Polish letters) is a deep habit: on phones the Polish letters sit behind a long-press (Gboard), and many people type on an English layout or skip them for speed, writing `a c e l n o s z z` for `ą ć ę ł ń ó ś ź ż`. Polish users expect search to work this way (Google, Allegro and most Polish sites ignore diacritics). The planned decomposition already covers `ą ć ę ń ó ś ź ż` (they decompose to a base letter + ogonek U+0328, acute U+0301 or dot above U+0307). `ł` has no decomposition, so it would be the only Polish letter that breaks the habit, and it is a frequent letter.
- App name examples: "Tłumacz" (Google Translate in Polish; a user types "tlumacz" and finds nothing), city and transit apps with place names such as "Łódź", "Wrocław", "Białystok", "Kołobrzeg" (e.g. typing "lodz" or "wroclaw"), words like "Głos", "Złote", "Szkoła" in app and shortcut names. It also matters for user-registered search strings, which people will often type without Polish letters anyway.
- Inclusion: must. Without it, "type without diacritics" works for 8 of the 9 Polish letters and silently fails for `ł`. A query like "lodz" against "Łódź" fails even though `ó` and `ź` are already handled, which looks like a bug to the user.

### 2. Spelling homophones: „u” ↔ „ó”, „ż” ↔ „rz”, „h” ↔ „ch”

- Characters: `ó` U+00F3 vs `u` U+0075; `ż` U+017C vs `rz`; `h` vs `ch`.
- Direction: would have to be both ways.
- Frequency: these are the classic Polish spelling mistakes (the pairs are pronounced the same), but adult users mostly spell app names correctly or copy what they see on screen.
- Examples: "Mój Orange" typed "Muj", "Żabka" typed "Rzabka".
- Inclusion: not needed. These are spelling errors, not two accepted ways of writing the same thing, and `rz`/`ch` change the match length. Adding them would mostly add noise.

## Effects of the planned decomposition

none

`ą ć ę ń ó ś ź ż` are separate letters of the Polish alphabet (they have their own place in alphabetical order, and there are minimal pairs such as "zle"/"źle" or "laska"/"łaska"), but a Polish user is not bothered when `a` matches `ą`, `s` matches `ś` or `z` matches `ż`/`ź`. That is exactly how they are used to searching, because typing without Polish letters is so common. In a launcher, where the goal is to find an app in a few keystrokes, the minimal pairs do not matter. The one-way rule (typing `ś` does not match `s`) also matches intuition: if I take the trouble to type the Polish letter, I mean that letter.

## Notes

- Polish is written only in the Latin script, uses only ASCII digits, and has no positional letter forms or simplified/traditional split. Nothing needed for those categories.
- Keyboard: Gboard's Polish layout gives the Polish letters by long-press on the base letter (or as a direct key on some layouts); the Polish programmer's layout on PCs uses AltGr + letter. Neither produces an intermediate character that differs from the final letter, so there is no composing state to handle.
- Old ASCII conventions for Polish letters (e.g. `x` for `ź`, or a trailing apostrophe) existed in early chat/SMS days but are practically unused now. Not worth supporting.
- A side effect of the one-way rule: if an app name is officially written without Polish letters (some brands drop them for international use, e.g. a "Zabka"-style spelling) and the user types the Polish letter, it will not match. I don't know a concrete real app where this is a problem, so I didn't list it as a pattern.
- I am fairly but not completely sure that Google Translate's launcher label in Polish is "Tłumacz" (the Play Store title is "Tłumacz Google"). The place names are certain; the specific transit apps that show them were not checked.
