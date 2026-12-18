# SWT14: thiết kế bộ test mong đợi (bản cuối, gộp Hán + Chính)

Lập **chỉ từ `spec.md`** (đề + code). Không dùng `dap_an/` khi lập; đáp án chỉ được so ở `notes.md` sau khi bộ test đã chốt.

Bản cuối giữ nguyên 9 test của Chính (giữ đúng 2 test có sẵn trong khung của đề). Chỗ khác nhau và cách chốt ghi ở `notes.md`.

`EmployeeBonusCalculator.calculateBonus(int yearsOfService, double salary, boolean hasOutstandingPerformance)`
Đề yêu cầu: **EP + BVA cho tham số, phủ hết nhánh (100% code coverage)**.
Quy tắc nhóm khi gộp: **số test ít nhất nhưng độ phủ cao nhất** (đo bằng nhánh JaCoCo, đếm riêng từng vế của `||`/`&&`), cộng phủ các giá trị của biến cục bộ.

Đề cho sẵn khung test JUnit 4 với 2 test: `(-1, 50000, true)` → ngoại lệ và `(11, 50000, false)` → 5000.0, và yêu cầu "hoàn thành bằng cách thêm test". Bộ này giữ nguyên cả hai (TC01, TC08).

## 1. Phân vùng tương đương (EP) và giá trị biên (BVA) của tham số

| Tham số | Phân vùng hợp lệ | Phân vùng không hợp lệ | Biên |
|---|---|---|---|
| `yearsOfService` | `0` (2%); `1–4` (5%); `5–10` (7%); `>= 11` (10%) | `< 0` | `-1` / `0`; `0` / `1`; `4` / `5`; `10` / `11` |
| `salary` | `> 0` | `<= 0` | `0` / `0.01` |
| `hasOutstandingPerformance` | `true` (+3%); `false` | — | — |

## 2. Biến cục bộ

| Biến | Giá trị có thể có | Test |
|---|---|---|
| `bonusPercentage` (cuối) | 0.02; 0.05; 0.07; 0.08; 0.10; 0.13 | TC03; TC04; TC06; TC05; TC07 / TC08; TC09 |

## 3. Nhánh

| # | Điều kiện | true | false |
|---|---|---|---|
| D1 | `yearsOfService < 0 \|\| salary <= 0` | TC01 (vế năm), TC02 (vế lương) | TC03–TC09 |
| D2 | `yearsOfService > 10` | TC08, TC09 | TC03–TC07 |
| D3 | `yearsOfService >= 5` | TC06, TC07 | TC03–TC05 |
| D4 | `yearsOfService > 0` | TC04, TC05 | TC03 |
| D5 | `hasOutstandingPerformance` | TC05, TC07, TC09 | TC03, TC04, TC06, TC08 |

→ JaCoCo **12/12 nhánh**.

## 4. Test lẽ ra phải có (9 test)

| ID | Input (`years`, `salary`, `outstanding`) | Expected | Cách tính | Phủ |
|---|---|---|---|---|
| TC01 | `-1, 50000, true` | `IllegalArgumentException` | năm < 0 | D1 vế 1, biên −1 (test có sẵn của đề) |
| TC02 | `0, 0.0, false` | `IllegalArgumentException` | lương ≤ 0 | D1 vế 2, biên lương 0 |
| TC03 | `0, 0.01, false` | `0.0002` | 0.01 × 0.02 | biên năm 0, lương 0.01; tỷ lệ 2% |
| TC04 | `1, 50000, false` | `2500.0` | 50 000 × 0.05 | biên 1; 5% |
| TC05 | `4, 50000, true` | `4000.0` | 50 000 × 0.08 | biên 4; 8% |
| TC06 | `5, 50000, false` | `3500.0` | 50 000 × 0.07 | biên 5; 7% |
| TC07 | `10, 50000, true` | `5000.0` | 50 000 × 0.10 | biên 10; 10% |
| TC08 | `11, 50000, false` | `5000.0` | 50 000 × 0.10 | biên 11; D2 true (test có sẵn của đề) |
| TC09 | `11, 50000, true` | `6500.0` | 50 000 × 0.13 | 13% |

## 5. Ít test nhất mà vẫn phủ đủ

- **2 test ngoại lệ**: mỗi vế của D1 một test (vế năm đúng thì vế lương không được xét).
- **6 test hợp lệ** cho 6 biên năm hợp lệ `0, 1, 4, 5, 10, 11`; 6 giá trị cuối của `bonusPercentage` được gán vào 6 test này.
- Test có sẵn `(11, 50000, false)` cố định năm 11 với `false` (10%), nên tỷ lệ 13% cần thêm **1** test năm > 10 với `true` (TC09).

→ **9 test** khi giữ nguyên khung đề. Nếu được sửa test có sẵn thành `(11, 50000, true)` thì tối thiểu là 8 (bản của Hán).

## 6. Kết quả chạy (`coverage/`)

- `mvn test`: **9/9 pass** (JDK 17, JUnit 4.13.2 như khung đề).
- JaCoCo: dòng **14/14**, nhánh **12/12** (100%).
