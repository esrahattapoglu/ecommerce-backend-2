package com.workintech.ecommercebackend2.service;

import com.workintech.ecommercebackend2.dto.request.AddressRequestDto;
import com.workintech.ecommercebackend2.dto.response.AddressResponseDto;

import java.util.List;

public interface AddressService {
    List<AddressResponseDto> getAll(String email);
    AddressResponseDto add(AddressRequestDto dto, String email);
    AddressResponseDto update(Long id, AddressRequestDto dto);
    void delete(Long id);
}
