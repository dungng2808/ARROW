# SWT22: thiết kế bộ test mong đợi (bản cuối, gộp Hán + Chính)

Lập **chỉ từ `spec.md`** (đề + code). Không dùng `dap_an/` khi lập; đáp án chỉ được so ở `notes.md` sau khi bộ test đã chốt.

Bản cuối giữ nguyên 7 test của Chính. Chỗ khác nhau và cách chốt ghi ở `notes.md`.

`RewardPointsCalculator.calculateRewardPoints(double bookingAmount, String customerType)`
Đề yêu cầu: **100% statement, 100% branch, 100% EP, 100% BVA**.
Quy tắc nhóm khi gộp: **số test ít nhất nhưng độ phủ cao nhất** (đo bằng nhánh JaCoCo, đếm riêng từng vế của `||`/`&&`), cộng phủ các giá trị của biến cục bộ.

## 1. Phân vùng tương đương (EP) và giá trị biên (BVA) của tham số

| Tham số | Phân vùng hợp lệ | Phân vùng không hợp lệ | Biên |
|---|---|---|---|
| `bookingAmount` | `>= 0` | `< 0` | `-0.01` / `0.0` |
| `bookingAmount` (điểm VIP) | `[0, 10)` → 0 điểm; `>= 10` → ≥ 1 điểm | — | `9.99` / `10.0` |
| `bookingAmount` (điểm Regular) | `[0, 20)` → 0 điểm; `>= 20` → ≥ 1 điểm | — | `19.99` / `20.0` |
| `customerType` | `"VIP"`; `"Regular"`; chuỗi khác | `null` (đề không quy định, code ném `NullPointerException`) | — |

Biên điểm `9.99 / 10.0` và `19.99 / 20.0` là chỗ phép ép `(int)` bắt đầu cho 1 điểm (cả hai người đều coi là biên).

## 2. Biến cục bộ

Không có biến cục bộ.

## 3. Nhánh

| # | Điều kiện | true | false |
|---|---|---|---|
| D1 | `bookingAmount < 0` | TC01 | TC02–TC07 |
| D2 | `customerType.equals("VIP")` | TC03, TC04 | TC02, TC05, TC06 |
| D3 | `customerType.equals("Regular")` | TC05, TC06 | TC02 |

→ JaCoCo **6/6 nhánh**.

## 4. Test lẽ ra phải có (7 test)

| ID | Input (`bookingAmount`, `customerType`) | Expected | Cách tính | Phủ |
|---|---|---|---|---|
| TC01 | `-0.01, "VIP"` | `-1` | số tiền âm | D1 true, biên −0.01 |
| TC02 | `0.0, "Guest"` | `0` | khách khác | biên 0, EP khách khác, D3 false |
| TC03 | `9.99, "VIP"` | `0` | (int)(0.999) | biên điểm VIP dưới |
| TC04 | `10.0, "VIP"` | `1` | (int)(1.0) | biên điểm VIP |
| TC05 | `19.99, "Regular"` | `0` | (int)(0.9995) | biên điểm Regular dưới |
| TC06 | `20.0, "Regular"` | `1` | (int)(1.0) | biên điểm Regular |
| TC07 | `0.0, null` | `NullPointerException` | gọi `equals` trên null | EP `null` |

## 5. Ít test nhất mà vẫn phủ đủ

- 4 biên điểm (`9.99`, `10.0`, `19.99`, `20.0`) cần 4 lần gọi riêng; chúng đồng thời phủ EP VIP, Regular và D2, D3 true.
- Biên `-0.01` (D1 true) và biên `0.0` cần 2 lần gọi khác; `0.0` gộp với EP khách khác.
- `null` ném ngoại lệ nên phải là lần gọi riêng.

→ Tối thiểu 4 + 2 + 1 = **7 test**.

## 6. Kết quả chạy (`coverage/`)

- `mvn test`: **7/7 pass** (JDK 17, JUnit 5.10.2).
- JaCoCo: dòng **8/8**, nhánh **6/6** (100%).
