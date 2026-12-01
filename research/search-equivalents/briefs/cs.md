Odpovídejte jako uživatel Androidu, jehož mateřským jazykem je čeština.

## Pozadí

Caret Launcher je domovská aplikace pro Android, u které je klávesnice vždy zobrazená. Při každém napsaném znaku do vyhledávacího pole vyhledává aplikace. Hledá se v názvech aplikací a ve vyhledávacích řetězcích, které si uživatel sám zaregistroval. Existují tři druhy shody: úplná shoda, shoda na začátku (shoduje se od začátku) a částečná shoda (shoduje se uprostřed).

Dotaz i název aplikace se nyní před porovnáním normalizují takto:

1. Unicode NFKC (celošířkové alfanumerické znaky na půlšířkové, půlšířkové katakany na celošířkové)
2. převod na malá písmena
3. zvláštní zacházení určené jen pro japonštinu: katakana se převádí na hiraganu. V japonštině se totéž slovo píše hiraganou i katakanou, proto lze „あ“ najít „アプリ“ a „ア“ najít „あぷり“.

Navíc plánujeme toto:

- Každý znak se rozloží kanonickým rozkladem Unicode (NFD) a kombinující značky oddělené od složených znaků (akcenty, dakuten apod.) se budou posuzovat shovívavě, ale jen jedním směrem.
  - Znak bez značky se shoduje i se znakem se značkou („e“ najde „è“, „は“ najde „ば“, „resu“ najde „Résumé“).
  - Znak se značkou se shoduje jen se znakem se stejnou značkou („é“ nenajde „e“).
  - Na pozici nezáleží („はあ“ najde „ばあ“).
- Znaky, které se nerozkládají, zůstávají jako dosud různými znaky („ø“ a „o“, „ł“ a „l“, „ß“ a „ss“ atd.).
- Znaky, které se od počátku píší jako samostatné znaky, například slabiky hangulu, samohlásky a tónové značky v thajském písmu nebo samohláskové znaménka v dévanágarí, se porovnávají jako dosud, tedy jako běžné znaky.

## Na co se ptáme

1. Existují v jazyce čeština dvojice znaků nebo způsobů zápisu, které se výše uvedenou normalizací a rozkladem nestanou stejnými, ale u kterých by uživatel při vyhledávání chtěl, aby se braly jako totéž, podobně jako hiragana a katakana v japonštině? Možné příklady (stačí uvést ty, které se týkají jazyka čeština):
   - dvě písma používaná pro zápis téhož jazyka
   - tvary písmen, které se mění podle pozice, například tvary na konci slova
   - znaky, které se nerozkládají, a způsob, jakým se místo nich běžně píše
   - kolísání v rozlišování podobných znaků
   - druhy číslic
   - zjednodušená a tradiční čínština
   - stavy při psaní na klávesnici, které se liší od hotového znaku
2. U každé dvojice: má se brát jako stejná v obou směrech, nebo jen v jednom (který znak najde který)?
3. Může plánovaný rozklad přinést uživatelům jazyka čeština nepříjemné výsledky? Například ruské „й“ se rozkládá na „и“ a značku, takže „и“ začne najít „йогурт“. Jak byste vnímali, kdyby se znaky, které se v daném jazyce berou jako samostatná písmena, začaly shodovat se zadáním bez značky?

## Jak odpovídat

Odpověď napište do `/Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/cs.md` v tomto tvaru. Pište anglicky, ale ukázkové znaky a slova uvádějte tak, jak se píší v jazyce čeština.

- `## Patterns`: u každé dvojice uveďte znaky (i kódové body), směr (obousměrně, nebo který znak najde který), jak často se to vyskytuje, skutečné příklady, například názvy aplikací na Androidu, a míru, do jaké by se to mělo zavést (must / nice to have / not needed)
- `## Effects of the planned decomposition`: pokud existují nepříjemné příklady, uveďte je i s důvodem; pokud ne, napište „none“
- `## Notes`: body, v nichž jste si nebyli jisti nebo si nejste jistí

Pokud se nic nehodí, napište do `## Patterns` „none“. Nemusíte nic vymýšlet násilím.
