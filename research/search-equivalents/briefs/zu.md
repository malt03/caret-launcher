Phendula njengomsebenzisi we-Android okhuluma isiZulu njengolimi lwakhe lwema.

## Isendlalelo

I-Caret Launcher iyi-app yasekhaya ye-Android lapho ikhibhodi ihlala ibonakala khona. Ngalinye ilizwi ofaka lona enkambeni yokusesha, iyasesha ama-app. Okusesha kuyo yimigqa yamagama ama-app kanye namagama okusesha umsebenzisi azibhalisele wona. Kunezinhlobo ezintathu zokufana: ukufana ngokuphelele, ukufana ekuqaleni (kuqala ekuqaleni kwegama), nokufana engxenyeni (kuqala maphakathi negama).

Okwamanje, ngaphambi kokuqhathanisa, kusetshenziswa ukulungisa okulandelayo kokubili embuzweni nasegameni le-app:

1. I-Unicode NFKC (okubhaliwe ngobubanzi obugcwele kuguqulwa kube okujwayelekile, ukhatakana wobubanzi obuncane kuguqulwa kube obubanzi obugcwele)
2. Ukuguqula kube yinhlamvu ezincane
3. Njengendlela ekhethekile yolimi lwesiJapane kuphela, ukhatakana (katakana) uguqulwa abe ngu-hiragana. NgesiJapane igama linye lingabhalwa nge-hiragana noma nge-katakana, ngakho-ke "あ" ifuna "アプリ", futhi "ア" ifuna "あぷり".

Ngaphezu kwalokho, siceba ukwenza lokhu okulandelayo:

- Ukubeka inhlamvu ngayinye ku-Unicode canonical decomposition (NFD), futhi amamaki ahlanganisiwe (ama-accent, i-dakuten njalonjalo) ahlukaniswa nezinhlamvu ezihlanganisiwe aphathwe ngokungananazi ohlangothini olulodwa kuphela.
  - Inhlamvu engenamaki ifana nenhlamvu enamaki (「e」 ifuna 「è」, 「は」 ifuna 「ば」, 「resu」 ifuna 「Résumé」)
  - Inhlamvu enamaki ifana kuphela nenhlamvu enamaki afanayo (「é」 ayifuni 「e」)
  - Indawo yamaki ayinandaba (「はあ」 ifuna 「ばあ」)
- Izinhlamvu ezingahlukaniswa zihlala zilokhu zingezinye izinhlamvu, njengamanje (「ø」 no-「o」, 「ł」 no-「l」, 「ß」 no-「ss」 njalonjalo).
- Izinhlamvu ezivele zibhalwa njengezinhlamvu ezihlukene, njengezigaba ze-Hangul, onkamisa namamaki amathoni esiThai, namamaki onkamisa e-Devanagari, nazo ziqhathaniswa njengezinhlamvu ezijwayelekile, njengamanje.

## Engifuna ukukubuza

1. NgesiZulu, ingabe kukhona amapheya ezinhlamvu noma izindlela zokubhala — njengama-hiragana nama-katakana esiJapane — lapho ukulungisa nokuhlukanisa okungenhla kungazenzi zifane, kodwa abasebenzisi bengathanda ukuthi zithathwe njengezifanayo ekusesheni? Nazi izibonelo ezingaba khona (ngikhombisa kuphela lezo ezifaneleka ku-isiZulu).
   - Izinhlelo ezimbili zokubhala zokubhala ulimi olulodwa
   - Izinhlamvu eziguquka ngokuya ngendawo, njengesimo sasekugcineni kwegama
   - Izinhlamvu ezingahlukaniswa, kanye nendlela evame ukubhalwa esikhundleni sazo
   - Ukuhlukahluka ekubhaleni izinhlamvu ezifanayo
   - Izinhlobo zamanani
   - Izinhlamvu ezilula nezendabuko zesiShayina
   - Isimo esiphakathi sokuthayipha esihluke kunenhlamvu eqediwe
2. Kulokho okuthile ngakunye, kufanele kube nokufana ezinhlangothini ezimbili, noma ohlangothini olulodwa kuphela (iyiphi ifuna iyiphi)?
3. Ingabe ukuhlukaniswa okuceliwe kungabangela imiphumela eyenza kube nzima kubasebenzisi be-isiZulu? Isibonelo, "й" yesiRashiya, uma ihlukaniswa, ihlukana ibe ngu-"и" nelinye ikhasi lamaki, ngakho-ke "и" izoqala ukufuna "йогурт". Uzizwa kanjani uma into ephathwa njengenhlamvu ehlukile ngolimi lwakho iqala ukufunwa ngokuthayipha ngaphandle kwamaki?

## Indlela yokuphendula

Bhala impendulo yakho ku-/Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/zu.md ngendlela elandelayo. Bhala ngesiNgisi, kodwa bhala izinhlamvu namagama ezibonelo ngesiZulu njengoba zinjalo.

- `## Patterns`: ngepheya ngalinye, inhlamvu (kanye namakhodi ayo — code points), isiqondiso (ezinhlangothini ezimbili noma ohlangothini olulodwa, iyiphi ifuna iyiphi), ukuthi kwenzeka kangakanani, izibonelo zamagama ama-app aqinisekile ku-Android, nezinga lokufaneleka kokufakwa (must / nice to have / not needed)
- `## Effects of the planned decomposition`: uma kukhona izibonelo ezibangela inkinga, zibhale nesizathu; uma kungekho, bhala "none"
- `## Notes`: izindawo ongabazayo noma ongaqiniseki ngazo

Uma kungekho okufanelekile, bhala "none" ku-`## Patterns`. Awudingi ukuziphoqelela ukuthi udale okuthile.
