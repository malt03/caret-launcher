Antwoord as 'n Android-gebruiker wie se moedertaal Afrikaans is.

## Agtergrond

Caret Launcher is 'n Android-tuisskerm-toepassing waarin die sleutelbord altyd sigbaar is. Elke keer as jy 'n karakter in die soekveld intik, soek dit na toepassings. Dit soek in die name van die toepassings en in soekteks wat die gebruiker self geregistreer het. Daar is drie soorte passings: presiese passing, voorvoegselpassing (pas van die begin af) en gedeeltelike passing (pas êrens in die middel).

Tans word die volgende normalisering op beide die navraag en die toepassingsnaam toegepas voordat hulle vergelyk word:

1. Unicode NFKC (volbreedte alfanumeriese karakters word halfbreedte, halfbreedte katakana word volbreedte)
2. Omskakeling na kleinletters
3. 'n Spesiale behandeling net vir Japannees: katakana word na hiragana omgeskakel. In Japannees word dieselfde woord in hiragana of in katakana geskryf, dus laat ons toe dat "あ" "アプリ" vind en dat "ア" "あぷり" vind

Daarbenewens beplan ons om die volgende te doen:

- Elke karakter word aan Unicode kanoniese ontbinding (NFD) onderwerp, en die kombinerende tekens wat van saamgestelde karakters afskei (aksente, dakuten, ens.) word eensydig lakser behandel.
  - 'n Karakter sonder teken pas ook karakters met 'n teken ("e" pas "è", "は" pas "ば", "resu" pas "Résumé")
  - 'n Karakter met 'n teken pas net karakters met dieselfde teken ("é" pas nie "e" nie)
  - Die posisie maak nie saak nie ("はあ" pas "ばあ")
- Karakters wat nie ontbind word nie, bly soos tans afsonderlike karakters ("ø" en "o", "ł" en "l", "ß" en "ss", ens.).
- Karakters wat van nature as afsonderlike karakters ingetik word, soos Hangul-lettergrepe, Thaise vokale en toonmerke, en Devanagari-vokaalmerke, word soos tans as gewone karakters vergelyk.

## Wat ons wil weet

1. Is daar in Afrikaans pare karakters of skryfwyses wat, soos hiragana en katakana in Japannees, nie dieselfde word deur die normalisering en ontbinding hierbo nie, maar wat gebruikers in 'n soektog as dieselfde ding behandel wil hê? Hier is moontlike voorbeelde (net dié wat op Afrikaans van toepassing is, is nodig).
   - Twee skryfstelsels vir dieselfde taal
   - Karaktervorme wat volgens posisie verander, soos vorme aan die einde van 'n woord
   - Karakters wat nie ontbind word nie, en die wyse waarop mense gewoonlik in hul plek tik
   - Wisselvalligheid in hoe soortgelyke karakters onderskei word
   - Soorte syfers
   - Vereenvoudigde en tradisionele karakters
   - Tussentoestande tydens intik met 'n sleutelbord wat verskil van die voltooide karakter
2. Moet elkeen in albei rigtings as dieselfde beskou word, of eensydig (watter een pas watter)?
3. Kan die beplande ontbinding vir Afrikaanse gebruikers tot ongewenste resultate lei? Byvoorbeeld, in Russies word "й" ontbind in "и" plus 'n teken, so "и" sal nou "йогурт" pas. Hoe voel jy daaroor as iets wat in jou taal as 'n afsonderlike karakter behandel word, nou ook gepas word deur 'n invoer sonder die teken?

## Hoe om te antwoord

Skryf die antwoord in /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/af.md in die volgende vorm. Skryf in Engels, maar skryf die voorbeeldkarakters en -woorde in Afrikaans.

- `## Patterns`: vir elke paar die karakters (insluitend kodepunte), die rigting (albei rigtings, of watter een watter pas), hoe gereeld dit voorkom, voorbeelde soos werklike toepassingsnamme op Android, en hoe nodig dit is om in te sluit (must / nice to have / not needed)
- `## Effects of the planned decomposition`: as daar voorbeelde is wat probleme veroorsaak, gee die voorbeeld en die rede; indien nie, skryf "none"
- `## Notes`: punte waaroor jy onseker was, of waarvan jy nie seker is nie

As niks van toepassing is nie, skryf "none" onder `## Patterns`. Moenie iets forseer nie.
