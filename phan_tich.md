# Phân tích Bài 1

## Chèn code tính thời gian thủ công vi phạm nguyên tắc nào?

**1. DRY (Don't Repeat Yourself)**
Code `startTime / endTime / println` lặp lại ở mọi phương thức. Khi cần thay đổi (ví dụ đổi đơn vị ms → ns), phải sửa tất cả các chỗ — rất dễ bỏ sót.

**2. SRP (Single Responsibility Principle)**
`TransactionService` đang chịu 2 trách nhiệm:
- Xử lý nghiệp vụ giao dịch (logic chính).
- Đo và ghi log hiệu năng (cross-cutting concern).

Một class chỉ nên có **một lý do để thay đổi**.

**3. SoC (Separation of Concerns)**
Đo hiệu năng là *cross-cutting concern* — mối quan tâm xuyên suốt toàn hệ thống, không thuộc về logic nghiệp vụ. Trộn lẫn chúng vào cùng phương thức tạo ra *Code Tangling*, khiến code khó đọc và khó bảo trì.

## Giải pháp
Dùng Spring AOP với `@Around` Advice: tách toàn bộ logic đo hiệu năng vào `PerformanceAspect`. `TransactionService` chỉ còn logic nghiệp vụ thuần túy.
