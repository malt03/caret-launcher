Odpowiadaj jako użytkownik Androida, dla którego ojczystym językiem jest język polski.

## Tło

Caret Launcher to aplikacja ekranu głównego dla Androida, w której klawiatura jest zawsze widoczna. Po wpisaniu każdego znaku w polu wyszukiwania szuka ona aplikacji. Przeszukiwane są nazwy aplikacji oraz ciągi wyszukiwania, które użytkownik sam zarejestrował. Są trzy rodzaje dopasowania: dokładne, od początku (zapytanie pasuje do początku nazwy) i częściowe (zapytanie pasuje gdzieś w środku).

Obecnie przed porównaniem zarówno zapytanie, jak i nazwa aplikacji przechodzą następującą normalizację:

1. Unicode NFKC (znaki alfanumeryczne pełnej szerokości zamieniane na zwykłe, a katakana półszerokości na pełnej szerokości)
2. Zamiana na małe litery
3. Specjalne traktowanie wyłącznie ze względu na język japoński: katakana jest zamieniana na hiraganę. Po japońsku to samo słowo pisze się zarówno hiraganą, jak i katakaną, dlatego „あ” znajduje „アプリ”, a „ア” znajduje „あぷり”.

Oprócz tego planowane jest wprowadzenie następującej zmiany:

- Każdy znak zostanie poddany dekompozycji kanonicznej Unicode (NFD), a znaki łączące (akcenty, dakuten itp.) oddzielone od znaków złożonych będą dopasowywane łagodniej, ale tylko w jedną stronę.
  - Znak bez znaku diakrytycznego pasuje także do znaku ze znakiem diakrytycznym („e” znajduje „è”, „は” znajduje „ば”, „resu” znajduje „Résumé”).
  - Znak ze znakiem diakrytycznym pasuje tylko do znaku z tym samym znakiem diakrytycznym („é” nie znajduje „e”).
  - Pozycja nie ma znaczenia („はあ” znajduje „ばあ”).
- Znaki, które nie ulegają dekompozycji, pozostają, tak jak teraz, odrębnymi znakami („ø” i „o”, „ł” i „l”, „ß” i „ss” itd.).
- Znaki, które z natury wpisuje się jako osobne znaki, takie jak sylaby hangul, samogłoski i znaki tonów w piśmie tajskim czy znaki samogłoskowe w dewanagari, nadal są porównywane jako zwykłe znaki.

## O co pytamy

1. Czy w języku polskim istnieją pary znaków lub sposobów zapisu, które nie stają się takie same po powyższej normalizacji i dekompozycji, a które użytkownik chciałby traktować w wyszukiwaniu jako to samo, podobnie jak hiragana i katakana w japońskim? Poniżej kilka możliwych przykładów (wystarczą te, które dotyczą języka polskiego).
   - Dwa systemy pisma używane do zapisu tego samego języka
   - Kształty liter zmieniające się w zależności od pozycji, np. formy na końcu wyrazu
   - Znaki, które nie ulegają dekompozycji, i sposób zapisu, którego zamiast nich często się używa
   - Wahania w rozróżnianiu podobnych znaków
   - Rodzaje cyfr
   - Znaki uproszczone i tradycyjne
   - Stany pośrednie podczas pisania na klawiaturze, które różnią się od znaku docelowego
2. Dla każdego z nich: czy powinny być równoważne w obie strony, czy tylko w jedną (które pasuje do którego)?
3. Czy planowana dekompozycja może dać użytkownikom języka polskiego wyniki, które by im przeszkadzały? Na przykład rosyjskie „й” po dekompozycji rozpada się na „и” i znak łączący, więc „и” zaczyna znajdować „йогурт”. Jak odbieracie to, że coś, co w danym języku jest odrębną literą, zaczyna pasować do wpisania bez znaku diakrytycznego?

## Jak odpowiedzieć

Zapisz odpowiedź w /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/pl.md w następującej formie. Pisz po angielsku, a przykładowe znaki i słowa podawaj po polsku (tak, jak są zapisane w języku polskim).

- `## Patterns`: dla każdej pary — znaki (także punkty kodowe), kierunek (w obie strony lub z którego na które), jak często to występuje, rzeczywiste przykłady, np. nazwy aplikacji na Androidzie, oraz stopień, w jakim należy to wprowadzić (must / nice to have / not needed)
- `## Effects of the planned decomposition`: jeśli są przykłady, które by przeszkadzały — przykład i powód; jeśli nie ma — „none”
- `## Notes`: kwestie, co do których masz wątpliwości lub nie jesteś pewien

Jeśli nic się nie nadaje, wpisz w `## Patterns` „none”. Nie trzeba niczego wymyślać na siłę.
