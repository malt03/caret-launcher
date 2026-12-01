Kérlek, válaszolj magyar anyanyelvű Android-felhasználóként (magyar nyelv).

## Háttér

A Caret Launcher egy Android kezdőképernyő-alkalmazás, amelyen a billentyűzet mindig látszik. A keresőmezőbe beírt minden egyes karakternél alkalmazásokat keres. Keresési célpontjai az alkalmazások nevei és a felhasználó által maga megadott keresőszövegek. Háromféle egyezés létezik: teljes egyezés, előtag-egyezés (az elejétől illeszkedik) és részleges egyezés (valahol a közepén illeszkedik).

Az összehasonlítás előtt jelenleg a lekérdezésre és az alkalmazásnévre egyaránt a következő normalizálást alkalmazzuk:

1. Unicode NFKC (a teljes szélességű latin betűk és számjegyek félszélességűvé, a félszélességű katakana teljes szélességűvé alakul)
2. Kisbetűssé alakítás
3. Kizárólag a japán miatt külön kezelés: a katakanát hiraganává alakítjuk. A japánban ugyanazt a szót írják hiraganával és katakanával is, ezért az „あ” beírásával megtalálható az „アプリ”, az „ア” beírásával pedig az „あぷり”.

Ezen felül a következőt tervezzük:

- Minden karaktert Unicode kanonikus felbontásnak (NFD) vetünk alá, és az összetett karakterekből leváló kombináló jeleket (ékezetek, a japán dakuten stb.) egyirányúan engedékenyen kezeljük.
  - A jel nélküli karakter a jellel ellátott karakterre is illeszkedik („e” illeszkedik az „è”-re, „は” a „ば”-ra, „resu” a „Résumé”-ra).
  - A jellel ellátott karakter csak ugyanazzal a jellel ellátott karakterre illeszkedik („é” nem illeszkedik az „e”-re).
  - A jel helye nem számít („はあ” illeszkedik a „ばあ”-ra).
- Az olyan karakterek, amelyek nem bonthatók fel, a mostani módon külön karakternek számítanak („ø” és „o”, „ł” és „l”, „ß” és „ss” stb.).
- Azok a karakterek, amelyeket eleve külön karakterként visznek be, például a hangul szótagok, a thai magánhangzó- és hangsúlyjelek vagy a devanágari magánhangzójelek, a mostani módon sima karakterként kerülnek összehasonlításra.

## Amit szeretnénk tudni

1. Van-e a magyarban olyan karakter- vagy írásmódpár, amelyet a fenti normalizálás és felbontás nem tesz egyenlővé, de amelyet a felhasználó keresésnél azonosnak szeretne tekinteni, ahogyan a japánban a hiragana és a katakana? Néhány elképzelhető példa (elég azokat megadni, amelyek a magyarra érvényesek):
   - ugyanazt a nyelvet író két írásrendszer
   - helyzettől függően változó betűalakok, például szó végi alakok
   - fel nem bontható karakterek és az ezek helyett gyakran beírt alakok
   - hasonló karakterek beírásában mutatkozó következetlenség
   - a számjegyek fajtái
   - egyszerűsített és hagyományos kínai írásjegyek
   - a billentyűzeten történő beírás közbeni állapotok, amelyek eltérnek a kész karaktertől
2. Mindegyikre nézve: kétirányúan kell-e azonosnak tekinteni, vagy egyirányúan (melyikből melyikre illeszkedjen)?
3. Okozhat-e a tervezett felbontás kellemetlen eredményt a magyar felhasználóknak? Például az orosz „й” felbontva „и” és egy jel lesz, ezért az „и” beírásával megtalálható lesz a „йогурт”. Hogyan érzed azt, ha egy olyan karakter, amelyet a nyelvben külön karakternek tekintenek, a jel nélküli beírással is megtalálhatóvá válik?

## A válasz formája

Írd a választ a következő formában a(z) /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/hu.md fájlba. Angolul írj, a példakarakterek és szavak viszont maradjanak magyarul.

- `## Patterns`: pároként: a karakterek (a kódpontokkal együtt), az irány (kétirányú, vagy melyikből melyikre), milyen gyakori, valós Android-alkalmazásnevekből vett példák, valamint hogy mennyire kellene bevezetni (must / nice to have / not needed)
- `## Effects of the planned decomposition`: ha van kellemetlen példa, akkor az a példa és az oka. Ha nincs, akkor „none”
- `## Notes`: bizonytalan vagy nem biztosan megítélhető pontok

Ha semmi sem érvényes, írd a `## Patterns` alá, hogy „none”. Nem kell erőltetni.
