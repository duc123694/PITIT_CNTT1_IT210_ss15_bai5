package com.Session15.Bai5;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class VoucherService {
    @Autowired private VoucherRepository voucherRepository;
    @Autowired
    private UserVoucherRepository userVoucherRepository;

    @Transactional
    public void applyVoucher(Long userId, String voucherCode) {
        // 1. Tìm voucher
        Voucher voucher = voucherRepository.findByCode(voucherCode)
                .orElseThrow(() -> new RuntimeException("Mã giảm giá không tồn tại!"));

        // 2. Kiểm tra hiệu lực (Bẫy gian lận/hết hạn)
        if (!"ACTIVE".equals(voucher.getStatus())) throw new RuntimeException("Mã đã bị vô hiệu hóa!");
        if (voucher.getExpiryDate().isBefore(LocalDateTime.now())) throw new RuntimeException("Mã đã hết hạn!");

        // 3. Kiểm tra số lượng (Race Condition check bước 1)
        if (voucher.getUsedCount() >= voucher.getMaxUses()) throw new RuntimeException("Mã đã hết lượt sử dụng!");

        // 4. Kiểm tra xem user đã dùng chưa (Bẫy gian lận)
        if (userVoucherRepository.existsByUserIdAndVoucherId(userId, voucher.getId())) {
            throw new RuntimeException("Bạn đã sử dụng mã này rồi!");
        }

        // 5. Cập nhật số lượng và ghi lịch sử
        voucher.setUsedCount(voucher.getUsedCount() + 1);
        voucherRepository.save(voucher); // Nếu có xung đột, OptimisticLockingFailureException sẽ ném ra tại đây

        UserVoucher history = new UserVoucher(userId, voucher.getId(), LocalDateTime.now());
        userVoucherRepository.save(history);
    }
}
