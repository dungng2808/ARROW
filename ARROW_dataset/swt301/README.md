# SWT301: 20 bài kèm bộ test mong đợi

Dataset của đánh giá bổ sung SWT301 (RP5 Mục 3.4, RP7 Mục VI.3). Mỗi bài là một đề thi môn SWT301: một class Java, một method cần test và các tiêu chí phủ đề yêu cầu. Bộ test mong đợi do nhóm lập từ đề.

## Nội dung

| Đường dẫn | Nội dung |
|---|---|
| `cases.tsv` | 20 bài: thư mục, class, phiên bản JUnit, tiêu chí truyền cho `arrow gen --coverage` |
| `projects/<bài>/` | Code class của đề (chép nguyên, default package) và `pom.xml` do nhóm viết: Maven, JDK 17, JUnit 5.10.2 (SWT13, SWT14, SWT20 dùng JUnit 4.13.2) |
| `expected/<bài>/ExpectedTest.java` | Bộ test mong đợi, tổng 147 test cho 20 bài |
| `expected/<bài>/design.md` | Các mục phải phủ (phân vùng tương đương, giá trị biên, giá trị biến cục bộ, cặp MC/DC), test được chọn và lý do |
| `expected/manifest.json` | Nguồn của từng bộ mong đợi và sha256 của hai file |
| `SHA256SUMS.txt` | sha256 của `cases.tsv`, `projects/` và `expected/` |

## Tiêu chí của từng nhóm bài

Tên tiêu chí của đề được đổi sang tên của `--coverage`: "decision" → `branch`, "MC/DC" → `mcdc`, "EP" → `ep`, "BVA" → `bva`.

| Tiêu chí của đề | `--coverage` | Bài |
|---|---|---|
| statement, decision | `statement,branch` | SWT01, 02, 04, 11, 12, 15, 16, 19, 32 |
| statement, branch | `statement,branch` | SWT18 |
| statement, decision, MC/DC | `statement,branch,mcdc` | SWT07, 08, 09, 10 |
| statement, branch, EP, BVA | `statement,branch,ep,bva` | SWT03, 22, 29 |
| EP, BVA, branch | `branch,ep,bva` | SWT13, 14, 20 |

SWT05 (BankAccount) và SWT24 (OrderDemo) không thuộc dạng một class, một method nên không có trong 20 bài.

## Bộ test mong đợi được lập thế nào

- Lập từ đề, không lấy đáp án trên mạng làm nguồn. Hai thành viên làm độc lập cho mỗi bài, chạy với JaCoCo rồi gộp thành bộ nhỏ nhất vẫn phủ đủ các mục trong `design.md`.
- Đáp án sẵn có chỉ được đọc sau khi gộp: 13 trong 20 bài không có đáp án, và đáp án của một bài có giá trị kỳ vọng sai.
- Giá trị biên lấy 2 điểm mỗi biên; biên số thực dùng bước 0,01. 20 file `design.md` có tổng 405 mục.
- SWT08: ca TC05 đổi `n` từ 6 thành 10 để phủ biên 10 trong `design.md`.
- SWT10: đề và code không khớp nhau; bộ mong đợi theo code.

## Dùng trong thực nghiệm

Lượt chạy ngày 16/12/2026: `arrow` 0.3.0 commit `4a4d4e14`, GPT-6 Luna và Qwen3-Coder-30B, mỗi bài × mô hình một lần, `arrow gen <Class> --project projects/<bài> --coverage <tiêu chí> --rounds 10 --dry-run`. `cases.tsv` và 40 file trong `projects/` trùng sha256 với file khoá đầu vào của lượt chạy. Kết quả và log của 40 lượt nằm trong gói minh chứng `ARROW_LOG_MINH_CHUNG/Experiment_SWT301` của bản nộp.

Kiểm file sau khi tải:

```bash
cd ARROW_dataset/swt301
shasum -a 256 -c SHA256SUMS.txt
```
