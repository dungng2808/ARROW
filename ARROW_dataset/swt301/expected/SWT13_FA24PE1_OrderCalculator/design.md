# SWT13: thiết kế bộ test mong đợi

Lập **chỉ từ `spec.md`** (đề + code). Không dùng `dap_an/` khi lập; đáp án chỉ được so ở `notes.md` sau khi bộ test đã chốt.

`OrderCalculator.calculateTotalPrice(double[] itemPrices, String customerType, boolean isVIP, String discountCode)`
Đề yêu cầu: **EP + BVA cho tham số, phủ hết nhánh (100% code coverage)**.

Quy tắc tính tiền theo đề (chú thích trong code): VIP giảm 20%; khách "Regular" giảm 5%; mã "SALE10" giảm thêm 10%; mã "WELCOME5" giảm thêm 5%; giá cuối không âm.

## 1. Phân vùng tương đương (EP) và giá trị biên (BVA) của tham số

| Tham số | Phân vùng hợp lệ | Phân vùng không hợp lệ | Biên |
|---|---|---|---|
| `itemPrices` | mảng ≥ 1 phần tử, mọi giá > 0 | `null`; mảng rỗng; có giá ≤ 0 | độ dài 0 / 1; giá 0 (sai) / 0.01 (đúng nhỏ nhất) |
| `customerType` (chỉ dùng khi `isVIP = false`) | "Regular" (không phân biệt hoa thường); loại khác (vd "Guest") | `null` (đề không quy định, code ném `NullPointerException`) | — |
| `isVIP` | true; false | — | — |
| `discountCode` | `null`; `""`; "SALE10"; "WELCOME5"; mã khác (gồm "sale10" vì code so sánh phân biệt hoa thường) | — | — |

## 2. Biến cục bộ

| Biến | Giá trị có thể có | Ghi chú |
|---|---|---|
| `discount` | 0; 0.05; 0.10; 0.15; 0.20; 0.25; 0.30 | mỗi giá trị cần ít nhất 1 test |
| `totalPrice` | > 0 | luôn > 0 vì giá ≤ 0 đã bị chặn |
| `finalPrice` | > 0 | `discount` tối đa 0.30 nên `finalPrice` không bao giờ < 0 |

## 3. Nhánh (decision)

| # | Điều kiện | true | false |
|---|---|---|---|
| D1 | `itemPrices == null \|\| itemPrices.length == 0` | TC01 (null), TC02 (rỗng) | TC04… |
| D2 | `price <= 0` | TC03 | TC04… |
| D3 | `isVIP` | TC05 | TC04 |
| D4 | `customerType.equalsIgnoreCase("Regular")` | TC08 | TC04 |
| D5 | `discountCode != null && !discountCode.isEmpty()` | TC06 | TC04 (null), TC08 (rỗng) |
| D6 | `discountCode.equals("SALE10")` | TC06 | TC07 |
| D7 | `discountCode.equals("WELCOME5")` | TC07 | TC05 |
| D8 | `finalPrice < 0` | **không thể đạt** (xem mục 2) | mọi test trả giá trị |

→ Đề yêu cầu 100% nhánh nhưng **tối đa chỉ phủ được 21/22 nhánh** (JaCoCo), vì D8 true không chạy tới được.

## 4. Test lẽ ra phải có (11 test)

Expected tính tay theo quy tắc của đề, rồi mới chạy để kiểm.

| ID | Input (`itemPrices`, `customerType`, `isVIP`, `discountCode`) | Expected | Cách tính | Phủ |
|---|---|---|---|---|
| TC01 | `null`, "Regular", false, null | IllegalArgumentException | không có món | D1 (null) |
| TC02 | `{}`, "VIP", false, null | IllegalArgumentException | không có món | D1 (rỗng), biên độ dài 0 |
| TC03 | `{100, 0, 200}`, "VIP", false, null | IllegalArgumentException | có giá 0 | D2, biên giá 0, vòng lặp nhiều lần |
| TC04 | `{0.01}`, "Guest", false, null | 0.01 | 0.01 × (1 − 0) | biên giá 0.01, độ dài 1, loại khách khác, `discount` = 0 |
| TC05 | `{100, 200}`, "VIP", true, "sale10" | 240.0 | mã sai không giảm: 300 × (1 − 0.20) | D3, mã không hợp lệ, D6 + D7 false, `discount` = 0.20 |
| TC06 | `{100, 200}`, "VIP", true, "SALE10" | 210.0 | 300 × (1 − 0.30) | D5, D6, `discount` = 0.30 |
| TC07 | `{100, 200}`, "VIP", true, "WELCOME5" | 225.0 | 300 × (1 − 0.25) | D7, `discount` = 0.25 |
| TC08 | `{100, 200}`, "Regular", false, "" | 285.0 | 300 × (1 − 0.05) | D4, D5 (rỗng), `discount` = 0.05 |
| TC09 | `{100, 200}`, "regular", false, "SALE10" | 255.0 | 300 × (1 − 0.15) | không phân biệt hoa thường, `discount` = 0.15 |
| TC10 | `{100, 200}`, "Regular", false, "WELCOME5" | 270.0 | 300 × (1 − 0.10) | `discount` = 0.10 |
| TC11 | `{100, 200}`, `null`, false, null | NullPointerException | theo code (đề không quy định) | `customerType` null |

## 5. Ít test nhất mà vẫn phủ đủ

Hội đồng chấm "số lượng ít nhất, độ phủ cao nhất": test thừa bị trừ điểm. Kiểm tra 11 là số test ít nhất:

- **4 test ném ngoại lệ không gộp được**, vì mỗi lần gọi chỉ ném được một ngoại lệ: mảng `null`, mảng rỗng, giá 0, `customerType` null.
- **7 test trả giá trị không gộp được**, vì mỗi lần gọi chỉ cho một giá trị `discount`, mà `discount` có 7 giá trị (mục 2).
- Các mục còn lại (mã `null` / `""` / mã sai, "regular" chữ thường, khách khác, giá 0.01, mảng 1 phần tử) đều được gộp vào 7 test đó, không cần test riêng.

→ Tối thiểu 4 + 7 = **11 test**, đúng bằng bộ này. (Nếu bỏ TC11 vì đề không quy định `customerType` null thì còn 10.)

## 6. Kết quả chạy (`coverage/`)

- `mvn test`: **11/11 pass** (JDK 17, JUnit 4.13.2).
- JaCoCo: dòng **20/20**, nhánh **21/22** (thiếu đúng nhánh D8 true).
