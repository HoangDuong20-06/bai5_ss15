package org.game.bai5ss15.controller;

import org.game.bai5ss15.service.VoucherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/voucher")
public class VoucherController {

    @Autowired
    private VoucherService voucherService;

    @PostMapping("/apply")
    public String applyVoucher(
            @RequestParam Long userId,
            @RequestParam String code,
            Model model
    ) {

        try {
            String message = voucherService.applyVoucher(userId, code);
            model.addAttribute("success", message);
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }

        return "cart";
    }
}
