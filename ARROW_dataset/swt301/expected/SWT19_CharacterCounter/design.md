# SWT19: thiết kế bộ test mong đợi (bản cuối, gộp Hán + Chính)

Lập **chỉ từ `spec.md`** (đề + code). Không dùng `dap_an/` khi lập; đáp án chỉ được so ở `notes.md` sau khi bộ test đã chốt.

Bản cuối lấy cấu trúc 4 test của Hán (`null`, `""`, 1 ký tự, nhiều ký tự), đổi chuỗi `"aa5!"` thành `"aaa55!"` để các bộ đếm khác 0 có giá trị khác nhau. Chỗ khác nhau và cách chốt ghi ở `notes.md`.

`CharacterCounter.countCharacters(String input)`
Đề yêu cầu: **số test tối thiểu để đạt 100% statement và 100% decision coverage**.
Quy tắc nhóm khi gộp: **số test ít nhất nhưng độ phủ cao nhất** (đo bằng nhánh JaCoCo, đếm riêng từng vế của `||`/`&&`), cộng phủ các giá trị của biến cục bộ.

## 1. Phân vùng tương đương (EP) và giá trị biên (BVA) của tham số

| Tham số | Phân vùng hợp lệ | Phân vùng không hợp lệ | Biên |
|---|---|---|---|
| `input` | chuỗi dài ≥ 1 | `null`; `""` | độ dài 0 / 1 |
| Ký tự `c` | chữ hoa; chữ thường; chữ số; ký tự khác | — | — |

## 2. Biến cục bộ

| Biến | Giá trị cần phủ | Test |
|---|---|---|
| `upperCaseCount` | 0; ≥ 1 | TC04; TC03 |
| `lowerCaseCount`, `numericCount`, `specialCharCount` | 0; ≥ 1 | TC03; TC04 |
| `characterCounts` | đủ 4 khóa | TC03, TC04 (so sánh cả map) |

## 3. Nhánh

| # | Điều kiện | true | false |
|---|---|---|---|
| D1 | `input == null \|\| input.isEmpty()` | TC01 (vế null), TC02 (vế rỗng) | TC03, TC04 |
| D2 | vòng `for` còn ký tự | TC03, TC04 | TC03, TC04 (hết chuỗi) |
| D3 | `Character.isUpperCase(c)` | TC03 (`'A'`) | TC04 |
| D4 | `Character.isLowerCase(c)` | TC04 (`'a'`) | TC04 (`'5'`, `'!'`) |
| D5 | `Character.isDigit(c)` | TC04 (`'5'`) | TC04 (`'!'`) |

→ JaCoCo **12/12 nhánh**.

## 4. Test lẽ ra phải có (4 test)

| ID | Input | Expected | Phủ |
|---|---|---|---|
| TC01 | `null` | `IllegalArgumentException("Input cannot be null or empty")` | D1 vế null |
| TC02 | `""` | `IllegalArgumentException("Input cannot be null or empty")` | D1 vế rỗng, biên độ dài 0 |
| TC03 | `"A"` | `{UpperCase=1, LowerCase=0, Numeric=0, SpecialCharacter=0}` | biên độ dài 1, D3 true; 3 bộ đếm = 0 |
| TC04 | `"aaa55!"` | `{UpperCase=0, LowerCase=3, Numeric=2, SpecialCharacter=1}` | D3 false, D4 / D5 true và false; `upperCaseCount` = 0 |

## 5. Ít test nhất mà vẫn phủ đủ

- **2 test ngoại lệ không gộp được**: vế `isEmpty()` chỉ được xét khi `input != null`, nên `null` và `""` phải là 2 lần gọi (thiếu `""` thì chỉ đạt 11/12 nhánh).
- **2 test hợp lệ không gộp được**: mỗi bộ đếm cần cả 0 và ≥ 1 (biến cục bộ), mà một chuỗi chứa đủ 4 loại ký tự (cần cho D3–D5) thì không bộ đếm nào bằng 0.
- `"aaa55!"` cho 3 bộ đếm khác nhau (3, 2, 1) để phát hiện ghi nhầm khóa trong map.

→ Tối thiểu 2 + 2 = **4 test**.

## 6. Kết quả chạy (`coverage/`)

- `mvn test`: **4/4 pass** (JDK 17, JUnit 5.10.2).
- JaCoCo (`countCharacters`): nhánh **12/12**, mọi dòng của method đều chạy. Cả class thiếu 1 dòng / 3 lệnh: constructor mặc định.
