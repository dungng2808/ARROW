# SWT04: thiết kế bộ test mong đợi (bản cuối, gộp Hán + Chính)

Lập **chỉ từ `spec.md`** (đề + code). Không dùng `dap_an/` khi lập; đáp án chỉ được so ở `notes.md` sau khi bộ test đã chốt.

Bản cuối lấy 6 test của Chính và thêm test giờ 24 (có trong bản của Hán) để phủ vế `orderHour > 23`. Chỗ khác nhau và cách chốt ghi ở `notes.md`.

`OrderStatusService.checkOrderStatus(int orderHour, boolean isPaid, boolean isShipped)`
Đề yêu cầu: **số test tối thiểu để đạt 100% statement và 100% decision coverage**.
Quy tắc nhóm khi gộp: **số test ít nhất nhưng độ phủ cao nhất** (đo bằng nhánh JaCoCo, đếm riêng từng vế của `||`/`&&`), cộng phủ các giá trị của biến cục bộ.

## 1. Phân vùng tương đương (EP) và giá trị biên (BVA) của tham số

| Tham số | Phân vùng hợp lệ | Phân vùng không hợp lệ | Biên dùng trong bộ test |
|---|---|---|---|
| `orderHour` | `0–8`, `18–23` (ngoài giờ); `9–17` (trong giờ) | `< 0`; `> 23` | `-1`, `0`, `8`, `9`, `17`, `18`, `24` |
| `isPaid` | `true`; `false` | — | — |
| `isShipped` | `true`; `false` (chỉ xét khi đã trả tiền) | — | — |

Đề chỉ yêu cầu statement + decision; các giá trị biên được gộp vào các test bắt buộc, không thêm test riêng cho BVA.

## 2. Biến cục bộ

Không có biến cục bộ.

## 3. Nhánh (decision và nhánh JaCoCo)

| # | Điều kiện | true | false |
|---|---|---|---|
| D1 | `orderHour < 0 \|\| orderHour > 23` | TC01 (vế trái), TC07 (vế phải) | TC02–TC06 |
| D2 | `!isPaid` | TC02 | TC03–TC06 |
| D3 | `orderHour >= 9 && orderHour <= 17` | TC03, TC04 | TC05 (vế trái sai), TC06 (vế phải sai) |
| D4 | `isShipped` (trong giờ) | TC03 | TC04 |
| D5 | `isShipped` (ngoài giờ) | TC05 | TC06 |

→ JaCoCo **14/14 nhánh**.

## 4. Test lẽ ra phải có (7 test)

| ID | Input (`orderHour`, `isPaid`, `isShipped`) | Expected | Lý do | Phủ |
|---|---|---|---|---|
| TC01 | `-1, true, true` | `"Invalid Hour"` | giờ < 0 | D1 vế trái true, biên −1 |
| TC02 | `0, false, true` | `"Pending Payment"` | chưa trả tiền | D1 false, D2 true, biên 0 |
| TC03 | `9, true, true` | `"Shipped (Business Hours)"` | 9 giờ, đã giao | D3 true, D4 true, biên 9 |
| TC04 | `17, true, false` | `"Processing (Business Hours)"` | 17 giờ, chưa giao | D3 true, D4 false, biên 17 |
| TC05 | `8, true, true` | `"Shipped (After Hours)"` | 8 giờ, đã giao | D3 vế trái false, D5 true, biên 8 |
| TC06 | `18, true, false` | `"Processing (After Hours)"` | 18 giờ, chưa giao | D3 vế phải false, D5 false, biên 18 |
| TC07 | `24, true, true` | `"Invalid Hour"` | giờ > 23 | D1 vế trái false, vế phải true, biên 24 |

## 5. Ít test nhất mà vẫn phủ đủ

- Có **6 lệnh `return`** loại trừ nhau → ít nhất 6 lần gọi.
- Vế `orderHour > 23` của D1 chỉ được xét khi vế `orderHour < 0` sai, và khi đúng lại trả `"Invalid Hour"` giống TC01 → cần **thêm 1 lần gọi** (TC07).
- D3 có 2 vế sai khác nhau (giờ < 9 và giờ > 17), được gộp vào 2 test ngoài giờ TC05, TC06.

→ Tối thiểu 6 + 1 = **7 test** cho 14/14 nhánh.

## 6. Kết quả chạy (`coverage/`)

- `mvn test`: **7/7 pass** (JDK 17, JUnit 5.10.2).
- JaCoCo (`checkOrderStatus`): nhánh **14/14**, mọi dòng của method đều chạy. Cả class thiếu 1 dòng / 3 lệnh: constructor mặc định của class bọc ngoài do dataset thêm vào.
