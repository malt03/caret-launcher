# Serbian (Latin script, b+sr+Latn)

## Patterns

### 1. đ / Đ (U+0111 / U+0110) written as "dj" (or "d")

- Characters: `đ` U+0111 (uppercase `Đ` U+0110, which lowercases to U+0111). It has no canonical decomposition, so the planned NFD step does not touch it.
- Direction: one way. Query "dj" (and arguably plain "d") finds `đ`; `đ` in the query only finds `đ`.
  - "dj" → `đ`: the standard ASCII fallback ("Djokovic" for "Đoković", "uredjaj" for "uređaj").
  - "d" → `đ`: matches how the other letters behave under the plan (`c` finds `č`, `s` finds `š`). Some people type a bare "d" when they skip diacritics ("Dorde" for "Đorđe", "uredaj").
- Frequency: very high. A lot of Serbian text on phones is typed without diacritics ("ošišana latinica"). `đ` is the only one of the five diacritic letters (č, ć, š, ž, đ) that the planned decomposition does not cover.
- Example app names: "Pronađi uređaj" (Google Find My Device, as I recall the Serbian Latin label), and user-added search words or contact-style names like "Đorđe". The letter is fairly common inside words ("uređaj", "između", "međunarodni", "građanin").
- Inclusion: **must** for "dj" → `đ`; **nice to have** for "d" → `đ`.

### 2. Serbian Cyrillic vs. Serbian Latin (two scripts for the same language)

- Characters: Serbian Cyrillic U+0400–U+045F, which maps one to one onto Latin (Gaj's alphabet), except that three Latin digraphs are single Cyrillic letters:
  - `lj` ↔ `љ` U+0459, `nj` ↔ `њ` U+045A, `dž` ↔ `џ` U+045F
  - `đ` ↔ `ђ` U+0452, `ć` ↔ `ћ` U+045B, `č` ↔ `ч` U+0447, `š` ↔ `ш` U+0448, `ž` ↔ `ж` U+0436, `j` ↔ `ј` U+0458 (Cyrillic `ј`, not `й`)
  - the rest are plain letters: a↔а, b↔б, v↔в, g↔г, d↔д, e↔е, z↔з, i↔и, k↔к, l↔л, m↔м, n↔н, o↔о, p↔п, r↔р, s↔с, t↔т, u↔у, f↔ф, h↔х, c↔ц
- Direction: both ways, so a Latin query finds a Cyrillic name and a Cyrillic query finds a Latin name. Serbian users switch scripts all the time, and many keep both keyboards installed. Ideally the Latin side also gets the diacritic-free fallback, so that `c` finds `ч`/`ћ`/`ц`, `s` finds `ш`/`с`, `z` finds `ж`/`з`, `dj`/`d` finds `ђ`, and `dz` finds `џ`.
- Frequency: medium for someone whose system locale is Latin. System and Google apps show Latin labels for this locale. Still, some apps from Serbian publishers (public sector, media, banks) show Cyrillic labels, and users may type Cyrillic search words. In Serbia, both scripts are in everyday use.
- Example app names: Cyrillic-labeled Serbian apps such as "еУправа" or "РТС Планета", next to Latin ones like "Podešavanja", "Poruke" and "Kamera". The exact labels of third-party apps may vary (see Notes).
- Inclusion: **nice to have**, with fairly high priority. Without it, the result for a user with Cyrillic-labeled apps is "I typed the name and it isn't there", which feels like a bug.

### 3. Confusion between č and ć (and between dž and đ)

- Characters: `č` U+010D (c + U+030C) vs. `ć` U+0107 (c + U+0301). Also `dž` vs. `đ` U+0111.
- Direction: both ways (`č` ↔ `ć`).
- Frequency: low to medium. Many speakers, especially in some regions and in casual writing, do not reliably tell the two apart in spelling ("kuča" for "kuća", "čevapi"/"ćevapi"). Most users who type the diacritic get it right for app names, though, and anyone who is unsure just types plain "c", which already matches both under the planned decomposition.
- Example app names: names containing "Pomoć", "Kućni …", "Čitač …".
- Inclusion: **not needed**. The planned rule (plain `c` finds both) covers the practical case.

### 4. Ð (U+00D0, Icelandic eth) used instead of Đ (U+0110)

- Characters: `Ð` U+00D0 lowercases to `ð` U+00F0, while `Đ` U+0110 lowercases to `đ` U+0111. The capital forms look identical, and some fonts and older input methods produce U+00D0 for a Serbian/Croatian capital Đ.
- Direction: both ways between `ð` and `đ` (after lowercasing).
- Frequency: rare. It mostly shows up in legacy text and only in capitals.
- Inclusion: **not needed** (at most nice to have).

### 5. Typing č/š/ž as "ch"/"sh"/"zh" (or "cj"/"tj" for ć)

- Direction: one way ("ch" → `č`, "sh" → `š`, "zh" → `ž`).
- Frequency: low. A few people use English-style digraphs, but the common fallback is simply dropping the diacritic (c, s, z), which the planned decomposition already handles.
- Inclusion: **not needed**.

The other categories from the brief do not apply to Serbian (Latin):
- Positional letter forms: none.
- Digit variants: none (only ASCII digits are used).
- Simplified/traditional Chinese: not applicable.
- Keyboard in-progress states: none. Gboard's Serbian Latin layout enters č, ć, š, ž, đ as finished characters through dedicated keys or long-press, with no composing stage.

## Effects of the planned decomposition

none

The planned decomposition makes `c` find `č` and `ć`, `s` find `š`, and `z` find `ž`. Although these are separate letters of the Serbian alphabet (it has 30 letters), Serbian users would see this as desirable, not as an error. Typing without diacritics is so common that people already expect "podesavanja" to find "Podešavanja". The only side effect is a few extra prefix or substring matches (for example "c" also matching names that start with "Č"/"Ć"), and these are harmless.

## Notes

- `dž`, `lj` and `nj` exist as single Unicode code points (U+01C4–U+01CC: `Ǆ ǅ ǆ Ǉ ǈ ǉ Ǌ ǋ ǌ`), but they are almost never used in practice. NFKC already turns them into two letters (`dž` = d + ž, which NFD then splits into d + z + caron), so the current normalization handles them and nothing more is needed.
- Because of the one-way rule, a query with a diacritic does not find a name written without one (typing "pošta" does not find an app labeled "Posta"). Serbian app names and store listings are often written without diacritics, so a user who types correct diacritics can miss them. This is a general feature of the one-way design, not something specific to Serbian. Since most users type the plain letters anyway, I would keep it one-way, but it is a borderline call.
- For the Cyrillic↔Latin mapping, the Latin digraphs "lj", "nj" and "dž" are not always single letters. In a few words they are two separate letters ("injekcija" = инјекција, "konjunkcija" = конјункција, "nadživeti" = надживети). A Latin → Cyrillic match should therefore accept both `nj` → `њ` and `nj` → `нј`. These words are rare in app names, so getting this wrong would have little effect.
- I am not certain about the exact current labels of the Serbian third-party apps mentioned ("еУправа", "РТС Планета"), or whether Google Find My Device is labeled exactly "Pronađi uređaj" in sr-Latn. Treat them as illustrative.
- On Android, `b+sr+Latn` does not fall back to Cyrillic `sr` resources (its CLDR parent is root), so an app that only has Cyrillic `sr` strings shows its default (often English) label to a Latin-locale user. That makes Cyrillic labels less common for this locale than for `sr` (Cyrillic) users. This is why I rated pattern 2 nice to have rather than must; for `sr` (Cyrillic) users I would rate it higher.
