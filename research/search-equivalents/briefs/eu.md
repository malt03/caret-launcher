Erantzun euskara ama hizkuntza duen Android erabiltzaile gisa.

## Testuingurua

Caret Launcher Android-erako hasierako pantaila-aplikazio bat da, teklatua beti ikusgai duena. Bilaketa-eremuan karaktere bat idazten duzun bakoitzean, aplikazioak bilatzen ditu. Bilatzen dena aplikazioen izenak eta erabiltzaileak berak erregistratutako bilaketa-testuak dira. Bat-etortze mota hiru dira: bat-etortze osoa, aurrizki bidezkoa (hasieratik bat datorrena) eta zati bidezkoa (erdian bat datorrena).

Gaur egun, konparatu aurretik, kontsultari eta aplikazioaren izenari normalizazio hau aplikatzen zaie biei:

1. Unicode-ren NFKC (zabalera osoko letrak eta zenbakiak zabalera erdikoetara, zabalera erdiko katakanak zabalera osokoetara)
2. Minuskulara pasatzea
3. Japoniarrarentzat soilik egindako tratamendu berezi gisa, katakana hiraganara pasatzea. Japonieraz hitz bera hiraganaz zein katakanaz idazten denez, «あ» idatzita «アプリ» aurkitzen da, eta «ア» idatzita «あぷり».

Honetaz gain, hau egitea aurreikusten da:

- Karaktere bakoitzari Unicode-ren deskonposizio kanonikoa (NFD) aplikatzea, eta karaktere konposatuetatik banatzen diren konbinazio-markak (azentuak, dakuten markak eta abar) norabide bakarrean malguki tratatzea.
  - Markarik gabeko karaktere batek markadun karakterea ere aurkitzen du («e» idatzita «è», «は» idatzita «ば», «resu» idatzita «Résumé»)
  - Markadun karaktere batek marka bera duen karakterea soilik aurkitzen du («é» idatzita ez da «e» aurkitzen)
  - Posizioak ez du axola («はあ» idatzita «ばあ» aurkitzen da)
- Deskonposatzen ez diren karaktereak orain bezala karaktere desberdinak izaten jarraitzen dute («ø» eta «o», «ł» eta «l», «ß» eta «ss» eta abar).
- Jatorrian karaktere bereizi gisa idazten direnak, hala nola hangul silabak, thai bokalak eta tonu-markak edo devanagari bokal-markak, orain bezala karaktere arrunt gisa konparatzen dira.

## Galderak

1. euskaraz: badago, japonieraz «hiragana eta katakana» bezala, goiko normalizazioarekin eta deskonposizioarekin berdinak bihurtzen ez diren, baina erabiltzaileak bilaketan gauza bera direla tratatzea nahiko lukeen karaktere- edo idazkera-parerik? Hona hemen pentsa daitezkeen adibide batzuk (euskarari dagozkionak bakarrik nahikoak dira).
   - Hizkuntza bera idazteko erabiltzen diren bi idazkera-sistema
   - Posizioaren arabera aldatzen diren karaktere-formak, hala nola hitz bukaerako formak
   - Deskonposatzen ez diren karaktereak, eta haien ordez maiz idazten diren moduak
   - Antzeko karaktereen arteko bereizketan dauden aldaketak
   - Zenbaki motak
   - Txinatar sinplifikatua eta tradizionala
   - Teklatuarekin idazten ari garenean dagoen tarteko egoera, amaitutako karakterea ez bezalakoa dena
2. Bakoitzarentzat, bi norabideetan berdintzat jo behar al da, ala norabide bakarrean (zeinek zein aurkitu behar duen)?
3. Aurreikusitako deskonposizioak ba al du euskarazko erabiltzaileentzat emaitza kaltegarririk? Adibidez, errusierako «й» deskonposatzean «и» eta marka bihurtzen da, beraz «и» idatzita «йогурт» aurkituko da. Hizkuntza horretan karaktere bereizi gisa tratatzen den zerbait markarik gabeko sarrerarekin aurkitzen hasteak nola iruditzen zaizu?

## Nola erantzun

Idatzi erantzuna /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/eu.md fitxategian, forma honetan. Idatzi ingelesez, eta adibideetako karaktereak eta hitzak euskaraz idatzi.

- `## Patterns`: bikote bakoitzeko, karaktereak (kode-puntuak ere bai), norabidea (bi norabideetan, ala zein zeinek aurkitzen duen), zein maiz gertatzen den, Android-en benetan dauden aplikazio-izenen adibideak, eta sartu beharraren maila (must / nice to have / not needed)
- `## Effects of the planned decomposition`: kaltegarri diren adibideak badaude, adibidea eta arrazoia. Ez badago, «none»
- `## Notes`: zalantzak eta ziur ez zauden puntuak

Ezer ez badagokio, idatzi «none» `## Patterns` atalean. Ez behartu ezer asmatzera.
