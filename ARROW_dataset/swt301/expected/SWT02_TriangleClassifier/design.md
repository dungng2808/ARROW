# SWT02: thiết kế bộ test mong đợi (bản cuối, gộp Quang + Kiều Anh)

Lập **chỉ từ `spec.md`** (đề + code). Không dùng `dap_an/` khi lập.

Bản cuối dùng tập nghĩa vụ của Quang (phủ từng vế của `||`/`&&`) với cách trình bày của Kiều Anh, để đạt độ phủ nhánh cao nhất; chỗ khác nhau và cách chốt ghi ở `notes.md`.

`TriangleClassifier.classifyTriangle(int a, int b, int c)`
Đề yêu cầu: **tối thiểu số test để đạt 100% statement coverage và 100% decision coverage**.
Quy tắc nhóm khi gộp: **số test ít nhất nhưng độ phủ cao nhất**, đo bằng nhánh JaCoCo (đếm riêng từng vế của `||`/`&&`).

Quy tắc theo đề: cạnh `<= 0` → `"Invalid Side"`; cạnh `> 200` → `"Out of Range"`; không thỏa bất đẳng thức tam giác → `"Not a Triangle"`; 3 cạnh bằng nhau → `"Equilateral"`; 2 cạnh bằng nhau → `"Isosceles"`; ngược lại → `"Scalene"`.

## 1. Phân vùng tương đương (EP) và giá trị biên (BVA) của tham số

| Tham số | Phân vùng hợp lệ | Phân vùng không hợp lệ | Biên |
|---|---|---|---|
| `a`, `b`, `c` (từng cạnh) | `[1, 200]` | `<= 0`; `> 200` | `0`, `1`, `200`, `201` |
| Quan hệ 3 cạnh | không tạo tam giác (3 vị trí cạnh lớn nhất); đều; cân (3 vị trí cặp cạnh bằng nhau); thường | — | `x + y == z` (không là tam giác) |

## 2. Biến cục bộ

Không có biến cục bộ. Khi tới bất đẳng thức tam giác thì mọi cạnh trong `[1, 200]` nên tổng ≤ 400, không tràn `int`.

## 3. Nhánh (decision và nhánh JaCoCo)

| # | Điều kiện | Vế đúng (mỗi vế một test) | false |
|---|---|---|---|
| D1 | `a <= 0 \|\| b <= 0 \|\| c <= 0` | `a` TC01, `b` TC02, `c` TC03 | TC04… |
| D2 | `a > 200 \|\| b > 200 \|\| c > 200` | `a` TC04, `b` TC05, `c` TC06 | TC07… |
| D3 | `a + b <= c \|\| a + c <= b \|\| b + c <= a` | vế 1 TC07, vế 2 TC08, vế 3 TC09 | TC10… |
| D4 | `a == b && b == c` | TC10 | `a != b`: TC12, TC13, TC14; `a == b`, `b != c`: TC11 |
| D5 | `a == b \|\| b == c \|\| a == c` | vế 1 TC11, vế 2 TC12, vế 3 TC13 | TC14 |

→ Mọi decision có cả `true` và `false`, mọi vế của `||`/`&&` đều có lần đúng và lần sai, 6 lệnh `return` đều chạy. JaCoCo **28/28 nhánh**.

## 4. Test lẽ ra phải có (14 test)

| ID | Input (`a`, `b`, `c`) | Expected | Lý do | Phủ |
|---|---|---|---|---|
| TC01 | `0, 5, 5` | `"Invalid Side"` | `a <= 0` | D1 vế 1, biên 0 |
| TC02 | `5, 0, 5` | `"Invalid Side"` | `b <= 0` | D1 vế 2 |
| TC03 | `5, 5, 0` | `"Invalid Side"` | `c <= 0` | D1 vế 3 |
| TC04 | `201, 5, 5` | `"Out of Range"` | `a > 200` | D1 false, D2 vế 1, biên 201 |
| TC05 | `5, 201, 5` | `"Out of Range"` | `b > 200` | D2 vế 2 |
| TC06 | `5, 5, 201` | `"Out of Range"` | `c > 200` | D2 vế 3 |
| TC07 | `1, 2, 3` | `"Not a Triangle"` | `1 + 2 = 3` | D2 false, D3 vế 1, biên 1 |
| TC08 | `1, 3, 2` | `"Not a Triangle"` | `1 + 2 = 3` | D3 vế 2 |
| TC09 | `3, 1, 2` | `"Not a Triangle"` | `1 + 2 = 3` | D3 vế 3 |
| TC10 | `200, 200, 200` | `"Equilateral"` | 3 cạnh bằng nhau | D3 false, D4 true, biên 200 |
| TC11 | `5, 5, 3` | `"Isosceles"` | `a == b` | D4 false (vế 2), D5 vế 1 |
| TC12 | `3, 5, 5` | `"Isosceles"` | `b == c` | D4 false (vế 1), D5 vế 2 |
| TC13 | `5, 3, 5` | `"Isosceles"` | `a == c` | D5 vế 3 |
| TC14 | `3, 4, 5` | `"Scalene"` | 3 cạnh khác nhau | D5 false |

## 5. Ít test nhất mà vẫn phủ đủ

- Ở D1, D2, D3, D5 (chuỗi `||`), một vế **đúng** làm các vế sau bị bỏ qua và phương thức trả về ngay. Muốn mỗi vế có một lần đúng thì mỗi vế cần **một lần gọi riêng**: 3 + 3 + 3 + 3 = 12 test.
- D4 đúng (tam giác đều) trả `"Equilateral"`, không trùng với lần gọi nào ở trên: +1 test.
- D5 sai (tam giác thường) trả `"Scalene"`: +1 test.
- Các nhánh sai còn lại (vế sai của `||`, `a == b` sai, `b == c` sai) đều được gộp vào 14 lần gọi trên.

→ Tối thiểu **14 test** cho 28/28 nhánh. Nếu chỉ tính decision ở mức mã nguồn thì 6 test là đủ, nhưng chỉ đạt 20/28 nhánh JaCoCo.

## 6. Kết quả chạy (`coverage/`)

- `mvn test`: **14/14 pass** (JDK 17, JUnit 5.10.2).
- JaCoCo (`TriangleClassifier.classifyTriangle`): nhánh **28/28**, mọi dòng của method đều chạy. Cả class thiếu 1 dòng / 3 lệnh: đó là constructor mặc định của class bọc ngoài do dataset thêm vào, không thuộc code của đề.
