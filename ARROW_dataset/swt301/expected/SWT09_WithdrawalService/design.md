# SWT09: thiết kế bộ test mong đợi (bản cuối, gộp Hán + Chính)

Lập **chỉ từ `spec.md`** (đề + code). Không dùng `dap_an/` khi lập; đáp án chỉ được so ở `notes.md` sau khi bộ test đã chốt.

Bản cuối giữ nguyên 7 test của Chính. Chỗ khác nhau và cách chốt ghi ở `notes.md`.

`WithdrawalService.checkWithdrawal(int amount, boolean cardActive, boolean foreignCard, int hour)`
Đề yêu cầu: **số test tối thiểu để đạt 100% statement, 100% decision và MC/DC cho các điều kiện ghép**.
Quy tắc nhóm khi gộp: **số test ít nhất nhưng độ phủ cao nhất** (đo bằng nhánh JaCoCo, đếm riêng từng vế của `||`/`&&`), cộng phủ các giá trị của biến cục bộ.

## 1. Phân vùng tương đương (EP) và giá trị biên (BVA) của tham số

| Tham số | Phân vùng hợp lệ | Phân vùng không hợp lệ | Giá trị dùng |
|---|---|---|---|
| `amount` | dương, chia hết cho 50 000 | `<= 0`; dương nhưng không chia hết | `0`, `50000`, `50001` |
| `cardActive` | `true` | `false` | — |
| `foreignCard` | `true`; `false` | — | — |
| `hour` | ban đêm `0–5`, `22–23`; ban ngày `6–21` | — (code không kiểm tra giờ ngoài 0–23) | `5`, `6`, `21`, `22` |

## 2. Biến cục bộ

Không có biến cục bộ.

## 3. Nhánh và MC/DC

| # | Điều kiện | true | false |
|---|---|---|---|
| D1 | `A \|\| B`, A = `amount <= 0`, B = `amount % 50000 != 0` | TC01 (A), TC02 (B) | TC03–TC07 |
| D2 | `!cardActive` | TC03 | TC04–TC07 |
| D3 | `C \|\| D`, C = `hour >= 22`, D = `hour < 6` | TC04 (C), TC05 (D) | TC06, TC07 |
| D4 | `foreignCard` (ban đêm) | TC04 | TC05 |
| D5 | `foreignCard` (ban ngày) | TC06 | TC07 |

Cặp độc lập MC/DC:

| Điều kiện | Cặp test | Giữ nguyên |
|---|---|---|
| A | TC01 `(A=T, B=F)` / TC07 `(F, F)` | B = F (0 và 50 000 đều chia hết) |
| B | TC02 `(F, T)` / TC07 `(F, F)` | A = F |
| C | TC04 `(C=T, D=F)` / TC06 `(F, F)` | D = F (22 và 21 đều ≥ 6) |
| D | TC05 `(F, T)` / TC07 `(F, F)` | C = F |

→ JaCoCo **14/14 nhánh**, MC/DC đủ 4/4 điều kiện.

## 4. Test lẽ ra phải có (7 test)

| ID | Input (`amount`, `cardActive`, `foreignCard`, `hour`) | Expected | Phủ |
|---|---|---|---|
| TC01 | `0, true, false, 6` | `"Invalid Amount"` | D1 qua A |
| TC02 | `50001, true, false, 6` | `"Invalid Amount"` | D1 qua B |
| TC03 | `50000, false, false, 6` | `"Card Blocked"` | D1 false, D2 true |
| TC04 | `50000, true, true, 22` | `"Foreign Card Rejected At Night"` | D3 qua C, D4 true, biên 22 |
| TC05 | `50000, true, false, 5` | `"Night Limit Applied"` | D3 qua D, D4 false, biên 5 |
| TC06 | `50000, true, true, 21` | `"Foreign Fee Applied"` | D3 false, D5 true, biên 21 |
| TC07 | `50000, true, false, 6` | `"Standard Withdrawal"` | D3 false, D5 false, biên 6; mốc đối chiếu MC/DC |

## 5. Ít test nhất mà vẫn phủ đủ

- Có **6 lệnh `return`** → ít nhất 6 lần gọi.
- D1 phải đúng qua A và qua B ở hai lần gọi khác nhau (A đúng thì B không được xét), cả hai đều trả `"Invalid Amount"` → thêm **1** lần gọi.
- Hai vế đúng của D3 (C, D) gộp được vào 2 lệnh `return` ban đêm khác nhau (TC04, TC05).

→ Tối thiểu 6 + 1 = **7 test**.

## 6. Kết quả chạy (`coverage/`)

- `mvn test`: **7/7 pass** (JDK 17, JUnit 5.10.2).
- JaCoCo (`checkWithdrawal`): nhánh **14/14**, mọi dòng của method đều chạy. Cả class thiếu 1 dòng / 3 lệnh: constructor mặc định của class bọc ngoài.
