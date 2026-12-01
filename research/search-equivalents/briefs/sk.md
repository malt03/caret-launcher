Odpovedajte ako používateľ Androidu, ktorého materinským jazykom je slovenčina (slovenský jazyk).

## Pozadie

Caret Launcher je domovská aplikácia pre Android, v ktorej je klávesnica zobrazená neustále. Pri každom znaku napísanom do vyhľadávacieho poľa hľadá aplikácie. Hľadá sa v názvoch aplikácií a vo vyhľadávacích reťazcoch, ktoré si používateľ sám zaregistruje. Typy zhody sú tri: úplná zhoda, zhoda od začiatku (zhoda od prvého znaku) a čiastočná zhoda (zhoda v strede).

Pred porovnaním sa dnes na dopyt aj na názov aplikácie použije táto normalizácia:

1. Unicode NFKC (celošírkové alfanumerické znaky na polšírkové, polšírkové katakana na celošírkové)
2. Prevod na malé písmená
3. Zvláštne zaobchádzanie len kvôli japončine: katakana sa prevádza na hiragana. V japončine sa to isté slovo píše hiraganou aj katakanou, preto sa podľa „あ“ nájde „アプリ“ a podľa „ア“ nájde „あぷり“.

Okrem toho plánujeme tieto úpravy:

- Každý znak sa rozloží kanonickým rozkladom Unicode (NFD) a kombinačné znaky (diakritika, dakuten a podobne), ktoré sa oddelia od zložených znakov, sa budú porovnávať zhovievavo, a to jednosmerne.
  - Znak bez značky zodpovedá aj znaku so značkou („e“ nájde „è“, „は“ nájde „ば“, „resu“ nájde „Résumé“).
  - Znak so značkou zodpovedá len znaku s rovnakou značkou („é“ nenájde „e“).
  - Poloha značky nezáleží („はあ“ nájde „ばあ“).
- Znaky, ktoré sa nerozkladajú, zostanú ako doteraz samostatnými znakmi („ø“ a „o“, „ł“ a „l“, „ß“ a „ss“ atď.).
- Znaky, ktoré sa od začiatku píšu ako samostatné znaky, ako sú slabiky hangul, samohlásky a tónové značky v thajčine alebo samohláskové znamienka v dévanágarí, sa budú porovnávať ako doteraz, ako bežné znaky.

## Na čo sa pýtame

1. Existujú v slovenčine dvojice znakov alebo spôsobov zápisu, ktoré sa podľa vyššie uvedenej normalizácie a rozkladu nezhodujú, no používatelia by očakávali, že sa pri vyhľadávaní budú považovať za to isté, podobne ako hiragana a katakana v japončine? Možné príklady (stačia len tie, ktoré sa týkajú slovenčiny):
   - dva systémy zápisu (písma) pre ten istý jazyk
   - tvary znakov, ktoré sa menia podľa polohy, napríklad koncové tvary
   - nerozložiteľné znaky a spôsoby zápisu, ktoré sa namiesto nich bežne píšu
   - kolísanie pri rozlišovaní podobných znakov
   - druhy číslic
   - zjednodušené a tradičné čínske znaky
   - medzistavy pri písaní na klávesnici, ktoré sa líšia od hotového znaku
2. Pri každej dvojici: má sa zhoda uplatniť obojsmerne, alebo jednosmerne (z čoho na čo)?
3. Môže plánovaný rozklad priniesť pre používateľov slovenčiny nepríjemné výsledky? Napríklad ruské „й“ sa rozloží na „и“ a značku, takže „и“ nájde „йогурт“. Ako vnímate, že sa znaky, ktoré sa v jazyku považujú za samostatné, začnú zhodovať pri zadaní bez značky?

## Ako odpovedať

Odpoveď napíšte do súboru /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/sk.md v tejto podobe. Napíšte ju po anglicky, ale ukážkové znaky a slová uvádzajte po slovensky.

- `## Patterns`: pri každej dvojici znak (aj s kódovým bodom), smer (obojsmerne, alebo z čoho na čo), ako často sa to vyskytuje, príklady skutočných názvov aplikácií na Androide, a miera, do akej by sa to malo zaviesť (must / nice to have / not needed)
- `## Effects of the planned decomposition`: ak existujú nepríjemné prípady, uveďte príklad a dôvod; ak nie, napíšte „none“
- `## Notes`: body, v ktorých ste si neboli istí, alebo ktorými si nie ste istí

Ak sa nič nehodí, napíšte do `## Patterns` „none“. Nemusíte nič vymýšľať.
