Azərbaycan dilini ana dili kimi bilən Android istifadəçisi kimi cavab verin.

## Kontekst

Caret Launcher klaviaturanın həmişə açıq olduğu Android ana ekran tətbiqidir. Axtarış xanasına hər simvol yazılanda tətbiqlər axtarılır. Axtarış tətbiqin adı və istifadəçinin özünün əlavə etdiyi axtarış sətirləri üzrə aparılır. Üç cür uyğunluq var: tam uyğunluq, prefiks uyğunluğu (əvvəldən uyğun gəlir) və alt sətir uyğunluğu (ortadan uyğun gəlir).

İndi müqayisədən əvvəl həm sorğuya, həm də tətbiq adına aşağıdakı normallaşdırma tətbiq olunur:

1. Unicode NFKC (tam enli latın hərfləri və rəqəmlər adi enliyə, yarım enli katakana isə tam enliyə çevrilir)
2. Kiçik hərflərə çevirmə
3. Yalnız yapon dili üçün xüsusi qayda: katakana hiraqanaya çevrilir. Yapon dilində eyni söz həm hiraqana, həm də katakana ilə yazıla bilir, ona görə də 「あ」 ilə 「アプリ」, 「ア」 ilə 「あぷり」 tapıla bilir.

Bundan əlavə, aşağıdakıları etmək planlaşdırılır:

- Hər simvol Unicode kanonik dekompozisiyasına (NFD) salınır və əvvəlcədən birləşdirilmiş simvoldan ayrılan birləşdirici işarələr (vurğu işarələri, dakuten və s.) birtərəfli şəkildə güzəştli sayılır.
  - İşarəsiz simvol işarəli simvola da uyğun gəlir (「e」 ilə 「è」, 「は」 ilə 「ば」, 「resu」 ilə 「Résumé」)
  - İşarəli simvol yalnız eyni işarəli simvola uyğun gəlir (「é」 ilə 「e」 uyğun gəlmir)
  - Mövqeyin əhəmiyyəti yoxdur (「はあ」 ilə 「ばあ」 uyğun gəlir)
- Dekompozisiya olunmayan simvollar indiki kimi ayrı simvol olaraq qalır (「ø」 və 「o」, 「ł」 və 「l」, 「ß」 və 「ss」 və s.).
- Hanqıl hecaları, tay dilində saitlər və ton işarələri, devanaqari saitlərinin işarələri kimi əvvəldən ayrıca simvol kimi yazılanlar da indiki kimi adi simvol olaraq müqayisə olunur.

## Soruşmaq istədiklərimiz

1. Azərbaycan dilində yapon dilindəki 「hiraqana və katakana」 kimi, yuxarıdakı normallaşdırma və dekompozisiya ilə eyni olmayan, lakin istifadəçilərin axtarışda eyni sayılmasını istədiyi simvol və ya yazılış cütləri varmı? Mümkün nümunələr aşağıdadır (yalnız Azərbaycan dilinə aid olanları yazmaq kifayətdir).
   - Eyni dili yazmaq üçün iki yazı sistemi
   - Söz sonu forması kimi mövqedən asılı olaraq dəyişən simvol formaları
   - Dekompozisiya olunmayan simvol və onun əvəzinə tez-tez yazılan yazılış
   - Bənzər simvolların qarışdırılması
   - Rəqəm növləri
   - Sadələşdirilmiş və ənənəvi çin yazısı
   - Klaviaturada yazma zamanı aralıq vəziyyətin tamamlanmış simvoldan fərqli olması
2. Hər biri üçün: hər iki istiqamətdə eyni sayılmalıdır, yoxsa birtərəfli (hansı simvol hansına uyğun gəlməlidir)?
3. Planlaşdırılan dekompozisiya Azərbaycan dilindən istifadə edənlər üçün narahatlıq yaradan nəticə verirmi? Məsələn, rus dilindəki 「й」 dekompozisiya zamanı 「и」 və işarəyə ayrılır, ona görə də 「и」 ilə 「йогурт」 tapılmağa başlayır. O dildə ayrıca simvol sayılan hərfin işarəsiz yazı ilə tapılmasını necə qiymətləndirirsiniz?

## Cavabın forması

Cavabı aşağıdakı formada /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/az.md faylına yazın. Cavabı ingilis dilində yazın, nümunə simvolları və sözləri isə Azərbaycan dilində (olduğu kimi) yazın.

- `## Patterns`: hər cüt üçün simvol (kod nöqtəsi ilə birlikdə), istiqamət (hər iki istiqamətdə, yoxsa hansından hansına), nə qədər tez-tez baş verir, Android-də real tətbiq adları kimi nümunələr, daxil edilməsinin zəruriliyi (must / nice to have / not needed)
- `## Effects of the planned decomposition`: narahatlıq yaradan nümunə varsa, həmin nümunə və səbəbi. Yoxdursa, 「none」
- `## Notes`: tərəddüd etdiyiniz və ya əmin olmadığınız məqamlar

Uyğun heç nə yoxdursa, `## Patterns` bölməsinə 「none」 yazın. Süni şəkildə nəsə uydurmaq lazım deyil.
