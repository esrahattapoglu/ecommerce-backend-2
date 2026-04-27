package com.workintech.ecommercebackend2.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CardRequestDto(

        @NotBlank
        @Size(max = 16)
        @JsonProperty("card_no")
        String cardNo,

        @NotBlank
        @Size(max = 100)
        @JsonProperty("name_on_card")
        String nameOnCard,

        @NotNull
        @JsonProperty("expire_month")
        Integer expireMonth,

        @NotNull
        @JsonProperty("expire_year")
        Integer expireYear
) {}
