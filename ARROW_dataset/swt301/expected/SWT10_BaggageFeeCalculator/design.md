# SWT10: thiết kế bộ test mong đợi (bản cuối, gộp Hán + Chính)

Lập **chỉ từ `spec.md`** (đề + code). Không dùng `dap_an/` khi lập; đáp án chỉ được so ở `notes.md` sau khi bộ test đã chốt.

Bản cuối giữ nguyên 6 test của Chính. Chỗ khác nhau và cách chốt ghi ở `notes.md`.

`BaggageFeeCalculator.calcBaggageFee(int weightKg, boolean isBusiness, boolean isSkyMember)`
Đề yêu cầu: **số test tối thiểu để đạt 100% statement, 100% decision và MC/DC cho các điều kiện ghép**.
Quy tắc nhóm khi gộp: **số test ít nhất nhưng độ phủ cao nhất** (đo bằng nhánh JaCoCo, đếm riêng từng vế của `||`/`&&`), cộng phủ các giá trị của biến cục bộ.

> **Đề và code mâu thuẫn.** Đề: 10 kg dư đầu tính 12 USD/kg, phần dư **vượt quá** tính 15 USD/kg (lũy tiến: dư 11 kg = 10×12 + 1×15 = **135**). Code: khi dư > 10 thì nhân **toàn bộ** số kg dư với 15 (11×15 = **165**). Mọi input có dư > 10 đều cho hai kết quả khác nhau nên không chọn được input tránh mâu thuẫn; bộ test ghi theo code (165) để pass, lỗi ghi ở `notes.md`.

## 1. Phân vùng tương đương (EP) và giá trị biên (BVA) của tham số

| Tham số | Phân vùng hợp lệ | Phân vùng không hợp lệ | Giá trị dùng |
|---|---|---|---|
| `weightKg` | `1–40` | `<= 0`; `> 40` | `0`, `41` (không hợp lệ); `30`, `31`, `35`, `36` |
| `isBusiness` | `true` (30 kg); `false` (20 kg) | — | — |
| `isSkyMember` | `true` (+5 kg); `false` | — | — |

## 2. Biến cục bộ

| Biến | Giá trị có thể có | Test |
|---|---|---|
| `allowance` | 20; 25; 30; 35 | TC06; TC05; TC03; TC04 |
| `excess` | `1–10` (×12); `11–20` (×15) | TC04 (1), TC05 (10 – biên); TC06 (11 – biên) |

## 3. Nhánh và MC/DC

| # | Điều kiện | true | false |
|---|---|---|---|
| D1 | `A \|\| B`, A = `weightKg <= 0`, B = `weightKg > 40` | TC01 (A), TC02 (B) | TC03–TC06 |
| D2 | `isBusiness ? 30 : 20` | TC03, TC04 | TC05, TC06 |
| D3 | `isSkyMember` | TC04, TC05 | TC03, TC06 |
| D4 | `weightKg <= allowance` | TC03 | TC04–TC06 |
| D5 | `excess <= 10` | TC04, TC05 | TC06 |

MC/DC cho D1: A: TC01 `(T, F)` / TC04 `(F, F)`; B: TC02 `(F, T)` / TC04 `(F, F)` (cùng Business + SkyMember). JaCoCo **12/12 nhánh**.

## 4. Test lẽ ra phải có (6 test)

| ID | Input (`weightKg`, `isBusiness`, `isSkyMember`) | Expected | Cách tính | Phủ |
|---|---|---|---|---|
| TC01 | `0, true, true` | `"Invalid Weight"` | cân nặng ≤ 0 | D1 qua A, biên 0 |
| TC02 | `41, true, true` | `"Invalid Weight"` | cân nặng > 40 | D1 qua B, biên 41 |
| TC03 | `30, true, false` | `"No Fee"` | 30 ≤ 30 | `allowance` 30, D4 true tại biên |
| TC04 | `36, true, true` | `"Fee: 12 USD"` | dư 36 − 35 = 1, ×12 | `allowance` 35, `excess` 1 |
| TC05 | `35, false, true` | `"Fee: 120 USD"` | dư 35 − 25 = 10, ×12 | `allowance` 25, `excess` 10 (biên) |
| TC06 | `31, false, false` | `"Fee: 165 USD"` | dư 31 − 20 = 11, code ×15 | `allowance` 20, `excess` 11 (biên); theo đề là 135 |

## 5. Ít test nhất mà vẫn phủ đủ

- **2 test lỗi không gộp được**: MC/DC của D1 cần A đúng và B đúng ở hai lần gọi khác nhau.
- **4 test hợp lệ không gộp được**: `allowance` có 4 giá trị, mỗi lần gọi chỉ cho 1 giá trị. 3 kết quả (`No Fee`, phí ×12, phí ×15) và biên 10/11 của `excess` được gộp vào 4 test này.

→ Tối thiểu 2 + 4 = **6 test**. Nếu chỉ tính nhánh JaCoCo thì 5 test là đủ (2 lỗi + 3 kết quả), nhưng khi đó `allowance` thiếu 1 giá trị.

## 6. Kết quả chạy (`coverage/`)

- `mvn test`: **6/6 pass** (JDK 17, JUnit 5.10.2).
- JaCoCo (`calcBaggageFee`): nhánh **12/12**, mọi dòng của method đều chạy. Cả class thiếu 1 dòng / 3 lệnh: constructor mặc định của class bọc ngoài.
