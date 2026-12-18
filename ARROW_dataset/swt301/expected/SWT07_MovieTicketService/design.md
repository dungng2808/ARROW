# SWT07: thiết kế bộ test mong đợi (bản cuối, gộp Quang + Kiều Anh)

Lập **chỉ từ `spec.md`** (đề + code). Ca này không có `dap_an/`.

Bản cuối lấy khung và bộ test của Kiều Anh, đối chiếu với bản của Quang; chỗ khác nhau và cách chốt ghi ở `notes.md`.

`MovieTicketService.checkMovieTicket(int numberOfTickets, boolean member, boolean weekend, boolean student)`
Đề yêu cầu: **số test tối thiểu để đạt 100% statement, 100% decision và MC/DC cho điều kiện ghép**.

Quy tắc theo đề: `numberOfTickets > 0`; khách thường tối đa 6 vé, thành viên tối đa 12 vé; giá gốc 150 000 / vé; sinh viên giảm 10%; cuối tuần phụ thu 20%; hợp lệ trả `"Total charge: " + total`, không hợp lệ trả thông báo lỗi.

## 1. Phân vùng tương đương (EP) và giá trị biên (BVA) của tham số

| Tham số | Phân vùng hợp lệ | Phân vùng không hợp lệ | Biên |
|---|---|---|---|
| `numberOfTickets` | `[1, 6]`; `[7, 12]` (chỉ thành viên) | `<= 0`; `> 6` (khách thường); `> 12` (thành viên) | `0` / `1`; `6` / `7`; `12` / `13` |
| `member` | true; false | — | — |
| `weekend` | true; false | — | — |
| `student` | true; false | — | — |

## 2. Biến cục bộ

| Biến | Giá trị có thể có | Ghi chú |
|---|---|---|
| `total` | `n × 150000` nhân hệ số `1`; `0.9`; `1.2`; `1.08` | 4 hệ số theo (`student`, `weekend`); mỗi hệ số cần ít nhất 1 test |

## 3. Nhánh (decision) và MC/DC

| # | Điều kiện | true | false |
|---|---|---|---|
| D1 | `numberOfTickets <= 0` | TC01 | TC02… |
| D2 | `(member && n <= 12) \|\| (!member && n <= 6)` | TC02, TC04, TC06, TC07 | TC03, TC05 |
| D3 | `student` | TC02, TC06 | TC04, TC07 |
| D4 | `weekend` | TC02, TC07 | TC04, TC06 |

### MC/DC cho D2

Đặt `A = member`, `B = n <= 12`, `C = n <= 6`.

| Test | A | B | C | D2 |
|---|---|---|---|---|
| TC02 (`member`, n = 7) | T | T | F | T |
| TC03 (`member`, n = 13) | T | F | F | F |
| TC04 (không `member`, n = 6) | F | T | T | T |
| TC05 (không `member`, n = 7) | F | T | F | F |

Cặp độc lập:
- `A`: TC02 / TC05 (B = T, C = F giữ nguyên).
- `B`: TC02 / TC03 (A = T, C = F giữ nguyên).
- `C`: TC04 / TC05 (A = F, B = T giữ nguyên).

Cặp của `A` bắt buộc dùng `n` trong `[7, 12]`: phương án còn lại cần `B = F, C = T` (n > 12 và n <= 6), không thể xảy ra. Vì vậy bộ MC/DC 4 test luôn chỉ có đúng 2 test cho D2 = true.

**Quy ước MC/DC (từ bản của Quang):** MC/DC tính theo 3 điều kiện ngữ nghĩa `A`, `B`, `C`; `!member` là cùng biến `A` nên không tính riêng. Nếu tách 4 lần xuất hiện (`A`, `B`, `!A`, `C`) thì `!A` không có cặp độc lập khả thi: muốn `!A` tác động cần `C = T` (n ≤ 6), kéo theo `B = T`; khi `!A = F` thì `A = T` làm `A && B` đúng nên D2 không đổi. Vì vậy **không thể đạt 100% MC/DC theo từng lần xuất hiện**; bộ này đạt 3/3 điều kiện ngữ nghĩa.

## 4. Test lẽ ra phải có (7 test)

| ID | Input (`n`, `member`, `weekend`, `student`) | Expected | Cách tính | Phủ |
|---|---|---|---|---|
| TC01 | `0, false, false, false` | `"Invalid number of tickets"` | n <= 0 | D1 true, biên 0 |
| TC02 | `7, true, true, true` | `"Total charge: 1134000.0"` | 7 × 150000 × 0.9 × 1.2 | D2 true (T,T,F), D3 true, D4 true, hệ số 1.08, biên 7 |
| TC03 | `13, true, false, false` | `"Booking limit exceeded"` | thành viên, 13 > 12 | D2 false (T,F,F), biên 13 |
| TC04 | `6, false, false, false` | `"Total charge: 900000.0"` | 6 × 150000 | D2 true (F,T,T), D3 false, D4 false, hệ số 1, biên 6 |
| TC05 | `7, false, false, false` | `"Booking limit exceeded"` | khách thường, 7 > 6 | D2 false (F,T,F), biên 7 |
| TC06 | `12, true, false, true` | `"Total charge: 1620000.0"` | 12 × 150000 × 0.9 | hệ số 0.9, biên 12 (thành viên) |
| TC07 | `1, false, true, false` | `"Total charge: 180000.0"` | 1 × 150000 × 1.2 | hệ số 1.2, biên 1 |

## 5. Ít test nhất mà vẫn phủ đủ

- **TC01 không gộp được**: D1 true trả về ngay.
- **MC/DC cho 3 điều kiện cần tối thiểu 3 + 1 = 4 test** (TC02–TC05), trong đó chỉ có 2 test ra D2 = true (xem mục 3).
- **`total` có 4 hệ số**, mỗi lần gọi hợp lệ chỉ cho 1 hệ số, mà 4 test MC/DC chỉ có 2 lần gọi hợp lệ → thêm đúng 2 test (TC06, TC07). Hai test này được dùng luôn cho biên 12 và 1.

→ Tối thiểu 1 + 4 + 2 = **7 test** theo quy tắc của nhóm (tiêu chí đề cộng biến cục bộ). Nếu chỉ tính đúng tiêu chí đề (statement, decision, MC/DC) thì bỏ TC06, TC07, còn **5 test**.

## 6. Kết quả chạy (`coverage/`)

- `mvn test`: **7/7 pass** (JDK 17, JUnit 5.10.2).
- JaCoCo: dòng **11/11**, nhánh **14/14** (100%).
