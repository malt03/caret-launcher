Atbildi kā Android lietotājs, kura dzimtā valoda ir latviešu valoda.

## Fons

Caret Launcher ir Android sākuma ekrāna lietotne, kurā tastatūra ir redzama vienmēr. Ar katru meklēšanas laukā ievadīto rakstzīmi tā meklē lietotnes. Meklē pēc lietotņu nosaukumiem un pēc meklēšanas virknēm, ko lietotājs ir reģistrējis pats. Ir trīs atbilstības veidi: pilnīga atbilstība, sākuma atbilstība (sakrīt no sākuma) un daļēja atbilstība (sakrīt kaut kur vidū).

Pašlaik pirms salīdzināšanas gan vaicājumam, gan lietotnes nosaukumam tiek piemērota šāda normalizācija:

1. Unicode NFKC (pilna platuma burti un cipari kļūst par parastiem, pusplatuma katakana — par pilna platuma)
2. Pārveidošana mazajos burtos
3. Īpaša attieksme tikai japāņu valodai: katakana tiek pārvērsta hiraganā. Japāņu valodā vienu un to pašu vārdu raksta gan hiraganā, gan katakanā, tāpēc ar "あ" var atrast "アプリ", bet ar "ア" — "あぷり".

Papildus plānots darīt vēl šo:

- Katra rakstzīme tiek pakļauta Unicode kanoniskajai dekompozīcijai (NFD), un kombinējošās zīmes (akcenti, dakuten u. c.), kas atdalās no salikto rakstzīmju veidiem, tiek vērtētas pieļaujoši, bet tikai vienā virzienā.
  - Rakstzīme bez zīmes sakrīt arī ar rakstzīmi ar zīmi ("e" atrod "è", "は" atrod "ば", "resu" atrod "Résumé").
  - Rakstzīme ar zīmi sakrīt tikai ar rakstzīmi ar to pašu zīmi ("é" neatrod "e").
  - Pozīcija nav svarīga ("はあ" atrod "ばあ").
- Rakstzīmes, kuras nedekomponējas, paliek tādas pašas kā tagad, t. i., atsevišķas rakstzīmes ("ø" un "o", "ł" un "l", "ß" un "ss" utt.).
- Rakstzīmes, ko jau pēc dabas raksta kā atsevišķas rakstzīmes, piemēram, hangiļu zilbes, taju valodas patskaņu un toņu zīmes, devanagari patskaņu zīmes, arī turpmāk tiek salīdzinātas kā parastas rakstzīmes.

## Ko vēlamies uzzināt

1. Vai latviešu valodā ir rakstzīmju vai pierakstu pāri, kurus pēc iepriekš aprakstītās normalizācijas un dekompozīcijas joprojām uzskata par atšķirīgiem, bet lietotājs meklēšanā gribētu uzskatīt par vienādiem — līdzīgi kā japāņu hiragana un katakana? Zemāk ir iespējamu piemēru veidi (der tikai tie, kas attiecas uz latviešu valodu).
   - Divas rakstības sistēmas, ar kurām raksta vienu un to pašu valodu
   - Rakstzīmju formas, kas mainās atkarībā no pozīcijas, piemēram, vārda beigu forma
   - Rakstzīmes, kas nedekomponējas, un to vietā bieži lietotais pieraksts
   - Svārstības līdzīgu rakstzīmju lietošanā
   - Ciparu veidi
   - Vienkāršotās un tradicionālās ķīniešu rakstzīmes
   - Starpstāvokļi rakstīšanas laikā ar tastatūru, kas atšķiras no gatavās rakstzīmes
2. Katram pārim: vai tam jābūt vienādam abos virzienos, vai tikai vienā virzienā (kas atrod ko)?
3. Vai plānotā dekompozīcija latviešu valodas lietotājiem neradīs nepatīkamus rezultātus? Piemēram, krievu "й" dekompozējas par "и" un zīmi, tāpēc ar "и" tiks atrasts "йогурт". Kā jūs vērtētu to, ka rakstzīmes, kuras jūsu valodā tiek uzskatītas par atsevišķām, sāk sakrist ar ievadi bez zīmes?

## Kā atbildēt

Ierakstiet atbildi failā /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/lv.md šādā formā. Rakstiet angliski, bet piemēru rakstzīmes un vārdus rakstiet latviski.

- `## Patterns`: katram pārim — rakstzīmes (arī koda punkti), virziens (abos virzienos vai kas atrod ko), cik bieži tas notiek, reāli piemēri, piemēram, Android lietotņu nosaukumi, un cik ļoti to vajadzētu iekļaut (must / nice to have / not needed)
- `## Effects of the planned decomposition`: ja ir nepatīkami piemēri, norādiet piemēru un iemeslu; ja nav — "none"
- `## Notes`: neskaidrie vai nedroši zināmie jautājumi

Ja nekas neattiecas, sadaļā `## Patterns` ierakstiet "none". Nekas nav jāizdomā piespiedu kārtā.
