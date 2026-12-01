# Estonian (et)

## Patterns

Estonian is written only in the Latin script, and every Estonian letter with a diacritic decomposes under NFD (checked with Python's `unicodedata`), so the planned one-way decomposition already covers the main thing an Estonian user wants: typing without diacritics.

| Letter | Code point | NFD |
|---|---|---|
| õ | U+00F5 | o + U+0303 (tilde) |
| ä ö ü | U+00E4 U+00F6 U+00FC | base + U+0308 (diaeresis) |
| š ž | U+0161 U+017E | base + U+030C (caron); used only in loanwords and foreign names |

Typing "o" for "õ"/"ö", "a" for "ä" and "u" for "ü" is common whenever the keyboard lacks the letters (an English layout kept on the phone, a foreign hardware keyboard), and Google and the Play Store ignore diacritics, so users expect "ohtuleht" to find "Õhtuleht", "aripaev" to find "Äripäev", and "sonumid" to find "Sõnumid" (Google Messages in Estonian). The plan handles all of these.

Remaining candidates. None of them becomes equal under the plan, and I don't think any should be added:

1. **š (U+0161) / ž (U+017E) vs "sh" / "zh"**: the official fallback when š and ž can't be typed is "sh" and "zh" (e.g. "shokolaad" for "šokolaad"). Direction if added: one way, "sh" finds "š" and "zh" finds "ž". Frequency: rare in general, and š/ž almost never occur in app names on an Estonian phone. The single-letter fallback ("s" for "š"), which is also common, is already covered by the plan. **not needed**.
2. **Informal chat substitutes: "6" for "õ" and "y" for "ü"** (e.g. "k6ik" for "kõik", "yks" for "üks"): used in chat by people typing on keyboards without the Estonian letters, because "6" sits where "õ" is on some layouts and "y" isn't used in native Estonian words. Direction if added: one way, "6" finds "õ" and "y" finds "ü". Frequency: in app search, very rare. Gboard's Estonian layout has dedicated keys for ü, õ, ö and ä, and anyone without them just leaves the diacritic off, which the plan already matches. Mapping "6" to a letter would also hurt searching for digits. **not needed**.

The other categories in the brief do not apply to Estonian: one script only (Latin), no positional letter forms, only Western Arabic digits, no Chinese characters, and no intermediate typing states (Gboard's Estonian layout commits precomposed letters; on a hardware keyboard, dead keys don't commit anything until the letter is typed).

## Effects of the planned decomposition

none

Strictly speaking, õ, ä, ö and ü are separate letters of the Estonian alphabet (sorted after w, in the order õ ä ö ü), and there are minimal pairs such as "too"/"töö" (bring/work), "tuli"/"tüli" (fire/quarrel) and "sade"/"säde" (precipitation/spark). So with the plan, "too" also finds e.g. "Töötukassa", which a purist would call a false hit. But in a launcher with a few dozen to a few hundred apps, these extra hits are harmless, and Estonians are used to every search engine ignoring diacritics. The opposite, the query without diacritics finding nothing, would be the annoying case. The one-way rule is also right: someone who bothers to type "ö" wants "ö", and "töö" should not find "too".

If the ranker can do it cheaply, putting matches that are exact down to the diacritics above diacritic-lenient matches would make even the minimal-pair cases feel right, but this is a nice-to-have, not a problem.

## Notes

- I'm fairly but not fully sure that Google Messages is labeled "Sõnumid" in the Estonian locale; the point about "sonumid" holds for any app name with "õ".
- The "6" for "õ" and "y" for "ü" habits are real in informal Estonian writing, but I don't know how widespread they still are, and I've never seen anyone use them in a search box.
- Estonian users sometimes see Finnish (ä, ö), Latvian (ā, ē, ī, ū, ķ, ļ, ņ, ģ, š, ž) or Lithuanian letters in app names. These also decompose, so they behave the same way.
