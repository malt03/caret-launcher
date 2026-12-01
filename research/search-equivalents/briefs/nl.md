Beantwoord dit als Android-gebruiker met Nederlands (Nederlands) als moedertaal.

## Achtergrond

Caret Launcher is een Android-startscherm waarop het toetsenbord altijd zichtbaar is. Bij elk teken dat je in het zoekveld typt, zoekt het naar apps. Doorzocht worden de namen van apps en de zoektekenreeksen die de gebruiker zelf heeft geregistreerd. Er zijn drie soorten overeenkomst: exacte overeenkomst, voorvoegselovereenkomst (de zoekterm komt overeen met het begin) en deeltekenreeksovereenkomst (de zoekterm komt ergens halverwege overeen).

Nu wordt vóór het vergelijken op zowel de zoekopdracht als de appnaam de volgende normalisatie toegepast.

1. Unicode NFKC (breedtetekens voor cijfers en letters worden gewone tekens, halfbreed katakana wordt volbreed)
2. Omzetten naar kleine letters
3. Een speciale behandeling alleen voor het Japans: katakana wordt omgezet naar hiragana. In het Japans wordt hetzelfde woord zowel in hiragana als in katakana geschreven, dus "あ" vindt "アプリ" en "ア" vindt "あぷり".

Daarnaast is het volgende gepland.

- Elk teken wordt onderworpen aan de canonieke decompositie van Unicode (NFD), en de combinerende tekens (accenten, dakuten enzovoort) die uit voorgevormde tekens loskomen, worden in één richting soepel behandeld.
  - Een teken zonder teken vindt ook het teken met teken ("e" vindt "è", "は" vindt "ば", "resu" vindt "Résumé")
  - Een teken met teken vindt alleen tekens met hetzelfde teken ("é" vindt "e" niet)
  - De positie maakt niet uit ("はあ" vindt "ばあ")
- Tekens die niet ontleed worden, blijven zoals nu gewoon andere tekens ("ø" en "o", "ł" en "l", "ß" en "ss" enzovoort).
- Tekens die van oudsher als aparte tekens worden getypt, zoals Hangul-lettergrepen, Thaise klinkers en toonmerken, en Devanagari-klinkertekens, worden zoals nu als gewone tekens vergeleken.

## Wat ik wil weten

1. Zijn er in het Nederlands, net als "hiragana en katakana" in het Japans, paren van tekens of schrijfwijzen die door de bovenstaande normalisatie en decompositie niet gelijk worden, maar die gebruikers bij het zoeken als hetzelfde zouden willen laten behandelen? Hier zijn mogelijke voorbeelden (alleen wat op het Nederlands van toepassing is is voldoende).
   - Twee schriftsystemen voor dezelfde taal
   - Tekenvormen die per positie veranderen, zoals vormen aan het woordeinde
   - Tekens die niet ontleed worden, en de schrijfwijze die daar vaak voor in de plaats wordt getypt
   - Wisselende keuze tussen op elkaar lijkende tekens
   - Soorten cijfers
   - Vereenvoudigde en traditionele Chinese tekens
   - Tussenstadia tijdens het typen op een toetsenbord die verschillen van het voltooide teken
2. Moet elk van die paren in beide richtingen als gelijk gelden, of in één richting (welke vindt welke)?
3. Kan de geplande decompositie voor gebruikers van het Nederlands vervelende resultaten opleveren? Het Russische "й" bijvoorbeeld wordt bij decompositie gesplitst in "и" en een teken, waardoor "и" nu "йогурт" vindt. Wat vind je ervan als iets wat in jouw taal als een apart teken geldt, bij invoer zonder teken toch een treffer geeft?

## Hoe te antwoorden

Schrijf je antwoord in het volgende formaat naar /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/nl.md. Schrijf in het Engels, maar laat de voorbeeldtekens en -woorden in het Nederlands.

- `## Patterns`: per paar het teken (ook de codepoints), de richting (beide richtingen, of welke vindt welke), hoe vaak het voorkomt, voorbeelden zoals echte appnamen op Android, en de mate waarin het erin hoort te zitten (must / nice to have / not needed)
- `## Effects of the planned decomposition`: als er vervelende voorbeelden zijn, die voorbeelden en de reden. Zo niet, "none"
- `## Notes`: punten waarover je twijfelde of waarover je niet zeker bent

Als er niets van toepassing is, schrijf dan "none" onder `## Patterns`. Je hoeft niets te verzinnen.
