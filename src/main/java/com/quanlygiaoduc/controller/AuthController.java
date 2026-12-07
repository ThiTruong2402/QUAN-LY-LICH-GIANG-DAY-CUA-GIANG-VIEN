package com.quanlygiaoduc.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

/**
 * Auth Controller: xử lý login/logout và redirect theo vai trò
 */
@Controller
@RequiredArgsConstructor
public class AuthController {

    @GetMapping("/")
    public String root(Authentication authentication) {
        if (authentication != null && authentication.isAuthenticated() && !"anonymousUser".equals(authentication.getPrincipal())) {
            return "redirect:/dashboard";
        }
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String loginPage(Authentication authentication) {
        if (authentication != null && authentication.isAuthenticated() && !"anonymousUser".equals(authentication.getPrincipal())) {
            return "redirect:/dashboard";
        }
        return "auth/login";
    }

    /**
     * Redirect sau khi đăng nhập thành công theo vai trò
     */
    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication) {
        if (authentication == null) return "redirect:/login";

        String role = authentication.getAuthorities().iterator().next().getAuthority();
        return switch (role) {
            case "ROLE_ADMIN" -> "redirect:/admin/dashboard";
            case "ROLE_TRUONG_KHOA" -> "redirect:/truongkhoa/dashboard";
            case "ROLE_GIANG_VIEN" -> "redirect:/giangvien/dashboard";
            default -> "redirect:/login";
        };
    }

    @GetMapping("/access-denied")
    public String accessDenied() {
        return "error/403";
    }
}
