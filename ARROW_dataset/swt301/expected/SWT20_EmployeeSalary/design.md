# SWT20: thiết kế bộ test mong đợi (bản cuối, gộp Quang + Kiều Anh)

Lập **chỉ từ `spec.md`** (đề + code). Ca này không có `dap_an/`.

Bản cuối lấy khung và bộ test của Kiều Anh, đối chiếu với bản của Quang; chỗ khác nhau và cách chốt ghi ở `notes.md`.

`EmployeeSalary.calculateSalary(int yearsOfService, double basicSalary, double performanceRating)`
Đề yêu cầu: **EP + BVA cho tham số, phủ cả 4 nhánh (100% code coverage)**. Đề cho sẵn 2 test mẫu (JUnit 4): `(-1, 50000, 4)` → ngoại lệ và `(11, 50000, 4)` → 55000.0; bộ này giữ cả hai (TC01, TC09).

Quy tắc theo đề: input không hợp lệ (`years < 0`, `basicSalary <= 0`, `rating < 0` hoặc `> 5`) → `IllegalArgumentException("Invalid input values")`; `years > 10` thưởng 10%, `5 <= years <= 10` thưởng 5%; `rating < 3` trừ 5%; lương = `basicSalary + bonus - deduction`.

## 1. Phân vùng tương đương (EP) và giá trị biên (BVA) của tham số

| Tham số | Phân vùng hợp lệ | Phân vùng không hợp lệ | Biên |
|---|---|---|---|
| `yearsOfService` | `[0, 4]`; `[5, 10]`; `> 10` | `< 0` | `-1` / `0`; `4` / `5`; `10` / `11` |
| `basicSalary` | `> 0` | `<= 0` | `0` / `0.01` |
| `performanceRating` | `[0, 3)`; `[3, 5]` | `< 0`; `> 5` | `-0.01` / `0.0`; `2.99` / `3.0`; `5.0` / `5.01` |

Bước biên 0.01 cho mọi tham số số thực (lương và điểm đánh giá), giống mẫu SWT13.

## 2. Biến cục bộ

| Biến | Giá trị có thể có | Ghi chú |
|---|---|---|
| `bonus` | `0`; `0.05 × basicSalary`; `0.10 × basicSalary` | 3 giá trị, mỗi giá trị cần ≥ 1 test |
| `deduction` | `0`; `0.05 × basicSalary` | 2 giá trị, mỗi giá trị cần ≥ 1 test |

`bonus` và `deduction` do 2 khối `if` độc lập tính ra, không có biến nào phụ thuộc tổ hợp của chúng, nên không cần đủ 3 × 2 tổ hợp.

## 3. Nhánh (branch)

| # | Điều kiện | true | false |
|---|---|---|---|
| D1 | `years < 0 \|\| salary <= 0 \|\| rating < 0 \|\| rating > 5` | TC01, TC02, TC03, TC04 (mỗi vế 1 test) | TC05… |
| D2 | `years > 10` | TC09 | TC05–TC08 |
| D3 | `years >= 5` | TC07, TC08 | TC05, TC06 |
| D4 | `rating < 3` | TC05, TC07 | TC06, TC08, TC09 |

"4 nhánh" của đề: thưởng 10%, thưởng 5%, không thưởng, có khấu trừ; cả 4 đều có test. JaCoCo 14/14.

## 4. Test lẽ ra phải có (9 test)

| ID | Input (`years`, `salary`, `rating`) | Expected | Cách tính | Phủ |
|---|---|---|---|---|
| TC01 | `-1, 50000, 4` | `IllegalArgumentException` | years < 0 | D1 vế 1, biên −1 (test mẫu của đề) |
| TC02 | `5, 0, 4` | `IllegalArgumentException` | salary <= 0 | D1 vế 2, biên 0 |
| TC03 | `5, 50000, -0.01` | `IllegalArgumentException` | rating < 0 | D1 vế 3, biên −0.01 |
| TC04 | `5, 50000, 5.01` | `IllegalArgumentException` | rating > 5 | D1 vế 4, biên 5.01 |
| TC05 | `0, 0.01, 0.0` | `0.0095` | 0.01 + 0 − 0.0005 | biên 0, 0.01, 0.0; bonus 0, deduction 5% |
| TC06 | `4, 10000, 3.0` | `10000.0` | 10000 + 0 − 0 | biên 4, 3.0; bonus 0, deduction 0 |
| TC07 | `5, 10000, 2.99` | `10000.0` | 10000 + 500 − 500 | biên 5, 2.99; bonus 5%, deduction 5% |
| TC08 | `10, 10000, 5.0` | `10500.0` | 10000 + 500 − 0 | biên 10, 5.0; bonus 5% |
| TC09 | `11, 50000, 4` | `55000.0` | 50000 + 5000 − 0 | biên 11; bonus 10% (test mẫu của đề) |

## 5. Ít test nhất mà vẫn phủ đủ

- **4 test ngoại lệ không gộp được**: mỗi vế của D1 là một phân vùng sai riêng, mỗi lần gọi chỉ chạm được một vế (vế trước đúng thì các vế sau bị bỏ qua).
- **5 test hợp lệ không gộp được**: `yearsOfService` có 5 giá trị biên hợp lệ (0, 4, 5, 10, 11), mỗi lần gọi dùng một.
- Biên của `basicSalary` (0.01), của `performanceRating` (0.0, 2.99, 3.0, 5.0), 3 giá trị `bonus` và 2 giá trị `deduction` đều gộp được vào 5 test đó.

→ Tối thiểu 4 + 5 = **9 test**. Không cần test tổ hợp thưởng 10% + khấu trừ (vd `(15, 10000, 2.0)`): không phủ thêm phân vùng, biên hay nhánh nào.

## 6. Kết quả chạy (`coverage/`)

- `mvn test`: **9/9 pass** (JDK 17, JUnit 4.13.2).
- JaCoCo: dòng **12/12**, nhánh **14/14** (100%).
