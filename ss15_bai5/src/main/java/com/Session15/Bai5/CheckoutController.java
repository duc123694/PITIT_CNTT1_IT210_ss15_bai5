package com.Session15.Bai5;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CheckoutController {
    @Autowired
    private VoucherService voucherService;

    @PostMapping("/apply-voucher")
    public String handleApplyVoucher(@RequestParam String code, RedirectAttributes ra) {
        Long currentUserId = 123L; // Giả định từ session

        try {
            voucherService.applyVoucher(currentUserId, code);
            ra.addFlashAttribute("successMsg", "Áp dụng mã thành công!");
        } catch (OptimisticLockingFailureException e) {
            // Khi có tranh chấp dữ liệu (nhiều người cùng bấm)
            ra.addFlashAttribute("errorMsg", "Hệ thống đang bận do nhiều người cùng truy cập, vui lòng thử lại!");
        } catch (RuntimeException e) {
            // Lỗi nghiệp vụ (hết mã, sai mã, hết hạn...)
            ra.addFlashAttribute("errorMsg", e.getMessage());
        }

        return "redirect:/cart";
    }
}
