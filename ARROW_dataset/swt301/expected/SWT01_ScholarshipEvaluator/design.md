# SWT01: thiết kế bộ test mong đợi (bản cuối, gộp Quang + Kiều Anh)

Lập **chỉ từ `spec.md`** (đề + code). Không dùng `dap_an/` khi lập.

Bản cuối lấy khung của Kiều Anh, thêm test `gpa > 4.0` theo bản của Quang để đạt độ phủ nhánh cao nhất; chỗ khác nhau và cách chốt ghi ở `notes.md`.

`ScholarshipEvaluator.evaluateScholarship(double gpa, int credits, boolean hasDiscipline)`
Đề yêu cầu: **tối thiểu số test để đạt 100% statement coverage và 100% decision coverage**.
Quy tắc nhóm khi gộp: **số test ít nhất nhưng độ phủ cao nhất**, đo bằng nhánh JaCoCo (đếm riêng từng vế của `||`).

Quy tắc theo đề: GPA hợp lệ `[0.0, 4.0]`; `credits >= 0`; có kỷ luật (`hasDiscipline = true`) → không đủ điều kiện; `credits < 12` → không đủ điều kiện; `gpa >= 3.6` → `"Full Scholarship"`; `gpa >= 3.2` → `"Partial Scholarship"`; `gpa >= 2.5` → `"Encouragement"`; ngược lại → `"Not Eligible (GPA)"`.

## 1. Phân vùng tương đương (EP) và giá trị biên (BVA) của tham số

| Tham số | Phân vùng hợp lệ | Phân vùng không hợp lệ | Biên |
|---|---|---|---|
| `gpa` | `[0.0, 2.5)`; `[2.5, 3.2)`; `[3.2, 3.6)`; `[3.6, 4.0]` | `< 0.0`; `> 4.0` | `-0.01`, `2.49`, `2.5`, `3.2`, `3.6`, `4.01` |
| `credits` | `[0, 11]` (không đủ tín chỉ); `>= 12` (đủ tín chỉ) | `< 0` | `-1`, `11`, `12` |
| `hasDiscipline` | `true`; `false` | — | — |

## 2. Biến cục bộ

Không có biến cục bộ.

## 3. Nhánh (decision và nhánh JaCoCo)

| # | Điều kiện | true | false |
|---|---|---|---|
| D1 | `gpa < 0 \|\| gpa > 4.0` | TC01 (vế `gpa < 0`), TC02 (vế `gpa > 4.0`) | TC03… |
| D2 | `credits < 0` | TC03 | TC04… |
| D3 | `hasDiscipline` | TC04 | TC05… |
| D4 | `credits < 12` | TC05 | TC06… |
| D5 | `gpa >= 3.6` | TC06 | TC07… |
| D6 | `gpa >= 3.2` | TC07 | TC08… |
| D7 | `gpa >= 2.5` | TC08 | TC09 |

→ Mọi decision có cả `true` và `false`; cả 2 vế của `||` ở D1 đều có lần đúng và lần sai; 8 lệnh `return` đều chạy. JaCoCo **16/16 nhánh**.

## 4. Test lẽ ra phải có (9 test)

| ID | Input (`gpa`, `credits`, `hasDiscipline`) | Expected | Cách tính / Lý do | Phủ |
|---|---|---|---|---|
| TC01 | `-0.01, 15, false` | `"Invalid GPA"` | `gpa < 0` | D1 vế trái true, biên −0.01 |
| TC02 | `4.01, 15, false` | `"Invalid GPA"` | `gpa > 4.0` | D1 vế trái false, vế phải true, biên 4.01 |
| TC03 | `3.5, -1, false` | `"Invalid Credits"` | `credits < 0` | D1 false (cả 2 vế), D2 true, biên −1 |
| TC04 | `3.5, 15, true` | `"Not Eligible (Discipline)"` | `hasDiscipline == true` | D2 false, D3 true |
| TC05 | `3.5, 11, false` | `"Not Eligible (Credits)"` | `credits < 12` | D3 false, D4 true, biên 11 |
| TC06 | `3.6, 12, false` | `"Full Scholarship"` | `gpa >= 3.6`, `credits >= 12` | D4 false, D5 true, biên 3.6 và 12 |
| TC07 | `3.2, 15, false` | `"Partial Scholarship"` | `3.2 <= gpa < 3.6` | D5 false, D6 true, biên 3.2 |
| TC08 | `2.5, 15, false` | `"Encouragement"` | `2.5 <= gpa < 3.2` | D6 false, D7 true, biên 2.5 |
| TC09 | `2.49, 15, false` | `"Not Eligible (GPA)"` | `gpa < 2.5` | D7 false, biên 2.49 |

## 5. Ít test nhất mà vẫn phủ đủ

- Có **8 lệnh `return` độc lập**; mỗi lần gọi chỉ trả về 1 giá trị → cần ít nhất 8 test cho statement + decision.
- Để phủ đủ nhánh JaCoCo, vế `gpa > 4.0` của D1 phải có một lần **đúng**. Lần đó trả `"Invalid GPA"`, mà test `gpa < 0` cũng trả `"Invalid GPA"` (vế trái đúng thì vế phải bị bỏ qua), nên **không gộp được** → thêm đúng 1 test.
- Tối thiểu 8 + 1 = **9 test** cho 16/16 nhánh. Không test nào bỏ được: bỏ TC01 hoặc TC02 mất một vế của D1; bỏ một test trong TC03–TC09 mất một lệnh `return`.

## 6. Kết quả chạy (`coverage/`)

- `mvn test`: **9/9 pass** (JDK 17, JUnit 5.10.2).
- JaCoCo (`ScholarshipEvaluator.evaluateScholarship`): nhánh **16/16**, mọi dòng của method đều chạy. Cả class thiếu 1 dòng / 3 lệnh: đó là constructor mặc định của class bọc ngoài do dataset thêm vào để đóng gói Maven, không thuộc code của đề.
