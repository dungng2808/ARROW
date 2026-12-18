# SWT18: thiết kế bộ test mong đợi (bản cuối, gộp Quang + Kiều Anh)

Lập **chỉ từ `spec.md`** (đề + code). Không dùng `dap_an/` khi lập; đáp án chỉ được so ở `notes.md` sau khi bộ test đã chốt.

Bản cuối lấy khung và bộ test của Kiều Anh, đối chiếu với bản của Quang; chỗ khác nhau và cách chốt ghi ở `notes.md`.

`DivisionCalculator.divideAndRound(int dividend, int divisor)`
Đề yêu cầu: **số test tối thiểu để đạt 100% statement và 100% branch coverage**.

Quy tắc theo đề: trả thương `dividend / divisor` **làm tròn tới số nguyên gần nhất**; `divisor = 0` → `IllegalArgumentException("Divisor cannot be zero.")`.

> **Đề và code mâu thuẫn.** Khi chia có dư, code luôn làm tròn **ra xa số 0** (`result++` / `result--`), không phải làm tròn tới số gần nhất. Ví dụ `7 / 3 = 2.33`: theo đề là **2**, code trả **3**. Vì bộ test phải pass, các input dưới đây được chọn sao cho **đề và code ra cùng kết quả** (phần lẻ > 0.5, tránh cả 0.5 vì đề không nói làm tròn 0.5 theo hướng nào). Lỗi này ghi ở mục 6 và trong `notes.md`.

## 1. Phân vùng tương đương (EP) và giá trị biên (BVA) của tham số

| Tham số | Phân vùng hợp lệ | Phân vùng không hợp lệ | Biên |
|---|---|---|---|
| `divisor` | ≠ 0 | 0 | 0 |
| `dividend / divisor` | thương < 0; = 0; > 0; mỗi loại có dư hoặc chia hết | — | thương 0 |

## 2. Biến cục bộ

| Biến | Giá trị có thể có | Ghi chú |
|---|---|---|
| `result` | < 0; 0; > 0 | quyết định nhánh D2, D4 |
| `dividend % divisor` | 0; ≠ 0 | quyết định nhánh D3, D5 |

## 3. Nhánh (branch)

| # | Điều kiện | true | false |
|---|---|---|---|
| D1 | `divisor == 0` | TC01 | TC02… |
| D2 | `result < 0` | TC02, TC03 | TC04, TC05, TC06 |
| D3 | `dividend % divisor != 0` (trong D2) | TC02 | TC03 |
| D4 | `result > 0` | TC04, TC05 | TC06 |
| D5 | `dividend % divisor != 0` (trong D4) | TC04 | TC05 |

## 4. Test lẽ ra phải có (6 test)

Expected tính tay theo đề (làm tròn gần nhất), rồi chạy để kiểm.

| ID | Input (`dividend`, `divisor`) | Expected | Cách tính theo đề | Code chạy | Phủ |
|---|---|---|---|---|---|
| TC01 | `10, 0` | `IllegalArgumentException("Divisor cannot be zero.")` | chia cho 0 | ném | D1 true |
| TC02 | `-5, 3` | `-2` | −1.67 → −2 | −1, dư −2 → −2 | D2 true, D3 true |
| TC03 | `-6, 3` | `-2` | −2 | −2, dư 0 | D2 true, D3 false |
| TC04 | `5, 3` | `2` | 1.67 → 2 | 1, dư 2 → 2 | D4 true, D5 true |
| TC05 | `6, 3` | `2` | 2 | 2, dư 0 | D4 true, D5 false |
| TC06 | `0, 3` | `0` | 0 | 0 | D2 false, D4 false |

## 5. Ít test nhất mà vẫn phủ đủ

Có **6 đường đi loại trừ nhau**: chia cho 0; thương âm có dư / chia hết; thương dương có dư / chia hết; thương 0. Mỗi lần gọi chỉ đi một đường → tối thiểu **6 test**.

## 6. Lỗi phát hiện

- Code làm tròn ra xa số 0 khi có dư, đề yêu cầu làm tròn gần nhất: `divideAndRound(7, 3)` trả 3 (đề: 2), `divideAndRound(-7, 3)` trả −3 (đề: −2). Không đưa vào bộ test vì bộ test phải pass; đã ghi vào `notes.md`.
- Không dùng input có phần lẻ đúng 0.5 (vd `-7 / 2`, `7 / 2` như bản của Quang): kết quả phụ thuộc cách làm tròn 0.5 mà đề không quy định (`Math.round(-3.5) = -3` nhưng code trả −4), nên chọn chia cho 3.

## 7. Kết quả chạy (`coverage/`)

- `mvn test`: **6/6 pass** (JDK 17, JUnit 5.10.2).
- JaCoCo: method `divideAndRound` đủ dòng, nhánh **10/10** (100%). Dòng thiếu duy nhất (10/11 cả class) là constructor mặc định.
