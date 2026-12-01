Odgovarjajte kot uporabnik Androida, ki mu je slovenščina materni jezik.

## Ozadje

Caret Launcher je domači zaslon za Android, na katerem je tipkovnica ves čas prikazana. Ob vsaki črki, vpisani v iskalno polje, poišče aplikacije. Išče po imenih aplikacij in po iskalnih nizih, ki jih uporabnik registrira sam. Vrste ujemanja so tri: popolno ujemanje, ujemanje začetka (zadetek od začetka) in delno ujemanje (zadetek na sredini).

Zdaj se pred primerjavo na poizvedbi in na imenu aplikacije uporabi naslednja normalizacija:

1. Unicode NFKC (širokopisne alfanumerične znake pretvori v običajne, polovične katakane v polne)
2. Pretvorba v male črke
3. Posebna obravnava samo za japonščino: katakana se pretvori v hiragano. V japonščini isto besedo pišemo tako s hiragano kot s katakano, zato lahko z »あ« najdemo »アプリ«, z »ア« pa »あぷり«.

Poleg tega nameravamo narediti še naslednje:

- Vsak znak razstavimo po Unicodovi kanonični dekompoziciji (NFD) in kombinirne znake (naglase, dakuten ipd.), ki se ločijo od sestavljenih znakov, obravnavamo enosmerno prizanesljivo.
  - Znak brez znaka najde tudi znak z znakom (»e« najde »è«, »は« najde »ば«, »resu« najde »Résumé«).
  - Znak z znakom najde samo znak z istim znakom (»é« ne najde »e«).
  - Položaj ni pomemben (»はあ« najde »ばあ«).
- Znaki, ki se ne razstavijo, ostanejo tako kot zdaj različni znaki (»ø« in »o«, »ł« in »l«, »ß« in »ss« ipd.).
- Tudi znake, ki se že po naravi vpisujejo kot ločeni znaki, na primer slogi v hangulu, samoglasniki in tonski znaki v tajščini ter samoglasniški znaki v devanagariju, primerjamo še naprej kot navadne znake.

## Kaj nas zanima

1. Ali v slovenščini obstajajo pari znakov ali načinov zapisa, ki jih zgornja normalizacija in dekompozicija ne naredita enakih, uporabnik pa pri iskanju pričakuje, da bodo obravnavani kot isti, podobno kot hiragana in katakana v japonščini? Možni primeri (dovolj je, da navedete samo tiste, ki veljajo za slovenščino):
   - dva pisna sistema za isti jezik
   - oblike znakov, ki se spreminjajo glede na položaj, na primer oblike na koncu besede
   - znaki, ki se ne razstavijo, in način pisanja, ki se pogosto vpiše namesto njih
   - nedoslednosti pri razlikovanju podobnih znakov
   - vrste številk
   - poenostavljeni in tradicionalni kitajski znaki
   - vmesna stanja med tipkanjem na tipkovnici, ki se razlikujejo od dokončnega znaka
2. Ali naj bo pri posameznem paru enakovrednost dvosmerna ali enosmerna (kateri znak najde kateri)?
3. Ali lahko načrtovana dekompozicija za uporabnike slovenščine povzroči neprijetne rezultate? Na primer, ruski »й« se z dekompozicijo razdeli na »и« in znak, zato bo »и« zdaj našlo »йогурт«. Kako bi uporabniki sprejeli, da se znaki, ki se v njihovem jeziku obravnavajo kot ločeni, ujemajo pri vnosu brez znaka?

## Kako odgovoriti

Odgovor napišite v datoteko /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/sl.md v naslednji obliki. Pišite v angleščini, vzorčne znake in besede pa pustite v slovenščini.

- `## Patterns`: za vsak par navedite znake (tudi kodne točke), smer (dvosmerno ali kateri znak najde kateri), kako pogosto se to dogaja, primere, kot so imena aplikacij, ki dejansko obstajajo v Androidu, in stopnjo potrebe (must / nice to have / not needed)
- `## Effects of the planned decomposition`: če obstajajo neprijetni primeri, navedite primer in razlog. Če ne obstajajo, napišite »none«
- `## Notes`: točke, pri katerih ste okleval(a) ali jih niste prepričani

Če nič ne velja, v `## Patterns` napišite »none«. Ničesar ni treba izmišljati.
