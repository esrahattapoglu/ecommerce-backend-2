package com.workintech.ecommercebackend2.controller;

import com.workintech.ecommercebackend2.dto.request.LoginRequestDto;
import com.workintech.ecommercebackend2.dto.request.SignupRequestDto;
import com.workintech.ecommercebackend2.dto.response.LoginResponseDto;
import com.workintech.ecommercebackend2.dto.response.VerifyResponseDto;
import com.workintech.ecommercebackend2.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    public LoginResponseDto signup(@Valid @RequestBody SignupRequestDto dto) {
        return authService.signup(dto);
    }

    @PostMapping("/login")
    public LoginResponseDto login(@Valid @RequestBody LoginRequestDto dto) {
        return authService.login(dto);
    }

    @GetMapping("/verify")
    public VerifyResponseDto verify(HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        return authService.verify(token);
    }
}
