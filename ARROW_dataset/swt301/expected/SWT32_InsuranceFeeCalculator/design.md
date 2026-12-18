# SWT32: thiết kế bộ test mong đợi (bản cuối, gộp Hán + Chính)

Lập **chỉ từ `spec.md`** (đề + code). Không dùng `dap_an/` khi lập; đáp án chỉ được so ở `notes.md` sau khi bộ test đã chốt.

Bản cuối lấy 10 test của Chính và thêm test `gender = null` của Hán. Chỗ khác nhau và cách chốt ghi ở `notes.md`.

`InsuranceFeeCalculator.calculateInsuranceFee(int age, String gender, int coverageAmount, double extraFee)`
Đề yêu cầu: **số test tối thiểu để đạt 100% statement và 100% decision coverage**.
Quy tắc nhóm khi gộp: **số test ít nhất nhưng độ phủ cao nhất** (đo bằng nhánh JaCoCo, đếm riêng từng vế của `||`/`&&`), cộng phủ các giá trị của biến cục bộ.

## 1. Phân vùng tương đương (EP) và giá trị biên (BVA) của tham số

| Tham số | Phân vùng | Giá trị dùng |
|---|---|---|
| `age` | `< 18`; `18–24`; `25–29`; `30–39`; `40–49`; `>= 50` | `17`, `18`, `25`, `29`, `30`, `39`, `40`, `49`, `50` |
| `gender` | đúng `"male"`; chuỗi khác (gồm `"Male"`); `null` (code ném `NullPointerException` khi tuổi ≥ 18) | — |
| `coverageAmount` | không có kiểm tra; dương; âm | `2`, `-2`, `1` |
| `extraFee` | cộng thẳng vào kết quả | `100`, `0` |

## 2. Biến cục bộ

| Biến | Giá trị có thể có | Test |
|---|---|---|
| `rate` | 0; 0.18; 0.20; 0.22; 0.23; 0.25; 0.28; 0.30; 0.35; 0.40 (0.20 có ở 2 ô của bảng, tính 1 giá trị) | TC01; TC02; TC03; TC04; TC05; TC06; TC07; TC08; TC09; TC10 |
| `baseFee` | 0; dương; âm | TC01; đa số; TC04 |

## 3. Nhánh

| # | Điều kiện | true | false |
|---|---|---|---|
| D1 | vòng `for` còn dòng | mọi test | TC01 (duyệt hết 5 dòng) |
| D2 | `age >= entry[0]` | TC02–TC10 ở dòng khớp | TC01 ở mọi dòng; các test khác ở dòng ngưỡng cao hơn |
| D3 | `gender.equals("male")` | TC04, TC06, TC08, TC10 | TC02, TC03, TC05, TC07, TC09 |

→ JaCoCo **6/6 nhánh**.

## 4. Test lẽ ra phải có (11 test)

| ID | Input (`age`, `gender`, `coverageAmount`, `extraFee`) | Expected | Cách tính |
|---|---|---|---|
| TC01 | `17, "male", 2, 100` | `100.0` | 2 × 0 × 10⁶ + 100 |
| TC02 | `18, "female", 2, 100` | `360100.0` | 2 × 0.18 × 10⁶ + 100 |
| TC03 | `25, "female", 2, 100` | `400100.0` | 2 × 0.20 × 10⁶ + 100 |
| TC04 | `29, "male", -2, 100` | `-439900.0` | −2 × 0.22 × 10⁶ + 100 |
| TC05 | `30, "female", 2, 100` | `460100.0` | 2 × 0.23 × 10⁶ + 100 |
| TC06 | `39, "male", 2, 100` | `500100.0` | 2 × 0.25 × 10⁶ + 100 |
| TC07 | `40, "female", 2, 100` | `560100.0` | 2 × 0.28 × 10⁶ + 100 |
| TC08 | `49, "male", 2, 100` | `600100.0` | 2 × 0.30 × 10⁶ + 100 |
| TC09 | `50, "Male", 2, 100` | `700100.0` | `"Male"` ≠ `"male"` → 2 × 0.35 × 10⁶ + 100 |
| TC10 | `50, "male", 2, 100` | `800100.0` | 2 × 0.40 × 10⁶ + 100 |
| TC11 | `18, null, 1, 0` | `NullPointerException` | gọi `equals` trên null |

## 5. Ít test nhất mà vẫn phủ đủ

- Chỉ tính nhánh JaCoCo thì 3 test là đủ (dưới 18, `"male"`, chuỗi khác).
- Theo quy tắc **cộng biến cục bộ**, `rate` có **10 giá trị khác nhau**, mỗi lần gọi chỉ cho 1 giá trị cuối → cần **10 test**; các nhánh và các biên tuổi gộp được vào 10 test này.
- `gender = null` ném ngoại lệ nên cần 1 lần gọi riêng (thống nhất với cách xử lý `null` ở SWT12, SWT13, SWT22, SWT29).

→ Tối thiểu 10 + 1 = **11 test**.

## 6. Kết quả chạy (`coverage/`)

- `mvn test`: **11/11 pass** (JDK 17, JUnit 5.10.2).
- JaCoCo: dòng **9/9**, nhánh **6/6** (100%).
