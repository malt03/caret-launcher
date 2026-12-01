Atsakykite kaip Android naudotojas, kurio gimtoji kalba yra lietuvių kalba.

## Kontekstas

Caret Launcher yra Android pagrindinio ekrano programa, kurioje klaviatūra rodoma visada. Paieškos laukelyje po kiekvieno įvesto ženklo ieškoma programų. Ieškoma pagal programos pavadinimą ir pagal paieškos eilutes, kurias naudotojas užregistravo pats. Yra trys atitikties rūšys: tikslioji atitiktis, priešdėlio atitiktis (sutampa nuo pradžios) ir dalinė atitiktis (sutampa viduryje).

Šiuo metu prieš lyginant tiek užklausai, tiek programos pavadinimui taikomas toks normalizavimas:

1. Unicode NFKC (pilno pločio raidės ir skaitmenys paverčiami įprastais, pusės pločio katakana – pilno pločio)
2. Paverčiama mažosiomis raidėmis
3. Specialus sprendimas vien japonų kalbai: katakana paverčiama hiragana. Japonų kalboje tas pats žodis rašomas ir hiragana, ir katakana, todėl įvedus „あ“ randama „アプリ“, o įvedus „ア“ – „あぷり“.

Be to, planuojama daryti taip:

- Kiekvienas ženklas skaidomas kanonine Unicode dekompozicija (NFD), o iš sudėtinių ženklų atsiskiriantys jungiamieji ženklai (kirčiai, dakutenai ir pan.) vertinami vienakrypčiai laisviau.
  - Ženklas be diakritikos atitinka ir ženklą su diakritika („e“ randa „è“, „は“ randa „ば“, „resu“ randa „Résumé“).
  - Ženklas su diakritika atitinka tik tą patį ženklą su ta pačia diakritika („é“ neranda „e“).
  - Vieta nesvarbi („はあ“ randa „ばあ“).
- Ženklai, kurie neskaidomi, lieka tokie pat kaip dabar, t. y. skirtingi ženklai („ø“ ir „o“, „ł“ ir „l“, „ß“ ir „ss“ ir kt.).
- Ženklai, kurie iš pat pradžių renkami kaip atskiri ženklai, pavyzdžiui, hangul skiemenys, tajų kalbos balsiai ir tonų ženklai, devanagari balsių ženklai, lyginami kaip įprasti ženklai, kaip ir dabar.

## Ko norime paklausti

1. Ar lietuvių kalba turi tokių ženklų ar rašymo būdų porų, panašių į japonų hiragana ir katakana, kurios pagal aukščiau aprašytą normalizavimą ir dekompoziciją netampa vienodos, bet kurias naudotojas norėtų, kad paieška laikytų tapačiomis? Galimi pavyzdžiai (pakanka tų, kurie tinka lietuvių kalbai):
   - dvi rašto sistemos, kuriomis rašoma ta pati kalba
   - ženklo forma, kintanti priklausomai nuo vietos, pavyzdžiui, žodžio pabaigos forma
   - neskaidomas ženklas ir dažnai vietoj jo renkamas rašymo būdas
   - panašių ženklų painiojimas ar svyravimas renkant
   - skaitmenų rūšys
   - supaprastintieji ir tradiciniai kinų rašmenys
   - tarpinė būsena renkant klaviatūra, kuri skiriasi nuo galutinio ženklo
2. Kiekvienu atveju: ar turi būti laikoma tapačiu abiem kryptimis, ar tik viena kryptimi (kuris randa kurį)?
3. Ar planuojama dekompozicija gali lietuvių kalbos naudotojams duoti nepageidaujamų rezultatų? Pavyzdžiui, rusų kalbos „й“ skaidoma į „и“ ir jungiamąjį ženklą, todėl įvedus „и“ pradedama rasti „йогурт“. Ką jaučiate, kai ženklai, kurie toje kalboje laikomi atskirais, pradeda atitikti įvedus be diakritikos?

## Kaip atsakyti

Atsakymą parašykite į failą /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/lt.md tokia forma. Rašykite angliškai, o pavyzdinius ženklus ir žodžius rašykite lietuvių kalba, kaip yra.

- `## Patterns`: kiekvienai porai – ženklai (taip pat kodo taškai), kryptis (abi kryptys ar kuri kurį randa), kaip dažnai pasitaiko, tikrų Android programų pavadinimų ar kitų pavyzdžių, įtraukimo svarba (must / nice to have / not needed)
- `## Effects of the planned decomposition`: jei yra nepageidaujamų pavyzdžių – pavyzdys ir priežastis; jei nėra – „none“
- `## Notes`: abejonės ir dalykai, dėl kurių nesate tikri

Jei nieko tinkamo nėra, `## Patterns` skiltyje parašykite „none“. Nieko nebūtina sugalvoti per prievartą.
