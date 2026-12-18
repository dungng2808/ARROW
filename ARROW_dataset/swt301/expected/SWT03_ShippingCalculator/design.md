# SWT03: thiết kế bộ test mong đợi (bản cuối, gộp Quang + Kiều Anh)

Lập **chỉ từ `spec.md`** (đề + code). Không dùng `dap_an/` khi lập; đáp án chỉ được so ở `notes.md` sau khi bộ test đã chốt.

Bản cuối lấy khung và bộ test của Kiều Anh, đối chiếu với bản của Quang; chỗ khác nhau và cách chốt ghi ở `notes.md`.

`ShippingCalculator.calculateShippingFee(double weight, double distance)`
Đề yêu cầu: **100% statement + 100% branch coverage, áp dụng EP + BVA cho mọi biến đầu vào và điều kiện logic**. Expected phải ghi giá trị / thông báo chính xác.

Quy tắc theo đề: `weight <= 0` hoặc `distance <= 0` → `IllegalArgumentException("Invalid input")`; phí cơ bản `10.0`; `weight > 10` cộng `50.0`, `5 <= weight <= 10` cộng `20.0`; `distance > 50` nhân đôi.

## 1. Phân vùng tương đương (EP) và giá trị biên (BVA) của tham số

| Tham số | Phân vùng hợp lệ | Phân vùng không hợp lệ | Biên |
|---|---|---|---|
| `weight` | `(0, 5)` (+0); `[5, 10]` (+20); `> 10` (+50) | `<= 0` | `0` (sai) / `0.01`; `4.99` / `5.0`; `10.0` / `10.01` |
| `distance` | `(0, 50]` (×1); `> 50` (×2) | `<= 0` | `0` (sai) / `0.01`; `50.0` / `50.01` |

Bước biên lấy 0.01 như mẫu SWT13. Giá trị 0 đại diện cả phân vùng `<= 0`, không thêm test số âm.

## 2. Biến cục bộ

| Biến | Giá trị có thể có | Ghi chú |
|---|---|---|
| `total` sau khối `weight` | `10.0`; `30.0`; `60.0` | 3 phân vùng `weight` |
| `total` trả về | `10.0`; `20.0`; `30.0`; `60.0`; `120.0` | `30 × 2` và `60 × 1` cùng ra `60.0`, nên chỉ có 5 giá trị; mỗi giá trị cần ít nhất 1 test |

## 3. Nhánh (branch)

| # | Điều kiện | true | false |
|---|---|---|---|
| D1 | `weight <= 0 \|\| distance <= 0` | TC01 (vế `weight`), TC02 (vế `distance`) | TC03… |
| D2 | `weight > 10` | TC06 | TC03, TC04, TC05, TC07 |
| D3 | `weight >= 5` | TC04, TC05 | TC03, TC07 |
| D4 | `distance > 50` | TC04, TC06, TC07 | TC03, TC05 |

→ Phủ đủ 10/10 nhánh JaCoCo (gồm cả 2 vế của `||` ở D1).

## 4. Test lẽ ra phải có (7 test)

Expected tính tay theo quy tắc của đề, rồi mới chạy để kiểm.

| ID | Input (`weight`, `distance`) | Expected | Cách tính | Phủ |
|---|---|---|---|---|
| TC01 | `0, 10` | `IllegalArgumentException("Invalid input")` | `weight <= 0` | D1 vế 1, biên `weight = 0` |
| TC02 | `5, 0` | `IllegalArgumentException("Invalid input")` | `distance <= 0` | D1 vế 2, biên `distance = 0` |
| TC03 | `4.99, 50.0` | `10.0` | `10` | biên `4.99`, `50.0`; D2, D3, D4 false; `total = 10` |
| TC04 | `5.0, 50.01` | `60.0` | `(10 + 20) × 2` | biên `5.0`, `50.01`; D3 true, D4 true; `total = 60` |
| TC05 | `10.0, 0.01` | `30.0` | `10 + 20` | biên `10.0`, `0.01`; D3 true, D4 false; `total = 30` |
| TC06 | `10.01, 50.01` | `120.0` | `(10 + 50) × 2` | biên `10.01`; D2 true; `total = 120` |
| TC07 | `0.01, 50.01` | `20.0` | `10 × 2` | biên `weight = 0.01`; D3 false, D4 true; `total = 20` |

## 5. Ít test nhất mà vẫn phủ đủ

- **2 test ném ngoại lệ không gộp được**, vì mỗi lần gọi chỉ một vế của D1 làm ngoại lệ được kiểm (vế `weight` chặn trước vế `distance`).
- **5 test hợp lệ không gộp được**, vì `weight` có 5 giá trị biên hợp lệ (`0.01`, `4.99`, `5.0`, `10.0`, `10.01`) mà mỗi lần gọi chỉ dùng được một. 5 test này cũng vừa đủ cho 5 giá trị của `total`.
- Biên của `distance` (`0.01`, `50.0`, `50.01`) và mọi nhánh D2–D4 được gộp vào 5 test đó.

→ Tối thiểu 2 + 5 = **7 test**. Tổ hợp `weight > 10` với `distance <= 50` (ra 60.0) không cần test riêng: giá trị 60.0 đã có ở TC04, và không nhánh hay biên nào cần tới nó.

## 6. Kết quả chạy (`coverage/`)

- `mvn test`: **7/7 pass** (JDK 17, JUnit 5.10.2).
- JaCoCo: dòng **11/11**, nhánh **10/10** (100%).
