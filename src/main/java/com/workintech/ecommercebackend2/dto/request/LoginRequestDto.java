package com.workintech.ecommercebackend2.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginRequestDto(

        @Email
        @Size(max = 100)
        @NotBlank
        String email,

        @Size(max = 200)
        @NotBlank
        String password
) {}