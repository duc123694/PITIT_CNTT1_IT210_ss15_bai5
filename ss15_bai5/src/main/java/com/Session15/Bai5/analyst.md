1. Thiết kế CSDL (ERD)
   Để giải quyết bài toán này và ngăn chặn gian lận, chúng ta cần cấu trúc dữ liệu như sau:

Vouchers: Lưu thông tin mã, số lượng tối đa (maxUses), số lượng đã dùng (usedCount), thời gian hiệu lực và version (để dùng cho Optimistic Locking).

Users: Thông tin người dùng.

UserVoucher: Bảng trung gian lưu lịch sử sử dụng. Ràng buộc Unique Compound Key trên (user_id, voucher_id) là chốt chặn cuối cùng ngăn một người dùng dùng mã 2 lần.

2. Chiến lược xử lý Concurrency (Tranh chấp đồng thời)
   Tại sao lỗi "vượt quá số lượng" xảy ra?
   Đó là lỗi Lost Update. Khi 10 luồng cùng đọc usedCount = 9 (còn 1 lượt), cả 10 luồng đều thấy "hợp lệ", sau đó cả 10 cùng thực hiện lệnh UPDATE usedCount = 10. Kết quả là 10 người thành công nhưng thực tế mã chỉ còn 1 lượt.

Đề xuất giải pháp: Optimistic Locking (@Version)
Trong kịch bản web hiện đại, mình ưu tiên sử dụng Optimistic Locking (Khóa lạc quan) vì:

Hiệu năng: Không gây treo kết nối DB (Database connection) như Pessimistic Lock.

Cơ chế: Dùng một trường version. Khi Update, JPA sẽ kiểm tra: UPDATE ... WHERE id=? AND version=old_version. Nếu có người khác đã nhanh tay cập nhật trước, version sẽ thay đổi, và người đến sau sẽ bị ném lỗi OptimisticLockingFailureException. Hệ thống sẽ bắt lỗi này và báo "Mã đã hết hoặc có lỗi xảy ra".