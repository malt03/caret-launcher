Sumagot ka bilang isang gumagamit ng Android na ang katutubong wika ay wikang Filipino.

## Background

Ang Caret Launcher ay isang home app para sa Android na laging nakalabas ang keyboard. Naghahanap ito ng app sa bawat isang karakter na tinatype sa search field. Ang hinahanap ay ang pangalan ng app at ang mga search string na ikaw mismo ang nagrehistro. May tatlong uri ng tugma: eksaktong tugma, tugma sa unahan (tumutugma mula sa simula), at tugma sa bahagi (tumutugma sa gitna).

Sa ngayon, bago maghambing, isinasailalim sa sumusunod na normalisasyon ang query at ang pangalan ng app:

1. Unicode NFKC (ginagawang half-width ang full-width na alphanumeric, at full-width ang half-width na katakana)
2. Ginagawang lowercase
3. Isang espesyal na trato para lamang sa Hapon: ginagawang hiragana ang katakana. Sa Hapon, maaaring isulat ang iisang salita sa hiragana o sa katakana, kaya ginawang posible na mahanap ang 「アプリ」 sa pamamagitan ng 「あ」, at ang 「あぷり」 sa pamamagitan ng 「ア」.

Bukod dito, balak naming gawin ang sumusunod:

- Isailalim ang bawat karakter sa canonical decomposition ng Unicode (NFD), at maging maluwag sa isang direksyon sa mga combining mark (accent, dakuten, atbp.) na humihiwalay mula sa mga precomposed na karakter.
  - Ang karakter na walang marka ay tumutugma rin sa karakter na may marka (「e」 ay tumutugma sa 「è」, 「は」 sa 「ば」, 「resu」 sa 「Résumé」)
  - Ang karakter na may marka ay tumutugma lamang sa karakter na may parehong marka (ang 「é」 ay hindi tumutugma sa 「e」)
  - Hindi mahalaga ang posisyon (ang 「はあ」 ay tumutugma sa 「ばあ」)
- Ang mga karakter na hindi nahahati sa decomposition ay mananatiling magkaibang karakter gaya ng dati (halimbawa, 「ø」 at 「o」, 「ł」 at 「l」, 「ß」 at 「ss」).
- Ang mga karakter na talagang tinatype bilang hiwalay na karakter, tulad ng mga pantig ng Hangul, mga patinig at tone mark ng Thai, at mga vowel sign ng Devanagari, ay patuloy na ihahambing bilang ordinaryong karakter, gaya ng dati.

## Mga gustong itanong

1. Sa wikang Filipino, mayroon bang mga pares ng karakter o paraan ng pagsulat na, tulad ng hiragana at katakana sa Hapon, ay hindi nagiging magkapareho sa ilalim ng normalisasyon at decomposition sa itaas, pero gusto ng mga gumagamit na ituring na magkapareho sa paghahanap? Narito ang mga posibleng halimbawa (sapat na ang mga umaayon lamang sa wikang Filipino):
   - Dalawang sistema ng pagsulat para sa iisang wika
   - Mga anyo ng karakter na nagbabago ayon sa posisyon, tulad ng anyo sa dulo ng salita
   - Mga karakter na hindi nahahati sa decomposition, at ang paraan ng pagsulat na madalas na tinatype bilang kapalit nito
   - Pabagu-bagong pagtatangi sa mga magkahawig na karakter
   - Mga uri ng numeral
   - Pinasimpleng Tsino at tradisyonal na Tsino
   - Mga pansamantalang estado habang tinatype sa keyboard na iba sa natapos na karakter
2. Para sa bawat isa, dapat bang ituring na magkapareho sa magkabilang direksyon, o sa isang direksyon lamang (alin ang tumutugma sa alin)?
3. May posibilidad ba na magdulot ng hindi kanais-nais na resulta sa mga gumagamit ng wikang Filipino ang planong decomposition? Halimbawa, ang 「й」 sa Russian ay nahahati sa 「и」 at isang marka kapag dinecompose, kaya ang 「и」 ay tutugma na sa 「йогурт」. Ano ang pakiramdam mo kapag ang karakter na itinuturing na hiwalay na karakter sa wikang iyon ay tumutugma na sa input na walang marka?

## Paano sumagot

Isulat ang sagot sa /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/tl.md sa sumusunod na anyo. Isulat ito sa Ingles, at isulat ang mga halimbawang karakter at salita sa wikang Filipino mismo.

- `## Patterns`: para sa bawat pares, ang mga karakter (pati ang mga code point), ang direksyon (magkabilang direksyon, o alin ang tumutugma sa alin), gaano kadalas itong nangyayari, mga halimbawa tulad ng mga aktuwal na pangalan ng app sa Android, at ang antas kung dapat itong isama (must / nice to have / not needed)
- `## Effects of the planned decomposition`: kung may mga halimbawang magdudulot ng problema, ilagay ang halimbawa at ang dahilan. Kung wala, isulat ang "none"
- `## Notes`: mga punto na pinag-alinlanganan mo o hindi ka tiyak

Kung walang naaangkop, isulat ang "none" sa `## Patterns`. Hindi mo kailangang pilitin ang paglikha ng mga ito.
