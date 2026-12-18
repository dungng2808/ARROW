# SWT08: thiết kế bộ test mong đợi (bản cuối, gộp Quang + Kiều Anh)

Lập **chỉ từ `spec.md`** (đề + code). Không dùng `dap_an/` khi lập.

Bản cuối lấy khung và bộ test của Kiều Anh, đối chiếu với bản của Quang; chỗ khác nhau và cách chốt ghi ở `notes.md`.

`LibraryBorrowService.checkLibraryBorrow(int numberOfBooks, boolean accountActive, boolean hasOverdueBook, boolean premiumMember)`
Đề yêu cầu: **tối thiểu số test để đạt 100% statement coverage, 100% decision coverage, và MC/DC cho điều kiện ghép**.

Quy tắc theo đề: `numberOfBooks <= 0` → `"Invalid Number Of Books"`; `!accountActive` → `"Account Suspended"`; `hasOverdueBook` → `"Overdue Books Exist"`; thành viên thường (`premiumMember = false`) mượn tối đa 5 cuốn, thành viên Premium (`premiumMember = true`) mượn tối đa 10 cuốn (vượt → `"Borrow Limit Exceeded"`); hợp lệ → `"Borrow Approved"`.

## 1. Phân vùng tương đương (EP) và giá trị biên (BVA) của tham số

| Tham số | Phân vùng hợp lệ | Phân vùng không hợp lệ | Biên |
|---|---|---|---|
| `numberOfBooks` | `[1, 5]` (thường & Premium); `[6, 10]` (chỉ Premium); `> 10` (vượt giới hạn) | `<= 0` | `0`, `1`, `5`, `6`, `10`, `11` |
| `accountActive` | `true`; `false` | — | — |
| `hasOverdueBook` | `true`; `false` | — | — |
| `premiumMember` | `true`; `false` | — | — |

## 2. Biến cục bộ

Không có biến cục bộ.

## 3. Nhánh (decision) và MC/DC

| # | Điều kiện | true | false |
|---|---|---|---|
| D1 | `numberOfBooks <= 0` | TC01 | TC02–TC07 |
| D2 | `!accountActive` | TC02 | TC03–TC07 |
| D3 | `hasOverdueBook` | TC03 | TC04–TC07 |
| D4 | `(premiumMember && numberOfBooks > 10) \|\| (!premiumMember && numberOfBooks > 5)` | TC04, TC06 | TC05, TC07 |

### Bảng MC/DC cho điều kiện ghép D4: `(A && B) || (!A && C)`
Đặt `A = premiumMember`, `B = (numberOfBooks > 10)`, `C = (numberOfBooks > 5)` (`!A` phụ thuộc `A`):

| Test | `A` (`premiumMember`) | `B` (`> 10`) | `C` (`> 5`) | Kết quả D4 |
|---|---|---|---|---|
| TC04 (`premium=true, n=11`) | T | **T** | T | **T** |
| TC05 (`premium=true, n=10`) | **T** | **F** | T | **F** |
| TC06 (`premium=false, n=6`) | **F** | F | **T** | **T** |
| TC07 (`premium=false, n=5`) | F | F | **F** | **F** |

Cặp độc lập (independence pairs):
- `A` (`premiumMember`): **TC05** (`T, F, T -> F`) và **TC06** (`F, F, T -> T`) — `B, C` giữ nguyên, `A` đổi làm D4 đổi.
- `B` (`> 10`): **TC04** (`T, T, T -> T`) và **TC05** (`T, F, T -> F`) — `A, C` giữ nguyên, `B` đổi làm D4 đổi.
- `C` (`> 5`): **TC06** (`F, F, T -> T`) và **TC07** (`F, F, F -> F`) — `A, B` giữ nguyên, `C` đổi làm D4 đổi.

**Quy ước MC/DC (từ bản của Quang):** MC/DC ở đây tính theo 3 điều kiện ngữ nghĩa `A`, `B`, `C`; `!A` là cùng biến `A` nên không tính là điều kiện riêng. Nếu tách thành 4 lần xuất hiện (`A`, `B`, `!A`, `C`) thì `A` ở vế trái không có cặp độc lập khả thi: muốn `A` tác động cần `B = T` (n > 10), kéo theo `C = T`; khi đó `A = F` làm `!A && C` đúng nên D4 không đổi. Vì vậy **không thể đạt 100% MC/DC theo từng lần xuất hiện**; bộ này đạt 3/3 điều kiện ngữ nghĩa.

## 4. Test lẽ ra phải có (7 test)

| ID | Input (`books`, `active`, `overdue`, `premium`) | Expected | Lý do | Phủ |
|---|---|---|---|---|
| TC01 | `0, true, false, false` | `"Invalid Number Of Books"` | `numberOfBooks <= 0` | D1 true, biên `0` |
| TC02 | `1, false, false, false` | `"Account Suspended"` | `!accountActive` | D1 false, D2 true |
| TC03 | `1, true, true, false` | `"Overdue Books Exist"` | `hasOverdueBook = true` | D2 false, D3 true |
| TC04 | `11, true, false, true` | `"Borrow Limit Exceeded"` | Premium mượn `> 10` (biên `11`) | D3 false, D4 true (`T,T,T`) |
| TC05 | `10, true, false, true` | `"Borrow Approved"` | Premium mượn `<= 10` (biên `10`) | D4 false (`T,F,T`) |
| TC06 | `6, true, false, false` | `"Borrow Limit Exceeded"` | Thường mượn `> 5` (biên `6`) | D4 true (`F,F,T`) |
| TC07 | `5, true, false, false` | `"Borrow Approved"` | Thường mượn `<= 5` (biên `5`) | D4 false (`F,F,F`) |

## 5. Ít test nhất mà vẫn phủ đủ

- 3 điều kiện đầu (D1, D2, D3) mỗi điều kiện khi `true` sẽ trả về ngay một thông báo riêng biệt → tối thiểu **3 test** (TC01–TC03).
- Điều kiện ghép `D4` có **3 điều kiện nguyên tử độc lập** (`A`, `B`, `C`), nên theo MC/DC cần tối thiểu `3 + 1 = 4` test (TC04–TC07).
- Tổng cộng tối thiểu `3 + 4 = 7` test.

## 6. Kết quả chạy (`coverage/`)

- `mvn test`: **7/7 pass** (JDK 17, JUnit 5.10.2).
- JaCoCo (`LibraryBorrowService.checkLibraryBorrow`): dòng **9/9** (1 dòng miss là constructor mặc định của class), nhánh **14/14** (100%).

## 7. Sửa sau khi gộp

- 17/12/2026: TC05 đổi `numberOfBooks` từ `6` sang `10` để bộ test dùng biên `10` đã ghi ở mục 1. Vẫn 7 test; cặp MC/DC của `A` và `B` giữ nguyên giá trị điều kiện (`T, F, T`). Bản trên Drive DaHop chưa sửa.
