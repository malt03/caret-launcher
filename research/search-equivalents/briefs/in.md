Jawablah sebagai pengguna Android yang berbahasa ibu bahasa Indonesia.

## Latar belakang

Caret Launcher adalah aplikasi layar utama Android yang papan ketiknya selalu tampil. Setiap kali satu karakter diketik di kolom pencarian, aplikasi dicari. Yang dicari adalah nama aplikasi dan kata kunci pencarian yang didaftarkan sendiri oleh pengguna. Ada tiga jenis kecocokan: cocok persis, cocok awalan (cocok dari awal), dan cocok sebagian (cocok di tengah).

Saat ini, sebelum membandingkan, normalisasi berikut diterapkan pada kueri maupun nama aplikasi.

1. NFKC Unicode (huruf dan angka lebar penuh menjadi lebar biasa, katakana lebar setengah menjadi lebar penuh)
2. Diubah menjadi huruf kecil
3. Sebagai perlakuan khusus hanya untuk bahasa Jepang, katakana diubah menjadi hiragana. Dalam bahasa Jepang kata yang sama bisa ditulis dengan hiragana maupun katakana, sehingga "あ" bisa menemukan "アプリ" dan "ア" bisa menemukan "あぷり".

Selain itu, rencananya akan dilakukan hal berikut.

- Setiap karakter diuraikan dengan dekomposisi kanonis Unicode (NFD), dan tanda gabung (aksen, dakuten, dan sebagainya) yang terpisah dari karakter komposit diperlakukan secara longgar dalam satu arah.
  - Karakter tanpa tanda juga cocok dengan karakter bertanda ("e" cocok dengan "è", "は" cocok dengan "ば", "resu" cocok dengan "Résumé")
  - Karakter bertanda hanya cocok dengan karakter yang memiliki tanda yang sama ("é" tidak cocok dengan "e")
  - Posisi tidak dipermasalahkan ("はあ" cocok dengan "ばあ")
- Karakter yang tidak terurai tetap dianggap karakter yang berbeda seperti sekarang ("ø" dan "o", "ł" dan "l", "ß" dan "ss", dan sebagainya).
- Karakter yang sejak awal diketik sebagai karakter terpisah, seperti suku kata Hangul, vokal dan tanda nada aksara Thai, serta tanda vokal Devanagari, tetap dibandingkan sebagai karakter biasa seperti sekarang.

## Yang ingin ditanyakan

1. Dalam bahasa Indonesia, adakah pasangan karakter atau cara penulisan yang tidak menjadi sama oleh normalisasi dan dekomposisi di atas, tetapi menurut pengguna seharusnya diperlakukan sama dalam pencarian, seperti "hiragana dan katakana" dalam bahasa Jepang? Berikut contoh-contoh yang mungkin (cukup yang berlaku untuk bahasa Indonesia saja).
   - Dua sistem tulisan untuk bahasa yang sama
   - Bentuk huruf yang berubah menurut posisi, seperti bentuk akhir kata
   - Karakter yang tidak terurai dan cara penulisan yang biasa diketik sebagai penggantinya
   - Variasi dalam membedakan karakter yang mirip
   - Jenis-jenis angka
   - Aksara sederhana dan aksara tradisional
   - Keadaan di tengah pengetikan dengan papan ketik yang berbeda dari karakter yang sudah jadi
2. Untuk masing-masing, apakah sebaiknya diperlakukan sama di kedua arah, atau hanya satu arah (dari mana ke mana yang cocok)?
3. Apakah dekomposisi yang direncanakan akan menimbulkan hasil yang merepotkan bagi pengguna bahasa Indonesia? Misalnya, dalam bahasa Rusia "й" terurai menjadi "и" dan sebuah tanda, sehingga "и" menjadi cocok dengan "йогурт". Bagaimana perasaan Anda jika karakter yang dalam bahasa tersebut diperlakukan sebagai karakter yang berbeda menjadi cocok dengan masukan tanpa tanda?

## Cara menjawab

Tulislah dalam format berikut ke /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/in.md. Tulislah dalam bahasa Inggris, dan tulis karakter serta kata contoh dalam bahasa Indonesia apa adanya.

- `## Patterns`: untuk setiap pasangan, tuliskan karakter (beserta code point-nya), arah (dua arah, atau dari mana ke mana), seberapa sering terjadi, contoh seperti nama aplikasi yang benar-benar ada di Android, dan tingkat perlunya dimasukkan (must / nice to have / not needed)
- `## Effects of the planned decomposition`: jika ada contoh yang merepotkan, tuliskan contoh dan alasannya. Jika tidak ada, tulis "none"
- `## Notes`: hal-hal yang membuat ragu atau yang tidak Anda yakini

Jika tidak ada yang berlaku, tulis "none" di `## Patterns`. Tidak perlu memaksakan diri membuat jawaban.
