Lütfen Türkçe'yi ana dili olarak konuşan bir Android kullanıcısı olarak yanıt verin.

## Arka plan

Caret Launcher, klavyenin her zaman açık olduğu bir Android ana ekran uygulamasıdır. Arama alanına her karakter yazıldığında uygulamalar aranır. Aranan şeyler, uygulama adları ve kullanıcının kendi eklediği arama dizeleridir. Eşleşme türü üçtür: tam eşleşme, önek eşleşmesi (baştan eşleşme) ve kısmi eşleşme (ortadan eşleşme).

Şu anda karşılaştırmadan önce hem sorguya hem de uygulama adına şu normalleştirme uygulanıyor:

1. Unicode NFKC (tam genişlikli Latin harflerini ve rakamları yarım genişliğe, yarım genişlikli katakanayı tam genişliğe çevirir)
2. Küçük harfe çevirme
3. Yalnızca Japonca için özel bir işlem olarak katakanayı hiraganaya çevirme. Japoncada aynı sözcük hem hiragana hem katakana ile yazılabildiği için, 「あ」 ile 「アプリ」, 「ア」 ile 「あぷり」 aranabiliyor

Buna ek olarak şunları yapmayı planlıyoruz:

- Her karakteri Unicode kanonik ayrıştırmasına (NFD) sokmak ve birleşik karakterlerden ayrılan birleştirici işaretlere (vurgu işaretleri, dakuten vb.) tek yönlü bir hoşgörü göstermek.
  - İşaretsiz bir karakter, işaretli karakterle de eşleşir (「e」 ile 「è」, 「は」 ile 「ば」, 「resu」 ile 「Résumé」)
  - İşaretli bir karakter yalnızca aynı işarete sahip karakterle eşleşir (「é」 ile 「e」 eşleşmez)
  - Konum fark etmez (「はあ」 ile 「ばあ」 eşleşir)
- Ayrışmayan karakterler şimdiki gibi ayrı karakterler olarak kalır (「ø」 ile 「o」, 「ł」 ile 「l」, 「ß」 ile 「ss」 vb.).
- Hangul heceleri, Tay harfindeki ünlü ve ton işaretleri, Devanagari ünlü işaretleri gibi baştan ayrı karakterler olarak yazılanlar da şimdiki gibi sıradan karakterler olarak karşılaştırılır.

## Sormak istediklerimiz

1. Türkçe'de, Japoncadaki "hiragana ve katakana" gibi, yukarıdaki normalleştirme ve ayrıştırma ile aynı hale gelmeyen ama kullanıcıların aramada aynı şey olarak görülmesini beklediği karakter veya yazım çiftleri var mı? Olası örnekler aşağıda verilmiştir (yalnızca Türkçe için geçerli olanlar yeterlidir).
   - Aynı dili yazan iki yazı sistemi
   - Sözcük sonu biçimi gibi, konuma göre değişen harf biçimleri
   - Ayrışmayan karakterler ve onların yerine sık yazılan yazımlar
   - Benzer harflerin karıştırılarak yazılması
   - Rakam türleri
   - Basitleştirilmiş ve geleneksel Çince
   - Klavyede yazarken ortaya çıkan, tamamlanmış karakterden farklı ara durumlar
2. Her biri için, iki yönde de aynı sayılmalı mı, yoksa tek yönlü mü (hangisi hangisiyle eşleşmeli)?
3. Planlanan ayrıştırma, Türkçe kullanıcıları için can sıkıcı sonuçlar doğurur mu? Örneğin Rusçadaki 「й」 ayrıştırıldığında 「и」 ve bir işarete ayrıldığı için, 「и」 yazıldığında 「йогурт」 da eşleşir hale gelir. O dilde ayrı bir harf olarak görülen bir karakterin işaretsiz girdiyle eşleşir hale gelmesini nasıl karşılıyorsunuz?

## Yanıtlama biçimi

Yanıtı aşağıdaki biçimde /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/tr.md dosyasına yazın. İngilizce yazın; örnek karakterleri ve sözcükleri Türkçe oldukları gibi yazın.

- `## Patterns`: her çift için karakterler (kod noktalarıyla birlikte), yön (iki yönlü mü, yoksa hangisinden hangisine), ne kadar sık yaşandığı, Android'de gerçekten var olan uygulama adı gibi örnekler, eklenmesi gerekme derecesi (must / nice to have / not needed)
- `## Effects of the planned decomposition`: can sıkıcı bir örnek varsa o örnek ve nedeni. Yoksa "none"
- `## Notes`: kararsız kaldığınız veya emin olmadığınız noktalar

Geçerli bir şey yoksa `## Patterns` altına "none" yazın. Zorla bir şey uydurmanız gerekmez.
