Odgovorite kao korisnik Androida kojemu je materinski jezik hrvatski jezik.

## Pozadina

Caret Launcher je početni zaslon (launcher) za Android na kojem je tipkovnica uvijek prikazana. Pri svakom otipkanom znaku u polju za pretraživanje traži aplikacije. Pretražuje se po nazivima aplikacija i po nizovima za pretraživanje koje korisnik sam registrira. Postoje tri vrste podudaranja: potpuno podudaranje, podudaranje početka (podudara se od početka) i djelomično podudaranje (podudara se usred riječi).

Trenutačno se prije usporedbe na upit i na naziv aplikacije primjenjuje sljedeća normalizacija.

1. Unicode NFKC (cjelovite brojke i slova pretvaraju se u uobičajene, a polovične katakane u cjelovite)
2. Pretvorba u mala slova
3. Posebno postupanje samo za japanski: katakana se pretvara u hiraganu. U japanskom se ista riječ piše i hiraganom i katakanom, pa se tako „あ” podudara s „アプリ”, a „ア” s „あぷり”.

Uz to planiramo sljedeće.

- Svaki znak razlaže se kanonskom Unicode dekompozicijom (NFD), a kombinirajući znakovi (akcenti, dakuten i slično) koji se odvajaju od složenih znakova uspoređuju se blaže, i to jednosmjerno.
  - Znak bez dijakritika podudara se i sa znakom s dijakritikom („e” se podudara s „è”, „は” s „ば”, „resu” s „Résumé”).
  - Znak s dijakritikom podudara se samo sa znakom s istim dijakritikom („é” se ne podudara s „e”).
  - Položaj nije bitan („はあ” se podudara s „ばあ”).
- Znakovi koji se ne razlažu ostaju, kao i do sada, različiti znakovi (npr. „ø” i „o”, „ł” i „l”, „ß” i „ss”).
- Znakovi koji se od početka tipkaju kao zasebni znakovi, kao što su hangul slogovi, samoglasnici i tonske oznake u tajlandskom pismu ili samoglasničke oznake u devanagariju, i dalje se uspoređuju kao obični znakovi.

## Što želimo znati

1. Postoje li u jeziku: hrvatski jezik parovi znakova ili načina pisanja koje normalizacija i dekompozicija gore ne izjednačuju, a korisnik bi želio da ih pretraga smatra istima, kao što su u japanskom hiragana i katakana? Navodimo moguće primjere (dovoljno je navesti samo one koji se odnose na hrvatski jezik).
   - Dva pisma kojima se piše isti jezik
   - Oblici znakova koji se mijenjaju prema položaju, npr. oblik na kraju riječi
   - Znakovi koji se ne razlažu i način pisanja kojim se oni često zamjenjuju pri tipkanju
   - Neujednačeno tipkanje sličnih znakova
   - Vrste brojki
   - Pojednostavljeni i tradicionalni znakovi
   - Međustanja tijekom tipkanja na tipkovnici koja se razlikuju od dovršenog znaka
2. Za svaki od njih: treba li izjednačavanje vrijediti u oba smjera ili jednosmjerno (što se podudara s čime)?
3. Može li planirana dekompozicija dovesti do ishoda koji bi korisnicima hrvatskog jezika smetali? Na primjer, ruski „й” razlaže se na „и” i oznaku, pa bi se „и” podudarao s „йогурт”. Kako biste doživjeli to da se nešto što se u tom jeziku smatra zasebnim slovom počne podudarati i pri unosu bez dijakritika?

## Kako odgovoriti

Odgovor napišite u datoteku /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/hr.md u sljedećem obliku. Pišite na engleskom, a primjere znakova i riječi navodite na jeziku: hrvatski jezik.

- `## Patterns`: za svaki par navedite znakove (i njihove kodne točke), smjer (oba smjera ili od čega prema čemu), koliko se često događa, primjere naziva aplikacija koje stvarno postoje na Androidu te koliko ga treba uključiti (must / nice to have / not needed)
- `## Effects of the planned decomposition`: ako postoje problematični primjeri, navedite primjer i razlog; ako ne postoje, napišite „none”
- `## Notes`: točke oko kojih ste se dvoumili ili u koje niste sigurni

Ako ništa ne odgovara, u `## Patterns` napišite „none”. Ne treba ništa izmišljati.
