# SWT29: thiết kế bộ test mong đợi (bản cuối, gộp Hán + Chính)

Lập **chỉ từ `spec.md`** (đề + code). Không dùng `dap_an/` khi lập; đáp án chỉ được so ở `notes.md` sau khi bộ test đã chốt.

Hai bản gần như giống nhau (cùng 7 test); bản cuối lấy bản của Chính. Chỗ khác nhau và cách chốt ghi ở `notes.md`.

`InsurancePremiumCalculator.calculatePremium(int age, String insuranceType)`
Đề yêu cầu: **100% statement, 100% branch, 100% EP, 100% BVA**.
Quy tắc nhóm khi gộp: **số test ít nhất nhưng độ phủ cao nhất** (đo bằng nhánh JaCoCo, đếm riêng từng vế của `||`/`&&`), cộng phủ các giá trị của biến cục bộ.

## 1. Phân vùng tương đương (EP) và giá trị biên (BVA) của tham số

| Tham số | Phân vùng | Biên |
|---|---|---|
| `age` | `< 18`; `18–29`; `30–49`; `>= 50` | `17` / `18`; `29` / `30`; `49` / `50` |
| `insuranceType` (chỉ xét ở `18–29`, `30–49`) | `"Health"`; chuỗi khác (phân biệt hoa thường); `null` (code ném `NullPointerException`) | — |

## 2. Biến cục bộ

Không có biến cục bộ. 6 mức phí `0, 1000, 1200, 1500, 1800, 2000` được trả trực tiếp.

## 3. Nhánh

| # | Điều kiện | true | false |
|---|---|---|---|
| D1 | `age < 18` | TC01 | TC02–TC07 |
| D2 | `age < 30` | TC02, TC03, TC07 | TC04–TC06 |
| D3 | `insuranceType.equals("Health")` (18–29) | TC02 | TC03 |
| D4 | `age < 50` | TC04, TC05 | TC06 |
| D5 | `insuranceType.equals("Health")` (30–49) | TC04 | TC05 |

→ JaCoCo **10/10 nhánh**.

## 4. Test lẽ ra phải có (7 test)

| ID | Input (`age`, `insuranceType`) | Expected | Phủ |
|---|---|---|---|
| TC01 | `17, "Health"` | `0.0` | D1 true, biên 17 |
| TC02 | `18, "Health"` | `1000.0` | D3 true, biên 18 |
| TC03 | `29, "Travel"` | `1200.0` | D3 false, biên 29 |
| TC04 | `30, "Health"` | `1500.0` | D5 true, biên 30 |
| TC05 | `49, "health"` | `1800.0` | D5 false, biên 49, phân biệt hoa thường |
| TC06 | `50, "Health"` | `2000.0` | D4 false, biên 50 |
| TC07 | `18, null` | `NullPointerException` | EP `null` |

## 5. Ít test nhất mà vẫn phủ đủ

- **6 lệnh `return`** loại trừ nhau và **6 giá trị biên tuổi** (17, 18, 29, 30, 49, 50): ghép mỗi biên với đúng một `return` → 6 test.
- `null` ném ngoại lệ nên cần 1 lần gọi riêng.

→ Tối thiểu 6 + 1 = **7 test**.

## 6. Kết quả chạy (`coverage/`)

- `mvn test`: **7/7 pass** (JDK 17, JUnit 5.10.2).
- JaCoCo: dòng **10/10**, nhánh **10/10** (100%).
