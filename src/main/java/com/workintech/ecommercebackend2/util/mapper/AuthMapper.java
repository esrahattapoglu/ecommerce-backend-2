package com.workintech.ecommercebackend2.util.mapper;

import com.workintech.ecommercebackend2.dto.response.LoginResponseDto;
import com.workintech.ecommercebackend2.dto.response.VerifyResponseDto;
import com.workintech.ecommercebackend2.entity.User;
import org.springframework.stereotype.Component;

@Component
public class AuthMapper {

    public LoginResponseDto toLoginResponseDto(User user, String token) {
        return new LoginResponseDto(
                token,
                user.getName(),
                user.getEmail(),
                user.getRole().getId()
        );
    }

    public VerifyResponseDto toVerifyResponseDto(User user) {
        return new VerifyResponseDto(
                user.getName(),
                user.getEmail(),
                user.getRole().getId()
        );
    }
}
