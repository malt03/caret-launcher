Siz o'zbek tilini (lotin yozuvi) ona tili sifatida biladigan Android foydalanuvchisi sifatida javob bering.

## Fon

Caret Launcher — klaviatura doim ochiq turadigan Android bosh ekran ilovasi. Qidiruv maydoniga har bir harf kiritilganda ilovalarni qidiradi. Qidiruv ilova nomlari va foydalanuvchi o'zi qo'shgan qidiruv satrlari bo'yicha bajariladi. Moslik uch xil: to'liq moslik, old qism bo'yicha moslik (boshidan mos kelish) va qism bo'yicha moslik (o'rtada mos kelish).

Hozir solishtirishdan oldin so'rov ham, ilova nomi ham quyidagi normallashtirishdan o'tadi:

1. Unicode NFKC (to'liq kenglikdagi lotin harflari va raqamlar yarim kenglikka, yarim kenglikdagi katakana esa to'liq kenglikka o'tadi)
2. Kichik harfga o'tkazish
3. Faqat yapon tili uchun maxsus ishlov sifatida katakanani hiraganaga o'tkazish. Yapon tilida bir so'z ham hiragana, ham katakana bilan yoziladi, shuning uchun "あ" bilan "アプリ"ni, "ア" bilan "あぷり"ni topish mumkin

Bundan tashqari quyidagilarni qilish rejalashtirilgan:

- Har bir belgini Unicode kanonik dekompozitsiyasiga (NFD) o'tkazib, tayyor belgidan ajraladigan birlashtiruvchi belgilarni (urg'u belgilari, dakuten va hokazo) bir yo'nalishda yumshoq hisoblash.
  - Belgisiz harf belgili harfga ham mos keladi ("e" bilan "è", "は" bilan "ば", "resu" bilan "Résumé")
  - Belgili harf faqat o'sha belgili harfga mos keladi ("é" bilan "e" mos kelmaydi)
  - O'rni ahamiyatsiz ("はあ" bilan "ばあ" mos keladi)
- Dekompozitsiyalanmaydigan belgilar hozirgidek alohida harf bo'lib qoladi ("ø" va "o", "ł" va "l", "ß" va "ss" va hokazo).
- Hangul bo'g'inlari, tay yozuvidagi unli va ton belgilari, devanagaridagi unli belgilar kabi asl holida alohida harf sifatida kiritiladigan belgilar ham hozirgidek oddiy harf sifatida solishtiriladi.

## Savollar

1. o'zbek tili (lotin yozuvi) da yapon tilidagi "hiragana va katakana" kabi, yuqoridagi normallashtirish va dekompozitsiya bilan bir xil bo'lib qolmaydigan, lekin foydalanuvchi qidiruvda bir xil deb hisoblashini istaydigan belgilar yoki yozuv usullari juftlari bormi? Mumkin bo'lgan misollar (faqat o'zbek tili (lotin yozuvi) ga tegishlilarini yozsangiz bo'ladi):
   - Bir tilni yozadigan ikki yozuv tizimi
   - So'z oxiridagi shakl kabi, o'rniga qarab o'zgaradigan harf shakllari
   - Dekompozitsiyalanmaydigan belgi va uning o'rniga ko'p yoziladigan yozilishi
   - O'xshash harflarni farqlashdagi ikkilanish
   - Raqam turlari
   - Soddalashtirilgan va an'anaviy xitoy yozuvi
   - Klaviaturada terish jarayonidagi oraliq holat tayyor belgidan farq qiladigan hollar
2. Ularning har biri uchun: ikki yo'nalishda ham bir xil deb hisoblash kerakmi yoki bir yo'nalishdami (qaysi biri qaysi biriga mos keladi).
3. Rejalashtirilgan dekompozitsiya o'zbek tili (lotin yozuvi) foydalanuvchilari uchun noqulay natija bermaydimi? Masalan, rus tilidagi "й" dekompozitsiyada "и" va belgiga ajraladi, shuning uchun "и" bilan "йогурт" mos keladi. O'sha tilda alohida harf hisoblanadigan belgi belgisiz kiritishda mos kela boshlashini qanday qabul qilasiz?

## Javob berish shakli

Javobni quyidagi shaklda /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/uz.md fayliga yozing. Ingliz tilida yozing, misol harflar va so'zlarni esa o'zbek tili (lotin yozuvi) da yozing.

- `## Patterns`: har bir juft uchun harf (kod nuqtasi bilan), yo'nalish (ikki yo'nalishli yoki qaysi biridan qaysi biriga), qanchalik tez-tez uchrashi, Android'da haqiqatan mavjud ilova nomlari kabi misollar, kiritish darajasi (must / nice to have / not needed)
- `## Effects of the planned decomposition`: noqulay misollar bo'lsa, o'sha misol va sababi. Bo'lmasa "none"
- `## Notes`: ikkilanilgan yoki aniq ishonch hosil qilinmagan jihatlar

Mos keladigan hech narsa bo'lmasa, `## Patterns` ga "none" deb yozing. Majburan o'ylab topish shart emas.
