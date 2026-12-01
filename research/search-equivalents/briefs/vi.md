Hãy trả lời với tư cách là một người dùng Android có tiếng mẹ đẻ là tiếng Việt.

## Bối cảnh

Caret Launcher là một ứng dụng màn hình chính cho Android, trong đó bàn phím luôn hiển thị. Mỗi lần bạn gõ một ký tự vào ô tìm kiếm, ứng dụng sẽ tìm ứng dụng tương ứng. Đối tượng được tìm là tên ứng dụng và chuỗi tìm kiếm mà người dùng tự đăng ký. Có ba kiểu khớp: khớp hoàn toàn, khớp đầu (khớp từ đầu chuỗi) và khớp một phần (khớp ở giữa chuỗi).

Hiện tại, trước khi so sánh, ứng dụng áp dụng phép chuẩn hóa sau cho cả truy vấn lẫn tên ứng dụng.

1. NFKC của Unicode (chữ cái và chữ số toàn chiều rộng chuyển thành nửa chiều rộng, katakana nửa chiều rộng chuyển thành toàn chiều rộng)
2. Chuyển thành chữ thường
3. Một xử lý đặc biệt chỉ dành cho tiếng Nhật: chuyển katakana thành hiragana. Trong tiếng Nhật, cùng một từ có thể viết bằng cả hiragana lẫn katakana, nên gõ “あ” sẽ tìm được “アプリ”, và gõ “ア” sẽ tìm được “あぷり”.

Ngoài ra, dự kiến sẽ làm thêm những việc sau.

- Áp dụng phép phân rã chính tắc (NFD) của Unicode cho từng ký tự, và nới lỏng theo một chiều đối với các dấu kết hợp (dấu giọng, dakuten, v.v.) được tách ra từ ký tự dựng sẵn.
  - Ký tự không có dấu cũng khớp với ký tự có dấu (“e” khớp “è”, “は” khớp “ば”, “resu” khớp “Résumé”)
  - Ký tự có dấu chỉ khớp với ký tự có cùng dấu đó (“é” không khớp “e”)
  - Không phân biệt vị trí (“はあ” khớp “ばあ”)
- Những ký tự không bị phân rã vẫn là các ký tự khác nhau như hiện nay (“ø” và “o”, “ł” và “l”, “ß” và “ss”, v.v.).
- Những ký tự vốn được gõ như các ký tự riêng biệt, chẳng hạn âm tiết Hangul, nguyên âm và dấu thanh của chữ Thái, dấu nguyên âm của Devanagari, vẫn được so sánh như ký tự thông thường như hiện nay.

## Điều cần hỏi

1. Trong tiếng Việt, có cặp ký tự hay cách viết nào mà phép chuẩn hóa và phân rã nêu trên không làm cho giống nhau, nhưng người dùng lại muốn được coi là một khi tìm kiếm, giống như “hiragana và katakana” trong tiếng Nhật không? Dưới đây là một số ví dụ có thể có (chỉ cần nêu những điều áp dụng cho tiếng Việt).
   - Hai hệ chữ viết cùng ghi một ngôn ngữ
   - Dạng ký tự thay đổi theo vị trí, chẳng hạn dạng cuối từ
   - Ký tự không bị phân rã, và cách viết thường được gõ thay cho nó
   - Sự dao động trong cách gõ các ký tự giống nhau
   - Các loại chữ số
   - Chữ giản thể và chữ phồn thể
   - Trạng thái trung gian khi đang gõ trên bàn phím khác với ký tự hoàn chỉnh
2. Với từng trường hợp, hai chiều có nên coi là giống nhau, hay chỉ một chiều (khớp từ cái nào sang cái nào)?
3. Phép phân rã dự kiến có gây ra kết quả khó chịu cho người dùng tiếng Việt không? Ví dụ, trong tiếng Nga, “й” khi phân rã sẽ tách thành “и” và một dấu, nên gõ “и” sẽ khớp với “йогурт”. Bạn cảm thấy thế nào khi những ký tự vốn được coi là ký tự riêng trong ngôn ngữ đó lại khớp được với đầu vào không có dấu?

## Cách trả lời

Hãy viết vào /Users/malt03/Documents/projects/TextLauncher/research/search-equivalents/vi.md theo dạng sau. Viết bằng tiếng Anh, còn các ký tự và từ làm ví dụ thì giữ nguyên bằng tiếng Việt.

- `## Patterns`: với mỗi cặp, nêu ký tự (kèm cả code point), chiều (hai chiều, hoặc từ cái nào sang cái nào), mức độ thường xảy ra, ví dụ như tên ứng dụng thực tế trên Android, và mức độ cần đưa vào (must / nice to have / not needed)
- `## Effects of the planned decomposition`: nếu có ví dụ gây khó chịu thì nêu ví dụ đó và lý do. Nếu không có thì ghi “none”
- `## Notes`: những điểm còn băn khoăn hoặc chưa chắc chắn

Nếu không có trường hợp nào áp dụng, hãy ghi “none” trong `## Patterns`. Không cần cố bịa ra.
