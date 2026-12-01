Rispondi come un utente Android di madrelingua italiana (italiano).

## Contesto

Caret Launcher è un'app Home per Android in cui la tastiera è sempre visibile. A ogni carattere digitato nel campo di ricerca, cerca le app. Cerca tra i nomi delle app e tra le stringhe di ricerca che l'utente ha registrato di persona. I tipi di corrispondenza sono tre: corrispondenza esatta, corrispondenza all'inizio (il testo coincide dal principio) e corrispondenza parziale (il testo coincide a metà).

Attualmente, prima del confronto, sia la query sia il nome dell'app vengono sottoposti alla seguente normalizzazione.

1. NFKC di Unicode (i caratteri alfanumerici a larghezza piena diventano a larghezza normale, i katakana a mezza larghezza diventano a larghezza piena)
2. Conversione in minuscolo
3. Un trattamento speciale riservato al giapponese: il katakana viene convertito in hiragana. In giapponese la stessa parola si scrive sia in hiragana sia in katakana, quindi si fa in modo che 「あ」 trovi 「アプリ」 e 「ア」 trovi 「あぷり」

In aggiunta, è previsto quanto segue.

- Ogni carattere viene sottoposto alla scomposizione canonica Unicode (NFD) e i segni combinanti che si separano dai caratteri precomposti (accenti, dakuten e così via) vengono trattati in modo permissivo in una sola direzione.
  - Un carattere senza segno trova anche il carattere con il segno (「e」 trova 「è」, 「は」 trova 「ば」, 「resu」 trova 「Résumé」)
  - Un carattere con un segno trova solo i caratteri con lo stesso segno (「é」 non trova 「e」)
  - La posizione non conta (「はあ」 trova 「ばあ」)
- I caratteri che non si scompongono restano, come ora, caratteri distinti (「ø」 e 「o」, 「ł」 e 「l」, 「ß」 e 「ss」 e così via).
- Anche i caratteri che nascono già come caratteri distinti, come le sillabe dell'hangul, le vocali e i segni tonali del thai, i segni vocalici del devanagari, vengono confrontati come caratteri normali, come ora.

## Cosa vorrei sapere

1. In italiano (lingua italiana) esistono coppie di caratteri o di modi di scrivere che, come l'hiragana e il katakana in giapponese, la normalizzazione e la scomposizione descritte sopra non rendono uguali, ma che gli utenti vorrebbero fossero trattati come la stessa cosa nella ricerca? Ecco alcuni esempi possibili (basta considerare quelli che valgono per l'italiano).
   - Due sistemi di scrittura per la stessa lingua
   - Forme di una lettera che cambiano a seconda della posizione, come la forma finale di parola
   - Caratteri che non si scompongono e il modo in cui si scrive di solito al loro posto
   - Oscillazioni nella scelta tra caratteri simili
   - Tipi di cifre
   - Cinese semplificato e cinese tradizionale
   - Stati intermedi durante la digitazione sulla tastiera che differiscono dal carattere completo
2. Per ciascuna coppia, la corrispondenza dovrebbe valere in entrambe le direzioni o in una sola (e in tal caso, da quale a quale)?
3. La scomposizione prevista può produrre risultati sgradevoli per gli utenti dell'italiano? Per esempio, in russo la 「й」 si scompone in 「и」 più un segno, quindi 「и」 troverebbe 「йогурт」. Come verrebbe percepito il fatto che caratteri considerati distinti in quella lingua inizino a essere trovati da un input privo di segni?

## Come rispondere

Scrivi la risposta in /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/it.md nella forma seguente. Scrivi in inglese, ma i caratteri e le parole di esempio vanno lasciati in italiano.

- `## Patterns`: per ogni coppia, i caratteri (anche i punti di codice), la direzione (entrambe, oppure da quale a quale), quanto spesso capita, esempi come nomi di app realmente esistenti su Android, il grado di necessità di includerla (must / nice to have / not needed)
- `## Effects of the planned decomposition`: se ci sono esempi sgradevoli, l'esempio e il motivo; altrimenti «none»
- `## Notes`: i punti su cui hai avuto dubbi o di cui non sei sicuro

Se non c'è nulla di pertinente, scrivi «none» in `## Patterns`. Non è necessario inventare nulla.
