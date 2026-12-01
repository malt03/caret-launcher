Svaraðu sem notandi Android sem hefur íslenska að móðurmáli.

## Bakgrunnur

Caret Launcher er heimaskjáforrit fyrir Android þar sem lyklaborðið er alltaf sýnilegt. Í hvert skipti sem þú slærð inn staf í leitarreitinn leitar það að forritum. Leitað er í nöfnum forrita og í leitartextum sem notandinn skráir sjálfur. Samsvörun getur verið af þremur gerðum: nákvæm samsvörun, samsvörun við upphaf (byrjar á) og samsvörun hvar sem er (finnst einhvers staðar inni í).

Núna er eftirfarandi stöðlun beitt bæði á fyrirspurnina og nafn forritsins áður en borið er saman:

1. Unicode NFKC (breiðir latneskir stafir og tölustafir verða venjulegir, hálfbreið katakana verður breið)
2. Umbreyting í lágstafi
3. Sérmeðferð eingöngu fyrir japönsku: katakana er breytt í hiragana. Í japönsku er sama orðið ritað bæði með hiragana og katakana, og því er hægt að leita að „アプリ“ með „あ“ og að „あぷり“ með „ア“.

Auk þessa er ráðgert að gera eftirfarandi:

- Hver stafur er brotinn niður samkvæmt Unicode canonical decomposition (NFD), og samsettir stafir sem skiptast í grunnstaf og samsett merki (broddar, dakuten o.s.frv.) eru meðhöndlaðir mildilega í aðra áttina.
  - Stafur án merkis samsvarar líka staf með merki („e“ finnur „è“, „は“ finnur „ば“, „resu“ finnur „Résumé“)
  - Stafur með merki samsvarar aðeins staf með sama merki („é“ finnur ekki „e“)
  - Staðsetning skiptir ekki máli („はあ“ finnur „ばあ“)
- Stafir sem ekki brotna niður haldast aðskildir stafir eins og nú er („ø“ og „o“, „ł“ og „l“, „ß“ og „ss“ o.s.frv.).
- Stafir sem eru slegnir inn sem sjálfstæðir stafir frá upphafi, svo sem hangul-atkvæði, sérhljóða- og tónamerki í taílensku og sérhljóðamerki í devanagari, eru áfram bornir saman sem venjulegir stafir eins og nú er.

## Það sem við viljum vita

1. Eru til í íslensku pör stafa eða ritunarhátta, líkt og hiragana og katakana í japönsku, sem verða ekki eins eftir stöðlunina og niðurbrotið hér að ofan, en sem notendur vilja að leit meðhöndli sem sama hlutinn? Hér eru dæmi sem koma til greina (nefndu aðeins þau sem eiga við um íslensku):
   - tvö ritkerfi fyrir sama tungumál
   - stafaform sem breytist eftir stöðu, til dæmis í orðlok
   - stafir sem brotna ekki niður og ritháttur sem oft er sleginn inn í staðinn
   - sveiflur í því hvernig svipaðir stafir eru slegnir inn
   - gerðir tölustafa
   - einfölduð og hefðbundin kínversk letur
   - millistig við innslátt á lyklaborði sem er frábrugðið fullbúna stafnum
2. Fyrir hvert par: á samsvörunin að vera í báðar áttir, eða aðeins í aðra (hvað á að finna hvað)?
3. Getur fyrirhugað niðurbrot valdið íslenskum notendum óþægilegum niðurstöðum? Til dæmis brotnar rússneska „й“ niður í „и“ og merki, svo að „и“ finnur „йогурт“. Hvernig finnst þér það þegar stafur sem er talinn sérstakur stafur í tungumálinu byrjar að finnast með innslætti án merkis?

## Hvernig á að svara

Skrifaðu svarið í /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/is.md á eftirfarandi formi. Skrifaðu á ensku, en skrifaðu dæmistafi og dæmaorð á íslensku.

- `## Patterns`: fyrir hvert par: stafirnir (einnig kóðapunktar), stefnan (í báðar áttir, eða hvað finnur hvað), hversu algengt það er, raunveruleg dæmi, til dæmis nöfn forrita á Android, og hversu mikilvægt er að hafa það með (must / nice to have / not needed)
- `## Effects of the planned decomposition`: ef einhver dæmi valda vandræðum, nefndu dæmið og ástæðuna; annars „none“
- `## Notes`: atriði sem þú varst í vafa um eða ert ekki viss um

Ef ekkert á við skaltu skrifa „none“ undir `## Patterns`. Þú þarft ekki að búa neitt til.
