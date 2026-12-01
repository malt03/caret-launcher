Respon com un usuari d'Android que té el català com a llengua materna.

## Context

Caret Launcher és una aplicació d'inici d'Android amb el teclat sempre visible. Cada vegada que s'escriu una lletra al camp de cerca, busca aplicacions. Cerca pel nom de l'aplicació i per les cadenes de cerca que l'usuari mateix hi ha registrat. Hi ha tres tipus de coincidència: exacta, de prefix (coincideix des del principi) i parcial (coincideix pel mig).

Ara mateix, abans de comparar, s'aplica la normalització següent tant a la consulta com al nom de l'aplicació:

1. NFKC d'Unicode (els caràcters alfanumèrics d'amplada completa passen a amplada normal, i el katakana d'amplada mitjana passa a amplada completa)
2. Passar a minúscules
3. Un tractament especial només per al japonès: convertir el katakana en hiragana. En japonès la mateixa paraula s'escriu tant en hiragana com en katakana, de manera que «あ» troba «アプリ» i «ア» troba «あぷり».

A més, tenim previst fer el següent:

- Descompondre cada caràcter amb la descomposició canònica d'Unicode (NFD) i tractar de manera laxa, en una sola direcció, els signes combinants (accents, dakuten, etc.) que se separen dels caràcters precomposats.
  - Un caràcter sense signe també coincideix amb el caràcter amb signe («e» troba «è», «は» troba «ば», «resu» troba «Résumé»).
  - Un caràcter amb signe només coincideix amb caràcters amb el mateix signe («é» no troba «e»).
  - La posició no importa («はあ» troba «ばあ»).
- Els caràcters que no es descomponen continuen sent caràcters diferents («ø» i «o», «ł» i «l», «ß» i «ss», etc.).
- Els caràcters que per naturalesa s'escriuen com a lletres separades, com les síl·labes del hangul, les vocals i els signes de to del tai o els signes vocàlics del devanagari, continuen comparant-se com a caràcters normals, igual que ara.

## El que volem saber

1. En català, hi ha parelles de caràcters o maneres d'escriure que la normalització i la descomposició anteriors no tracten com a iguals, però que un usuari voldria que la cerca tractés com a iguals, de manera semblant a l'hiragana i el katakana en japonès? A continuació hi ha alguns exemples possibles (només cal que tingueu en compte els que s'apliquen al català).
   - Dos sistemes d'escriptura per a una mateixa llengua
   - Formes de lletres que canvien segons la posició, com les formes finals
   - Caràcters que no es descomponen i la manera alternativa que s'escriu amb més freqüència en lloc seu
   - Variacions en la manera de distingir lletres semblants
   - Tipus de xifres
   - Xinès simplificat i tradicional
   - Estats intermedis mentre s'escriu amb el teclat que són diferents del caràcter acabat
2. Per a cadascuna, s'ha de tractar com a igual en ambdues direccions o només en una (quin troba quin)?
3. La descomposició prevista pot donar resultats incòmodes per a usuaris del català? Per exemple, en rus «й» es descompon en «и» més un signe, de manera que «и» passaria a trobar «йогурт». Què us semblaria que, amb una entrada sense signe, es trobessin caràcters que en aquesta llengua es consideren lletres diferents?

## Com respondre

Escriviu la resposta a /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/ca.md amb el format següent. Escriviu-la en anglès, però deixeu els caràcters i paraules d'exemple en català.

- `## Patterns`: per a cada parella, els caràcters (amb els punts de codi), la direcció (ambdues direccions, o quin troba quin), amb quina freqüència passa, exemples reals de noms d'aplicacions d'Android i el grau en què s'hauria d'incloure (must / nice to have / not needed)
- `## Effects of the planned decomposition`: si hi ha exemples incòmodes, l'exemple i el motiu. Si no n'hi ha, «none»
- `## Notes`: els punts en què heu dubtat o de què no esteu segurs

Si no n'hi ha cap que s'apliqui, escriviu «none» a `## Patterns`. No cal forçar res.
