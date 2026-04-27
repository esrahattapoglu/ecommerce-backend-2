package com.workintech.ecommercebackend2.service;

import com.workintech.ecommercebackend2.dto.request.CardRequestDto;
import com.workintech.ecommercebackend2.dto.response.CardResponseDto;

import java.util.List;

public interface CardService {
    List<CardResponseDto> getAll(String email);
    CardResponseDto add(CardRequestDto dto, String email);
    CardResponseDto update(Long id, CardRequestDto dto);
    void delete(Long id);
}
