Svara som en Android-användare som har svenska som modersmål.

## Bakgrund

Caret Launcher är en startskärmsapp för Android där tangentbordet alltid visas. Appen söker efter appar för varje tecken som skrivs i sökfältet. Sökningen gäller appens namn och de sökord som användaren själv har registrerat. Det finns tre sorters träffar: exakt träff, prefixträff (träffar från början) och delträff (träffar någonstans inuti).

Just nu tillämpas följande normalisering på både sökfrågan och appens namn innan de jämförs.

1. Unicode NFKC (helbreddstecken för bokstäver och siffror blir vanliga tecken, halvbreddstecken för katakana blir helbredd)
2. Omvandling till gemener
3. En särbehandling enbart för japanska: katakana görs om till hiragana. På japanska skrivs samma ord både med hiragana och katakana, så "あ" ska hitta "アプリ" och "ア" ska hitta "あぷり".

Utöver detta planeras följande.

- Varje tecken delas upp med Unicodes kanoniska dekomposition (NFD), och de kombinerande tecken (accenter, dakuten och liknande) som skiljs från sammansatta tecken behandlas som slappare i ena riktningen.
  - Ett tecken utan diakritiskt tecken träffar även tecken med diakritiskt tecken ("e" träffar "è", "は" träffar "ば", "resu" träffar "Résumé").
  - Ett tecken med diakritiskt tecken träffar bara tecken med samma diakritiska tecken ("é" träffar inte "e").
  - Positionen spelar ingen roll ("はあ" träffar "ばあ").
- Tecken som inte kan delas upp förblir, som nu, olika tecken ("ø" och "o", "ł" och "l", "ß" och "ss" och så vidare).
- Tecken som från början skrivs som egna tecken, till exempel hangulstavelser, vokal- och tonmärken i thai och vokaltecken i devanagari, jämförs som vanliga tecken precis som nu.

## Det vi vill veta

1. Finns det på svenska par av tecken eller skrivsätt som, liksom hiragana och katakana på japanska, inte blir lika med normaliseringen och uppdelningen ovan, men som användare vill att sökningen ska behandla som samma sak? Här är några tänkbara exempel (ta bara med sådana som gäller svenska).
   - Två skriftsystem för samma språk
   - Teckenformer som ändras med positionen, till exempel slutformer
   - Tecken som inte kan delas upp och det sätt som ofta skrivs i stället
   - Varierande val mellan liknande tecken
   - Sorter av siffror
   - Förenklad och traditionell kinesiska
   - Mellanlägen under tangentbordsinmatning som skiljer sig från det färdiga tecknet
2. Ska varje par vara likvärdigt i båda riktningarna, eller bara i en riktning (vilket tecken som ska träffa vilket)?
3. Kan den planerade uppdelningen ge resultat som blir besvärliga för användare av svenska? Till exempel delas "й" på ryska upp i "и" och ett diakritiskt tecken, så "и" skulle börja träffa "йогурт". Hur upplevs det när något som i språket räknas som ett eget tecken börjar träffas av inmatning utan diakritiskt tecken?

## Så svarar du

Skriv svaret i /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/sv.md i följande form. Skriv på engelska, men skriv exempeltecken och exempelord på svenska precis som de är.

- `## Patterns`: för varje par: tecknen (även kodpunkterna), riktningen (båda riktningarna, eller från vilket till vilket), hur ofta det förekommer, exempel som faktiskt finns bland Android-appnamn, och hur viktigt det är att ta med (must / nice to have / not needed)
- `## Effects of the planned decomposition`: om det finns besvärliga exempel, exemplet och orsaken. Om inte, skriv "none"
- `## Notes`: punkter där du tvekade eller inte är säker

Om inget är tillämpligt skriver du "none" under `## Patterns`. Du behöver inte hitta på något.
