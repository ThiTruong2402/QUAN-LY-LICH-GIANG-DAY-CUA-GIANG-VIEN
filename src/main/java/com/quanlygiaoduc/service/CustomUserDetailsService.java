package com.quanlygiaoduc.service;

import com.quanlygiaoduc.entity.NguoiDung;
import com.quanlygiaoduc.repository.NguoiDungRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Spring Security UserDetailsService - Xác thực đăng nhập
 */
@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final NguoiDungRepository nguoiDungRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        NguoiDung nguoiDung = nguoiDungRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException(
                    "Không tìm thấy tài khoản: " + username));

        return User.builder()
                .username(nguoiDung.getUsername())
                .password(nguoiDung.getPassword())
                .disabled(!nguoiDung.getEnabled())
                .authorities(List.of(new SimpleGrantedAuthority("ROLE_" + nguoiDung.getVaiTro())))
                .build();
    }
}
