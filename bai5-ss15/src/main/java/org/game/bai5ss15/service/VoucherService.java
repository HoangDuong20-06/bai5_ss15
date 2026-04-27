package org.game.bai5ss15.service;

import jakarta.transaction.Transactional;
import org.game.bai5ss15.modal.User;
import org.game.bai5ss15.modal.UserVoucher;
import org.game.bai5ss15.modal.Voucher;
import org.game.bai5ss15.repository.UserRepository;
import org.game.bai5ss15.repository.UserVoucherRepository;
import org.game.bai5ss15.repository.VoucherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class VoucherService {

    @Autowired
    private VoucherRepository voucherRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserVoucherRepository userVoucherRepository;

    @Transactional
    public String applyVoucher(Long userId, String code) {

        Voucher voucher = voucherRepository.findByCodeForUpdate(code)
                .orElseThrow(() -> new RuntimeException("Voucher không tồn tại"));

        if (!"ACTIVE".equals(voucher.getStatus())) {
            throw new RuntimeException("Voucher không hợp lệ");
        }
        if (voucher.getExpiryDate().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Voucher đã hết hạn");
        }
        if (voucher.getQuantity() <= 0) {
            throw new RuntimeException("Voucher đã hết");
        }
        if (userVoucherRepository.existsByUserIdAndVoucherId(userId, voucher.getId())) {
            throw new RuntimeException("Bạn đã dùng voucher này rồi");
        }
        voucher.setQuantity(voucher.getQuantity() - 1);

        User user = userRepository.findById(userId).orElseThrow();

        UserVoucher uv = new UserVoucher();
        uv.setUser(user);
        uv.setVoucher(voucher);

        userVoucherRepository.save(uv);

        return "Áp dụng voucher thành công!";
    }
}
