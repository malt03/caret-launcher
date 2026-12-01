Odgovorite kao korisnik Androida kome je srpski jezik (latinica) maternji jezik.

## Pozadina

Caret Launcher je početni ekran (launcher) za Android na kome je tastatura uvek prikazana. Aplikacije se traže dok korisnik kuca, pri svakom otkucanom znaku u polju za pretragu. Pretražuju se nazivi aplikacija i pretražne reči koje je korisnik sam upisao. Postoje tri vrste podudaranja: potpuno podudaranje, podudaranje početka (upit se poklapa od početka) i podudaranje dela teksta (upit se poklapa negde u sredini).

Trenutno se pre poređenja i na upit i na naziv aplikacije primenjuje sledeća normalizacija:

1. Unicode NFKC (široki alfanumerički znakovi postaju uski, a uski znakovi katakana postaju široki)
2. Pretvaranje u mala slova
3. Posebna obrada samo za japanski: katakana se pretvara u hiraganu. U japanskom se ista reč piše i hiraganom i katakanom, pa se pomoću „あ“ nalazi „アプリ“, a pomoću „ア“ se nalazi „あぷり“.

Pored toga, planira se sledeće:

- Svaki znak se razlaže kanonskom Unicode dekompozicijom (NFD), a kombinujući znaci koji se odvajaju od prethodno složenih znakova (akcenti, dakuten i slično) tretiraju se blago, ali samo u jednom smeru.
  - Znak bez dijakritika poklapa se i sa znakom koji ga ima („e“ nalazi „è“, „は“ nalazi „ば“, „resu“ nalazi „Résumé“)
  - Znak sa dijakritikom poklapa se samo sa znakom sa istim dijakritikom („é“ ne nalazi „e“)
  - Položaj nije bitan („はあ“ nalazi „ばあ“)
- Znakovi koji se ne razlažu ostaju, kao i sada, različiti znakovi („ø“ i „o“, „ł“ i „l“, „ß“ i „ss“ i tako dalje).
- Znakovi koji se i inače kucaju kao zasebni znakovi, kao što su hangul slogovi, samoglasnički i tonski znaci u tajlandskom pismu ili samoglasnički znaci u devanagariju, i dalje se porede kao obični znakovi.

## Šta nas zanima

1. Postoje li u srpskom jeziku (latinica) parovi znakova ili načina pisanja koji, kao hiragana i katakana u japanskom, posle gornje normalizacije i dekompozicije nisu isti, a korisnici bi želeli da se u pretrazi tretiraju kao isti? Navodimo moguće primere (dovoljno je navesti samo one koji važe za srpski jezik (latinica)).
   - Dva pisma kojima se piše isti jezik
   - Oblici slova koji se menjaju prema položaju, na primer na kraju reči
   - Znakovi koji se ne razlažu i način pisanja kojim se oni često zamenjuju pri kucanju
   - Nedoslednosti u razlikovanju sličnih znakova
   - Vrste cifara
   - Pojednostavljeno i tradicionalno kinesko pismo
   - Stanja u toku kucanja na tastaturi koja se razlikuju od gotovog znaka
2. Za svaki od njih: treba li da važi u oba smera ili samo u jednom (šta nalazi šta)?
3. Može li planirana dekompozicija da dovede do rezultata koji smetaju korisnicima srpskog jezika (latinica)? Na primer, ruško „й“ se dekompozicijom razlaže na „и“ i kombinujući znak, pa „и“ počinje da nalazi „йогурт“. Kako bi korisnici doživeli to što se znak koji se u njihovom jeziku smatra zasebnim počinje poklapati i sa unosom bez dijakritika?

## Način odgovora

Odgovor napišite u /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/b+sr+Latn.md u sledećem obliku. Pišite na engleskom, a primere znakova i reči navodite na srpskom jeziku (latinica).

- `## Patterns`: za svaki par navedite znakove (i kodne tačke), smer (u oba smera ili ko nalazi koga), koliko se često javlja, primere stvarnih naziva aplikacija na Androidu i stepen u kome ga treba uključiti (must / nice to have / not needed)
- `## Effects of the planned decomposition`: ako postoje problematični primeri, navedite primer i razlog; ako ne postoje, napišite „none“
- `## Notes`: stvari oko kojih ste se dvoumili ili u koje niste sigurni

Ako ništa ne važi, u odeljku `## Patterns` napišite „none“. Ne morate ništa izmišljati.
