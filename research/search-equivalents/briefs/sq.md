Ju lutem përgjigjuni si përdorues i Android-it që ka për gjuhë amtare gjuhën shqipe (gjuha shqipe).

## Konteksti

Caret Launcher është një aplikacion kryesor (home) për Android ku tastiera shfaqet gjithmonë. Sa herë që shtypet një shkronjë në fushën e kërkimit, ai kërkon aplikacione. Kërkimi bëhet te emrat e aplikacioneve dhe te vargjet e kërkimit që i regjistron vetë përdoruesi. Ka tri lloje përputhjeje: përputhje e plotë, përputhje në fillim (përputhet nga fillimi) dhe përputhje e pjesshme (përputhet diku në mes).

Aktualisht, përpara krahasimit, si pyetjes ashtu edhe emrit të aplikacionit u aplikohet normalizimi i mëposhtëm:

1. NFKC i Unicode-it (shkronjat dhe shifrat latine me gjerësi të plotë kthehen në gjerësi normale, kana me gjerësi gjysmë kthehet në gjerësi të plotë)
2. Kalimi në shkronja të vogla
3. Si trajtim i veçantë vetëm për japonishten, katakana kthehet në hiragana. Në japonisht e njëjta fjalë shkruhet si me hiragana, ashtu edhe me katakana, prandaj me «あ» gjendet «アプリ», dhe me «ア» gjendet «あぷり».

Përveç kësaj, planifikohet të bëhet kjo:

- Çdo shkronjë do të kalojë në dekompozimin kanonik të Unicode-it (NFD), dhe shenjat bashkuese që ndahen nga shkronjat e përbëra paraprakisht (theksat, dakuten etj.) do të krahasohen në mënyrë të butë në një drejtim.
  - Një shkronjë pa shenjë përputhet edhe me shkronjën me shenjë («e» gjen «è», «は» gjen «ば», «resu» gjen «Résumé»).
  - Një shkronjë me shenjë përputhet vetëm me shkronjën me të njëjtën shenjë («é» nuk gjen «e»).
  - Pozicioni nuk ka rëndësi («はあ» gjen «ばあ»).
- Shkronjat që nuk dekompozohen mbeten shkronja të ndryshme, siç janë sot («ø» dhe «o», «ł» dhe «l», «ß» dhe «ss» etj.).
- Edhe ato që nga natyra shtypen si shkronja të veçanta, si rrokjet e hangulit, zanoret dhe shenjat e tonit të tajlandishtes, ose shenjat e zanoreve të devanagarit, krahasohen siç janë sot, si shkronja të zakonshme.

## Çfarë dua të di

1. A ka në gjuhën shqipe (gjuha shqipe) çifte shkronjash ose mënyrash të shkruari që, ashtu si hiragana dhe katakana në japonisht, nuk bëhen të njëjta me normalizimin dhe dekompozimin e mësipërm, por që përdoruesit do të dëshironin t'i trajtonte si të njëjta në kërkim? Më poshtë janë disa shembuj të mundshëm (mjafton të përmendni vetëm ato që vlejnë për gjuhën shqipe).
   - Dy sisteme shkrimi për të njëjtën gjuhë
   - Forma shkronjash që ndryshojnë sipas pozicionit, si forma në fund të fjalës
   - Shkronja që nuk dekompozohen dhe mënyra e zakonshme për t'i shtypur në vend të tyre
   - Luhatje në dallimin e shkronjave të ngjashme
   - Lloje të ndryshme shifrash
   - Kinezishtja e thjeshtuar dhe ajo tradicionale
   - Gjendje të ndërmjetme gjatë shtypjes në tastierë që ndryshojnë nga shkronja e përfunduar
2. Për secilin rast, a duhet të jetë e njëjtë në të dyja drejtimet, apo në një drejtim (cila gjen cilën)?
3. A mund të sjellë dekompozimi i planifikuar rezultate të bezdisshme për përdoruesit e gjuhës shqipe? Për shembull, «й» në rusisht dekompozohet në «и» plus një shenjë, prandaj me «и» do të gjendet «йогурт». Si do ta ndjeni faktin që diçka që në gjuhën tuaj trajtohet si shkronjë e veçantë tani do të gjendet me një shkronjë pa shenjë?

## Si të përgjigjeni

Shkruajeni në /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/sq.md në formën e mëposhtme. Shkruajeni në anglisht, por shkronjat dhe fjalët e shembujve mbajini në gjuhën shqipe (gjuha shqipe).

- `## Patterns`: për çdo çift, shkronjat (edhe pikat e kodit), drejtimin (në të dyja drejtimet, apo cila gjen cilën), sa shpesh ndodh, shembuj realë nga emrat e aplikacioneve në Android, dhe shkallën në të cilën duhet përfshirë (must / nice to have / not needed)
- `## Effects of the planned decomposition`: nëse ka raste të bezdisshme, jepni shembullin dhe arsyen. Nëse nuk ka, shkruani «none»
- `## Notes`: pikat ku keni hezituar ose nuk jeni të sigurt

Nëse asgjë nuk vlen, shkruani «none» te `## Patterns`. Nuk është e nevojshme të shpikni diçka me force.
