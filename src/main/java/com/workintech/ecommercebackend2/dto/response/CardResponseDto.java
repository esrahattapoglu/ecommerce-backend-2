package com.workintech.ecommercebackend2.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CardResponseDto(
        Long id,
        @JsonProperty("card_no") String cardNo,
        @JsonProperty("name_on_card") String nameOnCard,
        @JsonProperty("expire_month") int expireMonth,
        @JsonProperty("expire_year") int expireYear
) {}
