Svar som en dansktalende Android-bruger med dansk som modersmål (dansk – "dansk sprog").

## Baggrund

Caret Launcher er en Android-startskærm, hvor tastaturet altid er fremme. Hver gang man skriver et tegn i søgefeltet, søger den efter apps. Der søges i appnavne og i søgestrenge, som brugeren selv har registreret. Der er tre slags match: præcist match, præfiksmatch (træffer fra begyndelsen) og delvist match (træffer midt i).

I dag anvendes følgende normalisering på både forespørgslen og appnavnet, før de sammenlignes:

1. Unicode NFKC (fuldbredde-bogstaver og -tal bliver til halvbredde, halvbredde-katakana bliver til fuldbredde)
2. Omdannelse til små bogstaver
3. En særbehandling kun for japansk: katakana omdannes til hiragana. På japansk skrives det samme ord både med hiragana og katakana, så „あ" skal finde „アプリ", og „ア" skal finde „あぷり".

Derudover er det planen at gøre følgende:

- Hvert tegn nedbrydes efter Unicodes kanoniske dekomposition (NFD), og de kombinerende tegn (accenter, dakuten osv.), der udskilles fra sammensatte tegn, behandles mere lempeligt i den ene retning.
  - Et tegn uden mærke matcher også tegn med mærke („e" matcher „è", „は" matcher „ば", „resu" matcher „Résumé").
  - Et tegn med mærke matcher kun tegn med det samme mærke („é" matcher ikke „e").
  - Positionen er ligegyldig („はあ" matcher „ばあ").
- Tegn, der ikke kan nedbrydes, forbliver særskilte tegn som nu („ø" og „o", „ł" og „l", „ß" og „ss" osv.).
- Tegn, der fra begyndelsen skrives som separate tegn, sammenlignes fortsat som almindelige tegn, f.eks. koreanske hangul-stavelser, thailandske vokal- og tonetegn og devanagari-vokaltegn.

## Hvad vi gerne vil vide

1. Findes der på dansk par af tegn eller skrivemåder, som ligesom „hiragana og katakana" på japansk ikke bliver ens med normaliseringen og nedbrydningen ovenfor, men som brugerne gerne vil have behandlet som ens i en søgning? Her er nogle mulige eksempler (medtag kun dem, der gælder for dansk):
   - to skriftsystemer, der bruges til at skrive det samme sprog
   - tegnformer, der ændrer sig efter position, f.eks. ordslutsformer
   - tegn, der ikke kan nedbrydes, og den skrivemåde, der ofte bruges i stedet for dem
   - svingninger i, hvordan man skelner mellem lignende tegn
   - forskellige slags cifre
   - forenklede og traditionelle kinesiske tegn
   - mellemtilstande under indtastning på tastaturet, som adskiller sig fra det færdige tegn
2. For hvert af dem: skal de være ens i begge retninger, eller kun i den ene retning (hvad matcher hvad)?
3. Kan den planlagte nedbrydning give resultater, der er til besvær for danske brugere? F.eks. nedbrydes det russiske „й" i „и" og et mærke, så „и" kommer til at matche „йогурт". Hvordan opleves det på dansk, at noget, der behandles som et særskilt tegn i sproget, kommer til at matche input uden mærke?

## Sådan skal du svare

Skriv svaret i /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/da.md i følgende form. Skriv på engelsk, men skriv eksempeltegn og -ord på dansk.

- `## Patterns`: for hvert par: tegnene (også kodepunkterne), retningen (begge retninger, eller hvad der matcher hvad), hvor ofte det forekommer, eksempler som faktiske appnavne på Android, og hvor vigtigt det er at tage det med (must / nice to have / not needed)
- `## Effects of the planned decomposition`: hvis der er eksempler på problemer, skriv eksemplet og årsagen; ellers „none"
- `## Notes`: punkter, du var i tvivl om, eller er usikker på

Hvis intet af det gælder, skriv „none" under `## Patterns`. Du behøver ikke at presse noget ud.
