package com.workintech.ecommercebackend2.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record LoginResponseDto(
        String token,
        String name,
        String email,
        @JsonProperty("role_id") Long roleId
) {}
