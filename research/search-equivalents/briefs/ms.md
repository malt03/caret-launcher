Jawab sebagai pengguna Android yang bahasa ibundanya ialah bahasa Melayu (Bahasa Malaysia).

## Latar belakang

Caret Launcher ialah aplikasi skrin utama Android yang papan kekuncinya sentiasa dipaparkan. Setiap kali satu aksara ditaip dalam ruang carian, aplikasi dicari. Yang dicari ialah nama aplikasi dan rentetan carian yang didaftarkan sendiri oleh pengguna. Terdapat tiga jenis padanan: padanan tepat, padanan awalan (sepadan dari awal), dan padanan separa (sepadan di tengah).

Pada masa ini, sebelum membandingkan, normalisasi berikut dikenakan pada kedua-dua pertanyaan dan nama aplikasi.

1. NFKC Unicode (aksara huruf dan angka lebar penuh menjadi lebar separuh, katakana lebar separuh menjadi lebar penuh)
2. Tukar kepada huruf kecil
3. Layanan khas untuk bahasa Jepun sahaja: tukar katakana kepada hiragana. Dalam bahasa Jepun, perkataan yang sama boleh ditulis dengan hiragana atau katakana, jadi "あ" boleh mencari "アプリ" dan "ア" boleh mencari "あぷり".

Selain itu, perkara berikut dirancang.

- Setiap aksara dikenakan penguraian kanonik Unicode (NFD), dan tanda gabungan (aksen, dakuten dan sebagainya) yang terpisah daripada aksara tergubah dilayan secara longgar dalam satu arah sahaja.
  - Aksara tanpa tanda juga sepadan dengan aksara bertanda ("e" sepadan dengan "è", "は" dengan "ば", "resu" dengan "Résumé").
  - Aksara bertanda hanya sepadan dengan aksara yang mempunyai tanda yang sama ("é" tidak sepadan dengan "e").
  - Kedudukan tidak penting ("はあ" sepadan dengan "ばあ").
- Aksara yang tidak terurai kekal sebagai aksara berasingan seperti sekarang ("ø" dan "o", "ł" dan "l", "ß" dan "ss" dan sebagainya).
- Aksara yang memang ditaip sebagai aksara berasingan, seperti suku kata Hangul, vokal dan tanda nada bahasa Thai, serta tanda vokal Devanagari, kekal dibandingkan sebagai aksara biasa seperti sekarang.

## Perkara yang ingin ditanya

1. Dalam bahasa Melayu (Bahasa Malaysia), adakah terdapat pasangan aksara atau cara penulisan yang tidak menjadi sama selepas normalisasi dan penguraian di atas, tetapi yang pengguna mahu dianggap sama dalam carian, seperti "hiragana dan katakana" dalam bahasa Jepun? Berikut ialah contoh yang boleh dipertimbangkan (cukup yang berkaitan dengan bahasa Melayu sahaja).
   - Dua sistem tulisan untuk bahasa yang sama
   - Bentuk aksara yang berubah mengikut kedudukan, seperti bentuk di hujung perkataan
   - Aksara yang tidak terurai dan cara penulisan yang lazim ditaip sebagai gantinya
   - Kepelbagaian dalam membezakan aksara yang serupa
   - Jenis angka
   - Aksara ringkas dan aksara tradisional
   - Keadaan semasa menaip pada papan kekunci yang berbeza daripada aksara yang sudah lengkap
2. Bagi setiap satu, adakah ia patut dianggap sama dalam kedua-dua arah, atau satu arah sahaja (yang mana sepadan dengan yang mana)?
3. Adakah penguraian yang dirancang menghasilkan keputusan yang menyusahkan pengguna bahasa Melayu? Contohnya, "й" dalam bahasa Rusia terurai kepada "и" dan satu tanda, jadi "и" akan sepadan dengan "йогурт". Apakah perasaan anda apabila sesuatu yang dianggap aksara berasingan dalam bahasa itu menjadi sepadan dengan input tanpa tanda?

## Cara menjawab

Tulis dalam /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/ms.md mengikut bentuk berikut. Tulis dalam bahasa Inggeris, tetapi tulis aksara dan perkataan contoh dalam bahasa Melayu (Bahasa Malaysia).

- `## Patterns`: bagi setiap pasangan, nyatakan aksara (termasuk titik kod), arah (dua arah, atau dari yang mana kepada yang mana), betapa kerap ia berlaku, contoh seperti nama aplikasi sebenar di Android, dan tahap keperluan untuk dimasukkan (must / nice to have / not needed)
- `## Effects of the planned decomposition`: jika ada contoh yang menyusahkan, nyatakan contoh dan sebabnya. Jika tiada, tulis "none"
- `## Notes`: perkara yang meragukan atau yang anda tidak pasti

Jika tiada yang berkenaan, tulis "none" dalam `## Patterns`. Anda tidak perlu mereka-reka sesuatu.
