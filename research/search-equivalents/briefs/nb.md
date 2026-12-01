Svar som en Android-bruker med norsk bokmål som morsmål.

## Bakgrunn

Caret Launcher er en Android-hjemmeapp der tastaturet alltid er synlig. For hvert tegn du skriver i søkefeltet, søker den etter apper. Den søker i appnavn og i søkestrenger som brukeren selv har lagt inn. Det finnes tre typer treff: eksakt treff, prefikstreff (treffer fra begynnelsen) og delstrengtreff (treffer midt i).

I dag brukes følgende normalisering på både spørringen og appnavnet før de sammenlignes:

1. Unicode NFKC (bokstaver og tall i full bredde blir halv bredde, katakana i halv bredde blir full bredde)
2. Konvertering til små bokstaver
3. Spesialbehandling bare for japansk: katakana gjøres om til hiragana. På japansk skrives det samme ordet både med hiragana og katakana, så «あ» skal finne «アプリ», og «ア» skal finne «あぷり».

I tillegg planlegges følgende:

- Hvert tegn dekomponeres til Unicodes kanoniske dekomposisjon (NFD), og kombinerende tegn (aksenter, dakuten og lignende) som skilles fra sammensatte tegn, behandles som «myke» i én retning.
  - Et tegn uten tegn over kan også treffe et tegn med tegn over («e» treffer «è», «は» treffer «ば», «resu» treffer «Résumé»).
  - Et tegn med tegn over treffer bare tegn med samme tegn over («é» treffer ikke «e»).
  - Posisjonen spiller ingen rolle («はあ» treffer «ばあ»).
- Tegn som ikke dekomponeres, forblir som i dag separate tegn («ø» og «o», «ł» og «l», «ß» og «ss» og så videre).
- Tegn som opprinnelig skrives som egne tegn, for eksempel hangul-stavelser, thailandske vokaler og tonemerker og devanagari-vokaltegn, sammenlignes som vanlige tegn, slik de gjør i dag.

## Spørsmål

1. På norsk bokmål, finnes det par av tegn eller skrivemåter som ikke blir like etter normaliseringen og dekomposisjonen ovenfor, men som brukerne vil at søket skal behandle som det samme, slik hiragana og katakana er på japansk? Her er mulige eksempler (ta bare med det som gjelder norsk bokmål):
   - To skriftsystemer for samme språk
   - Tegnformer som varierer etter posisjon, for eksempel ordslutt
   - Tegn som ikke dekomponeres, og skrivemåten som ofte brukes i stedet
   - Variasjon i hvordan lignende tegn skrives
   - Typer sifre
   - Forenklet og tradisjonell kinesisk
   - Tilstander underveis i tastingen som skiller seg fra det ferdige tegnet
2. For hvert av dem: skal det være likt i begge retninger, eller i én retning (hva treffer hva)?
3. Kan den planlagte dekomposisjonen gi uheldige resultater for brukere av norsk bokmål? For eksempel dekomponeres russisk «й» til «и» pluss et tegn, slik at «и» da vil treffe «йогурт». Hvordan oppleves det at noe som i språket regnes som et eget tegn, nå blir truffet av inntasting uten tegnet over?

## Hvordan du svarer

Skriv svaret i /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/nb.md i følgende form. Skriv på engelsk, men la eksempeltegn og eksempelord stå som i norsk bokmål.

- `## Patterns`: for hvert par: tegnene (også kodepunktene), retning (begge retninger, eller hva som treffer hva), hvor ofte det skjer, eksempler som faktisk finnes på Android, for eksempel appnavn, og hvor viktig det er å ta det med (must / nice to have / not needed)
- `## Effects of the planned decomposition`: hvis det finnes uheldige eksempler, ta med eksempelet og grunnen. Hvis ikke, skriv «none»
- `## Notes`: punkter du var usikker på eller ikke er sikker på

Hvis ingenting passer, skriv «none» under `## Patterns`. Du trenger ikke finne på noe.
