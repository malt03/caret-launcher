Odgovorite kao korisnik Androida kojem je maternji jezik bosanski jezik.

## Pozadina

Caret Launcher je početni ekran (launcher) za Android na kojem je tastatura uvijek prikazana. Aplikacije se traže sa svakim znakom ukucanim u polje za pretragu. Pretražuju se nazivi aplikacija i nizovi za pretragu koje korisnik sam registruje. Postoje tri vrste podudaranja: potpuno podudaranje, podudaranje početka (podudara se od početka) i djelimično podudaranje (podudara se usred riječi).

Trenutno se prije poređenja i upit i naziv aplikacije normalizuju na sljedeći način.

1. Unicode NFKC (cijele (fullwidth) alfanumeričke znakove pretvara u poluširoke, a poluširoke katakana znakove u cijele)
2. Pretvaranje u mala slova
3. Posebno postupanje samo za japanski: katakana se pretvara u hiraganu. U japanskom se ista riječ piše i hiraganom i katakanom, pa se tako "あ" podudara s "アプリ", a "ア" s "あぷり"

Pored toga planiramo sljedeće.

- Svaki znak se razlaže kanonskom Unicode dekompozicijom (NFD), a kombinirajući znakovi (akcenti, dakuten i slično) koji se odvajaju od složenih znakova tretiraju se tolerantno, samo u jednom smjeru.
  - Znak bez oznake podudara se i sa znakom s oznakom ("e" podudara "è", "は" podudara "ば", "resu" podudara "Résumé")
  - Znak s oznakom podudara se samo sa znakom s istom oznakom ("é" ne podudara "e")
  - Položaj oznake nije bitan ("はあ" podudara "ばあ")
- Znakovi koji se ne razlažu ostaju, kao i do sada, različiti znakovi ("ø" i "o", "ł" i "l", "ß" i "ss" i slično).
- Znakovi koji se ionako kucaju kao zasebni znakovi, kao što su hangul slogovi, tajlandski samoglasnici i tonske oznake ili devanagari samoglasničke oznake, porede se, kao i do sada, kao obični znakovi.

## Šta želimo da znamo

1. Postoje li u bosanskom jeziku parovi znakova ili načina pisanja koje normalizacija i dekompozicija iznad ne izjednačavaju, a za koje korisnici žele da se u pretrazi tretiraju kao isto, slično kao hiragana i katakana u japanskom? Evo mogućih primjera (dovoljno je navesti samo one koji se odnose na bosanski jezik).
   - Dva pisma kojima se piše isti jezik
   - Oblici znakova koji se mijenjaju prema položaju, na primjer oblik na kraju riječi
   - Znakovi koji se ne razlažu i način pisanja koji se često kuca umjesto njih
   - Varijacije u razlikovanju sličnih znakova
   - Vrste cifara
   - Pojednostavljeni i tradicionalni kineski znakovi
   - Međustanja pri kucanju na tastaturi koja se razlikuju od završenog znaka
2. Za svaki od njih: treba li da vrijedi u oba smjera ili samo u jednom (šta se podudara s čim)?
3. Može li planirana dekompozicija izazvati neželjene rezultate za korisnike bosanskog jezika? Na primjer, ruski "й" se razlaže na "и" i oznaku, pa bi "и" počelo da se podudara s "йогурт". Kako biste doživjeli to što se znakovi koji se u vašem jeziku smatraju zasebnim počnu podudarati i pri unosu bez oznake?

## Kako odgovoriti

Odgovor napišite u /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/bs.md u sljedećem obliku. Pišite na engleskom, a primjere znakova i riječi navodite na bosanskom jeziku.

- `## Patterns`: za svaki par navedite znakove (i kodne tačke), smjer (oba smjera ili iz kojeg u koji), koliko se često javlja, primjere stvarnih naziva aplikacija na Androidu, te stepen potrebe za uvođenjem (must / nice to have / not needed)
- `## Effects of the planned decomposition`: ako postoje neželjeni primjeri, navedite primjer i razlog. Ako ne postoje, napišite "none"
- `## Notes`: tačke u kojima ste oklijevali ili u koje niste sigurni

Ako ništa od ovoga ne važi, u `## Patterns` napišite "none". Ne morate ništa izmišljati.
