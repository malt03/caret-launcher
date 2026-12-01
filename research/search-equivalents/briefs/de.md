Antworte bitte als Android-Nutzer, dessen Muttersprache Deutsch ist.

## Hintergrund

Caret Launcher ist eine Android-Home-App, bei der die Tastatur immer sichtbar ist. Bei jedem Zeichen, das man in das Suchfeld tippt, sucht sie nach Apps. Durchsucht werden die App-Namen und die Suchbegriffe, die die Nutzer selbst eintragen. Es gibt drei Arten von Treffern: genauer Treffer, Präfixtreffer (passt vom Anfang an) und Teiltreffer (passt irgendwo in der Mitte).

Derzeit werden vor dem Vergleich sowohl die Suchanfrage als auch der App-Name wie folgt normalisiert:

1. Unicode-NFKC (Vollbreite-Buchstaben und -Ziffern werden zu Halbbreite, halbbreite Katakana zu Vollbreite)
2. Umwandlung in Kleinbuchstaben
3. Eine Sonderbehandlung nur für das Japanische: Katakana wird in Hiragana umgewandelt. Im Japanischen schreibt man dasselbe Wort mal in Hiragana, mal in Katakana; deshalb findet man mit „あ“ das Wort „アプリ“ und mit „ア“ das Wort „あぷり“.

Zusätzlich ist Folgendes geplant:

- Jedes Zeichen wird in die kanonische Unicode-Zerlegung (NFD) überführt, und die Kombinationszeichen (Akzente, Dakuten usw.), die sich von vorkomponierten Zeichen abspalten, werden nur in einer Richtung großzügig behandelt.
  - Ein Zeichen ohne Zeichen trifft auch ein Zeichen mit Zeichen („e“ trifft „è“, „は“ trifft „ば“, „resu“ trifft „Résumé“).
  - Ein Zeichen mit Zeichen trifft nur ein Zeichen mit demselben Zeichen („é“ trifft „e“ nicht).
  - Die Position spielt keine Rolle („はあ“ trifft „ばあ“).
- Zeichen, die sich nicht zerlegen lassen, bleiben wie bisher verschiedene Zeichen („ø“ und „o“, „ł“ und „l“, „ß“ und „ss“ usw.).
- Zeichen, die von Haus aus als eigene Zeichen getippt werden, etwa Hangul-Silben, thailändische Vokal- und Tonzeichen oder Devanagari-Vokalzeichen, werden wie bisher als gewöhnliche Zeichen verglichen.

## Was ich wissen möchte

1. Gibt es in Deutsch Zeichen- oder Schreibweisenpaare, die mit der obigen Normalisierung und Zerlegung nicht gleich werden, die Nutzer bei der Suche aber – ähnlich wie Hiragana und Katakana im Japanischen – als dasselbe behandelt sehen möchten? Mögliche Beispiele (es genügt, was auf Deutsch zutrifft):
   - zwei Schriftsysteme, die dieselbe Sprache schreiben
   - Zeichenformen, die sich je nach Position ändern, etwa am Wortende
   - nicht zerlegbare Zeichen und die Schreibweise, die stattdessen häufig getippt wird
   - schwankende Unterscheidung ähnlicher Zeichen
   - Arten von Ziffern
   - vereinfachte und traditionelle chinesische Schriftzeichen
   - Zwischenzustände beim Tippen auf der Tastatur, die sich vom fertigen Zeichen unterscheiden
2. Soll jedes Paar in beiden Richtungen als gleich gelten oder nur in einer Richtung (welches trifft welches)?
3. Kann die geplante Zerlegung für Nutzer des Deutschen zu unangenehmen Ergebnissen führen? Zum Beispiel wird das russische „й“ in „и“ und ein Zeichen zerlegt, sodass „и“ nun „йогурт“ trifft. Wie empfindest du es, wenn etwas, das in deiner Sprache als eigenes Zeichen gilt, bei einer Eingabe ohne Zeichen getroffen wird?

## Wie du antwortest

Schreibe die Antwort in der folgenden Form nach /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/de.md. Schreibe auf Englisch, aber lass die Beispielzeichen und -wörter auf Deutsch.

- `## Patterns`: pro Paar die Zeichen (auch mit Codepoints), die Richtung (beidseitig oder von welchem auf welches), wie häufig es vorkommt, Beispiele wie tatsächlich vorhandene App-Namen auf Android, und wie nötig es ist (must / nice to have / not needed)
- `## Effects of the planned decomposition`: falls es unangenehme Beispiele gibt, das Beispiel und der Grund; falls nicht, „none“
- `## Notes`: Punkte, bei denen du unsicher warst oder dir nicht sicher bist

Wenn nichts zutrifft, schreibe unter `## Patterns` „none“. Du musst nichts erzwingen.
