Răspunde ca utilizator Android a cărui limbă maternă este limba română.

## Context

Caret Launcher este o aplicație de ecran principal pentru Android în care tastatura este mereu afișată. La fiecare caracter tastat în câmpul de căutare, aplicația caută aplicații. Se caută în numele aplicațiilor și în textele de căutare pe care utilizatorul le-a înregistrat singur. Există trei tipuri de potrivire: potrivire exactă, potrivire la început (se potrivește de la început) și potrivire parțială (se potrivește undeva în interior).

În prezent, înainte de comparare, atât interogarea, cât și numele aplicației sunt supuse următoarei normalizări:

1. NFKC din Unicode (cifrele și literele latine pe lățime completă devin pe lățime obișnuită, katakana pe jumătate de lățime devine pe lățime completă)
2. Transformarea în litere mici
3. Un tratament special doar pentru japoneză: katakana se transformă în hiragana. În japoneză, același cuvânt se scrie atât cu hiragana, cât și cu katakana, așa că „あ" găsește „アプリ", iar „ア" găsește „あぷり".

În plus, se plănuiește următoarele:

- Fiecare caracter este supus descompunerii canonice Unicode (NFD), iar semnele combinatorii care se separă de caracterele precompuse (accente, dakuten etc.) sunt tratate permisiv, într-un singur sens.
  - Un caracter fără semn se potrivește și cu caracterul cu semn („e" găsește „è", „は" găsește „ば", „resu" găsește „Résumé").
  - Un caracter cu semn se potrivește doar cu caractere având același semn („é" nu găsește „e").
  - Poziția nu contează („はあ" se potrivește cu „ばあ").
- Caracterele care nu se descompun rămân, ca acum, caractere diferite („ø" și „o", „ł" și „l", „ß" și „ss" etc.).
- Caracterele care se tastează oricum ca litere separate, precum silabele hangul, vocalele și semnele de ton din limba thailandeză sau semnele vocalice din devanagari, sunt comparate în continuare ca litere obișnuite, ca acum.

## Ce vreau să aflu

1. În limba română, există perechi sau grupuri de caractere sau de moduri de scriere care, asemenea „hiraganei și katakanei" din japoneză, nu devin identice prin normalizarea și descompunerea de mai sus, dar pe care utilizatorii ar vrea să le fie tratate drept același lucru la căutare? Iată câteva exemple posibile (ajung cele care se potrivesc limbii române).
   - Două sisteme de scriere pentru aceeași limbă
   - Forme ale literelor care se schimbă după poziție, de exemplu la sfârșitul cuvântului
   - Caractere care nu se descompun și modul în care sunt tastate des în loc de ele
   - Variații în alegerea între litere asemănătoare
   - Tipuri de cifre
   - Chineza simplificată și chineza tradițională
   - Stări intermediare din timpul tastării la tastatură care diferă de caracterul finalizat
2. Pentru fiecare, ar trebui tratate drept identice în ambele sensuri sau într-un singur sens (care îl găsește pe care)?
3. Descompunerea planificată ar da rezultate deranjante pentru utilizatorii limbii române? De exemplu, „й" din rusă se descompune în „и" și un semn, deci „и" ar începe să găsească „йогурт". Ce părere ai despre faptul că ceva care în acea limbă este tratat ca o literă separată ar începe să se potrivească cu o introducere fără semn?

## Cum să răspunzi

Scrie răspunsul în /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/ro.md, în forma următoare. Scrie în engleză, iar caracterele și cuvintele din exemple scrie-le în limba română.

- `## Patterns`: pentru fiecare pereche, caracterele (și punctele de cod), sensul (ambele sensuri sau de la care la care), cât de des apare, exemple reale de nume de aplicații de pe Android etc., și cât de necesar este (must / nice to have / not needed)
- `## Effects of the planned decomposition`: dacă există exemple deranjante, exemplul și motivul; dacă nu, „none"
- `## Notes`: aspecte în care ai avut îndoieli sau de care nu ești sigur

Dacă nu se aplică nimic, scrie „none" la `## Patterns`. Nu este nevoie să inventezi ceva forțat.
