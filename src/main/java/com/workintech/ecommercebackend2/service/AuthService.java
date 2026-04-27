package com.workintech.ecommercebackend2.service;

import com.workintech.ecommercebackend2.dto.request.LoginRequestDto;
import com.workintech.ecommercebackend2.dto.request.SignupRequestDto;
import com.workintech.ecommercebackend2.dto.response.LoginResponseDto;
import com.workintech.ecommercebackend2.dto.response.VerifyResponseDto;

public interface AuthService {
    LoginResponseDto login(LoginRequestDto loginRequestDto);
    LoginResponseDto signup(SignupRequestDto signupRequestDto);
    VerifyResponseDto verify(String token);
}