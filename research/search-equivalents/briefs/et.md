Vasta Androidi kasutajana, kelle emakeel on eesti keel.

## Taust

Caret Launcher on Androidi avaekraanirakendus, kus klaviatuur on alati nähtav. Iga otsinguväljale trükitud märgiga otsitakse rakendusi. Otsitakse rakenduste nimede ja kasutaja enda lisatud otsingustringide hulgast. Vasteid on kolme liiki: täpne vaste, algusvaste (sobib algusest peale) ja osavaste (sobib keskelt).

Praegu normaliseeritakse enne võrdlemist nii päring kui ka rakenduse nimi järgmiselt.

1. Unicode'i NFKC (täislaiusega ladina tähed ja numbrid tavalaiusega märkideks, poollaiusega katakana märgid täislaiusega märkideks)
2. Väiketähtedeks muutmine
3. Eriline käsitlus ainult jaapani keele jaoks: katakana teisendatakse hiraganaks. Jaapani keeles kirjutatakse sama sõna nii hiragana kui ka katakanaga, seepärast leiab „あ" sõna „アプリ" ja „ア" sõna „あぷり".

Lisaks plaanitakse teha järgmist.

- Iga märk lahutatakse Unicode'i kanooniliseks dekompositsiooniks (NFD) ning kombineeritud märkidest eralduvaid kombineerivaid märke (aktsendid, dakuten jms) käsitletakse ühesuunaliselt leebelt.
  - Märk ilma diakriitikuta leiab ka diakriitikuga märgi („e" leiab „è", „は" leiab „ば", „resu" leiab „Résumé").
  - Diakriitikuga märk leiab ainult sama diakriitikuga märgi („é" ei leia „e").
  - Positsioon ei loe („はあ" leiab „ばあ").
- Märgid, mida ei lahutata, jäävad nagu praegu eraldi märkideks („ø" ja „o", „ł" ja „l", „ß" ja „ss" jne).
- Märke, mida trükitakse algusest peale eraldi märkidena, näiteks hanguli silbid, tai kirja täishäälikud ja toonimärgid ning devanagari täishäälikumärgid, võrreldakse samuti nagu praegu tavaliste märkidena.

## Mida tahame teada

1. Kas eesti keeles on selliseid märke või kirjaviise, mida ülaltoodud normaliseerimine ja lahutamine ei muuda samaks, aga mida kasutaja tahaks otsingus samaks pidada, nagu jaapani hiragana ja katakana? Võimalikke näiteid (vasta ainult nende kohta, mis eesti keelele kehtivad):
   - kaks kirjasüsteemi, millega kirjutatakse sama keelt
   - positsiooni järgi muutuvad märgikujud, näiteks sõna lõpukujud
   - märgid, mida ei lahutata, ja nende asemel sageli trükitavad kirjaviisid
   - sarnaste märkide eristamise kõikumine
   - numbrite liigid
   - lihtsustatud ja traditsioonilised hieroglüüfid
   - klaviatuuriga trükkimise vaheseisud, mis erinevad valmis märgist
2. Kas kumbagi paari puhul peaks vaste olema kahesuunaline või ühesuunaline (kumb leiab kumba)?
3. Kas plaanitav lahutamine annab eesti keele kasutajale ebamugavaid tulemusi? Näiteks vene „й" lahutatakse „и" ja diakriitikuks, nii et „и" hakkab leidma sõna „йогурт". Mida sa arvad sellest, kui märk, mida selles keeles käsitletakse eraldi märgina, hakkab leiduma diakriitikuta sisestusega?

## Kuidas vastata

Kirjuta vastus faili /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/et.md järgmisel kujul. Kirjuta inglise keeles, aga näitemärgid ja -sõnad kirjuta eesti keeles.

- `## Patterns`: iga paari kohta märgid (ka koodipunktid), suund (kahesuunaline või kumb leiab kumba), kui sageli seda esineb, tegelikud Androidi rakenduste nimed vm näited, ning kui vajalik see on (must / nice to have / not needed)
- `## Effects of the planned decomposition`: kui on ebamugavaid näiteid, siis need ja põhjus. Kui ei ole, kirjuta „none"
- `## Notes`: asjad, milles oled kahtleval seisukohal või mida sa ei tea kindlalt

Kui midagi ei kehti, kirjuta jaotisesse `## Patterns` „none". Ära mõtle midagi välja.
