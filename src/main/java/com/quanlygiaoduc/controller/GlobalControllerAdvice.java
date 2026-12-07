package com.quanlygiaoduc.controller;

import com.quanlygiaoduc.entity.NguoiDung;
import com.quanlygiaoduc.repository.NguoiDungRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
@RequiredArgsConstructor
public class GlobalControllerAdvice {

    private final NguoiDungRepository nguoiDungRepository;
    private final com.quanlygiaoduc.repository.HocKyRepository hocKyRepository;

    @ModelAttribute("currentUser")
    public NguoiDung currentUser(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated() || "anonymousUser".equals(authentication.getName())) {
            return null;
        }
        return nguoiDungRepository.findByUsername(authentication.getName()).orElse(null);
    }

    @ModelAttribute("currentNamHoc")
    public String currentNamHoc() {
        return hocKyRepository.findFirstByTrangThaiOrderByIdDesc("DANG_MO")
                .map(com.quanlygiaoduc.entity.HocKy::getNamHoc)
                .orElse("2024-2025");
    }

    @ModelAttribute("currentHocKyTen")
    public String currentHocKyTen() {
        return hocKyRepository.findFirstByTrangThaiOrderByIdDesc("DANG_MO")
                .map(com.quanlygiaoduc.entity.HocKy::getTenDayDu)
                .orElse("Chưa có");
    }
}
