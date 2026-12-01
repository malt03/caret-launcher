Vastaa Android-käyttäjänä, jonka äidinkieli on suomi.

## Tausta

Caret Launcher on Androidin aloitusnäyttösovellus, jossa näppäimistö on aina esillä. Se hakee sovelluksia aina, kun hakukenttään kirjoitetaan yksi merkki. Haun kohteina ovat sovellusten nimet ja käyttäjän itse lisäämät hakumerkkijonot. Osumia on kolmenlaisia: täsmällinen osuma, alkuosuma (osuu alusta) ja osittainen osuma (osuu keskeltä).

Nyt sekä hakukysely että sovelluksen nimi normalisoidaan ennen vertailua seuraavasti:

1. Unicoden NFKC (kokoleveät latinalaiset kirjaimet ja numerot tavallisiksi, puoliskokoiset katakana-merkit kokoleveiksi)
2. Muunnos pieniksi kirjaimiksi
3. Pelkästään japania varten tehty erikoiskäsittely: katakana muutetaan hiraganaksi. Japanissa sama sana kirjoitetaan sekä hiraganalla että katakanalla, joten haku "あ" löytää sanan "アプリ" ja haku "ア" löytää sanan "あぷり".

Lisäksi on tarkoitus tehdä seuraavaa:

- Jokainen merkki puretaan Unicoden kanoniseen hajotukseen (NFD), ja yhdistetyistä merkeistä irtoavat yhdistävät merkit (aksentit, dakuten-merkki ja niin edelleen) ohitetaan yksisuuntaisesti:
  - Merkki ilman diakriittiä osuu myös merkkiin, jossa on diakriitti ("e" osuu merkkiin "è", "は" merkkiin "ば", "resu" sanaan "Résumé").
  - Merkki, jossa on diakriitti, osuu vain merkkiin, jossa on sama diakriitti ("é" ei osu merkkiin "e").
  - Diakriitin paikalla ei ole väliä ("はあ" osuu sanaan "ばあ").
- Merkit, jotka eivät hajoa, pysyvät erillisinä merkkeinä kuten nytkin ("ø" ja "o", "ł" ja "l", "ß" ja "ss" ja niin edelleen).
- Merkit, jotka kirjoitetaan jo alun perin erillisinä merkkeinä, kuten hangulin tavut, thaikirjoituksen vokaali- ja sävymerkit ja devanagarin vokaalimerkit, vertaillaan edelleen tavallisina merkkeinä.

## Mitä haluamme tietää

1. Onko suomessa merkkien tai kirjoitustapojen pareja, jotka yllä kuvattu normalisointi ja hajotus eivät tee samoiksi mutta jotka käyttäjä haluaisi hakua tehdessään käsiteltävän samana, kuten japanin hiragana ja katakana? Mahdollisia esimerkkejä on lueteltu alla (riittää, että mainitset vain ne, jotka koskevat suomea).
   - Kaksi kirjoitusjärjestelmää, joilla kirjoitetaan samaa kieltä
   - Merkin muoto, joka vaihtelee aseman mukaan, esimerkiksi sanan lopussa
   - Merkki, joka ei hajoa, ja sen sijasta usein kirjoitettu tapa
   - Samankaltaisten merkkien kirjoittamisen vaihtelu
   - Numeroiden lajit
   - Yksinkertaistetut ja perinteiset kiinalaiset merkit
   - Näppäimistöllä kirjoittamisen välitila, joka poikkeaa valmiista merkistä
2. Pitäisikö kunkin kohdalla vastaavuuden olla kaksisuuntainen vai yksisuuntainen (kumpi osuu kumpaan)?
3. Aiheuttaako suunniteltu hajotus suomen käyttäjille ikäviä tuloksia? Esimerkiksi venäjän "й" hajoaa merkiksi "и" ja yhdistäväksi merkiksi, joten haku "и" alkaa osua sanaan "йогурт". Miltä tuntuu, että merkki, jota kyseisessä kielessä pidetään erillisenä merkkinä, alkaa osua kirjoitettaessa ilman diakriittiä?

## Vastaustapa

Kirjoita vastaus tiedostoon /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/fi.md seuraavassa muodossa. Kirjoita englanniksi, mutta kirjoita esimerkkimerkit ja -sanat suomeksi.

- `## Patterns`: kustakin parista merkit (myös koodipisteet), suunta (kaksisuuntainen vai kumpi osuu kumpaan), kuinka yleistä tämä on, esimerkkejä Androidissa todella esiintyvistä sovellusten nimistä ja muista vastaavista sekä se, kuinka tärkeä tuki on (must / nice to have / not needed)
- `## Effects of the planned decomposition`: jos ikäviä esimerkkejä on, esimerkki ja syy; jos ei ole, "none"
- `## Notes`: kohdat, joissa epäröit tai joista et ole varma

Jos mikään ei päde, kirjoita kohtaan `## Patterns` "none". Älä keksi mitään väkisin.
