# SWT16: thiết kế bộ test mong đợi (bản cuối, gộp Hán + Chính)

Lập **chỉ từ `spec.md`** (đề + code). Không dùng `dap_an/` khi lập; đáp án chỉ được so ở `notes.md` sau khi bộ test đã chốt.

Bản cuối giữ nguyên 4 test của Chính. Chỗ khác nhau và cách chốt ghi ở `notes.md`.

`TicketPriceCalculator.calculateTicketPrice(int age, char seatType, char customerType)`
Đề yêu cầu: **số test tối thiểu để đạt 100% statement và 100% decision coverage**.
Quy tắc nhóm khi gộp: **số test ít nhất nhưng độ phủ cao nhất** (đo bằng nhánh JaCoCo, đếm riêng từng vế của `||`/`&&`), cộng phủ các giá trị của biến cục bộ.

## 1. Phân vùng tương đương (EP) và giá trị biên (BVA) của tham số

| Tham số | Phân vùng | Giá trị dùng |
|---|---|---|
| `age` | `< 6`; `6–17`; `18–64`; `>= 65` | `5`, `6`, `18`, `65` |
| `seatType` | `'T'`; `'V'`; `'D'`; ký tự khác → `-1` | `'T'`, `'V'`, `'D'`, `'t'` |
| `customerType` | `'S'` (−10%); `'O'` (−15%); ký tự khác | `'S'`, `'O'`, `'X'` |

## 2. Biến cục bộ

| Biến | Giá trị có thể có | Test |
|---|---|---|
| `basePrice` | 30 000; 50 000; 70 000; 40 000 | TC01; TC02; TC03; TC04 (gán rồi trả `-1`) |
| `extraFee` | 0; 20 000; 30 000 | TC01; TC02; TC03 |
| `totalPrice` | giảm 15%; giảm 10%; giữ nguyên | TC01; TC02; TC03 |

## 3. Nhánh

| # | Quyết định | true | false |
|---|---|---|---|
| D1 | `age < 6` | TC01 | TC02–TC04 |
| D2 | `age <= 17` | TC02 | TC03, TC04 |
| D3 | `age <= 64` | TC03 | TC04 |
| D4 | `switch (seatType)` | `'T'` TC01, `'V'` TC02, `'D'` TC03, default TC04 | — |
| D5 | `customerType == 'S'` | TC02 | TC01, TC03 |
| D6 | `customerType == 'O'` | TC01 | TC03 |

→ JaCoCo **14/14 nhánh**.

## 4. Test lẽ ra phải có (4 test)

| ID | Input (`age`, `seatType`, `customerType`) | Expected | Cách tính |
|---|---|---|---|
| TC01 | `5, 'T', 'O'` | `25500` | 30 000 − 30 000 × 15 / 100 |
| TC02 | `6, 'V', 'S'` | `63000` | 70 000 − 70 000 × 10 / 100 |
| TC03 | `18, 'D', 'X'` | `100000` | 70 000 + 30 000, không giảm |
| TC04 | `65, 't', 'S'` | `-1` | gán `basePrice` = 40 000 rồi gặp mã ghế sai (chữ thường) |

## 5. Ít test nhất mà vẫn phủ đủ

- Chuỗi điều kiện tuổi có **4 hướng** và `switch (seatType)` có **4 hướng**; mỗi lần gọi chỉ đi một hướng của mỗi nhóm → ít nhất **4 test**.
- 3 cách giảm giá (D5, D6) gộp vào 3 test có ghế hợp lệ.
- Ở TC04, `basePrice = 40000` có chạy nhưng không quan sát được qua kết quả (trả `-1`). Nếu nhóm muốn kiểm giá trị 40 000 qua đầu ra thì thêm `(65, 'T', 'X')` → `40000` (5 test, độ phủ không đổi).

## 6. Kết quả chạy (`coverage/`)

- `mvn test`: **4/4 pass** (JDK 17, JUnit 5.10.2).
- JaCoCo: dòng **22/22**, nhánh **14/14** (100%).
