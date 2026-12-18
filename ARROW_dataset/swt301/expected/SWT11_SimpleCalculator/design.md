# SWT11: thiết kế bộ test mong đợi (bản cuối, gộp Quang + Kiều Anh)

Lập **chỉ từ `spec.md`** (đề + code). Không dùng `dap_an/` khi lập.

Bản cuối lấy khung và bộ test của Kiều Anh, đối chiếu với bản của Quang; chỗ khác nhau và cách chốt ghi ở `notes.md`.

`SimpleCalculator.performOperation(int num1, int num2, String operation)`
Đề yêu cầu: **tối thiểu số test để đạt 100% statement coverage và 100% decision coverage**.

Quy tắc theo code: `operation == null` → trả `0`; `switch(operation)`: `"addition"` → `num1 + num2`, `"subtraction"` → `num1 - num2`, `"multiplication"` → `num1 * num2`, `"division"` → nếu `num2 != 0` thì `result = num1 / num2` (lưu ý code vẫn ghi log warning chia cho 0 rồi trả `result`), `default` → trả `0`.

## 1. Phân vùng tương đương (EP) và giá trị biên (BVA) của tham số

| Tham số | Phân vùng hợp lệ | Phân vùng không hợp lệ | Biên |
|---|---|---|---|
| `operation` | `"addition"`, `"subtraction"`, `"multiplication"`, `"division"` | `null`; chuỗi khác (vd `"modulo"`) | — |
| `num1`, `num2` | số nguyên `int`; với `"division"`: `num2 != 0` và `num2 == 0` | — | `num2 = 0` |

## 2. Biến cục bộ

| Biến | Giá trị có thể có | Ghi chú |
|---|---|---|
| `result` | `0`; `num1 + num2`; `num1 - num2`; `num1 * num2`; `num1 / num2` | khởi tạo `0` |

## 3. Nhánh (decision)

| # | Điều kiện | true / nhánh | false |
|---|---|---|---|
| D1 | `operation == null` | TC01 | TC02–TC07 |
| D2 | `switch (operation)` | `"addition"` (TC02), `"subtraction"` (TC03), `"multiplication"` (TC04), `"division"` (TC05, TC06), `default` (TC07) | — |
| D3 | `num2 != 0` (trong `"division"`) | TC05 | TC06 |

## 4. Test lẽ ra phải có (7 test)

| ID | Input (`num1`, `num2`, `operation`) | Expected | Cách tính | Phủ |
|---|---|---|---|---|
| TC01 | `5, 3, null` | `0` | `operation == null` | D1 true |
| TC02 | `5, 3, "addition"` | `8` | `5 + 3` | D1 false, case `"addition"` |
| TC03 | `5, 3, "subtraction"` | `2` | `5 - 3` | case `"subtraction"` |
| TC04 | `5, 3, "multiplication"` | `15` | `5 * 3` | case `"multiplication"` |
| TC05 | `7, 2, "division"` | `3` | `7 / 2 = 3.5`, chia nguyên bỏ phần lẻ | case `"division"`, D3 true |
| TC06 | `6, 0, "division"` | `0` | `num2 == 0` | case `"division"`, D3 false |
| TC07 | `5, 3, "modulo"` | `0` | không khớp case nào | `default` |

## 5. Ít test nhất mà vẫn phủ đủ

- Có **7 đường đi loại trừ lẫn nhau**: `null`, `"addition"`, `"subtraction"`, `"multiplication"`, `"division"` (`num2 != 0`), `"division"` (`num2 == 0`), và `default`.
- Mỗi lần gọi chỉ đi qua được 1 nhánh trong số 7 đường này, nên **7 test** là số lượng tối thiểu.

## 6. Lỗi phát hiện

- Nhánh `"division"`: thiếu `else` nên log `"Error: Division by zero is not allowed."` chạy **cả khi chia thành công** (TC05 vẫn in warning này). Giá trị trả về vẫn đúng nên test không bắt được; đã ghi vào `notes.md`.
- Chia cho 0 trả `0`, trùng với kết quả hợp lệ (vd `0 / 5`), người gọi không phân biệt được. Đề không quy định nên bộ test ghi theo code.

## 7. Kết quả chạy (`coverage/`)

- `mvn test`: **7/7 pass** (JDK 17, JUnit 5.10.2).
- JaCoCo (`SimpleCalculator.performOperation`): dòng **22/22** (1 dòng miss là constructor mặc định của class), nhánh **9/9** (100%).
