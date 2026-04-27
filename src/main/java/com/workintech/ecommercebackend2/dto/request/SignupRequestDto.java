package com.workintech.ecommercebackend2.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record SignupRequestDto(

        @NotBlank
        @Size(max = 100)
        String name,

        @Email
        @Size(max = 100)
        @NotBlank
        String email,

        @Size(max = 200)
        @NotBlank
        String password,

        @NotNull
        @JsonProperty("role_id")
        Long roleId
) {}
