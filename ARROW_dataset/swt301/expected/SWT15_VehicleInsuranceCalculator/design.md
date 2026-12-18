# SWT15: thiết kế bộ test mong đợi (bản cuối, gộp Hán + Chính)

Lập **chỉ từ `spec.md`** (đề + code). Không dùng `dap_an/` khi lập; đáp án chỉ được so ở `notes.md` sau khi bộ test đã chốt.

Hai bản giống hệt nhau (cùng 5 test); bản cuối lấy bản của Chính. Chỗ khác nhau và cách chốt ghi ở `notes.md`.

`VehicleInsuranceCalculator.calculateInsuranceFee(int vehicleType, int age, int yearsExperience, boolean isVIP)`
Đề yêu cầu: **số test tối thiểu để đạt 100% statement và 100% decision coverage**.
Quy tắc nhóm khi gộp: **số test ít nhất nhưng độ phủ cao nhất** (đo bằng nhánh JaCoCo, đếm riêng từng vế của `||`/`&&`), cộng phủ các giá trị của biến cục bộ.

## 1. Phân vùng tương đương (EP) và giá trị biên (BVA) của tham số

| Tham số | Phân vùng | Giá trị dùng |
|---|---|---|
| `vehicleType` | `1`, `2`, `3`, `4`; mã khác → `-1` | `0`, `1`, `2`, `3`, `4` |
| `age` | `< 25`; `25–60`; `> 60` | `24`, `25`, `60`, `61` |
| `yearsExperience` | `< 5`; `>= 5` (giảm 10%) | `4`, `5` |
| `isVIP` | `true` (giảm 5%); `false` | — |

## 2. Biến cục bộ

| Biến | Giá trị có thể có | Test |
|---|---|---|
| `baseFee` | 1 tr; 5 tr; 7 tr; 10 tr | TC02; TC03; TC04; TC05 |
| `ageGroup` / `factor` | 1 / 1.2; 2 / 1.0; 3 / 1.5 | TC02; TC03, TC04; TC05 |
| `feeAfterAge` | không giảm; chỉ ×0.9; chỉ ×0.95; ×0.9×0.95 | TC02; TC03; TC04; TC05 |

## 3. Nhánh

| # | Quyết định | Hướng → test |
|---|---|---|
| D1 | `switch (vehicleType)` | 1 TC02, 2 TC03, 3 TC04, 4 TC05, default TC01 |
| D2 | `age < 25` | true TC02; false TC03–TC05 |
| D3 | `age <= 60` | true TC03, TC04; false TC05 |
| D4 | `switch (ageGroup)` | 1 TC02, 2 TC03/TC04, 3 TC05, **default không thể đạt** |
| D5 | `yearsExperience >= 5` | true TC03, TC05; false TC02, TC04 |
| D6 | `isVIP` | true TC04, TC05; false TC02, TC03 |

`default` của `switch (ageGroup)` không thể chạy: chuỗi `if / else if / else` ngay trước đó chỉ gán `ageGroup` = 1, 2 hoặc 3. → JaCoCo **16/17 nhánh** (đủ 16/16 nhánh khả thi).

## 4. Test lẽ ra phải có (5 test)

| ID | Input (`vehicleType`, `age`, `yearsExperience`, `isVIP`) | Expected | Cách tính |
|---|---|---|---|
| TC01 | `0, 25, 5, true` | `-1.0` | mã xe không hợp lệ |
| TC02 | `1, 24, 4, false` | `1200000.0` | 1 000 000 × 1.2 |
| TC03 | `2, 25, 5, false` | `4500000.0` | 5 000 000 × 1.0 × 0.9 |
| TC04 | `3, 60, 4, true` | `6650000.0` | 7 000 000 × 1.0 × 0.95 |
| TC05 | `4, 61, 5, true` | `12825000.0` | 10 000 000 × 1.5 × 0.9 × 0.95 |

## 5. Ít test nhất mà vẫn phủ đủ

`switch (vehicleType)` có 5 hướng, mỗi lần gọi chỉ đi một hướng → ít nhất **5 test**. Mọi nhánh khả thi còn lại, mọi giá trị biến cục bộ và các biên tuổi / kinh nghiệm đều gộp được vào 5 test này.

## 6. Kết quả chạy (`coverage/`)

- `mvn test`: **5/5 pass** (JDK 17, JUnit 5.10.2).
- JaCoCo (`calculateInsuranceFee`): nhánh **16/17**, thiếu đúng nhánh `default` không thể đạt và lệnh gán trong đó.
