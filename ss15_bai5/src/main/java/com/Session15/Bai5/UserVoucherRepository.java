package com.Session15.Bai5;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserVoucherRepository extends JpaRepository<UserVoucher, Long> {
    // Kiểm tra xem User đã dùng mã này chưa
    boolean existsByUserIdAndVoucherId(Long userId, Long voucherId);
}
