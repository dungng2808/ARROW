# SWT12: thiết kế bộ test mong đợi (bản cuối, gộp Quang + Kiều Anh)

Lập **chỉ từ `spec.md`** (đề + code). Ca này không có `dap_an/`.

Bản cuối lấy khung và bộ test của Kiều Anh, đối chiếu với bản của Quang; chỗ khác nhau và cách chốt ghi ở `notes.md`.

`CharacterCounter.countCharacters(String input)`
Đề yêu cầu: **số test tối thiểu để đạt 100% statement và 100% decision coverage**.

Quy tắc theo đề: đếm số chữ hoa, chữ thường, chữ số và ký tự đặc biệt trong `input`, trả `HashMap` với 4 khóa `UpperCase`, `LowerCase`, `Numeric`, `SpecialCharacter`.

## 1. Phân vùng tương đương (EP) và giá trị biên (BVA) của tham số

| Tham số | Phân vùng hợp lệ | Phân vùng không hợp lệ | Biên |
|---|---|---|---|
| `input` | chuỗi có ký tự (mỗi ký tự thuộc 1 trong 4 loại); chuỗi rỗng `""` | `null` (đề không quy định, code ném `NullPointerException` ở `toCharArray()`) | độ dài 0 / ≥ 1 |
| Loại ký tự `c` | chữ hoa; chữ thường; chữ số; ký tự khác | — | — |

## 2. Biến cục bộ

| Biến | Giá trị có thể có | Ghi chú |
|---|---|---|
| `upperCaseCount`, `lowerCaseCount`, `numericCount`, `specialCharCount` | 0; ≥ 1 | mỗi bộ đếm cần cả giá trị 0 và ≥ 1 |
| `characterCounts` | map đủ 4 khóa | luôn đủ 4 khóa |

## 3. Nhánh (decision)

| # | Điều kiện | true | false |
|---|---|---|---|
| D1 | vòng `for` còn ký tự | TC01 | TC01 (hết chuỗi), TC02 (không lặp lần nào) |
| D2 | `Character.isUpperCase(c)` | TC01 (`'A'`) | TC01 |
| D3 | `Character.isLowerCase(c)` | TC01 (`'a'`) | TC01 |
| D4 | `Character.isDigit(c)` | TC01 (`'1'`) | TC01 (`'!'`) |

→ Riêng TC01 đã đủ 100% statement và decision (JaCoCo 8/8 nhánh).

## 4. Test lẽ ra phải có (3 test)

| ID | Input | Expected | Cách tính | Phủ |
|---|---|---|---|---|
| TC01 | `"Aa1!"` | `{UpperCase=1, LowerCase=1, Numeric=1, SpecialCharacter=1}` | mỗi loại 1 ký tự | D1–D4 cả true và false, 4 bộ đếm = 1 |
| TC02 | `""` | `{UpperCase=0, LowerCase=0, Numeric=0, SpecialCharacter=0}` | không có ký tự | biên độ dài 0, vòng lặp 0 lần, 4 bộ đếm = 0 |
| TC03 | `null` | `NullPointerException` | theo code (đề không quy định) | `input` null |

## 5. Ít test nhất mà vẫn phủ đủ

- **TC01 là bắt buộc**: một chuỗi có đủ 4 loại ký tự phủ hết statement và decision chỉ trong 1 lần gọi.
- **TC02 không gộp được vào TC01**: mỗi bộ đếm cần giá trị 0 và ≥ 1 (mục 2), một lần gọi chỉ cho một giá trị. TC02 cũng là biên độ dài 0.
- **TC03 không gộp được**: lần gọi ném ngoại lệ không trả map.

→ **3 test** theo quy tắc của nhóm (cách làm giống TC11 của SWT13). Nếu chỉ tính đúng tiêu chí đề (statement + decision) thì chỉ cần **1 test** (TC01).

## 6. Kết quả chạy (`coverage/`)

- `mvn test`: **3/3 pass** (JDK 17, JUnit 5.10.2).
- JaCoCo: method `countCharacters` đủ 17/17 dòng, nhánh **8/8** (100%). Dòng thiếu duy nhất (18/19 cả class) là constructor mặc định, không thuộc method cần test.
